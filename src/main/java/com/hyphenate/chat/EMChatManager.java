package com.hyphenate.chat;

import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import com.hyphenate.EMCallBack;
import com.hyphenate.EMConversationListener;
import com.hyphenate.EMMessageListener;
import com.hyphenate.EMValueCallBack;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.adapter.EMAChatManager;
import com.hyphenate.chat.adapter.EMAChatManagerListener;
import com.hyphenate.chat.adapter.EMAConversation;
import com.hyphenate.chat.adapter.EMAError;
import com.hyphenate.chat.adapter.EMAGroupReadAck;
import com.hyphenate.chat.adapter.message.EMAMessage;
import com.hyphenate.chat.core.EMAdvanceDebugManager;
import com.hyphenate.cloud.EMCloudOperationCallback;
import com.hyphenate.cloud.EMHttpClient;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.notification.core.a;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.ImageUtils;
import com.hyphenate.util.UriUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public class EMChatManager {
    private static final String INTERNAL_ACTION_PREFIX = "em_";
    private static final int LIST_SIZE = 512;
    private static final String TAG = "EMChatManager";
    Map<String, EMConversation.MessageCache> caches;
    EMAChatManagerListener chatManagerListenerImpl;
    private List<EMConversationListener> conversationListeners;
    EMAChatManager emaObject;
    EMClient mClient;
    private List<EMMessageListener> messageListeners;

    /* renamed from: com.hyphenate.chat.EMChatManager$9, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass9 {
        static final /* synthetic */ int[] $SwitchMap$com$hyphenate$chat$EMMessage$ChatType;

        static {
            int[] iArr = new int[EMMessage.ChatType.values().length];
            $SwitchMap$com$hyphenate$chat$EMMessage$ChatType = iArr;
            try {
                iArr[EMMessage.ChatType.Chat.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMMessage$ChatType[EMMessage.ChatType.GroupChat.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMMessage$ChatType[EMMessage.ChatType.ChatRoom.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public EMChatManager() {
        this.caches = new Hashtable();
        this.messageListeners = new CopyOnWriteArrayList();
        this.conversationListeners = Collections.synchronizedList(new ArrayList());
        this.chatManagerListenerImpl = new EMAChatManagerListener() { // from class: com.hyphenate.chat.EMChatManager.1
            @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
            public void onMessageAttachmentsStatusChanged(EMAMessage eMAMessage, EMAError eMAError) {
                try {
                    EMMessage eMMessage = new EMMessage(eMAMessage);
                    Iterator it = EMChatManager.this.messageListeners.iterator();
                    while (it.hasNext()) {
                        ((EMMessageListener) it.next()).onMessageChanged(eMMessage, null);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
            public void onMessageStatusChanged(final EMAMessage eMAMessage, EMAError eMAError) {
                EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            EMMessage eMMessage = new EMMessage(eMAMessage);
                            Iterator it = EMChatManager.this.messageListeners.iterator();
                            while (it.hasNext()) {
                                ((EMMessageListener) it.next()).onMessageChanged(eMMessage, null);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }

            @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
            public void onReceiveCmdMessages(final List<EMAMessage> list) {
                EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.2
                    @Override // java.lang.Runnable
                    public void run() throws Throwable {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            EMMessage eMMessage = new EMMessage((EMAMessage) it.next());
                            String strAction = ((EMCmdMessageBody) eMMessage.getBody()).action();
                            if (EMChatManager.this.isAdvanceDebugMessage(strAction)) {
                                EMAdvanceDebugManager.a().a(eMMessage, EMAdvanceDebugManager.Type.valueOf(strAction));
                            } else {
                                arrayList.add(eMMessage);
                            }
                        }
                        try {
                            Iterator it2 = EMChatManager.this.messageListeners.iterator();
                            while (it2.hasNext()) {
                                ((EMMessageListener) it2.next()).onCmdMessageReceived(arrayList);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }

            @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
            public void onReceiveHasDeliveredAcks(final List<EMAMessage> list) {
                EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.6
                    @Override // java.lang.Runnable
                    public void run() {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new EMMessage((EMAMessage) it.next()));
                        }
                        try {
                            Iterator it2 = EMChatManager.this.messageListeners.iterator();
                            while (it2.hasNext()) {
                                ((EMMessageListener) it2.next()).onMessageDelivered(arrayList);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }

            @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
            public void onReceiveHasReadAcks(final List<EMAMessage> list) {
                EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.5
                    @Override // java.lang.Runnable
                    public void run() {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new EMMessage((EMAMessage) it.next()));
                        }
                        try {
                            Iterator it2 = EMChatManager.this.messageListeners.iterator();
                            while (it2.hasNext()) {
                                ((EMMessageListener) it2.next()).onMessageRead(arrayList);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }

            @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
            public void onReceiveMessages(final List<EMAMessage> list) {
                EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ArrayList<EMMessage> arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new EMMessage((EMAMessage) it.next()));
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (EMMessage eMMessage : arrayList) {
                            EMConversation conversation = EMChatManager.this.getConversation(eMMessage.conversationId(), EMConversation.msgType2ConversationType(eMMessage.getFrom(), eMMessage.getChatType()), false);
                            if (conversation == null) {
                                EMLog.d(EMChatManager.TAG, "no conversation");
                            } else {
                                if (eMMessage.getType() != EMMessage.Type.CMD) {
                                    conversation.getCache().addMessage(eMMessage);
                                }
                                arrayList2.add(eMMessage);
                            }
                        }
                        if (arrayList2.size() <= 0) {
                            EMLog.d(EMChatManager.TAG, "no remainingMsgs");
                            return;
                        }
                        try {
                            for (EMMessageListener eMMessageListener : EMChatManager.this.messageListeners) {
                                EMLog.d(EMChatManager.TAG, "onMessageReceived： " + eMMessageListener);
                                eMMessageListener.onMessageReceived(arrayList2);
                            }
                        } catch (Exception e) {
                            EMLog.d(EMChatManager.TAG, "onMessageReceived has problem: " + e.getMessage());
                            e.printStackTrace();
                        }
                    }
                });
            }

            @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
            public void onReceivePrivateMessages(final List<EMAMessage> list) {
                EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.9
                    @Override // java.lang.Runnable
                    public void run() {
                        EMLog.d(EMChatManager.TAG, "onPrivateMessages");
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            a.a().a(new EMMessage((EMAMessage) it.next()));
                        }
                    }
                });
            }

            @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
            public void onReceiveReadAckForConversation(final String str, final String str2) {
                EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.7
                    @Override // java.lang.Runnable
                    public void run() {
                        EMConversation conversation;
                        EMLog.d(EMChatManager.TAG, "onReceiveConversationHasReadAcks");
                        synchronized (EMChatManager.this.conversationListeners) {
                            if (!TextUtils.equals(str, EMClient.getInstance().getCurrentUser()) && (conversation = EMClient.getInstance().chatManager().getConversation(str)) != null) {
                                conversation.loadMoreMsgFromDB(null, conversation.getAllMessages().size());
                            }
                            try {
                                Iterator it = EMChatManager.this.conversationListeners.iterator();
                                while (it.hasNext()) {
                                    ((EMConversationListener) it.next()).onConversationRead(str, str2);
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }
                });
            }

            @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
            public void onReceiveReadAcksForGroupMessage(final List<EMAGroupReadAck> list) {
                EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.10
                    @Override // java.lang.Runnable
                    public void run() {
                        EMLog.d(EMChatManager.TAG, "onReceiveReadAcksForGroupMessage");
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new EMGroupReadAck((EMAGroupReadAck) it.next()));
                        }
                        try {
                            Iterator it2 = EMChatManager.this.messageListeners.iterator();
                            while (it2.hasNext()) {
                                ((EMMessageListener) it2.next()).onGroupMessageRead(arrayList);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }

            @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
            public void onReceiveRecallMessages(final List<EMAMessage> list) {
                EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.4
                    @Override // java.lang.Runnable
                    public void run() {
                        ArrayList arrayList = new ArrayList();
                        for (EMAMessage eMAMessage : list) {
                            arrayList.add(new EMMessage(eMAMessage));
                            EMChatManager.this.getConversation(eMAMessage.conversationId()).getCache().removeMessage(eMAMessage.msgId());
                        }
                        try {
                            Iterator it = EMChatManager.this.messageListeners.iterator();
                            while (it.hasNext()) {
                                ((EMMessageListener) it.next()).onMessageRecalled(arrayList);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }

            @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
            public void onUpdateConversationList(List<EMAConversation> list) {
                EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.8
                    @Override // java.lang.Runnable
                    public void run() {
                        EMLog.d(EMChatManager.TAG, "onUpdateConversationList");
                        synchronized (EMChatManager.this.conversationListeners) {
                            try {
                                Iterator it = EMChatManager.this.conversationListeners.iterator();
                                while (it.hasNext()) {
                                    ((EMConversationListener) it.next()).onCoversationUpdate();
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }
                });
            }

            @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
            public void onUpdateGroupAcks() {
                EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.11
                    @Override // java.lang.Runnable
                    public void run() {
                        EMLog.d(EMChatManager.TAG, "onUpdateGroupAcks");
                        try {
                            Iterator it = EMChatManager.this.messageListeners.iterator();
                            while (it.hasNext()) {
                                ((EMMessageListener) it.next()).onReadAckForGroupMessageUpdated();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0014 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void checkContentAttachmentExist(com.hyphenate.chat.EMMessage r11) {
        /*
            r10 = this;
            T r0 = r11.emaObject
            com.hyphenate.chat.adapter.message.EMAMessage r0 = (com.hyphenate.chat.adapter.message.EMAMessage) r0
            java.util.List r0 = r0.bodies()
            if (r0 == 0) goto Le1
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto Le1
            java.util.Iterator r0 = r0.iterator()
        L14:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Le1
            java.lang.Object r1 = r0.next()
            com.hyphenate.chat.adapter.message.EMAMessageBody r1 = (com.hyphenate.chat.adapter.message.EMAMessageBody) r1
            int r2 = r1.type()
            r3 = 5
            r4 = 4
            r5 = 2
            r6 = 1
            if (r2 == r6) goto L31
            if (r2 == r5) goto L31
            if (r2 == r4) goto L31
            if (r2 == r3) goto L31
            goto L14
        L31:
            r2 = r1
            com.hyphenate.chat.adapter.message.EMAFileMessageBody r2 = (com.hyphenate.chat.adapter.message.EMAFileMessageBody) r2
            java.lang.String r7 = r2.getLocalUrl()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "download before check path = "
            r8.append(r9)
            r8.append(r7)
            java.lang.String r8 = r8.toString()
            java.lang.String r9 = "EMChatManager"
            com.hyphenate.util.EMLog.d(r9, r8)
            android.net.Uri r7 = com.hyphenate.util.UriUtils.getLocalUriFromString(r7)
            if (r7 == 0) goto L14
            boolean r8 = com.hyphenate.util.UriUtils.uriStartWithContent(r7)
            if (r8 == 0) goto L14
            com.hyphenate.chat.EMClient r8 = r10.mClient
            android.content.Context r8 = r8.getContext()
            boolean r7 = com.hyphenate.util.UriUtils.isFileExistByUri(r8, r7)
            if (r7 != 0) goto L14
            java.lang.String r7 = r2.displayName()
            int r1 = r1.type()
            if (r1 == r6) goto Lb1
            if (r1 == r5) goto La3
            if (r1 == r4) goto L95
            if (r1 == r3) goto L78
            r1 = 0
            goto Lbf
        L78:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            com.hyphenate.util.PathUtil r3 = com.hyphenate.util.PathUtil.getInstance()
            java.io.File r3 = r3.getFilePath()
        L85:
            r1.append(r3)
            java.lang.String r3 = java.io.File.separator
            r1.append(r3)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            goto Lbf
        L95:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            com.hyphenate.util.PathUtil r3 = com.hyphenate.util.PathUtil.getInstance()
            java.io.File r3 = r3.getVoicePath()
            goto L85
        La3:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            com.hyphenate.util.PathUtil r3 = com.hyphenate.util.PathUtil.getInstance()
            java.io.File r3 = r3.getVideoPath()
            goto L85
        Lb1:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            com.hyphenate.util.PathUtil r3 = com.hyphenate.util.PathUtil.getInstance()
            java.io.File r3 = r3.getImagePath()
            goto L85
        Lbf:
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            if (r3 != 0) goto L14
            r2.setLocalPath(r1)
            r10.updateMessage(r11)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "download:create new path , path is "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            com.hyphenate.util.EMLog.d(r9, r1)
            goto L14
        Le1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyphenate.chat.EMChatManager.checkContentAttachmentExist(com.hyphenate.chat.EMMessage):void");
    }

    private void handleError(EMAError eMAError) throws HyphenateException {
        if (eMAError.errCode() != 0) {
            throw new HyphenateException(eMAError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isAdvanceDebugMessage(String str) {
        if (!str.startsWith(INTERNAL_ACTION_PREFIX)) {
            return false;
        }
        try {
            EMAdvanceDebugManager.Type.valueOf(str);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMessageSendCallback(final EMMessage eMMessage, final EMConversation eMConversation, final String str, final String str2) {
        if (eMMessage == null) {
            return;
        }
        eMMessage.setInnerCallback(new EMCallBack() { // from class: com.hyphenate.chat.EMChatManager.3
            @Override // com.hyphenate.EMCallBack
            public void onError(int i, String str3) {
            }

            @Override // com.hyphenate.EMCallBack
            public void onProgress(int i, String str3) {
            }

            @Override // com.hyphenate.EMCallBack
            public void onSuccess() {
                EMConversation eMConversation2 = eMConversation;
                if (eMConversation2 != null) {
                    eMConversation2.getCache().removeMessage(str);
                    eMConversation.getCache().addMessage(eMMessage);
                }
                if (str2 == null || !(eMMessage.getBody() instanceof EMImageMessageBody)) {
                    return;
                }
                String uriString = UriUtils.getUriString(((EMImageMessageBody) eMMessage.getBody()).getLocalUri());
                EMLog.d(EMChatManager.TAG, "origin: + " + str2 + ", scale:" + uriString);
                if (uriString != null && !uriString.equals(str2)) {
                    Uri localUriFromString = UriUtils.getLocalUriFromString(uriString);
                    if (UriUtils.isFileExistByUri(EMClient.getInstance().getContext(), localUriFromString)) {
                        String filePath = UriUtils.getFilePath(EMClient.getInstance().getContext(), localUriFromString);
                        if (!TextUtils.isEmpty(filePath)) {
                            File file = new File(filePath);
                            if (file.exists()) {
                                file.delete();
                            }
                        }
                    }
                }
                ((EMImageMessageBody) eMMessage.getBody()).setLocalUrl(str2);
                EMChatManager.this.updateMessage(eMMessage);
            }
        });
    }

    public void ackConversationRead(String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.sendReadAckForConversation(str, eMAError);
        handleError(eMAError);
    }

    public void ackGroupMessageRead(String str, String str2, String str3) throws HyphenateException {
        if (!EMClient.getInstance().getChatConfigPrivate().b().getRequireAck()) {
            EMLog.d(TAG, "chat option reqire ack set to false. skip send out ask msg read");
            return;
        }
        EMAMessage message = this.emaObject.getMessage(str2);
        if (message != null) {
            if (message.isNeedGroupAck()) {
                this.emaObject.sendReadAckForGroupMessage(message, str3);
            } else {
                EMLog.d(TAG, "normal group message, do not ack it");
            }
        }
    }

    public void ackMessageRead(String str, String str2) throws HyphenateException {
        if (!EMClient.getInstance().getChatConfigPrivate().b().getRequireAck()) {
            EMLog.d(TAG, "chat option reqire ack set to false. skip send out ask msg read");
            return;
        }
        EMAMessage message = this.emaObject.getMessage(str2);
        if (message == null) {
            message = EMAMessage.createReceiveMessage("", EMMessage.self(), null, EMMessage.ChatType.Chat.ordinal());
            message.setMsgId(str2);
            message.setFrom(str);
            message.setConversationId(str);
        }
        this.emaObject.sendReadAckForMessage(message);
    }

    public void addConversationListener(EMConversationListener eMConversationListener) {
        if (this.conversationListeners.contains(eMConversationListener)) {
            return;
        }
        this.conversationListeners.add(eMConversationListener);
    }

    public void addMessageListener(EMMessageListener eMMessageListener) {
        if (eMMessageListener == null) {
            EMLog.d(TAG, "addMessageListener: listener is null");
            return;
        }
        if (this.messageListeners.contains(eMMessageListener)) {
            return;
        }
        EMLog.d(TAG, "add message listener: " + eMMessageListener);
        this.messageListeners.add(eMMessageListener);
    }

    public void asyncFetchConversationsFromServer(final EMValueCallBack<Map<String, EMConversation>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    eMValueCallBack.onSuccess(EMChatManager.this.fetchConversationsFromServer());
                } catch (HyphenateException e) {
                    eMValueCallBack.onError(e.getErrorCode(), e.getDescription());
                }
            }
        });
    }

    public void asyncFetchGroupReadAcks(final String str, final int i, final String str2, final EMValueCallBack<EMCursorResult<EMGroupReadAck>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    eMValueCallBack.onSuccess(EMChatManager.this.fetchGroupReadAcks(str, i, str2));
                } catch (HyphenateException e) {
                    eMValueCallBack.onError(e.getErrorCode(), e.getDescription());
                }
            }
        });
    }

    public void asyncFetchHistoryMessage(final String str, final EMConversation.EMConversationType eMConversationType, final int i, final String str2, final EMValueCallBack<EMCursorResult<EMMessage>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.8
            @Override // java.lang.Runnable
            public void run() {
                try {
                    eMValueCallBack.onSuccess(EMChatManager.this.fetchHistoryMessages(str, eMConversationType, i, str2));
                } catch (HyphenateException e) {
                    eMValueCallBack.onError(e.getErrorCode(), e.getDescription());
                }
            }
        });
    }

    public void aysncRecallMessage(final EMMessage eMMessage, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    EMChatManager.this.recallMessage(eMMessage);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e) {
                    eMCallBack.onError(e.getErrorCode(), e.getDescription());
                }
            }
        });
    }

    public boolean deleteConversation(String str, boolean z) {
        EMConversation conversation = getConversation(str);
        if (conversation == null) {
            return false;
        }
        if (z) {
            conversation.clearAllMessages();
        } else {
            conversation.clear();
        }
        this.emaObject.removeConversation(str, z);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void downloadAttachment(EMMessage eMMessage) {
        if (eMMessage == null) {
            return;
        }
        eMMessage.makeCallbackStrong();
        checkContentAttachmentExist(eMMessage);
        this.emaObject.downloadMessageAttachments((EMAMessage) eMMessage.emaObject);
    }

    @Deprecated
    public void downloadFile(String str, String str2, Map<String, String> map, final EMCallBack eMCallBack) {
        EMHttpClient.getInstance().downloadFile(str, str2, map, new EMCloudOperationCallback() { // from class: com.hyphenate.chat.EMChatManager.5
            @Override // com.hyphenate.cloud.CloudOperationCallback
            public void onError(String str3) {
                EMCallBack eMCallBack2 = eMCallBack;
                if (eMCallBack2 != null) {
                    eMCallBack2.onError(1, str3);
                }
            }

            @Override // com.hyphenate.cloud.CloudOperationCallback
            public void onProgress(int i) {
                EMCallBack eMCallBack2 = eMCallBack;
                if (eMCallBack2 != null) {
                    eMCallBack2.onProgress(i, null);
                }
            }

            @Override // com.hyphenate.cloud.CloudOperationCallback
            public void onSuccess(String str3) {
                EMCallBack eMCallBack2 = eMCallBack;
                if (eMCallBack2 != null) {
                    eMCallBack2.onSuccess();
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void downloadThumbnail(EMMessage eMMessage) {
        eMMessage.makeCallbackStrong();
        this.emaObject.downloadMessageThumbnail((EMAMessage) eMMessage.emaObject);
    }

    public Map<String, EMConversation> fetchConversationsFromServer() throws HyphenateException {
        EMAError eMAError = new EMAError();
        List<EMAConversation> listFetchConversationsFromServer = this.emaObject.fetchConversationsFromServer(eMAError);
        handleError(eMAError);
        Hashtable hashtable = new Hashtable();
        for (EMAConversation eMAConversation : listFetchConversationsFromServer) {
            hashtable.put(eMAConversation.conversationId(), new EMConversation(eMAConversation));
        }
        return hashtable;
    }

    public EMCursorResult<EMGroupReadAck> fetchGroupReadAcks(String str, int i, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMCursorResult<EMGroupReadAck> eMCursorResult = new EMCursorResult<>();
        EMMessage message = getMessage(str);
        if (message.getChatType() != EMMessage.ChatType.GroupChat || !message.isNeedGroupAck()) {
            EMLog.e(TAG, "not group msg or don't need ack");
            return eMCursorResult;
        }
        EMCursorResult<EMAGroupReadAck> eMCursorResultFetchGroupReadAcks = this.emaObject.fetchGroupReadAcks(str, message.conversationId(), eMAError, i, str2);
        handleError(eMAError);
        eMCursorResult.setCursor(eMCursorResultFetchGroupReadAcks.getCursor());
        ArrayList arrayList = new ArrayList();
        Iterator it = eMCursorResultFetchGroupReadAcks.getData().iterator();
        while (it.hasNext()) {
            arrayList.add(new EMGroupReadAck((EMAGroupReadAck) it.next()));
        }
        eMCursorResult.setData(arrayList);
        return eMCursorResult;
    }

    public EMCursorResult<EMMessage> fetchHistoryMessages(String str, EMConversation.EMConversationType eMConversationType, int i, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMCursorResult<EMAMessage> eMCursorResultFetchHistoryMessages = this.emaObject.fetchHistoryMessages(str, eMConversationType.ordinal(), i, str2, eMAError);
        handleError(eMAError);
        EMCursorResult<EMMessage> eMCursorResult = new EMCursorResult<>();
        eMCursorResult.setCursor(eMCursorResultFetchHistoryMessages.getCursor());
        ArrayList arrayList = new ArrayList();
        Iterator it = eMCursorResultFetchHistoryMessages.getData().iterator();
        while (it.hasNext()) {
            arrayList.add(new EMMessage((EMAMessage) it.next()));
        }
        eMCursorResult.setData(arrayList);
        return eMCursorResult;
    }

    public Map<String, EMConversation> getAllConversations() {
        List<EMAConversation> conversations = this.emaObject.getConversations();
        Hashtable hashtable = new Hashtable();
        for (EMAConversation eMAConversation : conversations) {
            hashtable.put(eMAConversation.conversationId(), new EMConversation(eMAConversation));
        }
        return hashtable;
    }

    public EMConversation getConversation(String str) {
        EMAConversation eMAConversationConversationWithType = this.emaObject.conversationWithType(str, EMAConversation.EMAConversationType.CHAT, false);
        if (eMAConversationConversationWithType == null) {
            eMAConversationConversationWithType = this.emaObject.conversationWithType(str, EMAConversation.EMAConversationType.GROUPCHAT, false);
        }
        if (eMAConversationConversationWithType == null) {
            eMAConversationConversationWithType = this.emaObject.conversationWithType(str, EMAConversation.EMAConversationType.CHATROOM, false);
        }
        if (eMAConversationConversationWithType == null) {
            eMAConversationConversationWithType = this.emaObject.conversationWithType(str, EMAConversation.EMAConversationType.DISCUSSIONGROUP, false);
        }
        if (eMAConversationConversationWithType == null) {
            eMAConversationConversationWithType = this.emaObject.conversationWithType(str, EMAConversation.EMAConversationType.HELPDESK, false);
        }
        if (eMAConversationConversationWithType == null) {
            return null;
        }
        return new EMConversation(eMAConversationConversationWithType);
    }

    public List<EMConversation> getConversationsByType(EMConversation.EMConversationType eMConversationType) {
        List<EMAConversation> conversations = this.emaObject.getConversations();
        ArrayList arrayList = new ArrayList();
        for (EMAConversation eMAConversation : conversations) {
            if (eMConversationType.ordinal() == eMAConversation._getType().ordinal()) {
                arrayList.add(new EMConversation(eMAConversation));
            }
        }
        return arrayList;
    }

    public EMMessage getMessage(String str) {
        synchronized (this.caches) {
            try {
                Iterator<EMConversation.MessageCache> it = this.caches.values().iterator();
                while (it.hasNext()) {
                    EMMessage message = it.next().getMessage(str);
                    if (message != null) {
                        return message;
                    }
                }
                EMAMessage message2 = this.emaObject.getMessage(str);
                if (message2 == null) {
                    return null;
                }
                return new EMMessage(message2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int getUnreadMessageCount() {
        int iUnreadMessagesCount = 0;
        for (EMAConversation eMAConversation : this.emaObject.getConversations()) {
            if (eMAConversation._getType() != EMAConversation.EMAConversationType.CHATROOM) {
                iUnreadMessagesCount += eMAConversation.unreadMessagesCount();
            }
        }
        return iUnreadMessagesCount;
    }

    @Deprecated
    public int getUnreadMsgsCount() {
        return getUnreadMessageCount();
    }

    public synchronized void importMessages(List<EMMessage> list) {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator<EMMessage> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().emaObject);
            }
            EMClient.getInstance().getChatConfigPrivate().c(arrayList);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void loadAllConversations() {
        this.emaObject.loadAllConversationsFromDB();
    }

    public synchronized void loadAllConversationsFromDB() {
        this.emaObject.loadAllConversationsFromDB();
    }

    public void markAllConversationsAsRead() {
        Iterator<EMAConversation> it = this.emaObject.loadAllConversationsFromDB().iterator();
        while (it.hasNext()) {
            it.next().markAllMessagesAsRead(true);
        }
    }

    public void onLogout() {
        this.caches.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void recallMessage(EMMessage eMMessage) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.recallMessage((EMAMessage) eMMessage.emaObject, eMAError);
        handleError(eMAError);
        getConversation(eMMessage.getTo()).getCache().removeMessage(eMMessage.getMsgId());
    }

    public void removeConversationListener(EMConversationListener eMConversationListener) {
        if (eMConversationListener == null) {
            return;
        }
        this.conversationListeners.remove(eMConversationListener);
    }

    public void removeMessageListener(EMMessageListener eMMessageListener) {
        if (eMMessageListener == null) {
            return;
        }
        this.messageListeners.remove(eMMessageListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void saveMessage(com.hyphenate.chat.EMMessage r6) {
        /*
            r5 = this;
            com.hyphenate.chat.EMMessage$ChatType r0 = r6.getChatType()
            com.hyphenate.chat.EMConversation$EMConversationType r1 = com.hyphenate.chat.EMConversation.EMConversationType.Chat
            int[] r2 = com.hyphenate.chat.EMChatManager.AnonymousClass9.$SwitchMap$com$hyphenate$chat$EMMessage$ChatType
            int r0 = r0.ordinal()
            r0 = r2[r0]
            r2 = 1
            if (r0 == r2) goto L17
            r3 = 2
            if (r0 == r3) goto L1c
            r3 = 3
            if (r0 == r3) goto L19
        L17:
            r0 = r1
            goto L1e
        L19:
            com.hyphenate.chat.EMConversation$EMConversationType r0 = com.hyphenate.chat.EMConversation.EMConversationType.ChatRoom
            goto L1e
        L1c:
            com.hyphenate.chat.EMConversation$EMConversationType r0 = com.hyphenate.chat.EMConversation.EMConversationType.GroupChat
        L1e:
            java.lang.String r3 = r6.getTo()
            if (r0 != r1) goto L30
            com.hyphenate.chat.EMMessage$Direct r1 = r6.direct()
            com.hyphenate.chat.EMMessage$Direct r4 = com.hyphenate.chat.EMMessage.Direct.RECEIVE
            if (r1 != r4) goto L30
            java.lang.String r3 = r6.getFrom()
        L30:
            com.hyphenate.chat.EMMessage$Type r1 = r6.getType()
            com.hyphenate.chat.EMMessage$Type r4 = com.hyphenate.chat.EMMessage.Type.CMD
            if (r1 != r4) goto L39
            return
        L39:
            com.hyphenate.chat.EMConversation r0 = r5.getConversation(r3, r0, r2)
            if (r0 != 0) goto L56
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = "Failed to save message because conversation is null, convId: "
            r6.append(r0)
            r6.append(r3)
            java.lang.String r6 = r6.toString()
            java.lang.String r0 = "EMChatManager"
            com.hyphenate.util.EMLog.e(r0, r6)
            return
        L56:
            r0.insertMessage(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyphenate.chat.EMChatManager.saveMessage(com.hyphenate.chat.EMMessage):void");
    }

    public List<EMMessage> searchMsgFromDB(EMMessage.Type type, long j, int i, String str, EMConversation.EMSearchDirection eMSearchDirection) {
        List<EMAMessage> listSearchMessages = this.emaObject.searchMessages(type.ordinal(), j, i, str, eMSearchDirection == EMConversation.EMSearchDirection.UP ? EMAConversation.EMASearchDirection.UP : EMAConversation.EMASearchDirection.DOWN);
        List<EMMessage> linkedList = listSearchMessages.size() > 512 ? new LinkedList<>() : new ArrayList<>();
        for (EMAMessage eMAMessage : listSearchMessages) {
            if (eMAMessage != null) {
                linkedList.add(new EMMessage(eMAMessage));
            }
        }
        return linkedList;
    }

    public void sendMessage(final EMMessage eMMessage) {
        eMMessage.makeCallbackStrong();
        final EMConversation conversation = getConversation(eMMessage.conversationId(), EMConversation.msgType2ConversationType(eMMessage.getTo(), eMMessage.getChatType()), eMMessage.getType() != EMMessage.Type.CMD);
        if (conversation != null && conversation.getCache().getMessage(eMMessage.getMsgId()) == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            EMMessage lastMessage = conversation.getLastMessage();
            if (lastMessage != null && jCurrentTimeMillis < lastMessage.getMsgTime()) {
                jCurrentTimeMillis = lastMessage.getMsgTime();
            }
            eMMessage.setMsgTime(jCurrentTimeMillis + 1);
            conversation.getCache().addMessage(eMMessage);
        }
        this.mClient.executeOnSendQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                int i = 1;
                try {
                    String str = "File not exists or can not be read";
                    String str2 = "Message body can not be null";
                    int i2 = 401;
                    String str3 = null;
                    if (eMMessage.getType() == EMMessage.Type.IMAGE) {
                        eMMessage.setStatus(EMMessage.Status.INPROGRESS);
                        EMImageMessageBody eMImageMessageBody = (EMImageMessageBody) eMMessage.getBody();
                        if (eMImageMessageBody == null) {
                            new Object(i, str2, eMMessage) { // from class: com.hyphenate.chat.EMChatManager.1HandleError
                                final /* synthetic */ EMMessage val$msg;

                                {
                                    this.val$msg = eMMessage;
                                    EMMessage.EMCallbackHolder eMCallbackHolder = eMMessage.messageStatusCallBack;
                                    if (eMCallbackHolder != null) {
                                        eMCallbackHolder.onError(i, str2);
                                    }
                                }
                            };
                            return;
                        }
                        Uri localUri = eMImageMessageBody.getLocalUri();
                        if (!UriUtils.isFileExistByUri(EMChatManager.this.mClient.getContext(), localUri)) {
                            new Object(i2, str, eMMessage) { // from class: com.hyphenate.chat.EMChatManager.1HandleError
                                final /* synthetic */ EMMessage val$msg;

                                {
                                    this.val$msg = eMMessage;
                                    EMMessage.EMCallbackHolder eMCallbackHolder = eMMessage.messageStatusCallBack;
                                    if (eMCallbackHolder != null) {
                                        eMCallbackHolder.onError(i2, str);
                                    }
                                }
                            };
                            return;
                        }
                        String string = localUri.toString();
                        if (!eMImageMessageBody.isSendOriginalImage()) {
                            String scaledImageByUri = ImageUtils.getScaledImageByUri(EMChatManager.this.mClient.getContext(), string);
                            if (!TextUtils.equals(scaledImageByUri, string)) {
                                long fileLength = ImageUtils.getFileLength(EMChatManager.this.mClient.getContext(), string);
                                long fileLength2 = ImageUtils.getFileLength(EMChatManager.this.mClient.getContext(), scaledImageByUri);
                                if (fileLength == 0) {
                                    EMLog.d(EMChatManager.TAG, "original image size:" + fileLength);
                                    new Object(i2, "original image size is 0", eMMessage) { // from class: com.hyphenate.chat.EMChatManager.1HandleError
                                        final /* synthetic */ EMMessage val$msg;

                                        {
                                            this.val$msg = eMMessage;
                                            EMMessage.EMCallbackHolder eMCallbackHolder = eMMessage.messageStatusCallBack;
                                            if (eMCallbackHolder != null) {
                                                eMCallbackHolder.onError(i2, str);
                                            }
                                        }
                                    };
                                    return;
                                }
                                EMLog.d(EMChatManager.TAG, "original image size:" + fileLength + " scaled image size:" + fileLength2 + " ratio:" + ((int) (fileLength2 / fileLength)) + "%");
                                eMImageMessageBody.setLocalUrl(UriUtils.getLocalUriFromString(scaledImageByUri));
                                eMImageMessageBody.setFileLength(fileLength2);
                                str3 = string;
                                string = scaledImageByUri;
                            }
                            eMImageMessageBody.setFileName(ImageUtils.getFilename(EMChatManager.this.mClient.getContext(), string));
                        }
                        BitmapFactory.Options bitmapOptions = ImageUtils.getBitmapOptions(EMChatManager.this.mClient.getContext(), string);
                        if (bitmapOptions != null) {
                            eMImageMessageBody.setSize(bitmapOptions.outWidth, bitmapOptions.outHeight);
                        }
                    } else if (eMMessage.getType() == EMMessage.Type.VIDEO) {
                        eMMessage.setStatus(EMMessage.Status.INPROGRESS);
                        EMVideoMessageBody eMVideoMessageBody = (EMVideoMessageBody) eMMessage.getBody();
                        if (eMVideoMessageBody == null) {
                            new Object(i, str2, eMMessage) { // from class: com.hyphenate.chat.EMChatManager.1HandleError
                                final /* synthetic */ EMMessage val$msg;

                                {
                                    this.val$msg = eMMessage;
                                    EMMessage.EMCallbackHolder eMCallbackHolder = eMMessage.messageStatusCallBack;
                                    if (eMCallbackHolder != null) {
                                        eMCallbackHolder.onError(i, str2);
                                    }
                                }
                            };
                            return;
                        }
                        if (!UriUtils.isFileExistByUri(EMChatManager.this.mClient.getContext(), eMVideoMessageBody.getLocalUri())) {
                            new Object(i2, str, eMMessage) { // from class: com.hyphenate.chat.EMChatManager.1HandleError
                                final /* synthetic */ EMMessage val$msg;

                                {
                                    this.val$msg = eMMessage;
                                    EMMessage.EMCallbackHolder eMCallbackHolder = eMMessage.messageStatusCallBack;
                                    if (eMCallbackHolder != null) {
                                        eMCallbackHolder.onError(i2, str);
                                    }
                                }
                            };
                            return;
                        }
                        String filePath = UriUtils.getFilePath(EMClient.getInstance().getContext(), eMVideoMessageBody.getLocalThumbUri());
                        if (!TextUtils.isEmpty(filePath)) {
                            BitmapFactory.Options bitmapOptions2 = ImageUtils.getBitmapOptions(filePath);
                            eMVideoMessageBody.setThumbnailSize(bitmapOptions2.outWidth, bitmapOptions2.outHeight);
                        }
                    }
                    EMChatManager.this.setMessageSendCallback(eMMessage, conversation, eMMessage.getMsgId(), str3);
                    EMChatManager.this.emaObject.sendMessage((EMAMessage) eMMessage.emaObject);
                } catch (Exception e) {
                    e.printStackTrace();
                    new Object(i, "send message failed", eMMessage) { // from class: com.hyphenate.chat.EMChatManager.1HandleError
                        final /* synthetic */ EMMessage val$msg;

                        {
                            this.val$msg = eMMessage;
                            EMMessage.EMCallbackHolder eMCallbackHolder = eMMessage.messageStatusCallBack;
                            if (eMCallbackHolder != null) {
                                eMCallbackHolder.onError(i, str);
                            }
                        }
                    };
                }
            }
        });
    }

    @Deprecated
    public void setMessageListened(EMMessage eMMessage) {
        setVoiceMessageListened(eMMessage);
    }

    public void setVoiceMessageListened(EMMessage eMMessage) {
        eMMessage.setListened(true);
        updateMessage(eMMessage);
    }

    public boolean updateMessage(EMMessage eMMessage) {
        String from = eMMessage.direct() == EMMessage.Direct.RECEIVE ? eMMessage.getFrom() : eMMessage.getTo();
        if (eMMessage.getType() == EMMessage.Type.CMD) {
            return false;
        }
        return getConversation(eMMessage.conversationId(), EMConversation.msgType2ConversationType(from, eMMessage.getChatType()), true).updateMessage(eMMessage);
    }

    public boolean updateParticipant(String str, String str2) {
        return this.emaObject.updateParticipant(str, str2);
    }

    public EMChatManager(EMClient eMClient, EMAChatManager eMAChatManager) {
        this.caches = new Hashtable();
        this.messageListeners = new CopyOnWriteArrayList();
        this.conversationListeners = Collections.synchronizedList(new ArrayList());
        EMAChatManagerListener eMAChatManagerListener = new EMAChatManagerListener() { // from class: com.hyphenate.chat.EMChatManager.1
            @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
            public void onMessageAttachmentsStatusChanged(EMAMessage eMAMessage, EMAError eMAError) {
                try {
                    EMMessage eMMessage = new EMMessage(eMAMessage);
                    Iterator it = EMChatManager.this.messageListeners.iterator();
                    while (it.hasNext()) {
                        ((EMMessageListener) it.next()).onMessageChanged(eMMessage, null);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
            public void onMessageStatusChanged(final EMAMessage eMAMessage, EMAError eMAError) {
                EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            EMMessage eMMessage = new EMMessage(eMAMessage);
                            Iterator it = EMChatManager.this.messageListeners.iterator();
                            while (it.hasNext()) {
                                ((EMMessageListener) it.next()).onMessageChanged(eMMessage, null);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }

            @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
            public void onReceiveCmdMessages(final List list) {
                EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.2
                    @Override // java.lang.Runnable
                    public void run() throws Throwable {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            EMMessage eMMessage = new EMMessage((EMAMessage) it.next());
                            String strAction = ((EMCmdMessageBody) eMMessage.getBody()).action();
                            if (EMChatManager.this.isAdvanceDebugMessage(strAction)) {
                                EMAdvanceDebugManager.a().a(eMMessage, EMAdvanceDebugManager.Type.valueOf(strAction));
                            } else {
                                arrayList.add(eMMessage);
                            }
                        }
                        try {
                            Iterator it2 = EMChatManager.this.messageListeners.iterator();
                            while (it2.hasNext()) {
                                ((EMMessageListener) it2.next()).onCmdMessageReceived(arrayList);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }

            @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
            public void onReceiveHasDeliveredAcks(final List list) {
                EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.6
                    @Override // java.lang.Runnable
                    public void run() {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new EMMessage((EMAMessage) it.next()));
                        }
                        try {
                            Iterator it2 = EMChatManager.this.messageListeners.iterator();
                            while (it2.hasNext()) {
                                ((EMMessageListener) it2.next()).onMessageDelivered(arrayList);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }

            @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
            public void onReceiveHasReadAcks(final List list) {
                EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.5
                    @Override // java.lang.Runnable
                    public void run() {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new EMMessage((EMAMessage) it.next()));
                        }
                        try {
                            Iterator it2 = EMChatManager.this.messageListeners.iterator();
                            while (it2.hasNext()) {
                                ((EMMessageListener) it2.next()).onMessageRead(arrayList);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }

            @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
            public void onReceiveMessages(final List list) {
                EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ArrayList<EMMessage> arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new EMMessage((EMAMessage) it.next()));
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (EMMessage eMMessage : arrayList) {
                            EMConversation conversation = EMChatManager.this.getConversation(eMMessage.conversationId(), EMConversation.msgType2ConversationType(eMMessage.getFrom(), eMMessage.getChatType()), false);
                            if (conversation == null) {
                                EMLog.d(EMChatManager.TAG, "no conversation");
                            } else {
                                if (eMMessage.getType() != EMMessage.Type.CMD) {
                                    conversation.getCache().addMessage(eMMessage);
                                }
                                arrayList2.add(eMMessage);
                            }
                        }
                        if (arrayList2.size() <= 0) {
                            EMLog.d(EMChatManager.TAG, "no remainingMsgs");
                            return;
                        }
                        try {
                            for (EMMessageListener eMMessageListener : EMChatManager.this.messageListeners) {
                                EMLog.d(EMChatManager.TAG, "onMessageReceived： " + eMMessageListener);
                                eMMessageListener.onMessageReceived(arrayList2);
                            }
                        } catch (Exception e) {
                            EMLog.d(EMChatManager.TAG, "onMessageReceived has problem: " + e.getMessage());
                            e.printStackTrace();
                        }
                    }
                });
            }

            @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
            public void onReceivePrivateMessages(final List list) {
                EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.9
                    @Override // java.lang.Runnable
                    public void run() {
                        EMLog.d(EMChatManager.TAG, "onPrivateMessages");
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            a.a().a(new EMMessage((EMAMessage) it.next()));
                        }
                    }
                });
            }

            @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
            public void onReceiveReadAckForConversation(final String str, final String str2) {
                EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.7
                    @Override // java.lang.Runnable
                    public void run() {
                        EMConversation conversation;
                        EMLog.d(EMChatManager.TAG, "onReceiveConversationHasReadAcks");
                        synchronized (EMChatManager.this.conversationListeners) {
                            if (!TextUtils.equals(str, EMClient.getInstance().getCurrentUser()) && (conversation = EMClient.getInstance().chatManager().getConversation(str)) != null) {
                                conversation.loadMoreMsgFromDB(null, conversation.getAllMessages().size());
                            }
                            try {
                                Iterator it = EMChatManager.this.conversationListeners.iterator();
                                while (it.hasNext()) {
                                    ((EMConversationListener) it.next()).onConversationRead(str, str2);
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }
                });
            }

            @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
            public void onReceiveReadAcksForGroupMessage(final List list) {
                EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.10
                    @Override // java.lang.Runnable
                    public void run() {
                        EMLog.d(EMChatManager.TAG, "onReceiveReadAcksForGroupMessage");
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new EMGroupReadAck((EMAGroupReadAck) it.next()));
                        }
                        try {
                            Iterator it2 = EMChatManager.this.messageListeners.iterator();
                            while (it2.hasNext()) {
                                ((EMMessageListener) it2.next()).onGroupMessageRead(arrayList);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }

            @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
            public void onReceiveRecallMessages(final List list) {
                EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.4
                    @Override // java.lang.Runnable
                    public void run() {
                        ArrayList arrayList = new ArrayList();
                        for (EMAMessage eMAMessage : list) {
                            arrayList.add(new EMMessage(eMAMessage));
                            EMChatManager.this.getConversation(eMAMessage.conversationId()).getCache().removeMessage(eMAMessage.msgId());
                        }
                        try {
                            Iterator it = EMChatManager.this.messageListeners.iterator();
                            while (it.hasNext()) {
                                ((EMMessageListener) it.next()).onMessageRecalled(arrayList);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }

            @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
            public void onUpdateConversationList(List<EMAConversation> list) {
                EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.8
                    @Override // java.lang.Runnable
                    public void run() {
                        EMLog.d(EMChatManager.TAG, "onUpdateConversationList");
                        synchronized (EMChatManager.this.conversationListeners) {
                            try {
                                Iterator it = EMChatManager.this.conversationListeners.iterator();
                                while (it.hasNext()) {
                                    ((EMConversationListener) it.next()).onCoversationUpdate();
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }
                });
            }

            @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
            public void onUpdateGroupAcks() {
                EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.11
                    @Override // java.lang.Runnable
                    public void run() {
                        EMLog.d(EMChatManager.TAG, "onUpdateGroupAcks");
                        try {
                            Iterator it = EMChatManager.this.messageListeners.iterator();
                            while (it.hasNext()) {
                                ((EMMessageListener) it.next()).onReadAckForGroupMessageUpdated();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }
        };
        this.chatManagerListenerImpl = eMAChatManagerListener;
        this.mClient = eMClient;
        this.emaObject = eMAChatManager;
        eMAChatManager.addListener(eMAChatManagerListener);
    }

    public EMConversation getConversation(String str, EMConversation.EMConversationType eMConversationType) {
        return getConversation(str, eMConversationType, false);
    }

    public List<EMMessage> searchMsgFromDB(String str, long j, int i, String str2, EMConversation.EMSearchDirection eMSearchDirection) {
        List<EMAMessage> listSearchMessages = this.emaObject.searchMessages(str, j, i, str2, eMSearchDirection == EMConversation.EMSearchDirection.UP ? EMAConversation.EMASearchDirection.UP : EMAConversation.EMASearchDirection.DOWN);
        List<EMMessage> linkedList = listSearchMessages.size() > 512 ? new LinkedList<>() : new ArrayList<>();
        for (EMAMessage eMAMessage : listSearchMessages) {
            if (eMAMessage != null) {
                linkedList.add(new EMMessage(eMAMessage));
            }
        }
        return linkedList;
    }

    public EMConversation getConversation(String str, EMConversation.EMConversationType eMConversationType, boolean z) {
        EMAConversation.EMAConversationType eMAConversationType = EMAConversation.EMAConversationType.CHAT;
        if (eMConversationType != EMConversation.EMConversationType.Chat) {
            if (eMConversationType == EMConversation.EMConversationType.GroupChat) {
                eMAConversationType = EMAConversation.EMAConversationType.GROUPCHAT;
            } else if (eMConversationType == EMConversation.EMConversationType.ChatRoom) {
                eMAConversationType = EMAConversation.EMAConversationType.CHATROOM;
            } else if (eMConversationType == EMConversation.EMConversationType.DiscussionGroup) {
                eMAConversationType = EMAConversation.EMAConversationType.DISCUSSIONGROUP;
            } else if (eMConversationType == EMConversation.EMConversationType.HelpDesk) {
                eMAConversationType = EMAConversation.EMAConversationType.HELPDESK;
            }
        }
        EMAConversation eMAConversationConversationWithType = this.emaObject.conversationWithType(str, eMAConversationType, z);
        if (eMAConversationConversationWithType == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("convID:");
        sb.append(eMAConversationConversationWithType.conversationId());
        return new EMConversation(eMAConversationConversationWithType);
    }
}
