package defpackage;

import cn.leancloud.im.v2.Conversation;
import defpackage.o32;
import defpackage.zy0;

/* loaded from: classes.dex */
public abstract class p32 {
    public static final zy0.a a = zy0.a.a("s", "e", "o", "nm", Conversation.MEMBERS, "hd");

    public static o32 a(zy0 zy0Var, w41 w41Var) {
        String strN = null;
        o32.a aVarB = null;
        t4 t4VarF = null;
        t4 t4VarF2 = null;
        t4 t4VarF3 = null;
        boolean zI = false;
        while (zy0Var.h()) {
            int iR = zy0Var.r(a);
            if (iR == 0) {
                t4VarF = i5.f(zy0Var, w41Var, false);
            } else if (iR == 1) {
                t4VarF2 = i5.f(zy0Var, w41Var, false);
            } else if (iR == 2) {
                t4VarF3 = i5.f(zy0Var, w41Var, false);
            } else if (iR == 3) {
                strN = zy0Var.n();
            } else if (iR == 4) {
                aVarB = o32.a.b(zy0Var.l());
            } else if (iR != 5) {
                zy0Var.t();
            } else {
                zI = zy0Var.i();
            }
        }
        return new o32(strN, aVarB, t4VarF, t4VarF2, t4VarF3, zI);
    }
}
