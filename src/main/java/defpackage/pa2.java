package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.ja2;
import defpackage.nh;
import defpackage.r10;
import defpackage.va2;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public class pa2 extends ja2.a implements ja2, va2.b {
    public final zp b;
    public final Handler c;
    public final Executor d;
    public final ScheduledExecutorService e;
    public ja2.a f;
    public yk g;
    public ListenableFuture h;
    public nh.a i;
    public ListenableFuture j;
    public final Object a = new Object();
    public List k = null;
    public boolean l = false;
    public boolean m = false;
    public boolean n = false;

    public class a implements ni0 {
        public a() {
        }

        @Override // defpackage.ni0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r1) {
        }

        @Override // defpackage.ni0
        public void onFailure(Throwable th) {
            pa2.this.a();
            pa2 pa2Var = pa2.this;
            pa2Var.b.j(pa2Var);
        }
    }

    public class b extends CameraCaptureSession.StateCallback {
        public b() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onActive(CameraCaptureSession cameraCaptureSession) {
            pa2.this.A(cameraCaptureSession);
            pa2 pa2Var = pa2.this;
            pa2Var.n(pa2Var);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
            pa2.this.A(cameraCaptureSession);
            pa2 pa2Var = pa2.this;
            pa2Var.o(pa2Var);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(CameraCaptureSession cameraCaptureSession) {
            pa2.this.A(cameraCaptureSession);
            pa2 pa2Var = pa2.this;
            pa2Var.p(pa2Var);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            nh.a aVar;
            try {
                pa2.this.A(cameraCaptureSession);
                pa2 pa2Var = pa2.this;
                pa2Var.q(pa2Var);
                synchronized (pa2.this.a) {
                    rn1.h(pa2.this.i, "OpenCaptureSession completer should not null");
                    pa2 pa2Var2 = pa2.this;
                    aVar = pa2Var2.i;
                    pa2Var2.i = null;
                }
                aVar.f(new IllegalStateException("onConfigureFailed"));
            } catch (Throwable th) {
                synchronized (pa2.this.a) {
                    rn1.h(pa2.this.i, "OpenCaptureSession completer should not null");
                    pa2 pa2Var3 = pa2.this;
                    nh.a aVar2 = pa2Var3.i;
                    pa2Var3.i = null;
                    aVar2.f(new IllegalStateException("onConfigureFailed"));
                    throw th;
                }
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            nh.a aVar;
            try {
                pa2.this.A(cameraCaptureSession);
                pa2 pa2Var = pa2.this;
                pa2Var.r(pa2Var);
                synchronized (pa2.this.a) {
                    rn1.h(pa2.this.i, "OpenCaptureSession completer should not null");
                    pa2 pa2Var2 = pa2.this;
                    aVar = pa2Var2.i;
                    pa2Var2.i = null;
                }
                aVar.c(null);
            } catch (Throwable th) {
                synchronized (pa2.this.a) {
                    rn1.h(pa2.this.i, "OpenCaptureSession completer should not null");
                    pa2 pa2Var3 = pa2.this;
                    nh.a aVar2 = pa2Var3.i;
                    pa2Var3.i = null;
                    aVar2.c(null);
                    throw th;
                }
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onReady(CameraCaptureSession cameraCaptureSession) {
            pa2.this.A(cameraCaptureSession);
            pa2 pa2Var = pa2.this;
            pa2Var.s(pa2Var);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onSurfacePrepared(CameraCaptureSession cameraCaptureSession, Surface surface) {
            pa2.this.A(cameraCaptureSession);
            pa2 pa2Var = pa2.this;
            pa2Var.u(pa2Var, surface);
        }
    }

    public pa2(zp zpVar, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        this.b = zpVar;
        this.c = handler;
        this.d = executor;
        this.e = scheduledExecutorService;
    }

    public void A(CameraCaptureSession cameraCaptureSession) {
        if (this.g == null) {
            this.g = yk.d(cameraCaptureSession, this.c);
        }
    }

    public void B(List list) {
        synchronized (this.a) {
            I();
            w10.f(list);
            this.k = list;
        }
    }

    public boolean C() {
        boolean z;
        synchronized (this.a) {
            z = this.h != null;
        }
        return z;
    }

    public final /* synthetic */ void D() {
        t(this);
    }

    public final /* synthetic */ void E(ja2 ja2Var) {
        this.b.h(this);
        t(ja2Var);
        Objects.requireNonNull(this.f);
        this.f.p(ja2Var);
    }

    public final /* synthetic */ void F(ja2 ja2Var) {
        Objects.requireNonNull(this.f);
        this.f.t(ja2Var);
    }

    public final /* synthetic */ Object G(List list, dm dmVar, j22 j22Var, nh.a aVar) {
        String str;
        synchronized (this.a) {
            B(list);
            rn1.j(this.i == null, "The openCaptureSessionCompleter can only set once!");
            this.i = aVar;
            dmVar.a(j22Var);
            str = "openCaptureSession[session=" + this + "]";
        }
        return str;
    }

    public final /* synthetic */ ListenableFuture H(List list, List list2) {
        b41.a("SyncCaptureSessionBase", "[" + this + "] getSurface...done");
        return list2.contains(null) ? ri0.f(new r10.a("Surface closed", (r10) list.get(list2.indexOf(null)))) : list2.isEmpty() ? ri0.f(new IllegalArgumentException("Unable to open capture session without surfaces")) : ri0.h(list2);
    }

    public void I() {
        synchronized (this.a) {
            try {
                List list = this.k;
                if (list != null) {
                    w10.e(list);
                    this.k = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ja2
    public void a() {
        I();
    }

    @Override // va2.b
    public Executor b() {
        return this.d;
    }

    @Override // defpackage.ja2
    public ja2.a c() {
        return this;
    }

    @Override // defpackage.ja2
    public void close() {
        rn1.h(this.g, "Need to call openCaptureSession before using this API.");
        this.b.i(this);
        this.g.c().close();
        b().execute(new Runnable() { // from class: na2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.D();
            }
        });
    }

    @Override // va2.b
    public j22 d(int i, List list, ja2.a aVar) {
        this.f = aVar;
        return new j22(i, list, b(), new b());
    }

    @Override // defpackage.ja2
    public int e(List list, CameraCaptureSession.CaptureCallback captureCallback) {
        rn1.h(this.g, "Need to call openCaptureSession before using this API.");
        return this.g.a(list, b(), captureCallback);
    }

    @Override // defpackage.ja2
    public yk f() {
        rn1.g(this.g);
        return this.g;
    }

    @Override // defpackage.ja2
    public void g() throws CameraAccessException {
        rn1.h(this.g, "Need to call openCaptureSession before using this API.");
        this.g.c().abortCaptures();
    }

    @Override // defpackage.ja2
    public CameraDevice h() {
        rn1.g(this.g);
        return this.g.c().getDevice();
    }

    @Override // defpackage.ja2
    public int i(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        rn1.h(this.g, "Need to call openCaptureSession before using this API.");
        return this.g.b(captureRequest, b(), captureCallback);
    }

    @Override // va2.b
    public ListenableFuture j(CameraDevice cameraDevice, final j22 j22Var, final List list) {
        synchronized (this.a) {
            try {
                if (this.m) {
                    return ri0.f(new CancellationException("Opener is disabled"));
                }
                this.b.l(this);
                final dm dmVarB = dm.b(cameraDevice, this.c);
                ListenableFuture listenableFutureA = nh.a(new nh.c() { // from class: la2
                    @Override // nh.c
                    public final Object a(nh.a aVar) {
                        return this.a.G(list, dmVarB, j22Var, aVar);
                    }
                });
                this.h = listenableFutureA;
                ri0.b(listenableFutureA, new a(), go.a());
                return ri0.j(this.h);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ja2
    public void k() throws CameraAccessException {
        rn1.h(this.g, "Need to call openCaptureSession before using this API.");
        this.g.c().stopRepeating();
    }

    @Override // va2.b
    public ListenableFuture l(final List list, long j) {
        synchronized (this.a) {
            try {
                if (this.m) {
                    return ri0.f(new CancellationException("Opener is disabled"));
                }
                oi0 oi0VarE = oi0.a(w10.k(list, false, j, b(), this.e)).e(new u9() { // from class: ka2
                    @Override // defpackage.u9
                    public final ListenableFuture apply(Object obj) {
                        return this.a.H(list, (List) obj);
                    }
                }, b());
                this.j = oi0VarE;
                return ri0.j(oi0VarE);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ja2
    public ListenableFuture m() {
        return ri0.h(null);
    }

    @Override // ja2.a
    public void n(ja2 ja2Var) {
        Objects.requireNonNull(this.f);
        this.f.n(ja2Var);
    }

    @Override // ja2.a
    public void o(ja2 ja2Var) {
        Objects.requireNonNull(this.f);
        this.f.o(ja2Var);
    }

    @Override // ja2.a
    public void p(final ja2 ja2Var) {
        ListenableFuture listenableFuture;
        synchronized (this.a) {
            try {
                if (this.l) {
                    listenableFuture = null;
                } else {
                    this.l = true;
                    rn1.h(this.h, "Need to call openCaptureSession before using this API.");
                    listenableFuture = this.h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        a();
        if (listenableFuture != null) {
            listenableFuture.addListener(new Runnable() { // from class: ma2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.E(ja2Var);
                }
            }, go.a());
        }
    }

    @Override // ja2.a
    public void q(ja2 ja2Var) {
        Objects.requireNonNull(this.f);
        a();
        this.b.j(this);
        this.f.q(ja2Var);
    }

    @Override // ja2.a
    public void r(ja2 ja2Var) {
        Objects.requireNonNull(this.f);
        this.b.k(this);
        this.f.r(ja2Var);
    }

    @Override // ja2.a
    public void s(ja2 ja2Var) {
        Objects.requireNonNull(this.f);
        this.f.s(ja2Var);
    }

    @Override // va2.b
    public boolean stop() {
        boolean z;
        try {
            synchronized (this.a) {
                try {
                    if (!this.m) {
                        ListenableFuture listenableFuture = this.j;
                        listenableFuture = listenableFuture != null ? listenableFuture : null;
                        this.m = true;
                    }
                    z = !C();
                } finally {
                }
            }
            return z;
        } finally {
            if (listenableFuture != null) {
                listenableFuture.cancel(true);
            }
        }
    }

    @Override // ja2.a
    public void t(final ja2 ja2Var) {
        ListenableFuture listenableFuture;
        synchronized (this.a) {
            try {
                if (this.n) {
                    listenableFuture = null;
                } else {
                    this.n = true;
                    rn1.h(this.h, "Need to call openCaptureSession before using this API.");
                    listenableFuture = this.h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (listenableFuture != null) {
            listenableFuture.addListener(new Runnable() { // from class: oa2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.F(ja2Var);
                }
            }, go.a());
        }
    }

    @Override // ja2.a
    public void u(ja2 ja2Var, Surface surface) {
        Objects.requireNonNull(this.f);
        this.f.u(ja2Var, surface);
    }
}
