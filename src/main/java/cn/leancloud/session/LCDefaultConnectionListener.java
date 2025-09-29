package cn.leancloud.session;

import cn.leancloud.LCException;
import cn.leancloud.LCLogger;
import cn.leancloud.Messages;
import cn.leancloud.callback.LCCallback;
import cn.leancloud.command.ConversationAckPacket;
import cn.leancloud.command.ConversationControlPacket;
import cn.leancloud.command.SessionAckPacket;
import cn.leancloud.command.SessionControlPacket;
import cn.leancloud.im.InternalConfiguration;
import cn.leancloud.im.v2.Conversation;
import cn.leancloud.im.v2.LCIMBinaryMessage;
import cn.leancloud.im.v2.LCIMException;
import cn.leancloud.im.v2.LCIMMessage;
import cn.leancloud.im.v2.LCIMTypedMessage;
import cn.leancloud.session.IMOperationQueue;
import cn.leancloud.session.LCSession;
import cn.leancloud.session.PendingMessageCache;
import cn.leancloud.session.RequestStormSuppression;
import cn.leancloud.utils.LogUtil;
import cn.leancloud.utils.StringUtil;
import com.google.protobuf.ByteString;
import com.google.protobuf.ProtocolStringList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class LCDefaultConnectionListener implements LCConnectionListener {
    private static final int CODE_SESSION_SIGNATURE_FAILURE = 4102;
    private static final int CODE_SESSION_TOKEN_FAILURE = 4112;
    private static final LCLogger LOGGER = LogUtil.getLogger(LCDefaultConnectionListener.class);
    private static final String SESSION_MESSASGE_DEPOT = "com.avos.push.session.message.";
    private final StaleMessageDepot depot;
    LCSession session;

    public LCDefaultConnectionListener(LCSession lCSession) {
        this.session = lCSession;
        this.depot = new StaleMessageDepot(SESSION_MESSASGE_DEPOT + lCSession.getSelfPeerId());
    }

    private SessionAckPacket genSessionAckPacket(String str) {
        SessionAckPacket sessionAckPacket = new SessionAckPacket();
        sessionAckPacket.setPeerId(this.session.getSelfPeerId());
        if (!StringUtil.isEmpty(str)) {
            sessionAckPacket.setMessageId(str);
        }
        return sessionAckPacket;
    }

    private void onAckError(Integer num, Messages.AckCommand ackCommand, PendingMessageCache.Message message) {
        IMOperationQueue.Operation operationPoll = this.session.conversationOperationCache.poll(num.intValue());
        if (operationPoll.operation == Conversation.LCIMOperation.CLIENT_OPEN.getCode()) {
            this.session.setSessionStatus(LCSession.Status.Closed);
        }
        InternalConfiguration.getOperationTube().onOperationCompleted(this.session.getSelfPeerId(), operationPoll.conversationId, num.intValue(), Conversation.LCIMOperation.getIMOperation(operationPoll.operation), new LCIMException(ackCommand.getCode(), ackCommand.hasAppCode() ? ackCommand.getAppCode() : 0, ackCommand.getReason()));
    }

    private void processAckCommand(String str, Integer num, Messages.AckCommand ackCommand) {
        this.session.setServerAckReceived(System.currentTimeMillis() / 1000);
        long t = ackCommand.getT();
        PendingMessageCache.Message message = (PendingMessageCache.Message) this.session.pendingMessages.poll(String.valueOf(num));
        if (ackCommand.hasCode()) {
            onAckError(num, ackCommand, message);
            return;
        }
        if (message == null || StringUtil.isEmpty(message.cid)) {
            return;
        }
        LCConversationHolder conversationHolder = this.session.getConversationHolder(message.cid, 1);
        this.session.conversationOperationCache.poll(num.intValue());
        String uid = ackCommand.getUid();
        conversationHolder.onMessageSent(num.intValue(), uid, t);
        if (message.requestReceipt) {
            message.timestamp = t;
            message.id = uid;
            MessageReceiptCache.add(this.session.getSelfPeerId(), uid, message);
        }
    }

    private void processBlacklistCommand(String str, String str2, Integer num, Messages.BlacklistCommand blacklistCommand) {
        if (!"query_result".equals(str2)) {
            if ("blocked".equals(str2) || "unblocked".equals(str2)) {
                LCConversationHolder conversationHolder = this.session.getConversationHolder(blacklistCommand.getSrcCid(), 1);
                IMOperationQueue.Operation operationPoll = this.session.conversationOperationCache.poll(num.intValue());
                if (operationPoll == null || conversationHolder == null) {
                    return;
                }
                conversationHolder.onResponse4MemberBlock(Conversation.LCIMOperation.getIMOperation(operationPoll.operation), str2, num.intValue(), blacklistCommand);
                return;
            }
            return;
        }
        IMOperationQueue.Operation operationPoll2 = this.session.conversationOperationCache.poll(num.intValue());
        if (operationPoll2 != null) {
            int i = operationPoll2.operation;
            Conversation.LCIMOperation lCIMOperation = Conversation.LCIMOperation.CONVERSATION_BLOCKED_MEMBER_QUERY;
            if (i == lCIMOperation.getCode()) {
                ProtocolStringList blockedPidsList = blacklistCommand.getBlockedPidsList();
                String next = blacklistCommand.hasNext() ? blacklistCommand.getNext() : null;
                String[] strArr = new String[blockedPidsList == null ? 0 : blockedPidsList.size()];
                if (blockedPidsList != null) {
                    blockedPidsList.toArray(strArr);
                }
                String srcCid = blacklistCommand.getSrcCid();
                HashMap<String, Object> map = new HashMap<>();
                map.put(Conversation.callbackData, strArr);
                if (!StringUtil.isEmpty(next)) {
                    map.put(Conversation.callbackIterableNext, next);
                }
                InternalConfiguration.getOperationTube().onOperationCompletedEx(this.session.getSelfPeerId(), srcCid, num.intValue(), lCIMOperation, map);
                return;
            }
        }
        LOGGER.w("not found requestKey: " + num);
    }

    private void processConvCommand(String str, String str2, Integer num, Messages.ConvCommand convCommand) {
        String cid;
        if (ConversationControlPacket.ConversationControlOp.QUERY_RESULT.equals(str2)) {
            IMOperationQueue.Operation operationPoll = this.session.conversationOperationCache.poll(num.intValue());
            LCLogger lCLogger = LOGGER;
            lCLogger.d("poll operation with requestId=" + num + ", result=" + operationPoll);
            if (operationPoll != null && operationPoll.operation == Conversation.LCIMOperation.CONVERSATION_QUERY.getCode()) {
                String data = convCommand.getResults().getData();
                final HashMap map = new HashMap();
                map.put(Conversation.callbackData, data);
                RequestStormSuppression.getInstance().release(operationPoll, new RequestStormSuppression.RequestCallback() { // from class: cn.leancloud.session.LCDefaultConnectionListener.1
                    @Override // cn.leancloud.session.RequestStormSuppression.RequestCallback
                    public void done(IMOperationQueue.Operation operation) {
                        LCDefaultConnectionListener.LOGGER.d("[RequestSuppression] requestId=" + operation.requestId + ", selfId=" + operation.sessionId + " completed.");
                        InternalConfiguration.getOperationTube().onOperationCompletedEx(operation.sessionId, null, operation.requestId, Conversation.LCIMOperation.CONVERSATION_QUERY, map);
                    }
                });
                return;
            }
            lCLogger.w("not found requestKey: " + num + ", op=" + operationPoll);
            return;
        }
        Conversation.LCIMOperation iMOperation = null;
        iMOperation = null;
        if (ConversationControlPacket.ConversationControlOp.QUERY_SHUTUP_RESULT.equals(str2)) {
            IMOperationQueue.Operation operationPoll2 = this.session.conversationOperationCache.poll(num.intValue());
            if (operationPoll2 != null) {
                int i = operationPoll2.operation;
                Conversation.LCIMOperation lCIMOperation = Conversation.LCIMOperation.CONVERSATION_MUTED_MEMBER_QUERY;
                if (i == lCIMOperation.getCode()) {
                    ProtocolStringList mList = convCommand.getMList();
                    String next = convCommand.hasNext() ? convCommand.getNext() : null;
                    String[] strArr = new String[mList == null ? 0 : mList.size()];
                    if (mList != null) {
                        mList.toArray(strArr);
                    }
                    HashMap<String, Object> map2 = new HashMap<>();
                    map2.put(Conversation.callbackData, strArr);
                    if (!StringUtil.isEmpty(next)) {
                        map2.put(Conversation.callbackIterableNext, next);
                    }
                    InternalConfiguration.getOperationTube().onOperationCompletedEx(this.session.getSelfPeerId(), null, num.intValue(), lCIMOperation, map2);
                    return;
                }
            }
            LOGGER.w("not found requestKey: " + num);
            return;
        }
        int iIntValue = num != null ? num.intValue() : -65537;
        if ((str2.equals("added") || str2.equals("removed") || str2.equals(ConversationControlPacket.ConversationControlOp.UPDATED) || str2.equals(ConversationControlPacket.ConversationControlOp.MEMBER_COUNT_QUERY_RESULT) || str2.equals(ConversationControlPacket.ConversationControlOp.SHUTUP_ADDED) || str2.equals(ConversationControlPacket.ConversationControlOp.MAX_READ) || str2.equals(ConversationControlPacket.ConversationControlOp.SHUTUP_REMOVED) || str2.equals(ConversationControlPacket.ConversationControlOp.MEMBER_UPDATED)) && iIntValue != -65537) {
            IMOperationQueue.Operation operationPoll3 = this.session.conversationOperationCache.poll(iIntValue);
            if (operationPoll3 != null) {
                iMOperation = Conversation.LCIMOperation.getIMOperation(operationPoll3.operation);
                cid = operationPoll3.conversationId;
            } else {
                cid = convCommand.getCid();
            }
        } else {
            if (str2.equals(ConversationControlPacket.ConversationControlOp.STARTED)) {
                this.session.conversationOperationCache.poll(iIntValue);
            }
            cid = convCommand.getCid();
        }
        int i2 = (convCommand.hasTempConv() && convCommand.getTempConv()) ? 4 : (convCommand.hasTransient() && convCommand.getTransient()) ? 2 : 1;
        if (StringUtil.isEmpty(cid)) {
            return;
        }
        this.session.getConversationHolder(cid, i2).processConversationCommandFromServer(iMOperation, str2, iIntValue, convCommand);
    }

    private void processConversationDeliveredAt(String str, int i, long j) {
        this.session.getConversationHolder(str, i).onConversationDeliveredAtEvent(j);
    }

    private void processDirectCommand(String str, Messages.DirectCommand directCommand) {
        Exception e;
        ProtocolStringList protocolStringList;
        LCConversationHolder lCConversationHolder;
        LCIMMessage lCIMMessage;
        LCDefaultConnectionListener lCDefaultConnectionListener = this;
        String msg = directCommand.getMsg();
        ByteString binaryMsg = directCommand.getBinaryMsg();
        String fromPeerId = directCommand.getFromPeerId();
        String cid = directCommand.getCid();
        Long lValueOf = Long.valueOf(directCommand.getTimestamp());
        String id = directCommand.getId();
        int convType = directCommand.hasConvType() ? directCommand.getConvType() : 1;
        boolean z = directCommand.hasTransient() && directCommand.getTransient();
        boolean z2 = directCommand.hasHasMore() && directCommand.getHasMore();
        long patchTimestamp = directCommand.getPatchTimestamp();
        boolean z3 = directCommand.hasMentionAll() && directCommand.getMentionAll();
        ProtocolStringList mentionPidsList = directCommand.getMentionPidsList();
        if (!z) {
            try {
                if (StringUtil.isEmpty(cid)) {
                    lCDefaultConnectionListener.session.sendPacket(lCDefaultConnectionListener.genSessionAckPacket(id));
                } else {
                    LCSession lCSession = lCDefaultConnectionListener.session;
                    lCSession.sendPacket(ConversationAckPacket.getConversationAckPacket(lCSession.getSelfPeerId(), cid, id));
                }
            } catch (Exception e2) {
                e = e2;
                LCSession lCSession2 = lCDefaultConnectionListener.session;
                lCSession2.sessionListener.onError(lCSession2, e);
            }
        }
        try {
            if (lCDefaultConnectionListener.depot.putStableMessage(id) && !StringUtil.isEmpty(cid)) {
                LCConversationHolder conversationHolder = lCDefaultConnectionListener.session.getConversationHolder(cid, convType);
                if (!StringUtil.isEmpty(msg) || binaryMsg == null) {
                    protocolStringList = mentionPidsList;
                    lCConversationHolder = conversationHolder;
                    LCIMMessage lCIMMessage2 = new LCIMMessage(cid, fromPeerId, lValueOf.longValue(), -1L);
                    lCIMMessage2.setContent(msg);
                    lCIMMessage = lCIMMessage2;
                } else {
                    protocolStringList = mentionPidsList;
                    lCConversationHolder = conversationHolder;
                    LCIMBinaryMessage lCIMBinaryMessage = new LCIMBinaryMessage(cid, fromPeerId, lValueOf.longValue(), -1L);
                    lCIMBinaryMessage.setBytes(binaryMsg.toByteArray());
                    lCIMMessage = lCIMBinaryMessage;
                }
                lCIMMessage.setMessageId(id);
                lCIMMessage.setUpdateAt(patchTimestamp);
                lCIMMessage.setMentionAll(z3);
                lCIMMessage.setMentionList(protocolStringList);
                lCConversationHolder.onMessage(lCIMMessage, z2, z);
            }
        } catch (Exception e3) {
            e = e3;
            lCDefaultConnectionListener = this;
            LCSession lCSession22 = lCDefaultConnectionListener.session;
            lCSession22.sessionListener.onError(lCSession22, e);
        }
    }

    private void processErrorCommand(String str, Integer num, Messages.ErrorCommand errorCommand) {
        if (num != null && num.intValue() != -65537) {
            IMOperationQueue.Operation operationPoll = this.session.conversationOperationCache.poll(num.intValue());
            if (operationPoll != null && operationPoll.operation == Conversation.LCIMOperation.CLIENT_OPEN.getCode()) {
                this.session.setSessionStatus(LCSession.Status.Closed);
            }
            InternalConfiguration.getOperationTube().onOperationCompleted(str, null, num.intValue(), operationPoll != null ? Conversation.LCIMOperation.getIMOperation(operationPoll.operation) : null, new LCIMException(errorCommand.getCode(), errorCommand.hasAppCode() ? errorCommand.getAppCode() : 0, errorCommand.getReason()));
        }
        if (num == null) {
            int code = errorCommand.getCode();
            if (4102 == code) {
                SessionCacheHelper.getTagCacheInstance().removeSession(this.session.getSelfPeerId());
            } else if (CODE_SESSION_TOKEN_FAILURE == code) {
                this.session.updateRealtimeSessionToken("", 0);
                onWebSocketOpen();
            }
        }
    }

    private void processGoawayCommand(String str) {
        this.session.getConnectionManager().resetConnection();
        this.session.getConnectionManager().startConnection(new LCCallback() { // from class: cn.leancloud.session.LCDefaultConnectionListener.2
            @Override // cn.leancloud.callback.LCCallback
            public void internalDone0(Object obj, LCException lCException) {
                LCDefaultConnectionListener.this.session.reopen();
            }
        });
    }

    private void processLogsCommand(String str, Integer num, Messages.LogsCommand logsCommand) {
        Messages.LogItem logs;
        if (num == null || num.intValue() == -65537) {
            return;
        }
        this.session.getConversationHolder(this.session.conversationOperationCache.poll(num.intValue()).conversationId, (logsCommand.getLogsCount() <= 0 || (logs = logsCommand.getLogs(0)) == null || !logs.hasConvType()) ? 1 : logs.getConvType()).processMessages(num, logsCommand.getLogsList());
    }

    private void processMessageReceipt(String str, String str2, int i, long j, String str3) {
        Object obj = MessageReceiptCache.get(this.session.getSelfPeerId(), str);
        if (obj == null) {
            return;
        }
        PendingMessageCache.Message message = (PendingMessageCache.Message) obj;
        LCIMMessage lCIMMessage = new LCIMMessage(str2, this.session.getSelfPeerId(), message.timestamp, j);
        lCIMMessage.setMessageId(message.id);
        lCIMMessage.setContent(message.msg);
        lCIMMessage.setMessageStatus(LCIMMessage.MessageStatus.StatusReceipt);
        this.session.getConversationHolder(str2, i).onMessageReceipt(lCIMMessage, str3);
    }

    private void processPatchCommand(String str, boolean z, Integer num, Messages.PatchCommand patchCommand) {
        updateLocalPatchTime(z, patchCommand);
        if (!z) {
            Conversation.LCIMOperation iMOperation = Conversation.LCIMOperation.getIMOperation(this.session.conversationOperationCache.poll(num.intValue()).operation);
            HashMap<String, Object> map = new HashMap<>();
            map.put(Conversation.PARAM_MESSAGE_PATCH_TIME, Long.valueOf(patchCommand.getLastPatchTime()));
            InternalConfiguration.getOperationTube().onOperationCompletedEx(this.session.getSelfPeerId(), null, num.intValue(), iMOperation, map);
            return;
        }
        if (patchCommand.getPatchesCount() > 0) {
            for (Messages.PatchItem patchItem : patchCommand.getPatchesList()) {
                LCIMMessage message = LCIMTypedMessage.getMessage(patchItem.getCid(), patchItem.getMid(), patchItem.getData(), patchItem.getFrom(), patchItem.getTimestamp(), 0L, 0L);
                message.setUpdateAt(patchItem.getPatchTimestamp());
                this.session.getConversationHolder(patchItem.getCid(), 1).onMessageUpdateEvent(message, patchItem.getRecall(), patchItem.hasPatchCode() ? patchItem.getPatchCode() : 0L, patchItem.hasPatchReason() ? patchItem.getPatchReason() : null);
            }
        }
    }

    private void processRcpCommand(String str, Messages.RcpCommand rcpCommand) {
        try {
            if (rcpCommand.hasRead() && rcpCommand.hasCid()) {
                this.session.getConversationHolder(rcpCommand.getCid(), 1).onConversationReadAtEvent(Long.valueOf(rcpCommand.getT()).longValue());
            } else if (rcpCommand.hasT()) {
                Long lValueOf = Long.valueOf(rcpCommand.getT());
                String cid = rcpCommand.getCid();
                String from = rcpCommand.hasFrom() ? rcpCommand.getFrom() : null;
                if (StringUtil.isEmpty(cid)) {
                    return;
                }
                processConversationDeliveredAt(cid, 1, lValueOf.longValue());
                processMessageReceipt(rcpCommand.getId(), cid, 1, lValueOf.longValue(), from);
            }
        } catch (Exception e) {
            LCSession lCSession = this.session;
            lCSession.sessionListener.onError(lCSession, e);
        }
    }

    private void processSessionCommand(String str, String str2, Integer num, Messages.SessionCommand sessionCommand) {
        LCLogger lCLogger = LOGGER;
        lCLogger.d("processSessionCommand. op=" + str2 + ",requestKey=" + num);
        int iIntValue = num != null ? num.intValue() : -65537;
        if (str2.equals(SessionControlPacket.SessionControlOp.OPENED)) {
            try {
                LCSession.Status currentStatus = this.session.getCurrentStatus();
                this.session.setSessionStatus(LCSession.Status.Opened);
                if (LCSession.Status.Closed == currentStatus || this.session.conversationOperationCache.containRequest(iIntValue)) {
                    if (iIntValue != -65537) {
                        this.session.conversationOperationCache.poll(iIntValue);
                    }
                    LCSession lCSession = this.session;
                    lCSession.sessionListener.onSessionOpen(lCSession, iIntValue);
                } else {
                    lCLogger.d("session resumed");
                    LCSession lCSession2 = this.session;
                    lCSession2.sessionListener.onSessionResumed(lCSession2);
                }
                if (sessionCommand.hasSt() && sessionCommand.hasStTtl()) {
                    this.session.updateRealtimeSessionToken(sessionCommand.getSt(), Integer.valueOf(sessionCommand.getStTtl()).intValue());
                }
                if (sessionCommand.hasLastPatchTime()) {
                    this.session.updateLastPatchTime(sessionCommand.getLastPatchTime(), true);
                    return;
                }
                return;
            } catch (Exception e) {
                LCSession lCSession3 = this.session;
                lCSession3.sessionListener.onError(lCSession3, e);
                return;
            }
        }
        if (str2.equals(SessionControlPacket.SessionControlOp.RENEWED_RTMTOKEN)) {
            if (sessionCommand.hasSt() && sessionCommand.hasStTtl()) {
                this.session.updateRealtimeSessionToken(sessionCommand.getSt(), Integer.valueOf(sessionCommand.getStTtl()).intValue());
            }
            LCSession lCSession4 = this.session;
            lCSession4.sessionListener.onSessionTokenRenewed(lCSession4, iIntValue);
            return;
        }
        if (str2.equals("query_result")) {
            ProtocolStringList onlineSessionPeerIdsList = sessionCommand.getOnlineSessionPeerIdsList();
            LCSession lCSession5 = this.session;
            lCSession5.sessionListener.onOnlineQuery(lCSession5, onlineSessionPeerIdsList, iIntValue);
        } else {
            if (!str2.equals(SessionControlPacket.SessionControlOp.CLOSED)) {
                lCLogger.w("unknown operation: " + str2);
                return;
            }
            if (sessionCommand.hasCode()) {
                LCSession lCSession6 = this.session;
                lCSession6.sessionListener.onSessionClosedFromServer(lCSession6, sessionCommand.getCode());
            } else {
                if (iIntValue != -65537) {
                    this.session.conversationOperationCache.poll(iIntValue);
                }
                LCSession lCSession7 = this.session;
                lCSession7.sessionListener.onSessionClose(lCSession7, iIntValue);
            }
            this.session.setSessionStatus(LCSession.Status.Closed);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void processUnreadCommand(String str, Messages.UnreadCommand unreadCommand) {
        List<Messages.UnreadTuple> convsList;
        Iterator<Messages.UnreadTuple> it;
        int i;
        boolean z;
        LCIMBinaryMessage lCIMBinaryMessage;
        this.session.updateLastNotifyTime(unreadCommand.getNotifTime());
        if (unreadCommand.getConvsCount() <= 0 || (convsList = unreadCommand.getConvsList()) == null) {
            return;
        }
        Iterator<Messages.UnreadTuple> it2 = convsList.iterator();
        while (it2.hasNext()) {
            Messages.UnreadTuple next = it2.next();
            String mid = next.getMid();
            String data = next.getData();
            long timestamp = next.getTimestamp();
            long patchTimestamp = next.getPatchTimestamp();
            String cid = next.getCid();
            boolean mentioned = next.getMentioned();
            ByteString binaryMsg = next.getBinaryMsg();
            String from = next.getFrom();
            int convType = next.hasConvType() ? next.getConvType() : 1;
            if (!StringUtil.isEmpty(data) || binaryMsg == null) {
                it = it2;
                i = convType;
                z = mentioned;
                LCIMMessage lCIMMessage = new LCIMMessage(cid, from, timestamp, -1L);
                lCIMMessage.setContent(data);
                lCIMBinaryMessage = lCIMMessage;
            } else {
                it = it2;
                i = convType;
                lCIMBinaryMessage = new LCIMBinaryMessage(cid, from, timestamp, -1L);
                lCIMBinaryMessage.setBytes(binaryMsg.toByteArray());
                z = mentioned;
            }
            lCIMBinaryMessage.setMessageId(mid);
            lCIMBinaryMessage.setUpdateAt(patchTimestamp);
            this.session.getConversationHolder(cid, i).onUnreadMessagesEvent(lCIMBinaryMessage, next.getUnread(), z);
            it2 = it;
        }
    }

    private void updateLocalPatchTime(boolean z, Messages.PatchCommand patchCommand) {
        if (!z) {
            this.session.updateLastPatchTime(patchCommand.getLastPatchTime());
            return;
        }
        long patchTimestamp = 0;
        for (Messages.PatchItem patchItem : patchCommand.getPatchesList()) {
            if (patchItem.getPatchTimestamp() > patchTimestamp) {
                patchTimestamp = patchItem.getPatchTimestamp();
            }
        }
        this.session.updateLastPatchTime(patchTimestamp);
    }

    @Override // cn.leancloud.session.LCConnectionListener
    public void onError(Integer num, Messages.ErrorCommand errorCommand) {
        if (errorCommand == null) {
            return;
        }
        if (num != null && num.intValue() != -65537) {
            IMOperationQueue.Operation operationPoll = this.session.conversationOperationCache.poll(num.intValue());
            if (operationPoll != null && operationPoll.operation == Conversation.LCIMOperation.CLIENT_OPEN.getCode()) {
                this.session.setSessionStatus(LCSession.Status.Closed);
            }
            InternalConfiguration.getOperationTube().onOperationCompleted(this.session.getSelfPeerId(), null, num.intValue(), operationPoll != null ? Conversation.LCIMOperation.getIMOperation(operationPoll.operation) : null, new LCIMException(errorCommand.getCode(), errorCommand.hasAppCode() ? errorCommand.getAppCode() : 0, errorCommand.getReason()));
        }
        if (num == null) {
            int code = errorCommand.getCode();
            if (4102 == code) {
                SessionCacheHelper.getTagCacheInstance().removeSession(this.session.getSelfPeerId());
            } else if (CODE_SESSION_TOKEN_FAILURE == code) {
                this.session.updateRealtimeSessionToken("", 0);
                onWebSocketOpen();
            }
        }
    }

    @Override // cn.leancloud.session.LCConnectionListener
    public void onMessageArriving(String str, Integer num, Messages.GenericCommand genericCommand) {
        if (genericCommand == null) {
        }
        LCLogger lCLogger = LOGGER;
        lCLogger.d("new message arriving. peerId=" + str + ", requestId=" + num + ", command=" + genericCommand.getCmd().getNumber());
        if (genericCommand.getCmd().getNumber() == 15) {
            lCLogger.w("ignore loggedin command bcz invalid service.");
            return;
        }
        int number = genericCommand.getCmd().getNumber();
        if (number == 18) {
            if (genericCommand.getOp().equals(Messages.OpType.modify)) {
                processPatchCommand(str, true, num, genericCommand.getPatchMessage());
                return;
            } else {
                if (genericCommand.getOp().equals(Messages.OpType.modified)) {
                    processPatchCommand(str, false, num, genericCommand.getPatchMessage());
                    return;
                }
                return;
            }
        }
        if (number == 20) {
            processBlacklistCommand(str, genericCommand.getOp().name(), num, genericCommand.getBlacklistMessage());
            return;
        }
        if (number == 21) {
            processGoawayCommand(str);
            return;
        }
        switch (number) {
            case 0:
                processSessionCommand(str, genericCommand.getOp().name(), num, genericCommand.getSessionMessage());
                break;
            case 1:
                processConvCommand(str, genericCommand.getOp().name(), num, genericCommand.getConvMessage());
                break;
            case 2:
                processDirectCommand(str, genericCommand.getDirectMessage());
                break;
            case 3:
                processAckCommand(str, num, genericCommand.getAckMessage());
                break;
            case 4:
                processRcpCommand(str, genericCommand.getRcpMessage());
                break;
            case 5:
                processUnreadCommand(str, genericCommand.getUnreadMessage());
                break;
            case 6:
                processLogsCommand(str, num, genericCommand.getLogsMessage());
                break;
            case 7:
                processErrorCommand(str, num, genericCommand.getErrorMessage());
                break;
            default:
                lCLogger.w("unknown command. Cmd:" + genericCommand.getCmd().getNumber());
                break;
        }
    }

    @Override // cn.leancloud.session.LCConnectionListener
    public void onWebSocketClose() {
        if (LCSession.Status.Closed != this.session.getCurrentStatus()) {
            try {
                LCSession lCSession = this.session;
                lCSession.sessionListener.onSessionPaused(lCSession);
                PendingMessageCache<PendingMessageCache.Message> pendingMessageCache = this.session.pendingMessages;
                if (pendingMessageCache != null && !pendingMessageCache.isEmpty()) {
                    while (!this.session.pendingMessages.isEmpty()) {
                        PendingMessageCache.Message message = (PendingMessageCache.Message) this.session.pendingMessages.poll();
                        if (!StringUtil.isEmpty(message.cid)) {
                            InternalConfiguration.getOperationTube().onOperationCompleted(this.session.getSelfPeerId(), this.session.getConversationHolder(message.cid, 1).conversationId, Integer.parseInt(message.id), Conversation.LCIMOperation.CONVERSATION_SEND_MESSAGE, new RuntimeException("Connection Lost"));
                        }
                    }
                }
                IMOperationQueue iMOperationQueue = this.session.conversationOperationCache;
                if (iMOperationQueue == null || iMOperationQueue.isEmpty()) {
                    return;
                }
                Iterator<Map.Entry<Integer, IMOperationQueue.Operation>> it = this.session.conversationOperationCache.cache.entrySet().iterator();
                while (it.hasNext()) {
                    int iIntValue = it.next().getKey().intValue();
                    IMOperationQueue.Operation operationPoll = this.session.conversationOperationCache.poll(iIntValue);
                    InternalConfiguration.getOperationTube().onOperationCompleted(operationPoll.sessionId, operationPoll.conversationId, iIntValue, Conversation.LCIMOperation.getIMOperation(operationPoll.operation), new IllegalStateException("Connection Lost"));
                }
            } catch (Exception e) {
                LCSession lCSession2 = this.session;
                lCSession2.sessionListener.onError(lCSession2, e);
            }
        }
    }

    @Override // cn.leancloud.session.LCConnectionListener
    public void onWebSocketOpen() {
        LOGGER.d("web socket opened, send session open.");
        this.session.reopen();
    }
}
