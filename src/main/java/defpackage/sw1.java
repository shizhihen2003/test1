package defpackage;

import cn.leancloud.im.v2.Conversation;
import defpackage.zy0;

/* loaded from: classes.dex */
public abstract class sw1 {
    public static final zy0.a a = zy0.a.a("nm", Conversation.CREATOR, "o", Conversation.TRANSIENT, "hd");

    public static qw1 a(zy0 zy0Var, w41 w41Var) {
        String strN = null;
        t4 t4VarF = null;
        t4 t4VarF2 = null;
        f5 f5VarG = null;
        boolean zI = false;
        while (zy0Var.h()) {
            int iR = zy0Var.r(a);
            if (iR == 0) {
                strN = zy0Var.n();
            } else if (iR == 1) {
                t4VarF = i5.f(zy0Var, w41Var, false);
            } else if (iR == 2) {
                t4VarF2 = i5.f(zy0Var, w41Var, false);
            } else if (iR == 3) {
                f5VarG = g5.g(zy0Var, w41Var);
            } else if (iR != 4) {
                zy0Var.t();
            } else {
                zI = zy0Var.i();
            }
        }
        return new qw1(strN, t4VarF, t4VarF2, f5VarG, zI);
    }
}
