package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class i5 {
    public static List a(zy0 zy0Var, float f, w41 w41Var, mk2 mk2Var) {
        return k01.a(zy0Var, w41Var, f, mk2Var, false);
    }

    public static List b(zy0 zy0Var, w41 w41Var, mk2 mk2Var) {
        return k01.a(zy0Var, w41Var, 1.0f, mk2Var, false);
    }

    public static s4 c(zy0 zy0Var, w41 w41Var) {
        return new s4(b(zy0Var, w41Var, xt.a));
    }

    public static c5 d(zy0 zy0Var, w41 w41Var) {
        return new c5(a(zy0Var, gk2.e(), w41Var, f50.a));
    }

    public static t4 e(zy0 zy0Var, w41 w41Var) {
        return f(zy0Var, w41Var, true);
    }

    public static t4 f(zy0 zy0Var, w41 w41Var, boolean z) {
        return new t4(a(zy0Var, z ? gk2.e() : 1.0f, w41Var, we0.a));
    }

    public static u4 g(zy0 zy0Var, w41 w41Var, int i) {
        return new u4(b(zy0Var, w41Var, new ck0(i)));
    }

    public static v4 h(zy0 zy0Var, w41 w41Var) {
        return new v4(b(zy0Var, w41Var, ot0.a));
    }

    public static y4 i(zy0 zy0Var, w41 w41Var) {
        return new y4(k01.a(zy0Var, w41Var, gk2.e(), pm1.a, true));
    }

    public static z4 j(zy0 zy0Var, w41 w41Var) {
        return new z4(b(zy0Var, w41Var, zz1.a));
    }

    public static a5 k(zy0 zy0Var, w41 w41Var) {
        return new a5(a(zy0Var, gk2.e(), w41Var, c32.a));
    }
}
