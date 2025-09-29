package defpackage;

import defpackage.my2;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes.dex */
public abstract class ny2 {
    public ThreadPoolExecutor a;
    public ConcurrentHashMap b = new ConcurrentHashMap();
    public my2.a c = new a();

    public class a implements my2.a {
        public a() {
        }

        @Override // my2.a
        public final void a(my2 my2Var) {
            ny2.this.a(my2Var);
        }
    }

    public final synchronized void a(my2 my2Var) {
        try {
            this.b.remove(my2Var);
        } catch (Throwable th) {
            mw2.o(th, "TPool", "removeQueue");
            th.printStackTrace();
        }
    }

    public final synchronized void b(my2 my2Var, Future future) {
        try {
            this.b.put(my2Var, future);
        } catch (Throwable th) {
            mw2.o(th, "TPool", "addQueue");
            th.printStackTrace();
        }
    }

    public final Executor c() {
        return this.a;
    }

    public final void d(my2 my2Var) {
        ThreadPoolExecutor threadPoolExecutor;
        if (e(my2Var) || (threadPoolExecutor = this.a) == null || threadPoolExecutor.isShutdown()) {
            return;
        }
        my2Var.a = this.c;
        try {
            Future<?> futureSubmit = this.a.submit(my2Var);
            if (futureSubmit == null) {
                return;
            }
            b(my2Var, futureSubmit);
        } catch (RejectedExecutionException e) {
            mw2.o(e, "TPool", "addTask");
        }
    }

    public final synchronized boolean e(my2 my2Var) {
        boolean zContainsKey;
        try {
            zContainsKey = this.b.containsKey(my2Var);
        } catch (Throwable th) {
            mw2.o(th, "TPool", "contain");
            th.printStackTrace();
            zContainsKey = false;
        }
        return zContainsKey;
    }
}
