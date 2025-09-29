package defpackage;

import android.graphics.Path;
import com.facebook.common.callercontext.ContextChain;
import defpackage.zy0;
import java.util.Collections;

/* loaded from: classes.dex */
public abstract class fk0 {
    public static final zy0.a a = zy0.a.a("nm", "g", "o", "t", "s", "e", "r", "hd");
    public static final zy0.a b = zy0.a.a(ContextChain.TAG_PRODUCT, "k");

    public static dk0 a(zy0 zy0Var, w41 w41Var) {
        v4 v4VarH = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strN = null;
        jk0 jk0Var = null;
        u4 u4VarG = null;
        y4 y4VarI = null;
        y4 y4VarI2 = null;
        boolean zI = false;
        while (zy0Var.h()) {
            switch (zy0Var.r(a)) {
                case 0:
                    strN = zy0Var.n();
                    break;
                case 1:
                    zy0Var.d();
                    int iL = -1;
                    while (zy0Var.h()) {
                        int iR = zy0Var.r(b);
                        if (iR == 0) {
                            iL = zy0Var.l();
                        } else if (iR != 1) {
                            zy0Var.s();
                            zy0Var.t();
                        } else {
                            u4VarG = i5.g(zy0Var, w41Var, iL);
                        }
                    }
                    zy0Var.f();
                    break;
                case 2:
                    v4VarH = i5.h(zy0Var, w41Var);
                    break;
                case 3:
                    jk0Var = zy0Var.l() == 1 ? jk0.LINEAR : jk0.RADIAL;
                    break;
                case 4:
                    y4VarI = i5.i(zy0Var, w41Var);
                    break;
                case 5:
                    y4VarI2 = i5.i(zy0Var, w41Var);
                    break;
                case 6:
                    fillType = zy0Var.l() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zI = zy0Var.i();
                    break;
                default:
                    zy0Var.s();
                    zy0Var.t();
                    break;
            }
        }
        return new dk0(strN, jk0Var, fillType, u4VarG, v4VarH == null ? new v4(Collections.singletonList(new h01(100))) : v4VarH, y4VarI, y4VarI2, null, null, zI);
    }
}
