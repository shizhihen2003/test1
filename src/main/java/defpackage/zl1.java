package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.lang.Thread;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public abstract class zl1 {
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static final Map b = new HashMap();
    public static final Map c = new ConcurrentHashMap();
    public static final int d = Runtime.getRuntime().availableProcessors();
    public static final Timer e = new Timer();
    public static Executor f;

    public class a extends TimerTask {
        public final /* synthetic */ ExecutorService a;
        public final /* synthetic */ f b;

        public a(ExecutorService executorService, f fVar) {
            this.a = executorService;
            this.b = fVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.a.execute(this.b);
        }
    }

    public class b extends TimerTask {
        public final /* synthetic */ ExecutorService a;
        public final /* synthetic */ f b;

        public b(ExecutorService executorService, f fVar) {
            this.a = executorService;
            this.b = fVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.a.execute(this.b);
        }
    }

    public class c implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            zl1.n(runnable);
        }
    }

    public static final class d extends LinkedBlockingQueue {
        public volatile g a;
        public int b;

        public d() {
            this.b = Integer.MAX_VALUE;
        }

        @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean offer(Runnable runnable) {
            if (this.b > size() || this.a == null || this.a.getPoolSize() >= this.a.getMaximumPoolSize()) {
                return super.offer(runnable);
            }
            return false;
        }

        public d(boolean z) {
            this.b = Integer.MAX_VALUE;
            if (z) {
                this.b = 0;
            }
        }
    }

    public static abstract class e extends f {
        @Override // zl1.f
        public void f() {
            StringBuilder sb = new StringBuilder();
            sb.append("onCancel: ");
            sb.append(Thread.currentThread());
        }

        @Override // zl1.f
        public void h(Throwable th) {
        }
    }

    public static abstract class f implements Runnable {
        public final AtomicInteger a = new AtomicInteger(0);
        public volatile boolean b;
        public volatile Thread c;
        public Timer d;
        public Executor e;

        public class a implements Runnable {
            public final /* synthetic */ Object a;

            public a(Object obj) {
                this.a = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                f.this.i(this.a);
            }
        }

        public class b implements Runnable {
            public final /* synthetic */ Object a;

            public b(Object obj) {
                this.a = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                f.this.i(this.a);
                f.this.g();
            }
        }

        public class c implements Runnable {
            public final /* synthetic */ Throwable a;

            public c(Throwable th) {
                this.a = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                f.this.h(this.a);
                f.this.g();
            }
        }

        public class d implements Runnable {
            public d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f.this.f();
                f.this.g();
            }
        }

        public void b() {
            c(true);
        }

        public void c(boolean z) {
            synchronized (this.a) {
                try {
                    if (this.a.get() > 1) {
                        return;
                    }
                    this.a.set(4);
                    if (z && this.c != null) {
                        this.c.interrupt();
                    }
                    e().execute(new d());
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public abstract Object d();

        public final Executor e() {
            Executor executor = this.e;
            return executor == null ? zl1.i() : executor;
        }

        public abstract void f();

        public void g() {
            zl1.c.remove(this);
            Timer timer = this.d;
            if (timer != null) {
                timer.cancel();
                this.d = null;
            }
        }

        public abstract void h(Throwable th);

        public abstract void i(Object obj);

        public final void j(boolean z) {
            this.b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.b) {
                if (this.c == null) {
                    if (!this.a.compareAndSet(0, 1)) {
                        return;
                    } else {
                        this.c = Thread.currentThread();
                    }
                } else if (this.a.get() != 1) {
                    return;
                }
            } else if (!this.a.compareAndSet(0, 1)) {
                return;
            } else {
                this.c = Thread.currentThread();
            }
            try {
                Object objD = d();
                if (this.b) {
                    if (this.a.get() != 1) {
                        return;
                    }
                    e().execute(new a(objD));
                } else if (this.a.compareAndSet(1, 3)) {
                    e().execute(new b(objD));
                }
            } catch (InterruptedException unused) {
                this.a.compareAndSet(4, 5);
            } catch (Throwable th) {
                if (this.a.compareAndSet(1, 2)) {
                    e().execute(new c(th));
                }
            }
        }
    }

    public static final class g extends ThreadPoolExecutor {
        public final AtomicInteger a;
        public d b;

        public g(int i, int i2, long j, TimeUnit timeUnit, d dVar, ThreadFactory threadFactory) {
            super(i, i2, j, timeUnit, dVar, threadFactory);
            this.a = new AtomicInteger();
            dVar.a = this;
            this.b = dVar;
        }

        public static ExecutorService b(int i, int i2) {
            if (i == -8) {
                return new g(zl1.d + 1, (zl1.d * 2) + 1, 30L, TimeUnit.SECONDS, new d(true), new h("cpu", i2));
            }
            if (i == -4) {
                return new g((zl1.d * 2) + 1, (zl1.d * 2) + 1, 30L, TimeUnit.SECONDS, new d(), new h("io", i2));
            }
            if (i == -2) {
                return new g(0, 128, 60L, TimeUnit.SECONDS, new d(true), new h("cached", i2));
            }
            if (i == -1) {
                return new g(1, 1, 0L, TimeUnit.MILLISECONDS, new d(), new h("single", i2));
            }
            return new g(i, i, 0L, TimeUnit.MILLISECONDS, new d(), new h("fixed(" + i + ")", i2));
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public void afterExecute(Runnable runnable, Throwable th) {
            this.a.decrementAndGet();
            super.afterExecute(runnable, th);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (isShutdown()) {
                return;
            }
            this.a.incrementAndGet();
            try {
                super.execute(runnable);
            } catch (RejectedExecutionException unused) {
                this.b.offer(runnable);
            } catch (Throwable unused2) {
                this.a.decrementAndGet();
            }
        }
    }

    public static final class h extends AtomicLong implements ThreadFactory {
        public static final AtomicInteger d = new AtomicInteger(1);
        private static final long serialVersionUID = -9209200509960368598L;
        public final String a;
        public final int b;
        public final boolean c;

        public class a extends Thread {
            public a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    super.run();
                } catch (Throwable unused) {
                }
            }
        }

        public class b implements Thread.UncaughtExceptionHandler {
            public b() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                System.out.println(th);
            }
        }

        public h(String str, int i) {
            this(str, i, false);
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            a aVar = new a(runnable, this.a + getAndIncrement());
            aVar.setDaemon(this.c);
            aVar.setUncaughtExceptionHandler(new b());
            aVar.setPriority(this.b);
            return aVar;
        }

        public h(String str, int i, boolean z) {
            this.a = str + "-pool-" + d.getAndIncrement() + "-thread-";
            this.b = i;
            this.c = z;
        }
    }

    public static void d(f fVar) {
        if (fVar == null) {
            return;
        }
        fVar.b();
    }

    public static void e(ExecutorService executorService) {
        if (executorService instanceof g) {
            for (Map.Entry entry : c.entrySet()) {
                if (entry.getValue() == executorService) {
                    d((f) entry.getKey());
                }
            }
        }
    }

    public static void f(ExecutorService executorService, f fVar) {
        g(executorService, fVar, 0L, 0L, null);
    }

    public static void g(ExecutorService executorService, f fVar, long j, long j2, TimeUnit timeUnit) {
        Map map = c;
        synchronized (map) {
            try {
                if (map.get(fVar) != null) {
                    return;
                }
                map.put(fVar, executorService);
                if (j2 != 0) {
                    fVar.j(true);
                    e.scheduleAtFixedRate(new b(executorService, fVar), timeUnit.toMillis(j), timeUnit.toMillis(j2));
                } else if (j == 0) {
                    executorService.execute(fVar);
                } else {
                    e.schedule(new a(executorService, fVar), timeUnit.toMillis(j));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void h(f fVar) {
        f(k(-4), fVar);
    }

    public static Executor i() {
        if (f == null) {
            f = new c();
        }
        return f;
    }

    public static ExecutorService j() {
        return k(-4);
    }

    public static ExecutorService k(int i) {
        return l(i, 5);
    }

    public static ExecutorService l(int i, int i2) {
        ExecutorService executorServiceB;
        Map map = b;
        synchronized (map) {
            try {
                Map map2 = (Map) map.get(Integer.valueOf(i));
                if (map2 == null) {
                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                    executorServiceB = g.b(i, i2);
                    concurrentHashMap.put(Integer.valueOf(i2), executorServiceB);
                    map.put(Integer.valueOf(i), concurrentHashMap);
                } else {
                    executorServiceB = (ExecutorService) map2.get(Integer.valueOf(i2));
                    if (executorServiceB == null) {
                        executorServiceB = g.b(i, i2);
                        map2.put(Integer.valueOf(i2), executorServiceB);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return executorServiceB;
    }

    public static boolean m() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static void n(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            a.post(runnable);
        }
    }
}
