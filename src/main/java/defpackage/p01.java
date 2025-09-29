package defpackage;

import android.content.Context;
import java.io.File;

/* loaded from: classes.dex */
public abstract class p01 {
    public static boolean a = false;
    public static boolean b = false;
    public static boolean c = true;
    public static boolean d = true;
    public static e61 e;
    public static d61 f;
    public static volatile od1 g;
    public static volatile nd1 h;
    public static ThreadLocal i;

    public static void b(String str) {
        if (b) {
            e().a(str);
        }
    }

    public static float c(String str) {
        if (b) {
            return e().b(str);
        }
        return 0.0f;
    }

    public static boolean d() {
        return d;
    }

    public static k61 e() {
        k61 k61Var = (k61) i.get();
        if (k61Var != null) {
            return k61Var;
        }
        k61 k61Var2 = new k61();
        i.set(k61Var2);
        return k61Var2;
    }

    public static /* synthetic */ File f(Context context) {
        return new File(context.getCacheDir(), "lottie_network_cache");
    }

    public static nd1 g(Context context) {
        if (!c) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        nd1 nd1Var = h;
        if (nd1Var == null) {
            synchronized (nd1.class) {
                try {
                    nd1Var = h;
                    if (nd1Var == null) {
                        d61 d61Var = f;
                        if (d61Var == null) {
                            d61Var = new d61() { // from class: o01
                                @Override // defpackage.d61
                                public final File a() {
                                    return p01.f(applicationContext);
                                }
                            };
                        }
                        nd1Var = new nd1(d61Var);
                        h = nd1Var;
                    }
                } finally {
                }
            }
        }
        return nd1Var;
    }

    public static od1 h(Context context) {
        od1 od1Var = g;
        if (od1Var == null) {
            synchronized (od1.class) {
                try {
                    od1Var = g;
                    if (od1Var == null) {
                        nd1 nd1VarG = g(context);
                        e61 t00Var = e;
                        if (t00Var == null) {
                            t00Var = new t00();
                        }
                        od1Var = new od1(nd1VarG, t00Var);
                        g = od1Var;
                    }
                } finally {
                }
            }
        }
        return od1Var;
    }
}
