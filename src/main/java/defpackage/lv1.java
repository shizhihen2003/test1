package defpackage;

import com.facebook.common.callercontext.ContextChain;
import defpackage.zy0;

/* loaded from: classes.dex */
public abstract class lv1 {
    public static final zy0.a a = zy0.a.a("nm", ContextChain.TAG_PRODUCT, "s", "r", "hd");

    public static kv1 a(zy0 zy0Var, w41 w41Var) {
        String strN = null;
        h5 h5VarB = null;
        y4 y4VarI = null;
        t4 t4VarE = null;
        boolean zI = false;
        while (zy0Var.h()) {
            int iR = zy0Var.r(a);
            if (iR == 0) {
                strN = zy0Var.n();
            } else if (iR == 1) {
                h5VarB = x4.b(zy0Var, w41Var);
            } else if (iR == 2) {
                y4VarI = i5.i(zy0Var, w41Var);
            } else if (iR == 3) {
                t4VarE = i5.e(zy0Var, w41Var);
            } else if (iR != 4) {
                zy0Var.t();
            } else {
                zI = zy0Var.i();
            }
        }
        return new kv1(strN, h5VarB, y4VarI, t4VarE, zI);
    }
}
