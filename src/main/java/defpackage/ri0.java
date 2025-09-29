package defpackage;

import androidx.arch.core.util.Function;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.kr0;
import defpackage.nh;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;

/* loaded from: classes.dex */
public abstract class ri0 {
    public static final Function a = new b();

    public class a implements u9 {
        public final /* synthetic */ Function a;

        public a(Function function) {
            this.a = function;
        }

        @Override // defpackage.u9
        public ListenableFuture apply(Object obj) {
            return ri0.h(this.a.apply(obj));
        }
    }

    public class b implements Function {
        @Override // androidx.arch.core.util.Function
        public Object apply(Object obj) {
            return obj;
        }
    }

    public class c implements ni0 {
        public final /* synthetic */ nh.a a;
        public final /* synthetic */ Function b;

        public c(nh.a aVar, Function function) {
            this.a = aVar;
            this.b = function;
        }

        @Override // defpackage.ni0
        public void onFailure(Throwable th) {
            this.a.f(th);
        }

        @Override // defpackage.ni0
        public void onSuccess(Object obj) {
            try {
                this.a.c(this.b.apply(obj));
            } catch (Throwable th) {
                this.a.f(th);
            }
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ ListenableFuture a;

        public d(ListenableFuture listenableFuture) {
            this.a = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.cancel(true);
        }
    }

    public static final class e implements Runnable {
        public final Future a;
        public final ni0 b;

        public e(Future future, ni0 ni0Var) {
            this.a = future;
            this.b = ni0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.b.onSuccess(ri0.d(this.a));
            } catch (Error e) {
                e = e;
                this.b.onFailure(e);
            } catch (RuntimeException e2) {
                e = e2;
                this.b.onFailure(e);
            } catch (ExecutionException e3) {
                Throwable cause = e3.getCause();
                if (cause == null) {
                    this.b.onFailure(e3);
                } else {
                    this.b.onFailure(cause);
                }
            }
        }

        public String toString() {
            return e.class.getSimpleName() + "," + this.b;
        }
    }

    public static void b(ListenableFuture listenableFuture, ni0 ni0Var, Executor executor) {
        rn1.g(ni0Var);
        listenableFuture.addListener(new e(listenableFuture, ni0Var), executor);
    }

    public static ListenableFuture c(Collection collection) {
        return new k21(new ArrayList(collection), true, go.a());
    }

    public static Object d(Future future) {
        rn1.j(future.isDone(), "Future was expected to be done, " + future);
        return e(future);
    }

    public static Object e(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static ListenableFuture f(Throwable th) {
        return new kr0.a(th);
    }

    public static ScheduledFuture g(Throwable th) {
        return new kr0.b(th);
    }

    public static ListenableFuture h(Object obj) {
        return obj == null ? kr0.a() : new kr0.c(obj);
    }

    public static /* synthetic */ Object i(ListenableFuture listenableFuture, nh.a aVar) {
        m(false, listenableFuture, a, aVar, go.a());
        return "nonCancellationPropagating[" + listenableFuture + "]";
    }

    public static ListenableFuture j(final ListenableFuture listenableFuture) {
        rn1.g(listenableFuture);
        return listenableFuture.isDone() ? listenableFuture : nh.a(new nh.c() { // from class: qi0
            @Override // nh.c
            public final Object a(nh.a aVar) {
                return ri0.i(listenableFuture, aVar);
            }
        });
    }

    public static void k(ListenableFuture listenableFuture, nh.a aVar) {
        l(listenableFuture, a, aVar, go.a());
    }

    public static void l(ListenableFuture listenableFuture, Function function, nh.a aVar, Executor executor) {
        m(true, listenableFuture, function, aVar, executor);
    }

    public static void m(boolean z, ListenableFuture listenableFuture, Function function, nh.a aVar, Executor executor) {
        rn1.g(listenableFuture);
        rn1.g(function);
        rn1.g(aVar);
        rn1.g(executor);
        b(listenableFuture, new c(aVar, function), executor);
        if (z) {
            aVar.a(new d(listenableFuture), go.a());
        }
    }

    public static ListenableFuture n(Collection collection) {
        return new k21(new ArrayList(collection), false, go.a());
    }

    public static ListenableFuture o(ListenableFuture listenableFuture, Function function, Executor executor) {
        rn1.g(function);
        return p(listenableFuture, new a(function), executor);
    }

    public static ListenableFuture p(ListenableFuture listenableFuture, u9 u9Var, Executor executor) {
        tq tqVar = new tq(u9Var, listenableFuture);
        listenableFuture.addListener(tqVar, executor);
        return tqVar;
    }
}
