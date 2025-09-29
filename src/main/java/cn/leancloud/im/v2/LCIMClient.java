package cn.leancloud.im.v2;

import cn.leancloud.LCException;
import cn.leancloud.LCInstallation;
import cn.leancloud.LCLogger;
import cn.leancloud.LCUser;
import cn.leancloud.Messages;
import cn.leancloud.im.InternalConfiguration;
import cn.leancloud.im.LCIMOptions;
import cn.leancloud.im.v2.callback.LCIMClientCallback;
import cn.leancloud.im.v2.callback.LCIMClientStatusCallback;
import cn.leancloud.im.v2.callback.LCIMCommonJsonCallback;
import cn.leancloud.im.v2.callback.LCIMConversationCreatedCallback;
import cn.leancloud.im.v2.callback.LCIMConversationMemberQueryCallback;
import cn.leancloud.im.v2.callback.LCIMOnlineClientsCallback;
import cn.leancloud.im.v2.conversation.LCIMConversationMemberInfo;
import cn.leancloud.query.QueryConditions;
import cn.leancloud.service.RealtimeClient;
import cn.leancloud.session.LCConnectionManager;
import cn.leancloud.utils.LogUtil;
import cn.leancloud.utils.StringUtil;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes.dex */
public class LCIMClient {
    private static LCIMClientEventHandler clientEventHandler;
    private String clientId;
    private LCConnectionManager connectionManager;
    private LCInstallation currentInstallation;
    private LCIMMessageStorage storage;
    private static final LCLogger LOGGER = LogUtil.getLogger(LCIMClient.class);
    private static ConcurrentMap<String, LCIMClient> clients = new ConcurrentHashMap();
    private String tag = null;
    private String userSessionToken = null;
    private String realtimeSessionToken = null;
    private long realtimeSessionTokenExpired = 0;
    private ConcurrentMap<String, LCIMConversation> conversationCache = new ConcurrentHashMap();

    public enum LCIMClientStatus {
        LCIMClientStatusNone(Messages.GenericCommand.CONVMESSAGE_FIELD_NUMBER),
        LCIMClientStatusOpened(111),
        LCIMClientStatusPaused(120);

        int code;

        LCIMClientStatus(int i) {
            this.code = i;
        }

        public static LCIMClientStatus getClientStatus(int i) {
            if (i == 110) {
                return LCIMClientStatusNone;
            }
            if (i == 111) {
                return LCIMClientStatusOpened;
            }
            if (i != 120) {
                return null;
            }
            return LCIMClientStatusPaused;
        }

        public int getCode() {
            return this.code;
        }
    }

    private LCIMClient(LCConnectionManager lCConnectionManager, String str, LCInstallation lCInstallation) {
        this.clientId = null;
        this.clientId = str;
        this.storage = LCIMMessageStorage.getInstance(str);
        this.connectionManager = lCConnectionManager;
        this.currentInstallation = lCInstallation;
    }

    private void createServiceConversation(String str, Map<String, Object> map, LCIMConversationCreatedCallback lCIMConversationCreatedCallback) {
        throw new UnsupportedOperationException("can't invoke createServiceConversation within SDK.");
    }

    public static LCIMClientEventHandler getClientEventHandler() {
        return clientEventHandler;
    }

    public static int getClientsCount() {
        return clients.size();
    }

    public static String getDefaultClient() {
        return getClientsCount() == 1 ? clients.keySet().iterator().next() : "";
    }

    public static LCIMClient getInstance(String str) {
        return getInstance(LCConnectionManager.getInstance(), str, LCInstallation.getCurrentInstallation());
    }

    private LCIMConversationsQuery getTemporaryConversationQuery() {
        throw new UnsupportedOperationException("only conversationId query is allowed, please invoke #getTemporaryConversaton with conversationId.");
    }

    public static LCIMClient peekInstance(String str) {
        if (StringUtil.isEmpty(str)) {
            return null;
        }
        return clients.get(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void queryConvMemberThroughNetwork(QueryConditions queryConditions, final LCIMConversationMemberQueryCallback lCIMConversationMemberQueryCallback) {
        if (lCIMConversationMemberQueryCallback == null || queryConditions == null) {
            return;
        }
        queryConditions.assembleParameters();
        Map<String, String> parameters = queryConditions.getParameters();
        parameters.put("client_id", this.clientId);
        RealtimeClient.getInstance().queryMemberInfo(parameters, this.realtimeSessionToken).subscribe(new Observer<List<LCIMConversationMemberInfo>>() { // from class: cn.leancloud.im.v2.LCIMClient.4
            @Override // io.reactivex.Observer
            public void onComplete() {
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
                lCIMConversationMemberQueryCallback.internalDone(null, LCIMException.wrapperException(th));
            }

            @Override // io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.Observer
            public void onNext(List<LCIMConversationMemberInfo> list) {
                lCIMConversationMemberQueryCallback.internalDone(list, null);
            }
        });
    }

    private boolean realtimeSessionTokenExpired() {
        return (System.currentTimeMillis() / 1000) + 300 >= this.realtimeSessionTokenExpired;
    }

    public static void setClientEventHandler(LCIMClientEventHandler lCIMClientEventHandler) {
        clientEventHandler = lCIMClientEventHandler;
    }

    public void close(final LCIMClientCallback lCIMClientCallback) {
        InternalConfiguration.getOperationTube().closeClient(this.connectionManager, this.clientId, new LCIMClientCallback() { // from class: cn.leancloud.im.v2.LCIMClient.2
            @Override // cn.leancloud.im.v2.callback.LCIMClientCallback
            public void done(LCIMClient lCIMClient, LCIMException lCIMException) {
                if (lCIMException == null) {
                    LCIMClient.this.localClose();
                }
                LCIMClientCallback lCIMClientCallback2 = lCIMClientCallback;
                if (lCIMClientCallback2 != null) {
                    lCIMClientCallback2.done(lCIMClient, lCIMException);
                }
            }
        });
    }

    public void createChatRoom(List<String> list, String str, Map<String, Object> map, boolean z, LCIMConversationCreatedCallback lCIMConversationCreatedCallback) {
        createConversation(list, str, map, true, false, lCIMConversationCreatedCallback);
    }

    public void createConversation(List<String> list, Map<String, Object> map, LCIMConversationCreatedCallback lCIMConversationCreatedCallback) {
        createConversation(list, null, map, false, lCIMConversationCreatedCallback);
    }

    public void createTemporaryConversation(List<String> list, LCIMConversationCreatedCallback lCIMConversationCreatedCallback) {
        createTemporaryConversation(list, 259200, lCIMConversationCreatedCallback);
    }

    public LCIMConversation getChatRoom(String str) {
        return getConversation(str, true, false);
    }

    public LCIMConversationsQuery getChatRoomQuery() {
        LCIMConversationsQuery lCIMConversationsQuery = new LCIMConversationsQuery(this);
        lCIMConversationsQuery.whereEqualTo(Conversation.TRANSIENT, Boolean.TRUE);
        return lCIMConversationsQuery;
    }

    public String getClientId() {
        return this.clientId;
    }

    public void getClientStatus(LCIMClientStatusCallback lCIMClientStatusCallback) {
        InternalConfiguration.getOperationTube().queryClientStatus(this.connectionManager, this.clientId, lCIMClientStatusCallback);
    }

    public LCConnectionManager getConnectionManager() {
        return this.connectionManager;
    }

    public LCIMConversation getConversation(String str) {
        if (StringUtil.isEmpty(str)) {
            return null;
        }
        return getConversation(str, false, str.startsWith(Conversation.TEMPCONV_ID_PREFIX));
    }

    public LCIMConversationsQuery getConversationsQuery() {
        return new LCIMConversationsQuery(this);
    }

    public String getInstallationId() {
        LCInstallation lCInstallation = this.currentInstallation;
        if (lCInstallation == null) {
            return null;
        }
        return lCInstallation.getInstallationId();
    }

    public void getOnlineClients(List<String> list, LCIMOnlineClientsCallback lCIMOnlineClientsCallback) {
        InternalConfiguration.getOperationTube().queryOnlineClients(this.connectionManager, this.clientId, list, lCIMOnlineClientsCallback);
    }

    public LCIMConversation getServiceConversation(String str) {
        return getConversation(str, false, false, true);
    }

    public LCIMConversationsQuery getServiceConversationQuery() {
        LCIMConversationsQuery lCIMConversationsQuery = new LCIMConversationsQuery(this);
        lCIMConversationsQuery.whereEqualTo("sys", Boolean.TRUE);
        return lCIMConversationsQuery;
    }

    public LCIMMessageStorage getStorage() {
        return this.storage;
    }

    public LCIMConversation getTemporaryConversation(String str) {
        return getConversation(str, false, true);
    }

    public void localClose() {
        clients.remove(this.clientId);
        this.conversationCache.clear();
        this.storage.deleteClientData();
    }

    public LCIMConversation mergeConversationCache(LCIMConversation lCIMConversation, boolean z, Map<String, Object> map) {
        if (lCIMConversation == null || StringUtil.isEmpty(lCIMConversation.getConversationId())) {
            return null;
        }
        String conversationId = lCIMConversation.getConversationId();
        if (z) {
            this.conversationCache.put(conversationId, lCIMConversation);
            return lCIMConversation;
        }
        LCIMConversation lCIMConversation2 = this.conversationCache.get(conversationId);
        if (lCIMConversation2 != null) {
            return LCIMConversation.updateConversation(lCIMConversation2, map);
        }
        this.conversationCache.put(conversationId, lCIMConversation);
        return lCIMConversation;
    }

    public void open(LCIMClientCallback lCIMClientCallback) {
        open(null, lCIMClientCallback);
    }

    public void queryConversationMemberInfo(final QueryConditions queryConditions, final LCIMConversationMemberQueryCallback lCIMConversationMemberQueryCallback) {
        if (queryConditions == null || lCIMConversationMemberQueryCallback == null) {
            return;
        }
        if (!realtimeSessionTokenExpired()) {
            queryConvMemberThroughNetwork(queryConditions, lCIMConversationMemberQueryCallback);
            return;
        }
        LOGGER.d("realtime session token expired, start to refresh...");
        if (InternalConfiguration.getOperationTube().renewSessionToken(this.connectionManager, getClientId(), new LCIMClientCallback() { // from class: cn.leancloud.im.v2.LCIMClient.3
            @Override // cn.leancloud.im.v2.callback.LCIMClientCallback
            public void done(LCIMClient lCIMClient, LCIMException lCIMException) {
                if (lCIMException != null) {
                    lCIMConversationMemberQueryCallback.internalDone(null, LCIMException.wrapperException(lCIMException));
                } else {
                    LCIMClient.this.queryConvMemberThroughNetwork(queryConditions, lCIMConversationMemberQueryCallback);
                }
            }
        })) {
            return;
        }
        lCIMConversationMemberQueryCallback.internalDone(null, new LCException(LCException.OPERATION_FORBIDDEN, "couldn't start service in background."));
    }

    public void updateRealtimeSessionToken(String str, long j) {
        this.realtimeSessionToken = str;
        this.realtimeSessionTokenExpired = j;
    }

    public static LCIMClient getInstance(LCConnectionManager lCConnectionManager, String str, LCInstallation lCInstallation) {
        if (StringUtil.isEmpty(str)) {
            return null;
        }
        LCIMClient lCIMClient = clients.get(str);
        if (lCIMClient != null) {
            return lCIMClient;
        }
        LCIMClient lCIMClient2 = new LCIMClient(lCConnectionManager, str, lCInstallation);
        LCIMClient lCIMClientPutIfAbsent = clients.putIfAbsent(str, lCIMClient2);
        return lCIMClientPutIfAbsent != null ? lCIMClientPutIfAbsent : lCIMClient2;
    }

    public void createChatRoom(String str, Map<String, Object> map, LCIMConversationCreatedCallback lCIMConversationCreatedCallback) {
        createConversation(null, str, map, true, false, lCIMConversationCreatedCallback);
    }

    public void createConversation(List<String> list, String str, Map<String, Object> map, LCIMConversationCreatedCallback lCIMConversationCreatedCallback) {
        createConversation(list, str, map, false, lCIMConversationCreatedCallback);
    }

    public void createTemporaryConversation(List<String> list, int i, LCIMConversationCreatedCallback lCIMConversationCreatedCallback) {
        createConversation(list, null, null, false, true, true, i, lCIMConversationCreatedCallback);
    }

    public void open(LCIMClientOpenOption lCIMClientOpenOption, LCIMClientCallback lCIMClientCallback) {
        InternalConfiguration.getOperationTube().openClient(this.connectionManager, this.clientId, this.tag, this.userSessionToken, lCIMClientOpenOption == null ? false : lCIMClientOpenOption.isReconnect(), lCIMClientCallback);
    }

    public void createConversation(List<String> list, String str, Map<String, Object> map, boolean z, LCIMConversationCreatedCallback lCIMConversationCreatedCallback) {
        createConversation(list, str, map, z, !z, lCIMConversationCreatedCallback);
    }

    public LCIMConversation getConversation(String str, int i) {
        if (i == 2) {
            return getChatRoom(str);
        }
        if (i == 3) {
            return getServiceConversation(str);
        }
        if (i != 4) {
            return getConversation(str);
        }
        return getTemporaryConversation(str);
    }

    public void createConversation(List<String> list, String str, Map<String, Object> map, boolean z, boolean z2, LCIMConversationCreatedCallback lCIMConversationCreatedCallback) {
        createConversation(list, str, map, z, z2, false, 0, lCIMConversationCreatedCallback);
    }

    private void createConversation(List<String> list, final String str, final Map<String, Object> map, final boolean z, boolean z2, final boolean z3, final int i, final LCIMConversationCreatedCallback lCIMConversationCreatedCallback) {
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        if (!StringUtil.isEmpty(str)) {
            map2.put(Conversation.NAME, str);
        }
        Map<String, Object> mapProcessAttributes = map2.size() > 0 ? LCIMConversation.processAttributes(map2, true) : null;
        final ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            arrayList.addAll(list);
        }
        if (!arrayList.contains(this.clientId)) {
            arrayList.add(this.clientId);
        }
        InternalConfiguration.getOperationTube().createConversation(this.connectionManager, getClientId(), arrayList, mapProcessAttributes, z, z2, z3, i, new LCIMCommonJsonCallback() { // from class: cn.leancloud.im.v2.LCIMClient.1
            @Override // cn.leancloud.im.v2.callback.LCIMCommonJsonCallback
            public void done(Map<String, Object> map3, LCIMException lCIMException) {
                LCIMConversation conversation;
                if (map3 != null) {
                    String str2 = (String) map3.get(Conversation.callbackConversationKey);
                    conversation = LCIMClient.this.getConversation(str2, z, z3);
                    String str3 = (String) map3.get(Conversation.callbackCreatedAt);
                    int iIntValue = map3.containsKey(Conversation.callbackTemporaryTTL) ? ((Integer) map3.get(Conversation.callbackTemporaryTTL)).intValue() : 0;
                    if (map3.containsKey(Conversation.callbackUniqueId)) {
                        conversation.setUniqueId((String) map3.get(Conversation.callbackUniqueId));
                    }
                    conversation.setMembers(arrayList);
                    conversation.setAttributesForInit(map);
                    conversation.setNameForInit(str);
                    conversation.setTransientForInit(z);
                    conversation.setConversationId(str2);
                    conversation.setCreator(LCIMClient.this.clientId);
                    conversation.setCreatedAt(str3);
                    conversation.setUpdatedAt(str3);
                    conversation.setTemporary(z3);
                    conversation.setTemporaryExpiredat(i);
                    conversation.updateFetchTimestamp(System.currentTimeMillis());
                    conversation.setTemporaryExpiredat((System.currentTimeMillis() / 1000) + iIntValue);
                    if (LCIMOptions.getGlobalOptions().isMessageQueryCacheEnabled()) {
                        LCIMClient.this.storage.insertConversations(Arrays.asList(conversation));
                    }
                } else {
                    conversation = null;
                }
                LCIMConversationCreatedCallback lCIMConversationCreatedCallback2 = lCIMConversationCreatedCallback;
                if (lCIMConversationCreatedCallback2 != null) {
                    lCIMConversationCreatedCallback2.internalDone(conversation, LCIMException.wrapperException(lCIMException));
                }
            }
        });
    }

    public static LCIMClient getInstance(String str, String str2) {
        LCIMClient lCIMClient = getInstance(str);
        lCIMClient.tag = str2;
        return lCIMClient;
    }

    public LCIMConversation getConversation(String str, boolean z, boolean z2) {
        return getConversation(str, z, z2, false);
    }

    private LCIMConversation getConversation(String str, boolean z, boolean z2, boolean z3) {
        LCIMConversation lCIMTemporaryConversation;
        if (StringUtil.isEmpty(str)) {
            return null;
        }
        LCIMConversation lCIMConversation = this.conversationCache.get(str);
        if (lCIMConversation != null) {
            return lCIMConversation;
        }
        if (z3) {
            lCIMTemporaryConversation = new LCIMServiceConversation(this, str);
        } else if (z2 || str.startsWith(Conversation.TEMPCONV_ID_PREFIX)) {
            lCIMTemporaryConversation = new LCIMTemporaryConversation(this, str);
        } else if (z) {
            lCIMTemporaryConversation = new LCIMChatRoom(this, str);
        } else {
            lCIMTemporaryConversation = new LCIMConversation(this, str);
        }
        LCIMConversation lCIMConversationPutIfAbsent = this.conversationCache.putIfAbsent(str, lCIMTemporaryConversation);
        return lCIMConversationPutIfAbsent == null ? lCIMTemporaryConversation : lCIMConversationPutIfAbsent;
    }

    public static LCIMClient getInstance(LCUser lCUser) {
        if (lCUser == null) {
            return null;
        }
        String objectId = lCUser.getObjectId();
        String sessionToken = lCUser.getSessionToken();
        if (StringUtil.isEmpty(objectId) || StringUtil.isEmpty(sessionToken)) {
            return null;
        }
        LCIMClient lCIMClient = getInstance(objectId);
        lCIMClient.userSessionToken = sessionToken;
        return lCIMClient;
    }

    public static LCIMClient getInstance(LCUser lCUser, String str) {
        LCIMClient lCIMClient = getInstance(lCUser);
        lCIMClient.tag = str;
        return lCIMClient;
    }
}
