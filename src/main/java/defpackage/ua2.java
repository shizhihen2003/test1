package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.do2;
import defpackage.hg0;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public class ua2 extends pa2 {
    public final Object o;
    public List p;
    public ListenableFuture q;
    public final ig0 r;
    public final do2 s;
    public final hg0 t;

    public ua2(rr1 rr1Var, rr1 rr1Var2, zp zpVar, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        super(zpVar, executor, scheduledExecutorService, handler);
        this.o = new Object();
        this.r = new ig0(rr1Var, rr1Var2);
        this.s = new do2(rr1Var);
        this.t = new hg0(rr1Var2);
    }

    public void N(String str) {
        b41.a("SyncCaptureSessionImpl", "[" + this + "] " + str);
    }

    public final /* synthetic */ void O() {
        N("Session call super.close()");
        super.close();
    }

    public final /* synthetic */ void P(ja2 ja2Var) {
        super.r(ja2Var);
    }

    public final /* synthetic */ ListenableFuture Q(CameraDevice cameraDevice, j22 j22Var, List list) {
        return super.j(cameraDevice, j22Var, list);
    }

    public final /* synthetic */ int R(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        return super.i(captureRequest, captureCallback);
    }

    @Override // defpackage.pa2, defpackage.ja2
    public void close() {
        N("Session call close()");
        this.s.f();
        this.s.c().addListener(new Runnable() { // from class: ra2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.O();
            }
        }, b());
    }

    @Override // defpackage.pa2, defpackage.ja2
    public int i(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.s.h(captureRequest, captureCallback, new do2.c() { // from class: qa2
            @Override // do2.c
            public final int a(CaptureRequest captureRequest2, CameraCaptureSession.CaptureCallback captureCallback2) {
                return this.a.R(captureRequest2, captureCallback2);
            }
        });
    }

    @Override // defpackage.pa2, va2.b
    public ListenableFuture j(CameraDevice cameraDevice, j22 j22Var, List list) {
        ListenableFuture listenableFutureJ;
        synchronized (this.o) {
            ListenableFuture listenableFutureG = this.s.g(cameraDevice, j22Var, list, this.b.e(), new do2.b() { // from class: sa2
                @Override // do2.b
                public final ListenableFuture a(CameraDevice cameraDevice2, j22 j22Var2, List list2) {
                    return this.a.Q(cameraDevice2, j22Var2, list2);
                }
            });
            this.q = listenableFutureG;
            listenableFutureJ = ri0.j(listenableFutureG);
        }
        return listenableFutureJ;
    }

    @Override // defpackage.pa2, va2.b
    public ListenableFuture l(List list, long j) {
        ListenableFuture listenableFutureL;
        synchronized (this.o) {
            this.p = list;
            listenableFutureL = super.l(list, j);
        }
        return listenableFutureL;
    }

    @Override // defpackage.pa2, defpackage.ja2
    public ListenableFuture m() {
        return this.s.c();
    }

    @Override // defpackage.pa2, ja2.a
    public void p(ja2 ja2Var) {
        synchronized (this.o) {
            this.r.a(this.p);
        }
        N("onClosed()");
        super.p(ja2Var);
    }

    @Override // defpackage.pa2, ja2.a
    public void r(ja2 ja2Var) {
        N("Session onConfigured()");
        this.t.c(ja2Var, this.b.f(), this.b.d(), new hg0.a() { // from class: ta2
            @Override // hg0.a
            public final void a(ja2 ja2Var2) {
                this.a.P(ja2Var2);
            }
        });
    }

    @Override // defpackage.pa2, va2.b
    public boolean stop() {
        boolean zStop;
        synchronized (this.o) {
            try {
                if (C()) {
                    this.r.a(this.p);
                } else {
                    ListenableFuture listenableFuture = this.q;
                    if (listenableFuture != null) {
                        listenableFuture.cancel(true);
                    }
                }
                zStop = super.stop();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zStop;
    }
}
