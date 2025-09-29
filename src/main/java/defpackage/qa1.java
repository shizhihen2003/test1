package defpackage;

import defpackage.oa1;
import defpackage.zy0;

/* loaded from: classes.dex */
public abstract class qa1 {
    public static final zy0.a a = zy0.a.a("nm", "mm", "hd");

    public static oa1 a(zy0 zy0Var) {
        String strN = null;
        boolean zI = false;
        oa1.a aVarB = null;
        while (zy0Var.h()) {
            int iR = zy0Var.r(a);
            if (iR == 0) {
                strN = zy0Var.n();
            } else if (iR == 1) {
                aVarB = oa1.a.b(zy0Var.l());
            } else if (iR != 2) {
                zy0Var.s();
                zy0Var.t();
            } else {
                zI = zy0Var.i();
            }
        }
        return new oa1(strN, aVarB, zI);
    }
}
