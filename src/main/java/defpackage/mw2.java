package defpackage;

import android.content.Context;
import android.os.Looper;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class mw2 extends hw2 implements Thread.UncaughtExceptionHandler {
    public static ExecutorService e;
    public static WeakReference g;
    public Context d;
    public static Set f = Collections.synchronizedSet(new HashSet());
    public static final ThreadFactory h = new b();

    public class a extends my2 {
        public final /* synthetic */ lv2 b;
        public final /* synthetic */ boolean c;

        public a(lv2 lv2Var, boolean z) {
            this.b = lv2Var;
            this.c = z;
        }

        @Override // defpackage.my2
        public final void a() {
            try {
                synchronized (Looper.getMainLooper()) {
                    kw2.e(this.b);
                }
                if (this.c) {
                    nw2.d(mw2.this.d);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public class b implements ThreadFactory {
        public final AtomicInteger a = new AtomicInteger(1);

        public class a extends Thread {
            public a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    super.run();
                } catch (Throwable unused) {
                }
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new a(runnable, "pama#" + this.a.getAndIncrement());
        }
    }

    public mw2(Context context) {
        this.d = context;
        try {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            this.a = defaultUncaughtExceptionHandler;
            if (defaultUncaughtExceptionHandler == null) {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.b = true;
                return;
            }
            String string = defaultUncaughtExceptionHandler.toString();
            if (!string.startsWith("com.amap.apis.utils.core.dynamiccore") && (string.indexOf("com.amap.api") != -1 || string.indexOf("com.loc") != -1)) {
                this.b = false;
            } else {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.b = true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static synchronized mw2 g(Context context, lv2 lv2Var) {
        if (lv2Var == null) {
            throw new xu2("sdk info is null");
        }
        if (lv2Var.a() == null || "".equals(lv2Var.a())) {
            throw new xu2("sdk name is invalid");
        }
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (!f.add(Integer.valueOf(lv2Var.hashCode()))) {
            return (mw2) hw2.c;
        }
        hw2 hw2Var = hw2.c;
        if (hw2Var == null) {
            hw2.c = new mw2(context);
        } else {
            hw2Var.b = false;
        }
        hw2 hw2Var2 = hw2.c;
        hw2Var2.c(lv2Var, hw2Var2.b);
        return (mw2) hw2.c;
    }

    public static void h(lv2 lv2Var, String str, xu2 xu2Var) {
        if (xu2Var != null) {
            j(lv2Var, str, xu2Var.e(), xu2Var.f(), xu2Var.g(), xu2Var.d());
        }
    }

    public static void i(lv2 lv2Var, String str, String str2, String str3, String str4) {
        j(lv2Var, str, str2, str3, "", str4);
    }

    public static void j(lv2 lv2Var, String str, String str2, String str3, String str4, String str5) {
        try {
            if (hw2.c != null) {
                hw2.c.b(lv2Var, "path:" + str + ",type:" + str2 + ",gsid:" + str3 + ",csid:" + str4 + ",code:" + str5, "networkError");
            }
        } catch (Throwable unused) {
        }
    }

    public static synchronized void k() {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        try {
            ExecutorService executorService = e;
            if (executorService != null) {
                executorService.shutdown();
            }
            bx2.e();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            if (hw2.c != null) {
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                hw2 hw2Var = hw2.c;
                if (defaultUncaughtExceptionHandler == hw2Var && (uncaughtExceptionHandler = hw2Var.a) != null) {
                    Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
                }
            }
            hw2.c = null;
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void l(lv2 lv2Var, String str, String str2) {
        try {
            hw2 hw2Var = hw2.c;
            if (hw2Var != null) {
                hw2Var.b(lv2Var, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void n() {
        WeakReference weakReference = g;
        if (weakReference != null && weakReference.get() != null) {
            kw2.c((Context) g.get());
            return;
        }
        hw2 hw2Var = hw2.c;
        if (hw2Var != null) {
            hw2Var.a();
        }
    }

    public static void o(Throwable th, String str, String str2) {
        try {
            hw2 hw2Var = hw2.c;
            if (hw2Var != null) {
                hw2Var.d(th, 1, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static synchronized mw2 p() {
        return (mw2) hw2.c;
    }

    @Override // defpackage.hw2
    public final void a() {
        kw2.c(this.d);
    }

    @Override // defpackage.hw2
    public final void b(lv2 lv2Var, String str, String str2) {
        nw2.h(lv2Var, this.d, str2, str);
    }

    @Override // defpackage.hw2
    public final void c(lv2 lv2Var, boolean z) {
        try {
            ly2.f().d(new a(lv2Var, z));
        } catch (RejectedExecutionException unused) {
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // defpackage.hw2
    public final void d(Throwable th, int i, String str, String str2) {
        nw2.g(this.d, th, i, str, str2);
    }

    public final void m(Throwable th, String str, String str2) {
        if (th == null) {
            return;
        }
        try {
            d(th, 1, str, str2);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        if (th == null) {
            return;
        }
        d(th, 0, null, null);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.a;
        if (uncaughtExceptionHandler != null) {
            try {
                Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
            } catch (Throwable unused) {
            }
            this.a.uncaughtException(thread, th);
        }
    }
}
