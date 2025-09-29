package defpackage;

import android.graphics.PointF;
import com.facebook.common.callercontext.ContextChain;
import defpackage.zy0;

/* loaded from: classes.dex */
public abstract class g5 {
    public static final zy0.a a = zy0.a.a("a", ContextChain.TAG_PRODUCT, "s", "rz", "r", "o", "so", "eo", "sk", "sa");
    public static final zy0.a b = zy0.a.a("k");

    public static boolean a(w4 w4Var) {
        return w4Var == null || (w4Var.c() && ((PointF) ((h01) w4Var.b().get(0)).b).equals(0.0f, 0.0f));
    }

    public static boolean b(h5 h5Var) {
        return h5Var == null || (!(h5Var instanceof b5) && h5Var.c() && ((PointF) ((h01) h5Var.b().get(0)).b).equals(0.0f, 0.0f));
    }

    public static boolean c(t4 t4Var) {
        return t4Var == null || (t4Var.c() && ((Float) ((h01) t4Var.b().get(0)).b).floatValue() == 0.0f);
    }

    public static boolean d(z4 z4Var) {
        return z4Var == null || (z4Var.c() && ((yz1) ((h01) z4Var.b().get(0)).b).a(1.0f, 1.0f));
    }

    public static boolean e(t4 t4Var) {
        return t4Var == null || (t4Var.c() && ((Float) ((h01) t4Var.b().get(0)).b).floatValue() == 0.0f);
    }

    public static boolean f(t4 t4Var) {
        return t4Var == null || (t4Var.c() && ((Float) ((h01) t4Var.b().get(0)).b).floatValue() == 0.0f);
    }

    public static f5 g(zy0 zy0Var, w41 w41Var) {
        boolean z;
        boolean z2 = false;
        boolean z3 = zy0Var.p() == zy0.b.BEGIN_OBJECT;
        if (z3) {
            zy0Var.d();
        }
        t4 t4Var = null;
        w4 w4VarA = null;
        h5 h5VarB = null;
        z4 z4VarJ = null;
        t4 t4VarF = null;
        t4 t4VarF2 = null;
        v4 v4VarH = null;
        t4 t4VarF3 = null;
        t4 t4VarF4 = null;
        while (zy0Var.h()) {
            switch (zy0Var.r(a)) {
                case 0:
                    boolean z4 = z2;
                    zy0Var.d();
                    while (zy0Var.h()) {
                        if (zy0Var.r(b) != 0) {
                            zy0Var.s();
                            zy0Var.t();
                        } else {
                            w4VarA = x4.a(zy0Var, w41Var);
                        }
                    }
                    zy0Var.f();
                    z2 = z4;
                    continue;
                case 1:
                    h5VarB = x4.b(zy0Var, w41Var);
                    continue;
                case 2:
                    z4VarJ = i5.j(zy0Var, w41Var);
                    continue;
                case 3:
                    w41Var.a("Lottie doesn't support 3D layers.");
                    break;
                case 4:
                    break;
                case 5:
                    v4VarH = i5.h(zy0Var, w41Var);
                    continue;
                case 6:
                    t4VarF3 = i5.f(zy0Var, w41Var, z2);
                    continue;
                case 7:
                    t4VarF4 = i5.f(zy0Var, w41Var, z2);
                    continue;
                case 8:
                    t4VarF = i5.f(zy0Var, w41Var, z2);
                    continue;
                case 9:
                    t4VarF2 = i5.f(zy0Var, w41Var, z2);
                    continue;
                default:
                    zy0Var.s();
                    zy0Var.t();
                    continue;
            }
            t4 t4VarF5 = i5.f(zy0Var, w41Var, z2);
            if (t4VarF5.b().isEmpty()) {
                t4VarF5.b().add(new h01(w41Var, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(w41Var.f())));
            } else {
                if (((h01) t4VarF5.b().get(0)).b == null) {
                    z = false;
                    t4VarF5.b().set(0, new h01(w41Var, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(w41Var.f())));
                }
                z2 = z;
                t4Var = t4VarF5;
            }
            z = false;
            z2 = z;
            t4Var = t4VarF5;
        }
        if (z3) {
            zy0Var.f();
        }
        w4 w4Var = a(w4VarA) ? null : w4VarA;
        h5 h5Var = b(h5VarB) ? null : h5VarB;
        t4 t4Var2 = c(t4Var) ? null : t4Var;
        if (d(z4VarJ)) {
            z4VarJ = null;
        }
        return new f5(w4Var, h5Var, z4VarJ, t4Var2, v4VarH, t4VarF3, t4VarF4, f(t4VarF) ? null : t4VarF, e(t4VarF2) ? null : t4VarF2);
    }
}
