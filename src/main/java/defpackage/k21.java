package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import defpackage.nh;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class k21 implements ListenableFuture {
    public List a;
    public List b;
    public final boolean c;
    public final AtomicInteger d;
    public final ListenableFuture e = nh.a(new a());
    public nh.a f;

    public class a implements nh.c {
        public a() {
        }

        @Override // nh.c
        public Object a(nh.a aVar) {
            rn1.j(k21.this.f == null, "The result can only set once!");
            k21.this.f = aVar;
            return "ListFuture[" + this + "]";
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k21 k21Var = k21.this;
            k21Var.b = null;
            k21Var.a = null;
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ int a;
        public final /* synthetic */ ListenableFuture b;

        public c(int i, ListenableFuture listenableFuture) {
            this.a = i;
            this.b = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            k21.this.e(this.a, this.b);
        }
    }

    public k21(List list, boolean z, Executor executor) {
        this.a = (List) rn1.g(list);
        this.b = new ArrayList(list.size());
        this.c = z;
        this.d = new AtomicInteger(list.size());
        d(executor);
    }

    public final void a() throws InterruptedException {
        List<ListenableFuture> list = this.a;
        if (list == null || isDone()) {
            return;
        }
        for (ListenableFuture listenableFuture : list) {
            while (!listenableFuture.isDone()) {
                try {
                    listenableFuture.get();
                } catch (Error e) {
                    throw e;
                } catch (InterruptedException e2) {
                    throw e2;
                } catch (Throwable unused) {
                    if (this.c) {
                        return;
                    }
                }
            }
        }
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable runnable, Executor executor) {
        this.e.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public List get() throws InterruptedException {
        a();
        return (List) this.e.get();
    }

    @Override // java.util.concurrent.Future
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public List get(long j, TimeUnit timeUnit) {
        return (List) this.e.get(j, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        List list = this.a;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((ListenableFuture) it.next()).cancel(z);
            }
        }
        return this.e.cancel(z);
    }

    public final void d(Executor executor) {
        addListener(new b(), go.a());
        if (this.a.isEmpty()) {
            this.f.c(new ArrayList(this.b));
            return;
        }
        for (int i = 0; i < this.a.size(); i++) {
            this.b.add(null);
        }
        List list = this.a;
        for (int i2 = 0; i2 < list.size(); i2++) {
            ListenableFuture listenableFuture = (ListenableFuture) list.get(i2);
            listenableFuture.addListener(new c(i2, listenableFuture), executor);
        }
    }

    public void e(int i, Future future) {
        nh.a aVar;
        ArrayList arrayList;
        int iDecrementAndGet;
        List list = this.b;
        if (isDone() || list == null) {
            rn1.j(this.c, "Future was done before all dependencies completed");
            return;
        }
        try {
            try {
                try {
                    try {
                        rn1.j(future.isDone(), "Tried to set value from future which is not done");
                        list.set(i, ri0.e(future));
                        iDecrementAndGet = this.d.decrementAndGet();
                        rn1.j(iDecrementAndGet >= 0, "Less than 0 remaining futures");
                    } catch (Error e) {
                        this.f.f(e);
                        int iDecrementAndGet2 = this.d.decrementAndGet();
                        rn1.j(iDecrementAndGet2 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet2 != 0) {
                            return;
                        }
                        List list2 = this.b;
                        if (list2 != null) {
                            aVar = this.f;
                            arrayList = new ArrayList(list2);
                        }
                    } catch (CancellationException unused) {
                        if (this.c) {
                            cancel(false);
                        }
                        int iDecrementAndGet3 = this.d.decrementAndGet();
                        rn1.j(iDecrementAndGet3 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet3 != 0) {
                            return;
                        }
                        List list3 = this.b;
                        if (list3 != null) {
                            aVar = this.f;
                            arrayList = new ArrayList(list3);
                        }
                    }
                } catch (ExecutionException e2) {
                    if (this.c) {
                        this.f.f(e2.getCause());
                    }
                    int iDecrementAndGet4 = this.d.decrementAndGet();
                    rn1.j(iDecrementAndGet4 >= 0, "Less than 0 remaining futures");
                    if (iDecrementAndGet4 != 0) {
                        return;
                    }
                    List list4 = this.b;
                    if (list4 != null) {
                        aVar = this.f;
                        arrayList = new ArrayList(list4);
                    }
                }
            } catch (RuntimeException e3) {
                if (this.c) {
                    this.f.f(e3);
                }
                int iDecrementAndGet5 = this.d.decrementAndGet();
                rn1.j(iDecrementAndGet5 >= 0, "Less than 0 remaining futures");
                if (iDecrementAndGet5 != 0) {
                    return;
                }
                List list5 = this.b;
                if (list5 != null) {
                    aVar = this.f;
                    arrayList = new ArrayList(list5);
                }
            }
            if (iDecrementAndGet == 0) {
                List list6 = this.b;
                if (list6 != null) {
                    aVar = this.f;
                    arrayList = new ArrayList(list6);
                    aVar.c(arrayList);
                    return;
                }
                rn1.i(isDone());
            }
        } catch (Throwable th) {
            int iDecrementAndGet6 = this.d.decrementAndGet();
            rn1.j(iDecrementAndGet6 >= 0, "Less than 0 remaining futures");
            if (iDecrementAndGet6 == 0) {
                List list7 = this.b;
                if (list7 != null) {
                    this.f.c(new ArrayList(list7));
                } else {
                    rn1.i(isDone());
                }
            }
            throw th;
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.e.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.e.isDone();
    }
}
