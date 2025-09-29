package defpackage;

import android.app.Application;

/* loaded from: classes2.dex */
public abstract class af2 {
    public static Application a;
    public static yn0 b;
    public static zn0 c;
    public static xn0 d;
    public static Boolean e;

    public static void a(Application application) {
        c(application, c);
    }

    public static void b(Application application, yn0 yn0Var, zn0 zn0Var) {
        a = application;
        if (yn0Var == null) {
            yn0Var = new xe2();
        }
        e(yn0Var);
        if (zn0Var == null) {
            zn0Var = new le();
        }
        f(zn0Var);
    }

    public static void c(Application application, zn0 zn0Var) {
        b(application, null, zn0Var);
    }

    public static boolean d() {
        if (e == null) {
            e = Boolean.valueOf((a.getApplicationInfo().flags & 2) != 0);
        }
        return e.booleanValue();
    }

    public static void e(yn0 yn0Var) {
        b = yn0Var;
        yn0Var.b(a);
    }

    public static void f(zn0 zn0Var) {
        c = zn0Var;
        b.a(zn0Var);
    }

    public static void g(CharSequence charSequence) {
        h(charSequence, 0L);
    }

    public static void h(CharSequence charSequence, long j) {
        if (charSequence == null || charSequence.length() == 0) {
            return;
        }
        if (d == null) {
            d = new we2();
        }
        if (d.a(charSequence)) {
            return;
        }
        b.c(charSequence, j);
    }

    public static void i(Object obj) {
        j(obj, 0L);
    }

    public static void j(Object obj, long j) {
        h(obj != null ? obj.toString() : "null", j);
    }
}
