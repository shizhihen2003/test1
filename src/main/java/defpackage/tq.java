package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public class tq extends oi0 implements Runnable {
    public u9 c;
    public final BlockingQueue d = new LinkedBlockingQueue(1);
    public final CountDownLatch e = new CountDownLatch(1);
    public ListenableFuture f;
    public volatile ListenableFuture g;

    public class a implements Runnable {
        public final /* synthetic */ ListenableFuture a;

        public a(ListenableFuture listenableFuture) {
            this.a = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    tq.this.b(ri0.e(this.a));
                } catch (CancellationException unused) {
                    tq.this.cancel(false);
                    tq.this.g = null;
                    return;
                } catch (ExecutionException e) {
                    tq.this.c(e.getCause());
                }
                tq.this.g = null;
            } catch (Throwable th) {
                tq.this.g = null;
                throw th;
            }
        }
    }

    public tq(u9 u9Var, ListenableFuture listenableFuture) {
        this.c = (u9) rn1.g(u9Var);
        this.f = (ListenableFuture) rn1.g(listenableFuture);
    }

    @Override // defpackage.oi0, java.util.concurrent.Future
    public boolean cancel(boolean z) {
        if (!super.cancel(z)) {
            return false;
        }
        g(this.d, Boolean.valueOf(z));
        f(this.f, z);
        f(this.g, z);
        return true;
    }

    public final void f(Future future, boolean z) {
        if (future != null) {
            future.cancel(z);
        }
    }

    public final void g(BlockingQueue blockingQueue, Object obj) {
        boolean z = false;
        while (true) {
            try {
                blockingQueue.put(obj);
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
    }

    @Override // defpackage.oi0, java.util.concurrent.Future
    public Object get() throws ExecutionException, InterruptedException {
        if (!isDone()) {
            ListenableFuture listenableFuture = this.f;
            if (listenableFuture != null) {
                listenableFuture.get();
            }
            this.e.await();
            ListenableFuture listenableFuture2 = this.g;
            if (listenableFuture2 != null) {
                listenableFuture2.get();
            }
        }
        return super.get();
    }

    public final Object h(BlockingQueue blockingQueue) {
        Object objTake;
        boolean z = false;
        while (true) {
            try {
                objTake = blockingQueue.take();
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
        return objTake;
    }

    @Override // java.lang.Runnable
    public void run() {
        ListenableFuture listenableFutureApply;
        try {
        } catch (UndeclaredThrowableException e) {
            c(e.getCause());
        }
        try {
            try {
                try {
                    try {
                        listenableFutureApply = this.c.apply(ri0.e(this.f));
                        this.g = listenableFutureApply;
                    } catch (CancellationException unused) {
                        cancel(false);
                    } catch (ExecutionException e2) {
                        c(e2.getCause());
                    }
                } catch (Error e3) {
                    c(e3);
                }
            } catch (Exception e4) {
                c(e4);
            }
            if (!isCancelled()) {
                listenableFutureApply.addListener(new a(listenableFutureApply), go.a());
            } else {
                listenableFutureApply.cancel(((Boolean) h(this.d)).booleanValue());
                this.g = null;
            }
        } finally {
            this.c = null;
            this.f = null;
            this.e.countDown();
        }
    }

    @Override // defpackage.oi0, java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (!isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j = timeUnit2.convert(j, timeUnit);
                timeUnit = timeUnit2;
            }
            ListenableFuture listenableFuture = this.f;
            if (listenableFuture != null) {
                long jNanoTime = System.nanoTime();
                listenableFuture.get(j, timeUnit);
                j -= Math.max(0L, System.nanoTime() - jNanoTime);
            }
            long jNanoTime2 = System.nanoTime();
            if (this.e.await(j, timeUnit)) {
                j -= Math.max(0L, System.nanoTime() - jNanoTime2);
                ListenableFuture listenableFuture2 = this.g;
                if (listenableFuture2 != null) {
                    listenableFuture2.get(j, timeUnit);
                }
            } else {
                throw new TimeoutException();
            }
        }
        return super.get(j, timeUnit);
    }
}
