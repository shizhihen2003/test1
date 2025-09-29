package defpackage;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import cn.leancloud.cache.PersistenceUtil;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public abstract class qx2 {
    public static int a = 1000;
    public static boolean b = false;
    public static WeakReference c = null;
    public static int d = 20;
    public static int e = 10;
    public static int f;

    public static class a extends my2 {
        public int b;
        public Context c;
        public px2 d;

        public a(Context context, int i) {
            this.c = context;
            this.b = i;
        }

        @Override // defpackage.my2
        public final void a() {
            int i = this.b;
            if (i == 1) {
                try {
                    synchronized (qx2.class) {
                        try {
                            String string = Long.toString(System.currentTimeMillis());
                            nx2 nx2VarA = tx2.a(qx2.c);
                            tx2.e(this.c, nx2VarA, kw2.f, qx2.a, PersistenceUtil.MAX_FILE_BUF_SIZE, "6");
                            if (nx2VarA.e == null) {
                                nx2VarA.e = new ww2(new yw2(new zw2(new yw2())));
                            }
                            ox2.c(string, this.d.b(), nx2VarA);
                        } finally {
                        }
                    }
                    return;
                } catch (Throwable th) {
                    mw2.o(th, "ofm", "aple");
                    return;
                }
            }
            if (i == 2) {
                try {
                    nx2 nx2VarA2 = tx2.a(qx2.c);
                    tx2.e(this.c, nx2VarA2, kw2.f, qx2.a, PersistenceUtil.MAX_FILE_BUF_SIZE, "6");
                    nx2VarA2.h = 14400000;
                    if (nx2VarA2.g == null) {
                        nx2VarA2.g = new xx2(new wx2(this.c, new by2(), new ww2(new yw2(new zw2())), new String(vv2.c()), yu2.j(this.c), bv2.O(), bv2.H(), bv2.E(this.c), bv2.n(), Build.MANUFACTURER, Build.DEVICE, bv2.S(), yu2.f(this.c), Build.MODEL, yu2.h(this.c), yu2.e(this.c), bv2.C(this.c), bv2.o(this.c), String.valueOf(Build.VERSION.SDK_INT), rv2.a(this.c).b()));
                    }
                    if (TextUtils.isEmpty(nx2VarA2.i)) {
                        nx2VarA2.i = "fKey";
                    }
                    Context context = this.c;
                    nx2VarA2.f = new fy2(context, nx2VarA2.h, nx2VarA2.i, new dy2(context, qx2.b, qx2.e * 1024, qx2.d * 1024, "offLocKey", qx2.f * 1024));
                    ox2.a(nx2VarA2);
                } catch (Throwable th2) {
                    mw2.o(th2, "ofm", "uold");
                }
            }
        }

        public a(Context context, px2 px2Var) {
            this(context, 1);
            this.d = px2Var;
        }
    }

    public static synchronized void b(int i, boolean z, int i2, int i3) {
        try {
            a = i;
            b = z;
            if (i2 < 10 || i2 > 100) {
                i2 = 20;
            }
            d = i2;
            if (i2 / 5 > e) {
                e = i2 / 5;
            }
            f = i3;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void c(Context context) {
        ly2.f().d(new a(context, 2));
    }

    public static synchronized void d(px2 px2Var, Context context) {
        ly2.f().d(new a(context, px2Var));
    }
}
