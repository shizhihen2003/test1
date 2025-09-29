package defpackage;

import defpackage.zy0;

/* loaded from: classes.dex */
public abstract class bz1 {
    public static final zy0.a a = zy0.a.a("nm", "r", "hd");

    public static zy1 a(zy0 zy0Var, w41 w41Var) {
        boolean zI = false;
        String strN = null;
        t4 t4VarF = null;
        while (zy0Var.h()) {
            int iR = zy0Var.r(a);
            if (iR == 0) {
                strN = zy0Var.n();
            } else if (iR == 1) {
                t4VarF = i5.f(zy0Var, w41Var, true);
            } else if (iR != 2) {
                zy0Var.t();
            } else {
                zI = zy0Var.i();
            }
        }
        if (zI) {
            return null;
        }
        return new zy1(strN, t4VarF);
    }
}
