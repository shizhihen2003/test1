package defpackage;

import defpackage.zy0;

/* loaded from: classes.dex */
public abstract class ff {
    public static final zy0.a a = zy0.a.a("ef");
    public static final zy0.a b = zy0.a.a("ty", "v");

    public static ef a(zy0 zy0Var, w41 w41Var) {
        zy0Var.d();
        ef efVar = null;
        while (true) {
            boolean z = false;
            while (zy0Var.h()) {
                int iR = zy0Var.r(b);
                if (iR != 0) {
                    if (iR != 1) {
                        zy0Var.s();
                        zy0Var.t();
                    } else if (z) {
                        efVar = new ef(i5.e(zy0Var, w41Var));
                    } else {
                        zy0Var.t();
                    }
                } else if (zy0Var.l() == 0) {
                    z = true;
                }
            }
            zy0Var.f();
            return efVar;
        }
    }

    public static ef b(zy0 zy0Var, w41 w41Var) {
        ef efVar = null;
        while (zy0Var.h()) {
            if (zy0Var.r(a) != 0) {
                zy0Var.s();
                zy0Var.t();
            } else {
                zy0Var.b();
                while (zy0Var.h()) {
                    ef efVarA = a(zy0Var, w41Var);
                    if (efVarA != null) {
                        efVar = efVarA;
                    }
                }
                zy0Var.e();
            }
        }
        return efVar;
    }
}
