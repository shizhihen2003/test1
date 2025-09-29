package defpackage;

import androidx.arch.core.util.Function;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.nh;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class oi0 implements ListenableFuture {
    public final ListenableFuture a;
    public nh.a b;

    public class a implements nh.c {
        public a() {
        }

        @Override // nh.c
        public Object a(nh.a aVar) {
            rn1.j(oi0.this.b == null, "The result can only set once!");
            oi0.this.b = aVar;
            return "FutureChain[" + oi0.this + "]";
        }
    }

    public oi0(ListenableFuture listenableFuture) {
        this.a = (ListenableFuture) rn1.g(listenableFuture);
    }

    public static oi0 a(ListenableFuture listenableFuture) {
        return listenableFuture instanceof oi0 ? (oi0) listenableFuture : new oi0(listenableFuture);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable runnable, Executor executor) {
        this.a.addListener(runnable, executor);
    }

    public boolean b(Object obj) {
        nh.a aVar = this.b;
        if (aVar != null) {
            return aVar.c(obj);
        }
        return false;
    }

    public boolean c(Throwable th) {
        nh.a aVar = this.b;
        if (aVar != null) {
            return aVar.f(th);
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return this.a.cancel(z);
    }

    public final oi0 d(Function function, Executor executor) {
        return (oi0) ri0.o(this, function, executor);
    }

    public final oi0 e(u9 u9Var, Executor executor) {
        return (oi0) ri0.p(this, u9Var, executor);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.a.get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.a.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.a.isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return this.a.get(j, timeUnit);
    }

    public oi0() {
        this.a = nh.a(new a());
    }
}
