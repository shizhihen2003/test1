package defpackage;

import defpackage.zy0;

/* loaded from: classes.dex */
public abstract class e5 {
    public static final zy0.a a = zy0.a.a("a");
    public static final zy0.a b = zy0.a.a("fc", "sc", "sw", "t");

    public static d5 a(zy0 zy0Var, w41 w41Var) {
        zy0Var.d();
        d5 d5VarB = null;
        while (zy0Var.h()) {
            if (zy0Var.r(a) != 0) {
                zy0Var.s();
                zy0Var.t();
            } else {
                d5VarB = b(zy0Var, w41Var);
            }
        }
        zy0Var.f();
        return d5VarB == null ? new d5(null, null, null, null) : d5VarB;
    }

    public static d5 b(zy0 zy0Var, w41 w41Var) {
        zy0Var.d();
        s4 s4VarC = null;
        s4 s4VarC2 = null;
        t4 t4VarE = null;
        t4 t4VarE2 = null;
        while (zy0Var.h()) {
            int iR = zy0Var.r(b);
            if (iR == 0) {
                s4VarC = i5.c(zy0Var, w41Var);
            } else if (iR == 1) {
                s4VarC2 = i5.c(zy0Var, w41Var);
            } else if (iR == 2) {
                t4VarE = i5.e(zy0Var, w41Var);
            } else if (iR != 3) {
                zy0Var.s();
                zy0Var.t();
            } else {
                t4VarE2 = i5.e(zy0Var, w41Var);
            }
        }
        zy0Var.f();
        return new d5(s4VarC, s4VarC2, t4VarE, t4VarE2);
    }
}
