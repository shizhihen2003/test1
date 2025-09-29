package defpackage;

import kotlin.jvm.internal.FunctionBase;

/* loaded from: classes2.dex */
public abstract class vv1 {
    public static final wv1 a;
    public static final fz0[] b;

    static {
        wv1 wv1Var = null;
        try {
            wv1Var = (wv1) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (wv1Var == null) {
            wv1Var = new wv1();
        }
        a = wv1Var;
        b = new fz0[0];
    }

    public static iz0 a(li0 li0Var) {
        return a.a(li0Var);
    }

    public static fz0 b(Class cls) {
        return a.b(cls);
    }

    public static hz0 c(Class cls) {
        return a.c(cls, "");
    }

    public static mz0 d(vq1 vq1Var) {
        return a.d(vq1Var);
    }

    public static String e(u01 u01Var) {
        return a.e(u01Var);
    }

    public static String f(FunctionBase functionBase) {
        return a.f(functionBase);
    }
}
