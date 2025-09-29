package cn.leancloud.im.v2;

import cn.leancloud.im.LCIMEventHandler;
import cn.leancloud.im.v2.LCIMMessage;

/* loaded from: classes.dex */
public abstract class MessageHandler<T extends LCIMMessage> extends LCIMEventHandler {
    private void processMessage(int i, Object obj, Object obj2, LCIMConversation lCIMConversation) {
        switch (i) {
            case Conversation.STATUS_ON_MESSAGE /* 50000 */:
                onMessage((LCIMMessage) obj2, lCIMConversation, lCIMConversation.client);
                break;
            case Conversation.STATUS_ON_MESSAGE_RECEIPTED /* 50001 */:
                if (obj != null) {
                    onMessageReceiptEx((LCIMMessage) obj2, (String) obj, lCIMConversation, lCIMConversation.client);
                    break;
                } else {
                    onMessageReceipt((LCIMMessage) obj2, lCIMConversation, lCIMConversation.client);
                    break;
                }
        }
    }

    public abstract void onMessage(T t, LCIMConversation lCIMConversation, LCIMClient lCIMClient);

    public abstract void onMessageReceipt(T t, LCIMConversation lCIMConversation, LCIMClient lCIMClient);

    public abstract void onMessageReceiptEx(T t, String str, LCIMConversation lCIMConversation, LCIMClient lCIMClient);

    @Override // cn.leancloud.im.LCIMEventHandler
    public final void processEvent0(int i, Object obj, Object obj2, Object obj3) {
        processMessage(i, obj, obj2, (LCIMConversation) obj3);
    }
}
