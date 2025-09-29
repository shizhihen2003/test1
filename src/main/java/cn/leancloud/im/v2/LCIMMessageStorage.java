package cn.leancloud.im.v2;

import cn.leancloud.LCLogger;
import cn.leancloud.codec.Base64;
import cn.leancloud.im.DatabaseDelegate;
import cn.leancloud.im.DatabaseDelegateFactory;
import cn.leancloud.im.InternalConfiguration;
import cn.leancloud.im.v2.LCIMMessage;
import cn.leancloud.json.JSON;
import cn.leancloud.utils.LogUtil;
import cn.leancloud.utils.StringUtil;
import com.alibaba.idst.nui.Constants;
import com.hyphenate.EMError;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes.dex */
public class LCIMMessageStorage {
    public static final String BLOB = "BLOB";
    public static final String COLUMN_ATTRIBUTE = "attr";
    public static final String COLUMN_BREAKPOINT = "breakpoint";
    public static final String COLUMN_CONVERSATION_ID = "conversation_id";
    public static final String COLUMN_CONVERSATION_READAT = "readAt";
    public static final String COLUMN_CONVRESATION_DELIVEREDAT = "deliveredAt";
    public static final String COLUMN_CONV_LASTMESSAGE_INNERTYPE = "last_msg_iType";
    public static final String COLUMN_CONV_MENTIONED = "mentioned";
    public static final String COLUMN_CONV_SYSTEM = "sys";
    public static final String COLUMN_CONV_TEMP = "temp";
    public static final String COLUMN_CONV_TEMP_TTL = "temp_ttl";
    public static final String COLUMN_CREATEDAT = "createdAt";
    public static final String COLUMN_CREATOR = "creator";
    public static final String COLUMN_DEDUPLICATED_TOKEN = "dtoken";
    public static final String COLUMN_EXPIREAT = "expireAt";
    public static final String COLUMN_FROM_PEER_ID = "from_peer_id";
    public static final String COLUMN_INSTANCEDATA = "instanceData";
    public static final String COLUMN_LASTMESSAGE = "last_message";
    public static final String COLUMN_LM = "lm";
    public static final String COLUMN_MEMBERS = "members";
    public static final String COLUMN_MESSAGE_DELIVEREDAT = "receipt_timestamp";
    public static final String COLUMN_MESSAGE_ID = "message_id";
    public static final String COLUMN_MESSAGE_READAT = "readAt";
    public static final String COLUMN_MESSAGE_UPDATEAT = "updateAt";
    public static final String COLUMN_MSG_INNERTYPE = "iType";
    public static final String COLUMN_MSG_MENTION_ALL = "mentionAll";
    public static final String COLUMN_MSG_MENTION_LIST = "mentionList";
    public static final String COLUMN_PAYLOAD = "payload";
    public static final String COLUMN_STATUS = "status";
    public static final String COLUMN_TIMESTAMP = "timestamp";
    public static final String COLUMN_TRANSIENT = "isTransient";
    public static final String COLUMN_UNREAD_COUNT = "unread_count";
    public static final String COLUMN_UPDATEDAT = "updatedAt";
    public static final String CONVERSATION_TABLE = "conversations";
    public static final String DB_NAME_PREFIX = "com.avos.avoscloud.im.v2.";
    public static final int DB_VERSION = 11;
    public static final String INTEGER = "INTEGER";
    public static final String MESSAGE_INDEX = "message_index";
    public static final int MESSAGE_INNERTYPE_BIN = 1;
    public static final int MESSAGE_INNERTYPE_PLAIN = 0;
    public static final String MESSAGE_TABLE = "messages";
    public static final String NUMBERIC = "NUMBERIC";
    public static final String TEXT = "TEXT";
    public static final String VARCHAR32 = "VARCHAR(32)";
    private String clientId;
    private DatabaseDelegate delegate;
    private static final LCLogger LOGGER = LogUtil.getLogger(LCIMMessageStorage.class);
    private static ConcurrentMap<String, LCIMMessageStorage> storages = new ConcurrentHashMap();

    public static class MessageQueryResult {
        List<Boolean> breakpoints;
        List<LCIMMessage> messages;
    }

    public static class SQL {
        static final String DELETE_LOCAL_MESSAGE = "conversation_id = ? and message_id = ? and status = ? and dtoken = ? ";
        static final String ORDER_BY_TIMESTAMP_ASC_THEN_MESSAGE_ID_ASC = "timestamp , message_id";
        static final String ORDER_BY_TIMESTAMP_DESC_THEN_MESSAGE_ID_DESC = "timestamp desc, message_id desc";
        static final String SELECT_VALID_CONVS = "(temp < 1 and expireAt > ?) or (temp> 0 and temp_ttl > ?)";
        static final String TIMESTAMP_LESS_AND_CONVERSATION_ID = "timestamp < ? and conversation_id = ? ";
        static final String TIMESTAMP_LESS_OR_TIMESTAMP_EQUAL_BUT_MESSAGE_ID_LESS_AND_CONVERSATION_ID = " ( timestamp < ? or (timestamp = ? and message_id < ? )) and conversation_id = ? ";
        static final String TIMESTAMP_MORE_OR_TIMESTAMP_EQUAL_BUT_MESSAGE_ID_MORE_AND_CONVERSATION_ID = " ( timestamp > ? or (timestamp = ? and message_id > ? )) and conversation_id = ? ";
    }

    public interface StorageMessageCallback {
        void done(LCIMMessage lCIMMessage, boolean z);
    }

    public interface StorageQueryCallback {
        void done(List<LCIMMessage> list, List<Boolean> list2);
    }

    private LCIMMessageStorage(String str) {
        this.delegate = null;
        this.clientId = str;
        DatabaseDelegateFactory databaseDelegateFactory = InternalConfiguration.getDatabaseDelegateFactory();
        if (databaseDelegateFactory != null) {
            this.delegate = databaseDelegateFactory.createInstance(this.clientId);
        }
    }

    private String generateInternalMessageId(String str) {
        return StringUtil.isEmpty(str) ? "" : str;
    }

    public static LCIMMessageStorage getInstance(String str) {
        LCIMMessageStorage lCIMMessageStorage = storages.get(str);
        if (lCIMMessageStorage != null) {
            return lCIMMessageStorage;
        }
        LCIMMessageStorage lCIMMessageStorage2 = new LCIMMessageStorage(str);
        LCIMMessageStorage lCIMMessageStoragePutIfAbsent = storages.putIfAbsent(str, lCIMMessageStorage2);
        return lCIMMessageStoragePutIfAbsent != null ? lCIMMessageStoragePutIfAbsent : lCIMMessageStorage2;
    }

    private static String getWhereClause(String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(str + " = ? ");
        }
        return StringUtil.join(" and ", arrayList);
    }

    private synchronized int insertMessages(List<LCIMMessage> list, boolean z) {
        if (this.delegate == null) {
            return 0;
        }
        int i = 0;
        for (LCIMMessage lCIMMessage : list) {
            HashMap map = new HashMap();
            map.put(COLUMN_CONVERSATION_ID, lCIMMessage.getConversationId());
            map.put(COLUMN_MESSAGE_ID, lCIMMessage.getMessageId());
            map.put(COLUMN_TIMESTAMP, Long.valueOf(lCIMMessage.getTimestamp()));
            map.put(COLUMN_FROM_PEER_ID, lCIMMessage.getFrom());
            if (lCIMMessage instanceof LCIMBinaryMessage) {
                map.put(COLUMN_PAYLOAD, ((LCIMBinaryMessage) lCIMMessage).getBytes());
                map.put(COLUMN_MSG_INNERTYPE, 1);
            } else {
                try {
                    map.put(COLUMN_PAYLOAD, lCIMMessage.getContent().getBytes("UTF-8"));
                } catch (UnsupportedEncodingException unused) {
                }
                map.put(COLUMN_MSG_INNERTYPE, 0);
            }
            map.put(COLUMN_MESSAGE_DELIVEREDAT, Long.valueOf(lCIMMessage.getDeliveredAt()));
            map.put("readAt", Long.valueOf(lCIMMessage.getReadAt()));
            map.put(COLUMN_MESSAGE_UPDATEAT, Long.valueOf(lCIMMessage.getUpdateAt()));
            map.put("status", Integer.valueOf(lCIMMessage.getMessageStatus().getStatusCode()));
            map.put(COLUMN_BREAKPOINT, Integer.valueOf(z ? 1 : 0));
            map.put(COLUMN_MSG_MENTION_ALL, Integer.valueOf(lCIMMessage.isMentionAll() ? 1 : 0));
            map.put(COLUMN_MSG_MENTION_LIST, lCIMMessage.getMentionListString());
            if (this.delegate.insert(MESSAGE_TABLE, map) >= 0) {
                i++;
            }
        }
        return i;
    }

    private synchronized int updateBreakpointsForBatch(List<LCIMMessage> list, boolean z, String str) {
        try {
            if (this.delegate == null) {
                return 0;
            }
            String[] strArr = new String[list.size()];
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                strArr[i] = list.get(i).getMessageId();
                arrayList.add("?");
            }
            HashMap map = new HashMap();
            map.put(COLUMN_BREAKPOINT, Integer.valueOf(z ? 1 : 0));
            String strJoin = StringUtil.join(",", arrayList);
            return this.delegate.update(MESSAGE_TABLE, map, "message_id in (" + strJoin + ") ", strArr);
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean containMessage(LCIMMessage lCIMMessage) {
        DatabaseDelegate databaseDelegate = this.delegate;
        return databaseDelegate != null && databaseDelegate.queryCount(MESSAGE_TABLE, new String[0], getWhereClause(COLUMN_CONVERSATION_ID, COLUMN_MESSAGE_ID), new String[]{lCIMMessage.getConversationId(), lCIMMessage.getMessageId()}, null, null, null) > 0;
    }

    public synchronized void deleteClientData() {
        DatabaseDelegate databaseDelegate = this.delegate;
        if (databaseDelegate == null) {
            return;
        }
        databaseDelegate.delete(MESSAGE_TABLE, null, null);
        this.delegate.delete(CONVERSATION_TABLE, null, null);
    }

    public void deleteConversation(String str) {
        DatabaseDelegate databaseDelegate = this.delegate;
        if (databaseDelegate == null) {
            return;
        }
        databaseDelegate.delete(CONVERSATION_TABLE, getWhereClause(COLUMN_CONVERSATION_ID), new String[]{str});
    }

    public synchronized void deleteConversationData(String str) {
        DatabaseDelegate databaseDelegate = this.delegate;
        if (databaseDelegate == null) {
            return;
        }
        databaseDelegate.delete(MESSAGE_TABLE, getWhereClause(COLUMN_CONVERSATION_ID), new String[]{str});
        this.delegate.delete(CONVERSATION_TABLE, getWhereClause(COLUMN_CONVERSATION_ID), new String[]{str});
    }

    public synchronized void deleteMessages(List<LCIMMessage> list, String str) {
        try {
            if (this.delegate == null) {
                return;
            }
            for (LCIMMessage lCIMMessage : list) {
                String messageId = lCIMMessage.getMessageId();
                if (getNextMessage(lCIMMessage) != null) {
                    updateBreakpoints(Arrays.asList(lCIMMessage), true, str);
                }
                this.delegate.delete(MESSAGE_TABLE, getWhereClause(COLUMN_MESSAGE_ID), new String[]{messageId});
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public List<LCIMConversation> getCachedConversations(List<String> list) {
        LinkedList linkedList = new LinkedList();
        DatabaseDelegate databaseDelegate = this.delegate;
        if (databaseDelegate == null) {
            return linkedList;
        }
        return databaseDelegate.rawQueryConversations("SELECT * FROM conversations WHERE conversation_id in ('" + StringUtil.join("','", list) + "')", null);
    }

    public LCIMConversation getConversation(String str) {
        List<LCIMConversation> cachedConversations = getCachedConversations(Arrays.asList(str));
        if (cachedConversations == null || cachedConversations.size() < 1) {
            return null;
        }
        return cachedConversations.get(0);
    }

    public LCIMMessage getLatestMessage(String str) {
        MessageQueryResult messageQueryResultQueryMessages;
        List<LCIMMessage> list;
        DatabaseDelegate databaseDelegate = this.delegate;
        if (databaseDelegate == null || (messageQueryResultQueryMessages = databaseDelegate.queryMessages(null, getWhereClause(COLUMN_CONVERSATION_ID), new String[]{str}, null, null, "timestamp desc, message_id desc", Constants.ModeFullCloud)) == null || (list = messageQueryResultQueryMessages.messages) == null || list.size() < 1) {
            return null;
        }
        return messageQueryResultQueryMessages.messages.get(0);
    }

    public LCIMMessage getLatestMessageWithBreakpoint(String str, boolean z) {
        List<LCIMMessage> list;
        DatabaseDelegate databaseDelegate = this.delegate;
        if (databaseDelegate == null) {
            return null;
        }
        String whereClause = getWhereClause(COLUMN_CONVERSATION_ID, COLUMN_BREAKPOINT);
        String[] strArr = new String[2];
        strArr[0] = str;
        strArr[1] = z ? Constants.ModeFullCloud : Constants.ModeFullMix;
        MessageQueryResult messageQueryResultQueryMessages = databaseDelegate.queryMessages(null, whereClause, strArr, null, null, "timestamp desc, message_id desc", Constants.ModeFullCloud);
        if (messageQueryResultQueryMessages == null || (list = messageQueryResultQueryMessages.messages) == null || list.size() < 1) {
            return null;
        }
        return messageQueryResultQueryMessages.messages.get(0);
    }

    public void getMessage(String str, long j, String str2, StorageMessageCallback storageMessageCallback) {
        LCIMMessage lCIMMessage = null;
        boolean zBooleanValue = false;
        if (j <= 0) {
            storageMessageCallback.done(null, false);
            return;
        }
        DatabaseDelegate databaseDelegate = this.delegate;
        if (databaseDelegate == null) {
            storageMessageCallback.done(null, false);
            return;
        }
        MessageQueryResult messageQueryResultQueryMessages = str == null ? databaseDelegate.queryMessages(null, getWhereClause(COLUMN_TIMESTAMP, COLUMN_CONVERSATION_ID), new String[]{Long.toString(j), str2}, null, null, null, Constants.ModeFullCloud) : databaseDelegate.queryMessages(null, getWhereClause(COLUMN_MESSAGE_ID), new String[]{str}, null, null, null, Constants.ModeFullCloud);
        if (messageQueryResultQueryMessages != null) {
            List<LCIMMessage> list = messageQueryResultQueryMessages.messages;
            if (list != null && list.size() > 0) {
                lCIMMessage = messageQueryResultQueryMessages.messages.get(0);
            }
            List<Boolean> list2 = messageQueryResultQueryMessages.breakpoints;
            if (list2 != null && list2.size() > 0) {
                zBooleanValue = messageQueryResultQueryMessages.breakpoints.get(0).booleanValue();
            }
        }
        storageMessageCallback.done(lCIMMessage, zBooleanValue);
    }

    public long getMessageCount(String str) {
        String[] strArr;
        String str2;
        if (this.delegate == null) {
            return 0L;
        }
        LCIMMessage latestMessageWithBreakpoint = getLatestMessageWithBreakpoint(str, true);
        if (latestMessageWithBreakpoint == null) {
            strArr = new String[]{str};
            str2 = "select count(*) from messages where conversation_id = ?";
        } else {
            strArr = new String[]{str, String.valueOf(latestMessageWithBreakpoint.getTimestamp()), String.valueOf(latestMessageWithBreakpoint.getTimestamp()), latestMessageWithBreakpoint.getMessageId()};
            str2 = "select count(*) from messages where conversation_id = ? and (timestamp > ? or ( timestamp = ? and message_id >= ? )) order by timestamp desc, message_id desc";
        }
        return this.delegate.countForQuery(str2, strArr);
    }

    public void getMessages(String str, long j, int i, String str2, StorageQueryCallback storageQueryCallback) {
        String whereClause;
        String[] strArr;
        String[] strArr2;
        String str3;
        if (this.delegate == null) {
            storageQueryCallback.done(null, null);
            return;
        }
        if (j > 0) {
            if (str == null) {
                strArr2 = new String[]{Long.toString(j), str2};
                str3 = "timestamp < ? and conversation_id = ? ";
            } else {
                strArr2 = new String[]{Long.toString(j), Long.toString(j), str, str2};
                str3 = " ( timestamp < ? or (timestamp = ? and message_id < ? )) and conversation_id = ? ";
            }
            strArr = strArr2;
            whereClause = str3;
        } else {
            whereClause = getWhereClause(COLUMN_CONVERSATION_ID);
            strArr = new String[]{str2};
        }
        MessageQueryResult messageQueryResultQueryMessages = this.delegate.queryMessages(null, whereClause, strArr, null, null, "timestamp desc, message_id desc", i + "");
        if (messageQueryResultQueryMessages == null) {
            storageQueryCallback.done(null, null);
        } else {
            storageQueryCallback.done(messageQueryResultQueryMessages.messages, messageQueryResultQueryMessages.breakpoints);
        }
    }

    public LCIMMessage getNextMessage(LCIMMessage lCIMMessage) {
        MessageQueryResult messageQueryResultQueryMessages;
        List<LCIMMessage> list;
        DatabaseDelegate databaseDelegate = this.delegate;
        if (databaseDelegate == null || (messageQueryResultQueryMessages = databaseDelegate.queryMessages(null, " ( timestamp > ? or (timestamp = ? and message_id > ? )) and conversation_id = ? ", new String[]{Long.toString(lCIMMessage.getTimestamp()), Long.toString(lCIMMessage.getTimestamp()), lCIMMessage.getMessageId(), lCIMMessage.getConversationId()}, null, null, "timestamp , message_id", Constants.ModeFullCloud)) == null || (list = messageQueryResultQueryMessages.messages) == null || list.size() < 1) {
            return null;
        }
        return messageQueryResultQueryMessages.messages.get(0);
    }

    public void insertContinuousMessages(List<LCIMMessage> list, String str) {
        LCIMMessage nextMessage;
        if (this.delegate == null || list == null || list.isEmpty() || StringUtil.isEmpty(str)) {
            return;
        }
        LCIMMessage lCIMMessage = list.get(0);
        List<LCIMMessage> listSubList = list.subList(1, list.size());
        LCIMMessage lCIMMessage2 = list.get(list.size() - 1);
        if (!containMessage(lCIMMessage2) && (nextMessage = getNextMessage(lCIMMessage2)) != null) {
            updateBreakpoints(Arrays.asList(nextMessage), true, str);
        }
        if (!listSubList.isEmpty()) {
            insertMessages(listSubList, false);
            updateBreakpoints(listSubList, false, str);
        }
        insertMessage(lCIMMessage, true);
    }

    public int insertConversations(List<LCIMConversation> list) {
        if (this.delegate == null) {
            return 0;
        }
        for (LCIMConversation lCIMConversation : list) {
            HashMap map = new HashMap();
            map.put("attr", JSON.toJSONString(lCIMConversation.getAttributes()));
            map.put(COLUMN_INSTANCEDATA, JSON.toJSONString(lCIMConversation.instanceData));
            map.put("createdAt", lCIMConversation.getCreatedAtString());
            map.put("updatedAt", lCIMConversation.getUpdatedAtString());
            map.put(COLUMN_CREATOR, lCIMConversation.getCreator());
            map.put(COLUMN_EXPIREAT, Long.valueOf(System.currentTimeMillis() + 3600000));
            Date date = lCIMConversation.lastMessageAt;
            if (date != null) {
                map.put("lm", Long.valueOf(date.getTime()));
            }
            LCIMMessage lastMessage = lCIMConversation.getLastMessage();
            if (lastMessage != null) {
                if (lastMessage instanceof LCIMBinaryMessage) {
                    map.put("last_message", Base64.encodeToString(((LCIMBinaryMessage) lastMessage).getBytes(), 2));
                    map.put(COLUMN_CONV_LASTMESSAGE_INNERTYPE, 1);
                } else {
                    map.put("last_message", JSON.toJSONString(lastMessage));
                    map.put(COLUMN_CONV_LASTMESSAGE_INNERTYPE, 0);
                }
            }
            map.put(COLUMN_MEMBERS, JSON.toJSONString(lCIMConversation.getMembers()));
            map.put(COLUMN_TRANSIENT, Integer.valueOf(lCIMConversation.isTransient() ? 1 : 0));
            map.put(COLUMN_UNREAD_COUNT, Integer.valueOf(lCIMConversation.getUnreadMessagesCount()));
            map.put(COLUMN_CONV_MENTIONED, Integer.valueOf(lCIMConversation.unreadMessagesMentioned() ? 1 : 0));
            map.put("readAt", Long.valueOf(lCIMConversation.getLastReadAt()));
            map.put(COLUMN_CONVRESATION_DELIVEREDAT, Long.valueOf(lCIMConversation.getLastDeliveredAt()));
            map.put(COLUMN_CONVERSATION_ID, lCIMConversation.getConversationId());
            map.put("sys", Integer.valueOf(lCIMConversation.isSystem() ? 1 : 0));
            map.put("temp", Integer.valueOf(lCIMConversation.isTemporary() ? 1 : 0));
            map.put(COLUMN_CONV_TEMP_TTL, Integer.valueOf(lCIMConversation.getTemporaryExpiredat()));
            int iInsert = this.delegate.insert(CONVERSATION_TABLE, map);
            if (iInsert < 0) {
                LOGGER.d("failed to insert conversation. conversationId=" + lCIMConversation.getConversationId() + ", result=" + iInsert);
            }
        }
        return 1;
    }

    public synchronized boolean insertLocalMessage(LCIMMessage lCIMMessage) {
        if (lCIMMessage == null) {
            return false;
        }
        if (StringUtil.isEmpty(lCIMMessage.getMessageId()) && !StringUtil.isEmpty(lCIMMessage.getConversationId()) && !StringUtil.isEmpty(lCIMMessage.getUniqueToken())) {
            if (this.delegate == null) {
                return true;
            }
            String strGenerateInternalMessageId = generateInternalMessageId(lCIMMessage.getUniqueToken());
            HashMap map = new HashMap();
            map.put(COLUMN_CONVERSATION_ID, lCIMMessage.getConversationId());
            map.put(COLUMN_MESSAGE_ID, strGenerateInternalMessageId);
            map.put(COLUMN_TIMESTAMP, Long.valueOf(lCIMMessage.getTimestamp()));
            map.put(COLUMN_FROM_PEER_ID, lCIMMessage.getFrom());
            if (lCIMMessage instanceof LCIMBinaryMessage) {
                map.put(COLUMN_PAYLOAD, ((LCIMBinaryMessage) lCIMMessage).getBytes());
                map.put(COLUMN_MSG_INNERTYPE, 1);
            } else {
                try {
                    map.put(COLUMN_PAYLOAD, lCIMMessage.getContent().getBytes("UTF-8"));
                } catch (UnsupportedEncodingException unused) {
                }
            }
            map.put(COLUMN_MESSAGE_DELIVEREDAT, Long.valueOf(lCIMMessage.getDeliveredAt()));
            map.put("readAt", Long.valueOf(lCIMMessage.getReadAt()));
            map.put(COLUMN_MESSAGE_UPDATEAT, Long.valueOf(lCIMMessage.getUpdateAt()));
            map.put("status", Integer.valueOf(LCIMMessage.MessageStatus.StatusFailed.getStatusCode()));
            map.put(COLUMN_BREAKPOINT, 0);
            map.put(COLUMN_DEDUPLICATED_TOKEN, lCIMMessage.getUniqueToken());
            map.put(COLUMN_MSG_MENTION_ALL, Integer.valueOf(lCIMMessage.isMentionAll() ? 1 : 0));
            map.put(COLUMN_MSG_MENTION_LIST, lCIMMessage.getMentionListString());
            return this.delegate.insert(MESSAGE_TABLE, map) > 0;
        }
        return false;
    }

    public void insertMessage(LCIMMessage lCIMMessage, boolean z) {
        if (lCIMMessage == null) {
            return;
        }
        insertMessages(Arrays.asList(lCIMMessage), z);
    }

    public synchronized boolean removeLocalMessage(LCIMMessage lCIMMessage) {
        if (lCIMMessage != null) {
            if (!StringUtil.isEmpty(lCIMMessage.getConversationId()) && !StringUtil.isEmpty(lCIMMessage.getUniqueToken())) {
                if (this.delegate == null) {
                    return true;
                }
                return this.delegate.delete(MESSAGE_TABLE, "conversation_id = ? and message_id = ? and status = ? and dtoken = ? ", new String[]{lCIMMessage.getConversationId(), generateInternalMessageId(lCIMMessage.getUniqueToken()), String.valueOf(LCIMMessage.MessageStatus.StatusFailed.getStatusCode()), lCIMMessage.getUniqueToken()}) > 0;
            }
        }
        return false;
    }

    public synchronized void updateBreakpoints(List<LCIMMessage> list, boolean z, String str) {
        try {
            if (list.size() > 900) {
                updateBreakpointsForBatch(list.subList(0, EMError.PUSH_NOT_SUPPORT), z, str);
                updateBreakpoints(list.subList(EMError.PUSH_NOT_SUPPORT, list.size()), z, str);
            } else {
                updateBreakpointsForBatch(list, z, str);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean updateConversationLastMessageAt(LCIMConversation lCIMConversation) {
        if (getConversation(lCIMConversation.getConversationId()) == null || lCIMConversation.getLastMessageAt() == null) {
            return false;
        }
        HashMap map = new HashMap();
        map.put("lm", Long.valueOf(lCIMConversation.getLastMessageAt().getTime()));
        return this.delegate.update(CONVERSATION_TABLE, map, getWhereClause(COLUMN_CONVERSATION_ID), new String[]{lCIMConversation.getConversationId()}) > -1;
    }

    public boolean updateConversationTimes(LCIMConversation lCIMConversation) {
        if (getConversation(lCIMConversation.getConversationId()) == null) {
            return false;
        }
        HashMap map = new HashMap();
        map.put("readAt", Long.valueOf(lCIMConversation.getLastReadAt()));
        map.put(COLUMN_CONVRESATION_DELIVEREDAT, Long.valueOf(lCIMConversation.getLastDeliveredAt()));
        return this.delegate.update(CONVERSATION_TABLE, map, getWhereClause(COLUMN_CONVERSATION_ID), new String[]{lCIMConversation.getConversationId()}) != -1;
    }

    public boolean updateConversationUreadCount(String str, long j, boolean z) {
        if (getConversation(str) == null) {
            return false;
        }
        HashMap map = new HashMap();
        map.put(COLUMN_UNREAD_COUNT, Long.valueOf(j));
        map.put(COLUMN_CONV_MENTIONED, Integer.valueOf(z ? 1 : 0));
        return this.delegate.update(CONVERSATION_TABLE, map, getWhereClause(COLUMN_CONVERSATION_ID), new String[]{str}) > -1;
    }

    public synchronized boolean updateMessage(LCIMMessage lCIMMessage, String str) {
        if (this.delegate == null) {
            return false;
        }
        HashMap map = new HashMap();
        map.put(COLUMN_TIMESTAMP, Long.valueOf(lCIMMessage.getTimestamp()));
        map.put("status", Integer.valueOf(lCIMMessage.getMessageStatus().getStatusCode()));
        map.put(COLUMN_MESSAGE_DELIVEREDAT, Long.valueOf(lCIMMessage.getDeliveredAt()));
        map.put("readAt", Long.valueOf(lCIMMessage.getReadAt()));
        map.put(COLUMN_MESSAGE_UPDATEAT, Long.valueOf(lCIMMessage.getUpdateAt()));
        map.put(COLUMN_MESSAGE_ID, lCIMMessage.getMessageId());
        map.put(COLUMN_MSG_MENTION_ALL, Integer.valueOf(lCIMMessage.isMentionAll() ? 1 : 0));
        map.put(COLUMN_MSG_MENTION_LIST, lCIMMessage.getMentionListString());
        return this.delegate.update(MESSAGE_TABLE, map, getWhereClause(COLUMN_MESSAGE_ID), new String[]{str}) > -1;
    }

    public synchronized boolean updateMessageForPatch(LCIMMessage lCIMMessage) {
        try {
            if (this.delegate == null) {
                return false;
            }
            HashMap map = new HashMap();
            if (lCIMMessage instanceof LCIMBinaryMessage) {
                map.put(COLUMN_PAYLOAD, ((LCIMBinaryMessage) lCIMMessage).getBytes());
                map.put(COLUMN_MSG_INNERTYPE, 1);
            } else {
                if (lCIMMessage.getContent() != null) {
                    try {
                        map.put(COLUMN_PAYLOAD, lCIMMessage.getContent().getBytes("UTF-8"));
                    } catch (UnsupportedEncodingException unused) {
                    }
                } else {
                    map.put(COLUMN_PAYLOAD, null);
                }
                map.put(COLUMN_MSG_INNERTYPE, 0);
            }
            map.put("status", Integer.valueOf(lCIMMessage.getMessageStatus().getStatusCode()));
            map.put(COLUMN_MESSAGE_UPDATEAT, Long.valueOf(lCIMMessage.getUpdateAt()));
            return this.delegate.update(MESSAGE_TABLE, map, getWhereClause(COLUMN_MESSAGE_ID), new String[]{lCIMMessage.getMessageId()}) > -1;
        } catch (Throwable th) {
            throw th;
        }
    }
}
