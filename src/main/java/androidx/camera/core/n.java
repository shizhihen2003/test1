package androidx.camera.core;

import android.media.ImageReader;
import android.util.Size;
import android.view.Surface;
import androidx.arch.core.util.Function;
import androidx.camera.core.n;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.b41;
import defpackage.bq;
import defpackage.go;
import defpackage.j4;
import defpackage.jp;
import defpackage.nh;
import defpackage.ni0;
import defpackage.ok;
import defpackage.ri0;
import defpackage.rn1;
import defpackage.rq0;
import defpackage.t22;
import defpackage.wo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public class n implements rq0 {
    public final rq0 g;
    public final rq0 h;
    public rq0.a i;
    public Executor j;
    public nh.a k;
    public ListenableFuture l;
    public final Executor m;
    public final jp n;
    public final ListenableFuture o;
    public f t;
    public Executor u;
    public final Object a = new Object();
    public rq0.a b = new a();
    public rq0.a c = new b();
    public ni0 d = new c();
    public boolean e = false;
    public boolean f = false;
    public String p = new String();
    public t22 q = new t22(Collections.emptyList(), this.p);
    public final List r = new ArrayList();
    public ListenableFuture s = ri0.h(new ArrayList());

    public class a implements rq0.a {
        public a() {
        }

        @Override // rq0.a
        public void a(rq0 rq0Var) {
            n.this.p(rq0Var);
        }
    }

    public class b implements rq0.a {
        public b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onImageAvailable$0(rq0.a aVar) {
            aVar.a(n.this);
        }

        @Override // rq0.a
        public void a(rq0 rq0Var) {
            final rq0.a aVar;
            Executor executor;
            synchronized (n.this.a) {
                n nVar = n.this;
                aVar = nVar.i;
                executor = nVar.j;
                nVar.q.e();
                n.this.v();
            }
            if (aVar != null) {
                if (executor != null) {
                    executor.execute(new Runnable() { // from class: ap1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.lambda$onImageAvailable$0(aVar);
                        }
                    });
                } else {
                    aVar.a(n.this);
                }
            }
        }
    }

    public class c implements ni0 {
        public c() {
        }

        public static /* synthetic */ void b(f fVar, Exception exc) {
            fVar.a(exc.getMessage(), exc.getCause());
        }

        @Override // defpackage.ni0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List list) {
            n nVar;
            synchronized (n.this.a) {
                try {
                    n nVar2 = n.this;
                    if (nVar2.e) {
                        return;
                    }
                    nVar2.f = true;
                    t22 t22Var = nVar2.q;
                    final f fVar = nVar2.t;
                    Executor executor = nVar2.u;
                    try {
                        nVar2.n.d(t22Var);
                    } catch (Exception e) {
                        synchronized (n.this.a) {
                            try {
                                n.this.q.e();
                                if (fVar != null && executor != null) {
                                    executor.execute(new Runnable() { // from class: bp1
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            n.c.b(fVar, e);
                                        }
                                    });
                                }
                            } finally {
                            }
                        }
                    }
                    synchronized (n.this.a) {
                        nVar = n.this;
                        nVar.f = false;
                    }
                    nVar.l();
                } finally {
                }
            }
        }

        @Override // defpackage.ni0
        public void onFailure(Throwable th) {
        }
    }

    public class d extends ok {
        public d() {
        }
    }

    public interface f {
        void a(String str, Throwable th);
    }

    public n(e eVar) {
        if (eVar.a.g() < eVar.b.a().size()) {
            throw new IllegalArgumentException("MetadataImageReader is smaller than CaptureBundle.");
        }
        rq0 rq0Var = eVar.a;
        this.g = rq0Var;
        int width = rq0Var.getWidth();
        int height = rq0Var.getHeight();
        int i = eVar.d;
        if (i == 256) {
            width = ((int) (width * height * 1.5f)) + 64000;
            height = 1;
        }
        j4 j4Var = new j4(ImageReader.newInstance(width, height, i, rq0Var.g()));
        this.h = j4Var;
        this.m = eVar.e;
        jp jpVar = eVar.c;
        this.n = jpVar;
        jpVar.a(j4Var.a(), eVar.d);
        jpVar.c(new Size(rq0Var.getWidth(), rq0Var.getHeight()));
        this.o = jpVar.b();
        t(eVar.b);
    }

    public static /* synthetic */ Void r(Void r0) {
        return null;
    }

    @Override // defpackage.rq0
    public Surface a() {
        Surface surfaceA;
        synchronized (this.a) {
            surfaceA = this.g.a();
        }
        return surfaceA;
    }

    @Override // defpackage.rq0
    public j c() {
        j jVarC;
        synchronized (this.a) {
            jVarC = this.h.c();
        }
        return jVarC;
    }

    @Override // defpackage.rq0
    public void close() {
        synchronized (this.a) {
            try {
                if (this.e) {
                    return;
                }
                this.g.e();
                this.h.e();
                this.e = true;
                this.n.close();
                l();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.rq0
    public int d() {
        int iD;
        synchronized (this.a) {
            iD = this.h.d();
        }
        return iD;
    }

    @Override // defpackage.rq0
    public void e() {
        synchronized (this.a) {
            try {
                this.i = null;
                this.j = null;
                this.g.e();
                this.h.e();
                if (!this.f) {
                    this.q.d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.rq0
    public void f(rq0.a aVar, Executor executor) {
        synchronized (this.a) {
            this.i = (rq0.a) rn1.g(aVar);
            this.j = (Executor) rn1.g(executor);
            this.g.f(this.b, executor);
            this.h.f(this.c, executor);
        }
    }

    @Override // defpackage.rq0
    public int g() {
        int iG;
        synchronized (this.a) {
            iG = this.g.g();
        }
        return iG;
    }

    @Override // defpackage.rq0
    public int getHeight() {
        int height;
        synchronized (this.a) {
            height = this.g.getHeight();
        }
        return height;
    }

    @Override // defpackage.rq0
    public int getWidth() {
        int width;
        synchronized (this.a) {
            width = this.g.getWidth();
        }
        return width;
    }

    @Override // defpackage.rq0
    public j h() {
        j jVarH;
        synchronized (this.a) {
            jVarH = this.h.h();
        }
        return jVarH;
    }

    public final void k() {
        synchronized (this.a) {
            try {
                if (!this.s.isDone()) {
                    this.s.cancel(true);
                }
                this.q.e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void l() {
        boolean z;
        boolean z2;
        final nh.a aVar;
        synchronized (this.a) {
            try {
                z = this.e;
                z2 = this.f;
                aVar = this.k;
                if (z && !z2) {
                    this.g.close();
                    this.q.d();
                    this.h.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z || z2) {
            return;
        }
        this.o.addListener(new Runnable() { // from class: zo1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.q(aVar);
            }
        }, go.a());
    }

    public ok m() {
        synchronized (this.a) {
            try {
                rq0 rq0Var = this.g;
                if (rq0Var instanceof l) {
                    return ((l) rq0Var).n();
                }
                return new d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ListenableFuture n() {
        ListenableFuture listenableFutureJ;
        synchronized (this.a) {
            try {
                if (!this.e || this.f) {
                    if (this.l == null) {
                        this.l = nh.a(new nh.c() { // from class: yo1
                            @Override // nh.c
                            public final Object a(nh.a aVar) {
                                return this.a.s(aVar);
                            }
                        });
                    }
                    listenableFutureJ = ri0.j(this.l);
                } else {
                    listenableFutureJ = ri0.o(this.o, new Function() { // from class: xo1
                        @Override // androidx.arch.core.util.Function
                        public final Object apply(Object obj) {
                            return n.r((Void) obj);
                        }
                    }, go.a());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return listenableFutureJ;
    }

    public String o() {
        return this.p;
    }

    public void p(rq0 rq0Var) {
        synchronized (this.a) {
            if (this.e) {
                return;
            }
            try {
                j jVarH = rq0Var.h();
                if (jVarH != null) {
                    Integer num = (Integer) jVarH.getImageInfo().b().c(this.p);
                    if (this.r.contains(num)) {
                        this.q.c(jVarH);
                    } else {
                        b41.k("ProcessingImageReader", "ImageProxyBundle does not contain this id: " + num);
                        jVarH.close();
                    }
                }
            } catch (IllegalStateException e2) {
                b41.d("ProcessingImageReader", "Failed to acquire latest image.", e2);
            }
        }
    }

    public final /* synthetic */ void q(nh.a aVar) {
        k();
        if (aVar != null) {
            aVar.c(null);
        }
    }

    public final /* synthetic */ Object s(nh.a aVar) {
        synchronized (this.a) {
            this.k = aVar;
        }
        return "ProcessingImageReader-close";
    }

    public void t(wo woVar) {
        synchronized (this.a) {
            try {
                if (this.e) {
                    return;
                }
                k();
                if (woVar.a() != null) {
                    if (this.g.g() < woVar.a().size()) {
                        throw new IllegalArgumentException("CaptureBundle is larger than InputImageReader.");
                    }
                    this.r.clear();
                    for (bq bqVar : woVar.a()) {
                        if (bqVar != null) {
                            this.r.add(Integer.valueOf(bqVar.getId()));
                        }
                    }
                }
                String string = Integer.toString(woVar.hashCode());
                this.p = string;
                this.q = new t22(this.r, string);
                v();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void u(Executor executor, f fVar) {
        synchronized (this.a) {
            this.u = executor;
            this.t = fVar;
        }
    }

    public void v() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.r.iterator();
        while (it.hasNext()) {
            arrayList.add(this.q.a(((Integer) it.next()).intValue()));
        }
        this.s = ri0.c(arrayList);
        ri0.b(ri0.c(arrayList), this.d, this.m);
    }

    public static final class e {
        public final rq0 a;
        public final wo b;
        public final jp c;
        public int d;
        public Executor e;

        public e(rq0 rq0Var, wo woVar, jp jpVar) {
            this.e = Executors.newSingleThreadExecutor();
            this.a = rq0Var;
            this.b = woVar;
            this.c = jpVar;
            this.d = rq0Var.d();
        }

        public n a() {
            return new n(this);
        }

        public e b(int i) {
            this.d = i;
            return this;
        }

        public e c(Executor executor) {
            this.e = executor;
            return this;
        }

        public e(int i, int i2, int i3, int i4, wo woVar, jp jpVar) {
            this(new l(i, i2, i3, i4), woVar, jpVar);
        }
    }
}
