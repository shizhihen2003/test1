package androidx.camera.core;

import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.q;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.dw;
import defpackage.go;
import defpackage.nh;
import defpackage.ni0;
import defpackage.r10;
import defpackage.ri0;
import defpackage.rn1;
import defpackage.wm;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class q {
    public final Object a;
    public final Size b;
    public final Range c;
    public final boolean d;
    public final wm e;
    public final ListenableFuture f;
    public final nh.a g;
    public final ListenableFuture h;
    public final nh.a i;
    public final r10 j;
    public g k;
    public h l;
    public Executor m;

    public class a implements ni0 {
        public final /* synthetic */ nh.a a;
        public final /* synthetic */ ListenableFuture b;

        public a(nh.a aVar, ListenableFuture listenableFuture) {
            this.a = aVar;
            this.b = listenableFuture;
        }

        @Override // defpackage.ni0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r2) {
            rn1.i(this.a.c(null));
        }

        @Override // defpackage.ni0
        public void onFailure(Throwable th) {
            if (th instanceof e) {
                rn1.i(this.b.cancel(false));
            } else {
                rn1.i(this.a.c(null));
            }
        }
    }

    public class b extends r10 {
        public b(Size size, int i) {
            super(size, i);
        }

        @Override // defpackage.r10
        public ListenableFuture n() {
            return q.this.f;
        }
    }

    public class c implements ni0 {
        public final /* synthetic */ ListenableFuture a;
        public final /* synthetic */ nh.a b;
        public final /* synthetic */ String c;

        public c(ListenableFuture listenableFuture, nh.a aVar, String str) {
            this.a = listenableFuture;
            this.b = aVar;
            this.c = str;
        }

        @Override // defpackage.ni0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Surface surface) {
            ri0.k(this.a, this.b);
        }

        @Override // defpackage.ni0
        public void onFailure(Throwable th) {
            if (!(th instanceof CancellationException)) {
                this.b.c(null);
                return;
            }
            rn1.i(this.b.f(new e(this.c + " cancelled.", th)));
        }
    }

    public class d implements ni0 {
        public final /* synthetic */ dw a;
        public final /* synthetic */ Surface b;

        public d(dw dwVar, Surface surface) {
            this.a = dwVar;
            this.b = surface;
        }

        @Override // defpackage.ni0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r3) {
            this.a.accept(f.c(0, this.b));
        }

        @Override // defpackage.ni0
        public void onFailure(Throwable th) {
            rn1.j(th instanceof e, "Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th);
            this.a.accept(f.c(1, this.b));
        }
    }

    public static final class e extends RuntimeException {
        public e(String str, Throwable th) {
            super(str, th);
        }
    }

    public static abstract class f {
        public static f c(int i, Surface surface) {
            return new androidx.camera.core.c(i, surface);
        }

        public abstract int a();

        public abstract Surface b();
    }

    public static abstract class g {
        public static g d(Rect rect, int i, int i2) {
            return new androidx.camera.core.d(rect, i, i2);
        }

        public abstract Rect a();

        public abstract int b();

        public abstract int c();
    }

    public interface h {
        void a(g gVar);
    }

    public q(Size size, wm wmVar, boolean z) {
        this(size, wmVar, z, null);
    }

    public static /* synthetic */ Object n(AtomicReference atomicReference, String str, nh.a aVar) {
        atomicReference.set(aVar);
        return str + "-cancellation";
    }

    public static /* synthetic */ Object o(AtomicReference atomicReference, String str, nh.a aVar) {
        atomicReference.set(aVar);
        return str + "-status";
    }

    public static /* synthetic */ Object p(AtomicReference atomicReference, String str, nh.a aVar) {
        atomicReference.set(aVar);
        return str + "-Surface";
    }

    public static /* synthetic */ void r(dw dwVar, Surface surface) {
        dwVar.accept(f.c(3, surface));
    }

    public static /* synthetic */ void s(dw dwVar, Surface surface) {
        dwVar.accept(f.c(4, surface));
    }

    public void i(Executor executor, Runnable runnable) {
        this.i.a(runnable, executor);
    }

    public wm j() {
        return this.e;
    }

    public r10 k() {
        return this.j;
    }

    public Size l() {
        return this.b;
    }

    public boolean m() {
        return this.d;
    }

    public final /* synthetic */ void q() {
        this.f.cancel(true);
    }

    public void v(final Surface surface, Executor executor, final dw dwVar) throws ExecutionException, InterruptedException {
        if (this.g.c(surface) || this.f.isCancelled()) {
            ri0.b(this.h, new d(dwVar, surface), executor);
            return;
        }
        rn1.i(this.f.isDone());
        try {
            this.f.get();
            executor.execute(new Runnable() { // from class: u92
                @Override // java.lang.Runnable
                public final void run() {
                    q.r(dwVar, surface);
                }
            });
        } catch (InterruptedException | ExecutionException unused) {
            executor.execute(new Runnable() { // from class: v92
                @Override // java.lang.Runnable
                public final void run() {
                    q.s(dwVar, surface);
                }
            });
        }
    }

    public void w(Executor executor, final h hVar) {
        final g gVar;
        synchronized (this.a) {
            this.l = hVar;
            this.m = executor;
            gVar = this.k;
        }
        if (gVar != null) {
            executor.execute(new Runnable() { // from class: t92
                @Override // java.lang.Runnable
                public final void run() {
                    hVar.a(gVar);
                }
            });
        }
    }

    public void x(final g gVar) {
        final h hVar;
        Executor executor;
        synchronized (this.a) {
            this.k = gVar;
            hVar = this.l;
            executor = this.m;
        }
        if (hVar == null || executor == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: s92
            @Override // java.lang.Runnable
            public final void run() {
                hVar.a(gVar);
            }
        });
    }

    public boolean y() {
        return this.g.f(new r10.b("Surface request will not complete."));
    }

    public q(Size size, wm wmVar, boolean z, Range range) {
        this.a = new Object();
        this.b = size;
        this.e = wmVar;
        this.d = z;
        this.c = range;
        final String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        final AtomicReference atomicReference = new AtomicReference(null);
        ListenableFuture listenableFutureA = nh.a(new nh.c() { // from class: o92
            @Override // nh.c
            public final Object a(nh.a aVar) {
                return q.n(atomicReference, str, aVar);
            }
        });
        nh.a aVar = (nh.a) rn1.g((nh.a) atomicReference.get());
        this.i = aVar;
        final AtomicReference atomicReference2 = new AtomicReference(null);
        ListenableFuture listenableFutureA2 = nh.a(new nh.c() { // from class: p92
            @Override // nh.c
            public final Object a(nh.a aVar2) {
                return q.o(atomicReference2, str, aVar2);
            }
        });
        this.h = listenableFutureA2;
        ri0.b(listenableFutureA2, new a(aVar, listenableFutureA), go.a());
        nh.a aVar2 = (nh.a) rn1.g((nh.a) atomicReference2.get());
        final AtomicReference atomicReference3 = new AtomicReference(null);
        ListenableFuture listenableFutureA3 = nh.a(new nh.c() { // from class: q92
            @Override // nh.c
            public final Object a(nh.a aVar3) {
                return q.p(atomicReference3, str, aVar3);
            }
        });
        this.f = listenableFutureA3;
        this.g = (nh.a) rn1.g((nh.a) atomicReference3.get());
        b bVar = new b(size, 34);
        this.j = bVar;
        ListenableFuture listenableFutureI = bVar.i();
        ri0.b(listenableFutureA3, new c(listenableFutureI, aVar2, str), go.a());
        listenableFutureI.addListener(new Runnable() { // from class: r92
            @Override // java.lang.Runnable
            public final void run() {
                this.a.q();
            }
        }, go.a());
    }
}
