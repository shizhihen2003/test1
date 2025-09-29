package cn.leancloud.im.v2;

import cn.leancloud.LCLogger;
import cn.leancloud.im.LCIMOptions;
import cn.leancloud.im.v2.annotation.LCIMMessageType;
import cn.leancloud.im.v2.messages.LCIMAudioMessage;
import cn.leancloud.im.v2.messages.LCIMFileMessage;
import cn.leancloud.im.v2.messages.LCIMImageMessage;
import cn.leancloud.im.v2.messages.LCIMLocationMessage;
import cn.leancloud.im.v2.messages.LCIMRecalledMessage;
import cn.leancloud.im.v2.messages.LCIMTextMessage;
import cn.leancloud.im.v2.messages.LCIMVideoMessage;
import cn.leancloud.json.JSON;
import cn.leancloud.utils.LogUtil;
import cn.leancloud.utils.StringUtil;
import java.lang.annotation.IncompleteAnnotationException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.AbstractMap;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public class LCIMMessageManager {
    static LCIMConversationEventHandler conversationEventHandler;
    static LCIMMessageHandler defaultMessageHandler;
    protected static final LCLogger LOGGER = LogUtil.getLogger(LCIMMessageManager.class);
    static Map<Integer, Class<? extends LCIMTypedMessage>> messageTypesRepository = new HashMap();
    static ConcurrentMap<Class<? extends LCIMMessage>, Set<MessageHandler>> messageHandlerRepository = new ConcurrentHashMap();

    static {
        registerLCIMMessageType(LCIMTextMessage.class);
        registerLCIMMessageType(LCIMFileMessage.class);
        registerLCIMMessageType(LCIMImageMessage.class);
        registerLCIMMessageType(LCIMAudioMessage.class);
        registerLCIMMessageType(LCIMVideoMessage.class);
        registerLCIMMessageType(LCIMLocationMessage.class);
        registerLCIMMessageType(LCIMRecalledMessage.class);
    }

    public static LCIMConversationEventHandler getConversationEventHandler() {
        return conversationEventHandler;
    }

    private static int getMessageType(String str) {
        if (StringUtil.isEmpty(str)) {
            return 0;
        }
        try {
            return JSON.parseObject(str).getInteger("_lctype").intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    public static LCIMMessage parseTypedMessage(LCIMMessage lCIMMessage) throws IllegalAccessException, InstantiationException, SecurityException {
        LCIMTypedMessage lCIMTypedMessageNewInstance;
        int messageType = getMessageType(lCIMMessage.getContent());
        if (messageType == 0) {
            return lCIMMessage;
        }
        Class<? extends LCIMTypedMessage> cls = messageTypesRepository.get(Integer.valueOf(messageType));
        if (cls != null) {
            try {
                lCIMTypedMessageNewInstance = cls.newInstance();
            } catch (Exception e) {
                LOGGER.e("failed to create instance for TypedMessage: " + cls.getCanonicalName() + ", cause: " + e.getMessage());
                lCIMTypedMessageNewInstance = null;
            }
        } else {
            LOGGER.d("unknown message type: " + messageType);
            lCIMTypedMessageNewInstance = new LCIMTypedMessage(messageType);
        }
        if (lCIMTypedMessageNewInstance == null) {
            return lCIMMessage;
        }
        lCIMTypedMessageNewInstance.setConversationId(lCIMMessage.getConversationId());
        lCIMTypedMessageNewInstance.setFrom(lCIMMessage.getFrom());
        lCIMTypedMessageNewInstance.setDeliveredAt(lCIMMessage.getDeliveredAt());
        lCIMTypedMessageNewInstance.setTimestamp(lCIMMessage.getTimestamp());
        lCIMTypedMessageNewInstance.setUpdateAt(lCIMMessage.getUpdateAt());
        lCIMTypedMessageNewInstance.setContent(lCIMMessage.getContent());
        lCIMTypedMessageNewInstance.setMessageId(lCIMMessage.getMessageId());
        lCIMTypedMessageNewInstance.setMessageStatus(lCIMMessage.getMessageStatus());
        lCIMTypedMessageNewInstance.setMessageIOType(lCIMMessage.getMessageIOType());
        lCIMTypedMessageNewInstance.uniqueToken = lCIMMessage.uniqueToken;
        lCIMTypedMessageNewInstance.currentClient = lCIMMessage.currentClient;
        lCIMTypedMessageNewInstance.mentionAll = lCIMMessage.mentionAll;
        lCIMTypedMessageNewInstance.mentionList = lCIMMessage.mentionList;
        return lCIMTypedMessageNewInstance;
    }

    public static void processMessage(LCIMMessage lCIMMessage, int i, LCIMClient lCIMClient, boolean z, boolean z2) throws IllegalAccessException, InstantiationException, SecurityException {
        if (lCIMClient.getStorage().containMessage(lCIMMessage)) {
            return;
        }
        if (!z2 && LCIMOptions.getGlobalOptions().isMessageQueryCacheEnabled()) {
            lCIMClient.getStorage().insertMessage(lCIMMessage, z);
        }
        LCIMMessage typedMessage = parseTypedMessage(lCIMMessage);
        typedMessage.setTransient(z2);
        LCIMConversation conversation = lCIMClient.getConversation(typedMessage.getConversationId(), i);
        conversation.setLastMessage(typedMessage);
        if (!z2) {
            conversation.increaseUnreadCount(1, typedMessage.mentioned());
        }
        conversation.setLastMessageAt(new Date(typedMessage.getTimestamp()));
        if (!z2 && conversationEventHandler != null && LCIMOptions.getGlobalOptions().isOnlyPushCount()) {
            conversationEventHandler.processEvent(Conversation.STATUS_ON_UNREAD_EVENT, typedMessage, new AbstractMap.SimpleEntry(Integer.valueOf(conversation.getUnreadMessagesCount()), Boolean.valueOf(typedMessage.mentioned())), conversation);
        }
        retrieveAllMessageHandlers(typedMessage, conversation, false, null);
    }

    public static void processMessageReceipt(LCIMMessage lCIMMessage, LCIMClient lCIMClient, String str) throws IllegalAccessException, InstantiationException, SecurityException {
        lCIMClient.getStorage().updateMessage(lCIMMessage, lCIMMessage.getMessageId());
        LCIMMessage typedMessage = parseTypedMessage(lCIMMessage);
        retrieveAllMessageHandlers(typedMessage, lCIMClient.getConversation(typedMessage.getConversationId()), true, str);
    }

    public static void registerDefaultMessageHandler(LCIMMessageHandler lCIMMessageHandler) {
        defaultMessageHandler = lCIMMessageHandler;
    }

    public static void registerLCIMMessageType(Class<? extends LCIMTypedMessage> cls) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        LCIMMessageType lCIMMessageType = (LCIMMessageType) cls.getAnnotation(LCIMMessageType.class);
        if (lCIMMessageType == null) {
            throw new IncompleteAnnotationException(LCIMMessageType.class, "type");
        }
        messageTypesRepository.put(Integer.valueOf(lCIMMessageType.type()), cls);
        try {
            Method declaredMethod = cls.getDeclaredMethod("computeFieldAttribute", Class.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, cls);
        } catch (Exception unused) {
            LOGGER.d("failed to initialize message Fields");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Set] */
    public static void registerMessageHandler(Class<? extends LCIMMessage> cls, MessageHandler<?> messageHandler) {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        ?? r2 = (Set) messageHandlerRepository.putIfAbsent(cls, copyOnWriteArraySet);
        if (r2 != 0) {
            copyOnWriteArraySet = r2;
        }
        copyOnWriteArraySet.add(messageHandler);
    }

    private static void retrieveAllMessageHandlers(LCIMMessage lCIMMessage, LCIMConversation lCIMConversation, boolean z, String str) {
        LCIMMessageHandler lCIMMessageHandler;
        boolean z2 = false;
        for (Map.Entry<Class<? extends LCIMMessage>, Set<MessageHandler>> entry : messageHandlerRepository.entrySet()) {
            if (entry.getKey().isAssignableFrom(lCIMMessage.getClass())) {
                Set<MessageHandler> value = entry.getValue();
                if (value.size() > 0) {
                    z2 = true;
                }
                for (MessageHandler messageHandler : value) {
                    if (z) {
                        messageHandler.processEvent(Conversation.STATUS_ON_MESSAGE_RECEIPTED, str, lCIMMessage, lCIMConversation);
                    } else {
                        messageHandler.processEvent(Conversation.STATUS_ON_MESSAGE, str, lCIMMessage, lCIMConversation);
                    }
                }
            }
        }
        if (z2 || (lCIMMessageHandler = defaultMessageHandler) == null) {
            return;
        }
        if (z) {
            lCIMMessageHandler.processEvent(Conversation.STATUS_ON_MESSAGE_RECEIPTED, str, lCIMMessage, lCIMConversation);
        } else {
            lCIMMessageHandler.processEvent(Conversation.STATUS_ON_MESSAGE, str, lCIMMessage, lCIMConversation);
        }
    }

    public static void setConversationEventHandler(LCIMConversationEventHandler lCIMConversationEventHandler) {
        conversationEventHandler = lCIMConversationEventHandler;
    }

    public static void unregisterMessageHandler(Class<? extends LCIMMessage> cls, MessageHandler<?> messageHandler) {
        Set<MessageHandler> set = messageHandlerRepository.get(cls);
        if (set != null) {
            set.remove(messageHandler);
        }
    }
}
