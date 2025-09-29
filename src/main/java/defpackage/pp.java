package defpackage;

import android.media.ImageReader;
import android.util.Size;
import android.view.Surface;
import androidx.arch.core.util.Function;
import androidx.camera.core.j;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.nh;
import defpackage.rq0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public class pp implements jp {
    public final jp a;
    public final jp b;
    public final ListenableFuture c;
    public final Executor d;
    public final int e;
    public rq0 f = null;
    public bq0 g = null;
    public final Object h = new Object();
    public boolean i = false;
    public boolean j = false;
    public nh.a k;
    public ListenableFuture l;

    public pp(jp jpVar, int i, jp jpVar2, Executor executor) {
        this.a = jpVar;
        this.b = jpVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(jpVar.b());
        arrayList.add(jpVar2.b());
        this.c = ri0.c(arrayList);
        this.d = executor;
        this.e = i;
    }

    public static /* synthetic */ Void l(List list) {
        return null;
    }

    @Override // defpackage.jp
    public void a(Surface surface, int i) {
        this.b.a(surface, i);
    }

    @Override // defpackage.jp
    public ListenableFuture b() {
        ListenableFuture listenableFutureJ;
        synchronized (this.h) {
            try {
                if (!this.i || this.j) {
                    if (this.l == null) {
                        this.l = nh.a(new nh.c() { // from class: mp
                            @Override // nh.c
                            public final Object a(nh.a aVar) {
                                return this.a.m(aVar);
                            }
                        });
                    }
                    listenableFutureJ = ri0.j(this.l);
                } else {
                    listenableFutureJ = ri0.o(this.c, new Function() { // from class: lp
                        @Override // androidx.arch.core.util.Function
                        public final Object apply(Object obj) {
                            return pp.l((List) obj);
                        }
                    }, go.a());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return listenableFutureJ;
    }

    @Override // defpackage.jp
    public void c(Size size) {
        j4 j4Var = new j4(ImageReader.newInstance(size.getWidth(), size.getHeight(), 35, this.e));
        this.f = j4Var;
        this.a.a(j4Var.a(), 35);
        this.a.c(size);
        this.b.c(size);
        this.f.f(new rq0.a() { // from class: kp
            @Override // rq0.a
            public final void a(rq0 rq0Var) {
                this.a.o(rq0Var);
            }
        }, go.a());
    }

    @Override // defpackage.jp
    public void close() {
        synchronized (this.h) {
            try {
                if (this.i) {
                    return;
                }
                this.i = true;
                this.a.close();
                this.b.close();
                j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.jp
    public void d(pq0 pq0Var) {
        synchronized (this.h) {
            try {
                if (this.i) {
                    return;
                }
                this.j = true;
                ListenableFuture listenableFutureA = pq0Var.a(((Integer) pq0Var.b().get(0)).intValue());
                rn1.a(listenableFutureA.isDone());
                try {
                    this.g = ((j) listenableFutureA.get()).getImageInfo();
                    this.a.d(pq0Var);
                } catch (InterruptedException | ExecutionException unused) {
                    throw new IllegalArgumentException("Can not successfully extract ImageProxy from the ImageProxyBundle.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j() {
        boolean z;
        boolean z2;
        final nh.a aVar;
        synchronized (this.h) {
            try {
                z = this.i;
                z2 = this.j;
                aVar = this.k;
                if (z && !z2) {
                    this.f.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z || z2 || aVar == null) {
            return;
        }
        this.c.addListener(new Runnable() { // from class: np
            @Override // java.lang.Runnable
            public final void run() {
                aVar.c(null);
            }
        }, go.a());
    }

    public final /* synthetic */ Object m(nh.a aVar) {
        synchronized (this.h) {
            this.k = aVar;
        }
        return "CaptureProcessorPipeline-close";
    }

    public final /* synthetic */ void o(rq0 rq0Var) {
        final j jVarH = rq0Var.h();
        try {
            this.d.execute(new Runnable() { // from class: op
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.n(jVarH);
                }
            });
        } catch (RejectedExecutionException unused) {
            b41.c("CaptureProcessorPipeline", "The executor for post-processing might have been shutting down or terminated!");
            jVarH.close();
        }
    }

    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public void n(j jVar) {
        boolean z;
        synchronized (this.h) {
            z = this.i;
        }
        if (!z) {
            Size size = new Size(jVar.getWidth(), jVar.getHeight());
            rn1.g(this.g);
            String str = (String) this.g.b().d().iterator().next();
            int iIntValue = ((Integer) this.g.b().c(str)).intValue();
            s22 s22Var = new s22(jVar, size, this.g);
            this.g = null;
            t22 t22Var = new t22(Collections.singletonList(Integer.valueOf(iIntValue)), str);
            t22Var.c(s22Var);
            try {
                this.b.d(t22Var);
            } catch (Exception e) {
                b41.c("CaptureProcessorPipeline", "Post processing image failed! " + e.getMessage());
            }
        }
        synchronized (this.h) {
            this.j = false;
        }
        j();
    }
}
