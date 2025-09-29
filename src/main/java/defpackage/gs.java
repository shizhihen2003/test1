package defpackage;

import com.facebook.common.callercontext.ContextChain;
import defpackage.zy0;

/* loaded from: classes.dex */
public abstract class gs {
    public static final zy0.a a = zy0.a.a("nm", ContextChain.TAG_PRODUCT, "s", "hd", "d");

    public static fs a(zy0 zy0Var, w41 w41Var, int i) {
        boolean z = i == 3;
        boolean zI = false;
        String strN = null;
        h5 h5VarB = null;
        y4 y4VarI = null;
        while (zy0Var.h()) {
            int iR = zy0Var.r(a);
            if (iR == 0) {
                strN = zy0Var.n();
            } else if (iR == 1) {
                h5VarB = x4.b(zy0Var, w41Var);
            } else if (iR == 2) {
                y4VarI = i5.i(zy0Var, w41Var);
            } else if (iR == 3) {
                zI = zy0Var.i();
            } else if (iR != 4) {
                zy0Var.s();
                zy0Var.t();
            } else {
                z = zy0Var.l() == 3;
            }
        }
        return new fs(strN, h5VarB, y4VarI, z, zI);
    }
}
