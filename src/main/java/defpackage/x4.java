package defpackage;

import defpackage.zy0;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class x4 {
    public static final zy0.a a = zy0.a.a("k", "x", "y");

    public static w4 a(zy0 zy0Var, w41 w41Var) {
        ArrayList arrayList = new ArrayList();
        if (zy0Var.p() == zy0.b.BEGIN_ARRAY) {
            zy0Var.b();
            while (zy0Var.h()) {
                arrayList.add(fk1.a(zy0Var, w41Var));
            }
            zy0Var.e();
            k01.b(arrayList);
        } else {
            arrayList.add(new h01(cz0.e(zy0Var, gk2.e())));
        }
        return new w4(arrayList);
    }

    public static h5 b(zy0 zy0Var, w41 w41Var) {
        zy0Var.d();
        w4 w4VarA = null;
        t4 t4VarE = null;
        boolean z = false;
        t4 t4VarE2 = null;
        while (zy0Var.p() != zy0.b.END_OBJECT) {
            int iR = zy0Var.r(a);
            if (iR == 0) {
                w4VarA = a(zy0Var, w41Var);
            } else if (iR != 1) {
                if (iR != 2) {
                    zy0Var.s();
                    zy0Var.t();
                } else if (zy0Var.p() == zy0.b.STRING) {
                    zy0Var.t();
                    z = true;
                } else {
                    t4VarE = i5.e(zy0Var, w41Var);
                }
            } else if (zy0Var.p() == zy0.b.STRING) {
                zy0Var.t();
                z = true;
            } else {
                t4VarE2 = i5.e(zy0Var, w41Var);
            }
        }
        zy0Var.f();
        if (z) {
            w41Var.a("Lottie doesn't support expressions.");
        }
        return w4VarA != null ? w4VarA : new b5(t4VarE2, t4VarE);
    }
}
