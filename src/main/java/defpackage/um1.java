package defpackage;

import com.facebook.common.callercontext.ContextChain;
import defpackage.tm1;
import defpackage.zy0;

/* loaded from: classes.dex */
public abstract class um1 {
    public static final zy0.a a = zy0.a.a("nm", "sy", "pt", ContextChain.TAG_PRODUCT, "r", "or", "os", "ir", "is", "hd", "d");

    public static tm1 a(zy0 zy0Var, w41 w41Var, int i) {
        boolean zI = false;
        boolean z = i == 3;
        String strN = null;
        tm1.a aVarB = null;
        t4 t4VarF = null;
        h5 h5VarB = null;
        t4 t4VarF2 = null;
        t4 t4VarE = null;
        t4 t4VarE2 = null;
        t4 t4VarF3 = null;
        t4 t4VarF4 = null;
        while (zy0Var.h()) {
            switch (zy0Var.r(a)) {
                case 0:
                    strN = zy0Var.n();
                    break;
                case 1:
                    aVarB = tm1.a.b(zy0Var.l());
                    break;
                case 2:
                    t4VarF = i5.f(zy0Var, w41Var, false);
                    break;
                case 3:
                    h5VarB = x4.b(zy0Var, w41Var);
                    break;
                case 4:
                    t4VarF2 = i5.f(zy0Var, w41Var, false);
                    break;
                case 5:
                    t4VarE2 = i5.e(zy0Var, w41Var);
                    break;
                case 6:
                    t4VarF4 = i5.f(zy0Var, w41Var, false);
                    break;
                case 7:
                    t4VarE = i5.e(zy0Var, w41Var);
                    break;
                case 8:
                    t4VarF3 = i5.f(zy0Var, w41Var, false);
                    break;
                case 9:
                    zI = zy0Var.i();
                    break;
                case 10:
                    if (zy0Var.l() != 3) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                default:
                    zy0Var.s();
                    zy0Var.t();
                    break;
            }
        }
        return new tm1(strN, aVarB, t4VarF, h5VarB, t4VarF2, t4VarE, t4VarE2, t4VarF3, t4VarF4, zI, z);
    }
}
