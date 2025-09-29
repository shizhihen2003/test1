package defpackage;

import android.text.TextUtils;
import java.lang.Thread;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class iy2 implements ThreadFactory {
    public static final int n;
    public static final int p;
    public static final int q;
    public final AtomicLong a;
    public final ThreadFactory b;
    public final Thread.UncaughtExceptionHandler c;
    public final String d;
    public final Integer e;
    public final Boolean f;
    public final int g;
    public final int i;
    public final BlockingQueue j;
    public final int m;

    public class a implements Runnable {
        public final /* synthetic */ Runnable a;

        public a(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.a.run();
            } catch (Throwable unused) {
            }
        }
    }

    public static class b {
        public ThreadFactory a;
        public Thread.UncaughtExceptionHandler b;
        public String c;
        public Integer d;
        public Boolean e;
        public int f = iy2.p;
        public int g = iy2.q;
        public int h = 30;
        public BlockingQueue i;

        public final b a(String str) {
            this.c = str;
            return this;
        }

        public final iy2 b() {
            iy2 iy2Var = new iy2(this, (byte) 0);
            e();
            return iy2Var;
        }

        public final void e() {
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        n = iAvailableProcessors;
        p = Math.max(2, Math.min(iAvailableProcessors - 1, 4));
        q = (iAvailableProcessors * 2) + 1;
    }

    public /* synthetic */ iy2(b bVar, byte b2) {
        this(bVar);
    }

    public final int a() {
        return this.g;
    }

    public final int b() {
        return this.i;
    }

    public final BlockingQueue c() {
        return this.j;
    }

    public final int d() {
        return this.m;
    }

    public final ThreadFactory g() {
        return this.b;
    }

    public final String h() {
        return this.d;
    }

    public final Boolean i() {
        return this.f;
    }

    public final Integer j() {
        return this.e;
    }

    public final Thread.UncaughtExceptionHandler k() {
        return this.c;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        new a(runnable);
        Thread threadNewThread = g().newThread(runnable);
        if (h() != null) {
            threadNewThread.setName(String.format(h() + "-%d", Long.valueOf(this.a.incrementAndGet())));
        }
        if (k() != null) {
            threadNewThread.setUncaughtExceptionHandler(k());
        }
        if (j() != null) {
            threadNewThread.setPriority(j().intValue());
        }
        if (i() != null) {
            threadNewThread.setDaemon(i().booleanValue());
        }
        return threadNewThread;
    }

    public iy2(b bVar) {
        if (bVar.a == null) {
            this.b = Executors.defaultThreadFactory();
        } else {
            this.b = bVar.a;
        }
        int i = bVar.f;
        this.g = i;
        int i2 = q;
        this.i = i2;
        if (i2 < i) {
            throw new NullPointerException("maxPoolSize must > corePoolSize!");
        }
        this.m = bVar.h;
        if (bVar.i == null) {
            this.j = new LinkedBlockingQueue(256);
        } else {
            this.j = bVar.i;
        }
        if (TextUtils.isEmpty(bVar.c)) {
            this.d = "amap-threadpool";
        } else {
            this.d = bVar.c;
        }
        this.e = bVar.d;
        this.f = bVar.e;
        this.c = bVar.b;
        this.a = new AtomicLong();
    }
}
