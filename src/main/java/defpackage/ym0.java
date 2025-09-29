package defpackage;

import cn.leancloud.im.v2.LCIMClient;
import cn.leancloud.im.v2.LCIMConversation;
import cn.leancloud.im.v2.LCIMMessage;
import cn.leancloud.json.JSONObject;

/* loaded from: classes.dex */
public interface ym0 {
    void a(LCIMClient lCIMClient, LCIMConversation lCIMConversation, String str);

    void b(LCIMClient lCIMClient, LCIMConversation lCIMConversation, JSONObject jSONObject, String str);

    void c(LCIMMessage lCIMMessage, LCIMConversation lCIMConversation, LCIMClient lCIMClient);
}
