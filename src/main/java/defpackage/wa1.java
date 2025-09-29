package defpackage;

import cn.leancloud.im.v2.LCIMConversation;
import cn.leancloud.im.v2.LCIMMessage;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class wa1 {
    public static final wa1 a = new wa1();
    public static final ArrayList b = new ArrayList();

    public final void a(LCIMConversation lCIMConversation, LCIMMessage lCIMMessage) {
        for (nn0 nn0Var : b) {
            if (rt0.a(lCIMConversation != null ? lCIMConversation.getConversationId() : null, nn0Var.n())) {
                nn0Var.b(lCIMConversation, lCIMMessage);
            }
        }
    }

    public final void b(nn0 nn0Var) {
        rt0.f(nn0Var, n72.a("lK+g8YrMh42CqA==\n", "59rCgum+7u8=\n"));
        b.add(nn0Var);
    }

    public final void c(nn0 nn0Var) {
        rt0.f(nn0Var, n72.a("FNTTx5KL6UMC0w==\n", "Z6GxtPH5gCE=\n"));
        ArrayList arrayList = b;
        if (arrayList.contains(nn0Var)) {
            arrayList.remove(nn0Var);
        }
    }
}
