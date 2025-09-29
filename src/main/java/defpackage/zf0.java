package defpackage;

import defpackage.zy0;

/* loaded from: classes.dex */
public abstract class zf0 {
    public static final zy0.a a = zy0.a.a("fFamily", "fName", "fStyle", "ascent");

    public static uf0 a(zy0 zy0Var) {
        zy0Var.d();
        String strN = null;
        String strN2 = null;
        float fK = 0.0f;
        String strN3 = null;
        while (zy0Var.h()) {
            int iR = zy0Var.r(a);
            if (iR == 0) {
                strN = zy0Var.n();
            } else if (iR == 1) {
                strN3 = zy0Var.n();
            } else if (iR == 2) {
                strN2 = zy0Var.n();
            } else if (iR != 3) {
                zy0Var.s();
                zy0Var.t();
            } else {
                fK = (float) zy0Var.k();
            }
        }
        zy0Var.f();
        return new uf0(strN, strN3, strN2, fK);
    }
}
