package defpackage;

import cn.leancloud.im.v2.LCIMClient;
import cn.leancloud.im.v2.LCIMConversation;
import cn.leancloud.im.v2.LCIMConversationEventHandler;
import cn.leancloud.im.v2.LCIMMessage;
import cn.leancloud.im.v2.LCIMMessageHandler;
import cn.leancloud.im.v2.LCIMMessageManager;
import cn.leancloud.im.v2.messages.LCIMTextMessage;
import cn.leancloud.json.JSONObject;
import java.util.List;

/* loaded from: classes.dex */
public final class hn0 {
    public static final hn0 a = new hn0();
    public static boolean b;

    public static final class a extends LCIMConversationEventHandler {
        public final ym0 a;

        public a(ym0 ym0Var) {
            rt0.f(ym0Var, n72.a("yYUJReDvzIPAkQ1I/w==\n", "rPNsK5Ssre8=\n"));
            this.a = ym0Var;
        }

        @Override // cn.leancloud.im.v2.LCIMConversationEventHandler
        public void onInfoChanged(LCIMClient lCIMClient, LCIMConversation lCIMConversation, JSONObject jSONObject, String str) {
            this.a.b(lCIMClient, lCIMConversation, jSONObject, str);
        }

        @Override // cn.leancloud.im.v2.LCIMConversationEventHandler
        public void onInvited(LCIMClient lCIMClient, LCIMConversation lCIMConversation, String str) {
            this.a.a(lCIMClient, lCIMConversation, str);
        }

        @Override // cn.leancloud.im.v2.LCIMConversationEventHandler
        public void onKicked(LCIMClient lCIMClient, LCIMConversation lCIMConversation, String str) {
        }

        @Override // cn.leancloud.im.v2.LCIMConversationEventHandler
        public void onMemberJoined(LCIMClient lCIMClient, LCIMConversation lCIMConversation, List list, String str) {
        }

        @Override // cn.leancloud.im.v2.LCIMConversationEventHandler
        public void onMemberLeft(LCIMClient lCIMClient, LCIMConversation lCIMConversation, List list, String str) {
        }
    }

    public static final class b extends LCIMMessageHandler {
        public final ym0 a;

        public b(ym0 ym0Var) {
            rt0.f(ym0Var, n72.a("CdDd7XJ9pMkAxNngbQ==\n", "bKa4gwY+xaU=\n"));
            this.a = ym0Var;
        }

        @Override // cn.leancloud.im.v2.LCIMMessageHandler, cn.leancloud.im.v2.MessageHandler
        public void onMessage(LCIMMessage lCIMMessage, LCIMConversation lCIMConversation, LCIMClient lCIMClient) {
            if (lCIMMessage instanceof LCIMTextMessage) {
                this.a.c(lCIMMessage, lCIMConversation, lCIMClient);
            }
        }
    }

    public final void a(ym0 ym0Var) {
        rt0.f(ym0Var, n72.a("/wb3j4h7LlH2EvOClw==\n", "mnCS4fw4Tz0=\n"));
        if (b) {
            return;
        }
        LCIMMessageManager.registerDefaultMessageHandler(new b(ym0Var));
        LCIMMessageManager.setConversationEventHandler(new a(ym0Var));
        b = true;
    }
}
