package defpackage;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class gf {
    public static final gf d = new gf();
    public final ExecutorService a;
    public final ScheduledExecutorService b;
    public final Executor c;

    public static class b implements Executor {
        public ThreadLocal a;

        public b() {
            this.a = new ThreadLocal();
        }

        public final int a() {
            Integer num = (Integer) this.a.get();
            if (num == null) {
                num = 0;
            }
            int iIntValue = num.intValue() - 1;
            if (iIntValue == 0) {
                this.a.remove();
            } else {
                this.a.set(Integer.valueOf(iIntValue));
            }
            return iIntValue;
        }

        public final int b() {
            Integer num = (Integer) this.a.get();
            if (num == null) {
                num = 0;
            }
            int iIntValue = num.intValue() + 1;
            this.a.set(Integer.valueOf(iIntValue));
            return iIntValue;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                if (b() <= 15) {
                    runnable.run();
                } else {
                    gf.a().execute(runnable);
                }
                a();
            } catch (Throwable th) {
                a();
                throw th;
            }
        }
    }

    public gf() {
        this.a = !c() ? Executors.newCachedThreadPool() : f4.b();
        this.b = Executors.newSingleThreadScheduledExecutor();
        this.c = new b();
    }

    public static ExecutorService a() {
        return d.a;
    }

    public static Executor b() {
        return d.c;
    }

    public static boolean c() {
        String property = System.getProperty("java.runtime.name");
        if (property == null) {
            return false;
        }
        return property.toLowerCase(Locale.US).contains("android");
    }
}
