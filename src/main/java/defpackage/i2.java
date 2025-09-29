package defpackage;

import android.os.Process;
import defpackage.h90;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public final class i2 {
    public final boolean a;
    public final Executor b;
    public final Map c;
    public final ReferenceQueue d;
    public h90.a e;
    public volatile boolean f;

    public class a implements ThreadFactory {

        /* renamed from: i2$a$a, reason: collision with other inner class name */
        public class RunnableC0102a implements Runnable {
            public final /* synthetic */ Runnable a;

            public RunnableC0102a(Runnable runnable) {
                this.a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() throws SecurityException, IllegalArgumentException {
                Process.setThreadPriority(10);
                this.a.run();
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC0102a(runnable), "glide-active-resources");
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i2.this.b();
        }
    }

    public static final class c extends WeakReference {
        public final oz0 a;
        public final boolean b;
        public px1 c;

        public c(oz0 oz0Var, h90 h90Var, ReferenceQueue referenceQueue, boolean z) {
            super(h90Var, referenceQueue);
            this.a = (oz0) qn1.d(oz0Var);
            this.c = (h90Var.d() && z) ? (px1) qn1.d(h90Var.c()) : null;
            this.b = h90Var.d();
        }

        public void a() {
            this.c = null;
            clear();
        }
    }

    public i2(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new a()));
    }

    public synchronized void a(oz0 oz0Var, h90 h90Var) {
        c cVar = (c) this.c.put(oz0Var, new c(oz0Var, h90Var, this.d, this.a));
        if (cVar != null) {
            cVar.a();
        }
    }

    public void b() {
        while (!this.f) {
            try {
                c((c) this.d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void c(c cVar) {
        px1 px1Var;
        synchronized (this) {
            this.c.remove(cVar.a);
            if (cVar.b && (px1Var = cVar.c) != null) {
                this.e.a(cVar.a, new h90(px1Var, true, false, cVar.a, this.e));
            }
        }
    }

    public synchronized void d(oz0 oz0Var) {
        c cVar = (c) this.c.remove(oz0Var);
        if (cVar != null) {
            cVar.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized h90 e(oz0 oz0Var) {
        c cVar = (c) this.c.get(oz0Var);
        if (cVar == null) {
            return null;
        }
        h90 h90Var = (h90) cVar.get();
        if (h90Var == null) {
            c(cVar);
        }
        return h90Var;
    }

    public void f(h90.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.e = aVar;
            }
        }
    }

    public i2(boolean z, Executor executor) {
        this.c = new HashMap();
        this.d = new ReferenceQueue();
        this.a = z;
        this.b = executor;
        executor.execute(new b());
    }
}
