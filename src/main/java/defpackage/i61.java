package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* loaded from: classes.dex */
public class i61 {
    public static Executor e = Executors.newCachedThreadPool();
    public final Set a;
    public final Set b;
    public final Handler c;
    public volatile g61 d;

    public class a extends FutureTask {
        public a(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            if (isCancelled()) {
                return;
            }
            try {
                i61.this.k((g61) get());
            } catch (InterruptedException | ExecutionException e) {
                i61.this.k(new g61(e));
            }
        }
    }

    public i61(Callable callable) {
        this(callable, false);
    }

    public synchronized i61 c(b61 b61Var) {
        try {
            g61 g61Var = this.d;
            if (g61Var != null && g61Var.a() != null) {
                b61Var.a(g61Var.a());
            }
            this.b.add(b61Var);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized i61 d(b61 b61Var) {
        try {
            g61 g61Var = this.d;
            if (g61Var != null && g61Var.b() != null) {
                b61Var.a(g61Var.b());
            }
            this.a.add(b61Var);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public final /* synthetic */ void e() {
        g61 g61Var = this.d;
        if (g61Var == null) {
            return;
        }
        if (g61Var.b() != null) {
            h(g61Var.b());
        } else {
            f(g61Var.a());
        }
    }

    public final synchronized void f(Throwable th) {
        ArrayList arrayList = new ArrayList(this.b);
        if (arrayList.isEmpty()) {
            z31.d("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((b61) it.next()).a(th);
        }
    }

    public final void g() {
        this.c.post(new Runnable() { // from class: h61
            @Override // java.lang.Runnable
            public final void run() {
                this.a.e();
            }
        });
    }

    public final synchronized void h(Object obj) {
        Iterator it = new ArrayList(this.a).iterator();
        while (it.hasNext()) {
            ((b61) it.next()).a(obj);
        }
    }

    public synchronized i61 i(b61 b61Var) {
        this.b.remove(b61Var);
        return this;
    }

    public synchronized i61 j(b61 b61Var) {
        this.a.remove(b61Var);
        return this;
    }

    public final void k(g61 g61Var) {
        if (this.d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.d = g61Var;
        g();
    }

    public i61(Callable callable, boolean z) {
        this.a = new LinkedHashSet(1);
        this.b = new LinkedHashSet(1);
        this.c = new Handler(Looper.getMainLooper());
        this.d = null;
        if (!z) {
            e.execute(new a(callable));
            return;
        }
        try {
            k((g61) callable.call());
        } catch (Throwable th) {
            k(new g61(th));
        }
    }
}
