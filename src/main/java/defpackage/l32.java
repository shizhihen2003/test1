package defpackage;

import defpackage.zy0;

/* loaded from: classes.dex */
public abstract class l32 {
    public static zy0.a a = zy0.a.a("nm", "ind", "ks", "hd");

    public static k32 a(zy0 zy0Var, w41 w41Var) {
        String strN = null;
        int iL = 0;
        boolean zI = false;
        a5 a5VarK = null;
        while (zy0Var.h()) {
            int iR = zy0Var.r(a);
            if (iR == 0) {
                strN = zy0Var.n();
            } else if (iR == 1) {
                iL = zy0Var.l();
            } else if (iR == 2) {
                a5VarK = i5.k(zy0Var, w41Var);
            } else if (iR != 3) {
                zy0Var.t();
            } else {
                zI = zy0Var.i();
            }
        }
        return new k32(strN, iL, a5VarK, zI);
    }
}
