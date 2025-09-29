package defpackage;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.m;
import androidx.camera.core.r;
import cn.leancloud.websocket.OKWebSocketClient;
import com.google.common.util.concurrent.ListenableFuture;
import com.hyphenate.util.ImageUtils;
import defpackage.bm;
import defpackage.ep;
import defpackage.i22;
import defpackage.mn;
import defpackage.nh;
import defpackage.ov;
import defpackage.pn;
import defpackage.r10;
import defpackage.va2;
import defpackage.wm;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class gj implements wm {
    public final Set A;
    public vl B;
    public final Object C;
    public boolean D;
    public final t40 E;
    public final mj2 a;
    public final bn b;
    public final Executor c;
    public final ScheduledExecutorService d;
    public volatile f e = f.INITIALIZED;
    public final u21 f;
    public final nn g;
    public final ti i;
    public final g j;
    public final kj m;
    public CameraDevice n;
    public int p;
    public wp q;
    public final AtomicInteger r;
    public nh.a s;
    public final Map t;
    public final d u;
    public final pn v;
    public final Set w;
    public hb1 x;
    public final zp y;
    public final va2.a z;

    public class a implements ni0 {
        public final /* synthetic */ wp a;

        public a(wp wpVar) {
            this.a = wpVar;
        }

        @Override // defpackage.ni0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r2) {
            CameraDevice cameraDevice;
            gj.this.t.remove(this.a);
            int i = c.a[gj.this.e.ordinal()];
            if (i != 3) {
                if (i != 6) {
                    if (i != 7) {
                        return;
                    }
                } else if (gj.this.p == 0) {
                    return;
                }
            }
            if (!gj.this.M() || (cameraDevice = gj.this.n) == null) {
                return;
            }
            c6.a(cameraDevice);
            gj.this.n = null;
        }

        @Override // defpackage.ni0
        public void onFailure(Throwable th) {
        }
    }

    public class b implements ni0 {
        public b() {
        }

        @Override // defpackage.ni0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r1) {
        }

        @Override // defpackage.ni0
        public void onFailure(Throwable th) {
            if (th instanceof r10.a) {
                i22 i22VarH = gj.this.H(((r10.a) th).a());
                if (i22VarH != null) {
                    gj.this.d0(i22VarH);
                    return;
                }
                return;
            }
            if (th instanceof CancellationException) {
                gj.this.F("Unable to configure camera cancelled");
                return;
            }
            f fVar = gj.this.e;
            f fVar2 = f.OPENED;
            if (fVar == fVar2) {
                gj.this.j0(fVar2, mn.a.b(4, th));
            }
            if (th instanceof CameraAccessException) {
                gj.this.F("Unable to configure camera due to " + th.getMessage());
                return;
            }
            if (th instanceof TimeoutException) {
                b41.c("Camera2CameraImpl", "Unable to configure camera " + gj.this.m.a() + ", timeout!");
            }
        }
    }

    public static /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[f.values().length];
            a = iArr;
            try {
                iArr[f.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[f.PENDING_OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[f.CLOSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[f.OPENED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[f.OPENING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[f.REOPENING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[f.RELEASING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[f.RELEASED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public final class d extends CameraManager.AvailabilityCallback implements pn.b {
        public final String a;
        public boolean b = true;

        public d(String str) {
            this.a = str;
        }

        @Override // pn.b
        public void a() {
            if (gj.this.e == f.PENDING_OPEN) {
                gj.this.q0(false);
            }
        }

        public boolean b() {
            return this.b;
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(String str) {
            if (this.a.equals(str)) {
                this.b = true;
                if (gj.this.e == f.PENDING_OPEN) {
                    gj.this.q0(false);
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(String str) {
            if (this.a.equals(str)) {
                this.b = false;
            }
        }
    }

    public final class e implements bm.c {
        public e() {
        }

        @Override // bm.c
        public void a() {
            gj.this.r0();
        }

        @Override // bm.c
        public void b(List list) {
            gj.this.l0((List) rn1.g(list));
        }
    }

    public enum f {
        INITIALIZED,
        PENDING_OPEN,
        OPENING,
        OPENED,
        CLOSING,
        REOPENING,
        RELEASING,
        RELEASED
    }

    public final class g extends CameraDevice.StateCallback {
        public final Executor a;
        public final ScheduledExecutorService b;
        public b c;
        public ScheduledFuture d;
        public final a e = new a();

        public class a {
            public long a = -1;

            public a() {
            }

            public boolean a() {
                if (b() < d()) {
                    return true;
                }
                e();
                return false;
            }

            public long b() {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (this.a == -1) {
                    this.a = jUptimeMillis;
                }
                return jUptimeMillis - this.a;
            }

            public int c() {
                if (!g.this.f()) {
                    return 700;
                }
                long jB = b();
                return jB <= 120000 ? OKWebSocketClient.CODE.NORMAL_CLOSE : jB <= 300000 ? 2000 : 4000;
            }

            public int d() {
                return !g.this.f() ? 10000 : 1800000;
            }

            public void e() {
                this.a = -1L;
            }
        }

        public class b implements Runnable {
            public Executor a;
            public boolean b = false;

            public b(Executor executor) {
                this.a = executor;
            }

            public void b() {
                this.b = true;
            }

            public final /* synthetic */ void c() {
                if (this.b) {
                    return;
                }
                rn1.i(gj.this.e == f.REOPENING);
                if (g.this.f()) {
                    gj.this.p0(true);
                } else {
                    gj.this.q0(true);
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.execute(new Runnable() { // from class: hj
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.c();
                    }
                });
            }
        }

        public g(Executor executor, ScheduledExecutorService scheduledExecutorService) {
            this.a = executor;
            this.b = scheduledExecutorService;
        }

        public boolean a() {
            if (this.d == null) {
                return false;
            }
            gj.this.F("Cancelling scheduled re-open: " + this.c);
            this.c.b();
            this.c = null;
            this.d.cancel(false);
            this.d = null;
            return true;
        }

        public final void b(CameraDevice cameraDevice, int i) {
            rn1.j(gj.this.e == f.OPENING || gj.this.e == f.OPENED || gj.this.e == f.REOPENING, "Attempt to handle open error from non open state: " + gj.this.e);
            if (i == 1 || i == 2 || i == 4) {
                b41.a("Camera2CameraImpl", String.format("Attempt to reopen camera[%s] after error[%s]", cameraDevice.getId(), gj.J(i)));
                c(i);
                return;
            }
            b41.c("Camera2CameraImpl", "Error observed on open (or opening) camera device " + cameraDevice.getId() + ": " + gj.J(i) + " closing camera.");
            gj.this.j0(f.CLOSING, mn.a.a(i == 3 ? 5 : 6));
            gj.this.B(false);
        }

        public final void c(int i) {
            int i2 = 1;
            rn1.j(gj.this.p != 0, "Can only reopen camera device after error if the camera device is actually in an error state.");
            if (i == 1) {
                i2 = 2;
            } else if (i != 2) {
                i2 = 3;
            }
            gj.this.j0(f.REOPENING, mn.a.a(i2));
            gj.this.B(false);
        }

        public void d() {
            this.e.e();
        }

        public void e() {
            rn1.i(this.c == null);
            rn1.i(this.d == null);
            if (!this.e.a()) {
                b41.c("Camera2CameraImpl", "Camera reopening attempted for " + this.e.d() + "ms without success.");
                gj.this.k0(f.PENDING_OPEN, null, false);
                return;
            }
            this.c = new b(this.a);
            gj.this.F("Attempting camera re-open in " + this.e.c() + "ms: " + this.c + " activeResuming = " + gj.this.D);
            this.d = this.b.schedule(this.c, (long) this.e.c(), TimeUnit.MILLISECONDS);
        }

        public boolean f() {
            int i;
            gj gjVar = gj.this;
            return gjVar.D && ((i = gjVar.p) == 1 || i == 2);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            gj.this.F("CameraDevice.onClosed()");
            rn1.j(gj.this.n == null, "Unexpected onClose callback on camera device: " + cameraDevice);
            int i = c.a[gj.this.e.ordinal()];
            if (i != 3) {
                if (i == 6) {
                    gj gjVar = gj.this;
                    if (gjVar.p == 0) {
                        gjVar.q0(false);
                        return;
                    }
                    gjVar.F("Camera closed due to error: " + gj.J(gj.this.p));
                    e();
                    return;
                }
                if (i != 7) {
                    throw new IllegalStateException("Camera closed while in state: " + gj.this.e);
                }
            }
            rn1.i(gj.this.M());
            gj.this.I();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            gj.this.F("CameraDevice.onDisconnected()");
            onError(cameraDevice, 1);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i) {
            gj gjVar = gj.this;
            gjVar.n = cameraDevice;
            gjVar.p = i;
            int i2 = c.a[gjVar.e.ordinal()];
            if (i2 != 3) {
                if (i2 == 4 || i2 == 5 || i2 == 6) {
                    b41.a("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will attempt recovering from error.", cameraDevice.getId(), gj.J(i), gj.this.e.name()));
                    b(cameraDevice, i);
                    return;
                } else if (i2 != 7) {
                    throw new IllegalStateException("onError() should not be possible from state: " + gj.this.e);
                }
            }
            b41.c("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will finish closing camera.", cameraDevice.getId(), gj.J(i), gj.this.e.name()));
            gj.this.B(false);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
            gj.this.F("CameraDevice.onOpened()");
            gj gjVar = gj.this;
            gjVar.n = cameraDevice;
            gjVar.p = 0;
            d();
            int i = c.a[gj.this.e.ordinal()];
            if (i != 3) {
                if (i == 5 || i == 6) {
                    gj.this.i0(f.OPENED);
                    gj.this.b0();
                    return;
                } else if (i != 7) {
                    throw new IllegalStateException("onOpened() should not be possible from state: " + gj.this.e);
                }
            }
            rn1.i(gj.this.M());
            gj.this.n.close();
            gj.this.n = null;
        }
    }

    public static abstract class h {
        public static h a(String str, Class cls, i22 i22Var, nj2 nj2Var, Size size) {
            return new ta(str, cls, i22Var, nj2Var, size);
        }

        public static h b(r rVar) {
            return a(gj.K(rVar), rVar.getClass(), rVar.m(), rVar.g(), rVar.c());
        }

        public abstract i22 c();

        public abstract Size d();

        public abstract nj2 e();

        public abstract String f();

        public abstract Class g();
    }

    public gj(bn bnVar, String str, kj kjVar, pn pnVar, Executor executor, Handler handler, t40 t40Var) throws rn {
        u21 u21Var = new u21();
        this.f = u21Var;
        this.p = 0;
        this.r = new AtomicInteger(0);
        this.t = new LinkedHashMap();
        this.w = new HashSet();
        this.A = new HashSet();
        this.B = zl.a();
        this.C = new Object();
        this.D = false;
        this.b = bnVar;
        this.v = pnVar;
        ScheduledExecutorService scheduledExecutorServiceE = go.e(handler);
        this.d = scheduledExecutorServiceE;
        Executor executorF = go.f(executor);
        this.c = executorF;
        this.j = new g(executorF, scheduledExecutorServiceE);
        this.a = new mj2(str);
        u21Var.g(wm.a.CLOSED);
        nn nnVar = new nn(pnVar);
        this.g = nnVar;
        zp zpVar = new zp(executorF);
        this.y = zpVar;
        this.E = t40Var;
        this.q = X();
        try {
            ti tiVar = new ti(bnVar.c(str), scheduledExecutorServiceE, executorF, new e(), kjVar.h());
            this.i = tiVar;
            this.m = kjVar;
            kjVar.p(tiVar);
            kjVar.s(nnVar.a());
            this.z = new va2.a(executorF, scheduledExecutorServiceE, handler, zpVar, kjVar.h(), q30.b());
            d dVar = new d(str);
            this.u = dVar;
            pnVar.e(this, executorF, dVar);
            bnVar.f(executorF, dVar);
        } catch (mk e2) {
            throw sn.a(e2);
        }
    }

    public static String J(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "UNKNOWN ERROR" : "ERROR_CAMERA_SERVICE" : "ERROR_CAMERA_DEVICE" : "ERROR_CAMERA_DISABLED" : "ERROR_MAX_CAMERAS_IN_USE" : "ERROR_CAMERA_IN_USE" : "ERROR_NONE";
    }

    public static String K(r rVar) {
        return rVar.j() + rVar.hashCode();
    }

    public static /* synthetic */ void O(Surface surface, SurfaceTexture surfaceTexture) {
        surface.release();
        surfaceTexture.release();
    }

    public static /* synthetic */ void V(i22.c cVar, i22 i22Var) {
        cVar.a(i22Var, i22.f.SESSION_ERROR_SURFACE_NEEDS_RESET);
    }

    public final boolean A(ep.a aVar) {
        if (!aVar.l().isEmpty()) {
            b41.k("Camera2CameraImpl", "The capture config builder already has surface inside.");
            return false;
        }
        Iterator it = this.a.e().iterator();
        while (it.hasNext()) {
            List listE = ((i22) it.next()).h().e();
            if (!listE.isEmpty()) {
                Iterator it2 = listE.iterator();
                while (it2.hasNext()) {
                    aVar.f((r10) it2.next());
                }
            }
        }
        if (!aVar.l().isEmpty()) {
            return true;
        }
        b41.k("Camera2CameraImpl", "Unable to find a repeating surface to attach to CaptureConfig");
        return false;
    }

    public void B(boolean z) {
        rn1.j(this.e == f.CLOSING || this.e == f.RELEASING || (this.e == f.REOPENING && this.p != 0), "closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + this.e + " (error: " + J(this.p) + ")");
        if (Build.VERSION.SDK_INT < 29 && L() && this.p == 0) {
            D(z);
        } else {
            h0(z);
        }
        this.q.b();
    }

    public final void C() {
        F("Closing camera.");
        int i = c.a[this.e.ordinal()];
        if (i == 2) {
            rn1.i(this.n == null);
            i0(f.INITIALIZED);
            return;
        }
        if (i == 4) {
            i0(f.CLOSING);
            B(false);
            return;
        }
        if (i != 5 && i != 6) {
            F("close() ignored due to being in state: " + this.e);
            return;
        }
        boolean zA = this.j.a();
        i0(f.CLOSING);
        if (zA) {
            rn1.i(M());
            I();
        }
    }

    public final void D(boolean z) {
        final vp vpVar = new vp();
        this.w.add(vpVar);
        h0(z);
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(ImageUtils.SCALE_IMAGE_WIDTH, 480);
        final Surface surface = new Surface(surfaceTexture);
        final Runnable runnable = new Runnable() { // from class: dj
            @Override // java.lang.Runnable
            public final void run() {
                gj.O(surface, surfaceTexture);
            }
        };
        i22.b bVar = new i22.b();
        final lr0 lr0Var = new lr0(surface);
        bVar.h(lr0Var);
        bVar.s(1);
        F("Start configAndClose.");
        vpVar.a(bVar.m(), (CameraDevice) rn1.g(this.n), this.z.a()).addListener(new Runnable() { // from class: ej
            @Override // java.lang.Runnable
            public final void run() {
                this.a.P(vpVar, lr0Var, runnable);
            }
        }, this.c);
    }

    public final CameraDevice.StateCallback E() {
        ArrayList arrayList = new ArrayList(this.a.f().c().b());
        arrayList.add(this.y.c());
        arrayList.add(this.j);
        return mm.a(arrayList);
    }

    public void F(String str) {
        G(str, null);
    }

    public final void G(String str, Throwable th) {
        b41.b("Camera2CameraImpl", String.format("{%s} %s", toString(), str), th);
    }

    public i22 H(r10 r10Var) {
        for (i22 i22Var : this.a.g()) {
            if (i22Var.k().contains(r10Var)) {
                return i22Var;
            }
        }
        return null;
    }

    public void I() {
        rn1.i(this.e == f.RELEASING || this.e == f.CLOSING);
        rn1.i(this.t.isEmpty());
        this.n = null;
        if (this.e == f.CLOSING) {
            i0(f.INITIALIZED);
            return;
        }
        this.b.g(this.u);
        i0(f.RELEASED);
        nh.a aVar = this.s;
        if (aVar != null) {
            aVar.c(null);
            this.s = null;
        }
    }

    public final boolean L() {
        return ((kj) m()).o() == 2;
    }

    public boolean M() {
        return this.t.isEmpty() && this.w.isEmpty();
    }

    public final /* synthetic */ void N(List list) {
        try {
            n0(list);
        } finally {
            this.i.y();
        }
    }

    public final /* synthetic */ void R(String str, i22 i22Var, nj2 nj2Var) {
        F("Use case " + str + " ACTIVE");
        this.a.q(str, i22Var, nj2Var);
        this.a.u(str, i22Var, nj2Var);
        r0();
    }

    public final /* synthetic */ void S(String str) {
        F("Use case " + str + " INACTIVE");
        this.a.t(str);
        r0();
    }

    public final /* synthetic */ void T(String str, i22 i22Var, nj2 nj2Var) {
        F("Use case " + str + " RESET");
        this.a.u(str, i22Var, nj2Var);
        z();
        h0(false);
        r0();
        if (this.e == f.OPENED) {
            b0();
        }
    }

    public final /* synthetic */ void U(String str, i22 i22Var, nj2 nj2Var) {
        F("Use case " + str + " UPDATED");
        this.a.u(str, i22Var, nj2Var);
        r0();
    }

    public final /* synthetic */ void W(boolean z) {
        this.D = z;
        if (z && this.e == f.PENDING_OPEN) {
            p0(false);
        }
    }

    public final wp X() {
        vp vpVar;
        synchronized (this.C) {
            vpVar = new vp();
        }
        return vpVar;
    }

    public final void Y(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            r rVar = (r) it.next();
            String strK = K(rVar);
            if (!this.A.contains(strK)) {
                this.A.add(strK);
                rVar.D();
            }
        }
    }

    public final void Z(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            r rVar = (r) it.next();
            String strK = K(rVar);
            if (this.A.contains(strK)) {
                rVar.E();
                this.A.remove(strK);
            }
        }
    }

    public final void a0(boolean z) {
        if (!z) {
            this.j.d();
        }
        this.j.a();
        F("Opening camera.");
        i0(f.OPENING);
        try {
            this.b.e(this.m.a(), this.c, E());
        } catch (SecurityException e2) {
            F("Unable to open camera due to " + e2.getMessage());
            i0(f.REOPENING);
            this.j.e();
        } catch (mk e3) {
            F("Unable to open camera due to " + e3.getMessage());
            if (e3.d() != 10001) {
                return;
            }
            j0(f.INITIALIZED, mn.a.b(7, e3));
        }
    }

    public void b0() {
        rn1.i(this.e == f.OPENED);
        i22.g gVarF = this.a.f();
        if (!gVarF.e()) {
            F("Unable to create capture session due to conflicting configurations");
            return;
        }
        ov ovVarD = gVarF.c().d();
        ov.a aVar = hk.C;
        if (!ovVarD.g(aVar)) {
            gVarF.b(aVar, Long.valueOf(j72.a(this.a.h(), this.a.g())));
        }
        ri0.b(this.q.a(gVarF.c(), (CameraDevice) rn1.g(this.n), this.z.a()), new b(), this.c);
    }

    @Override // defpackage.wm
    public void c(vl vlVar) {
        if (vlVar == null) {
            vlVar = zl.a();
        }
        vlVar.J(null);
        this.B = vlVar;
        synchronized (this.C) {
        }
    }

    public final void c0() {
        int i = c.a[this.e.ordinal()];
        if (i == 1 || i == 2) {
            p0(false);
            return;
        }
        if (i != 3) {
            F("open() ignored due to being in state: " + this.e);
            return;
        }
        i0(f.REOPENING);
        if (M() || this.p != 0) {
            return;
        }
        rn1.j(this.n != null, "Camera Device should be open if session close is not complete");
        i0(f.OPENED);
        b0();
    }

    @Override // androidx.camera.core.r.d
    public void d(r rVar) {
        rn1.g(rVar);
        final String strK = K(rVar);
        final i22 i22VarM = rVar.m();
        final nj2 nj2VarG = rVar.g();
        this.c.execute(new Runnable() { // from class: yi
            @Override // java.lang.Runnable
            public final void run() {
                this.a.R(strK, i22VarM, nj2VarG);
            }
        });
    }

    public void d0(final i22 i22Var) {
        ScheduledExecutorService scheduledExecutorServiceD = go.d();
        List listC = i22Var.c();
        if (listC.isEmpty()) {
            return;
        }
        final i22.c cVar = (i22.c) listC.get(0);
        G("Posting surface closed", new Throwable());
        scheduledExecutorServiceD.execute(new Runnable() { // from class: zi
            @Override // java.lang.Runnable
            public final void run() {
                gj.V(cVar, i22Var);
            }
        });
    }

    @Override // androidx.camera.core.r.d
    public void e(r rVar) {
        rn1.g(rVar);
        final String strK = K(rVar);
        final i22 i22VarM = rVar.m();
        final nj2 nj2VarG = rVar.g();
        this.c.execute(new Runnable() { // from class: fj
            @Override // java.lang.Runnable
            public final void run() {
                this.a.T(strK, i22VarM, nj2VarG);
            }
        });
    }

    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public void P(vp vpVar, r10 r10Var, Runnable runnable) {
        this.w.remove(vpVar);
        ListenableFuture listenableFutureF0 = f0(vpVar, false);
        r10Var.c();
        ri0.n(Arrays.asList(listenableFutureF0, r10Var.i())).addListener(runnable, go.a());
    }

    @Override // androidx.camera.core.r.d
    public void f(r rVar) {
        rn1.g(rVar);
        final String strK = K(rVar);
        final i22 i22VarM = rVar.m();
        final nj2 nj2VarG = rVar.g();
        this.c.execute(new Runnable() { // from class: aj
            @Override // java.lang.Runnable
            public final void run() {
                this.a.U(strK, i22VarM, nj2VarG);
            }
        });
    }

    public ListenableFuture f0(wp wpVar, boolean z) {
        wpVar.close();
        ListenableFuture listenableFutureD = wpVar.d(z);
        F("Releasing session in state " + this.e.name());
        this.t.put(wpVar, listenableFutureD);
        ri0.b(listenableFutureD, new a(wpVar), go.a());
        return listenableFutureD;
    }

    @Override // defpackage.wm
    public cg1 g() {
        return this.f;
    }

    public final void g0() {
        if (this.x != null) {
            this.a.s(this.x.c() + this.x.hashCode());
            this.a.t(this.x.c() + this.x.hashCode());
            this.x.b();
            this.x = null;
        }
    }

    @Override // defpackage.wm
    public bm h() {
        return this.i;
    }

    public void h0(boolean z) {
        rn1.i(this.q != null);
        F("Resetting Capture Session");
        wp wpVar = this.q;
        i22 i22VarG = wpVar.g();
        List listE = wpVar.e();
        wp wpVarX = X();
        this.q = wpVarX;
        wpVarX.c(i22VarG);
        this.q.f(listE);
        f0(wpVar, z);
    }

    @Override // defpackage.wm
    public vl i() {
        return this.B;
    }

    public void i0(f fVar) {
        j0(fVar, null);
    }

    @Override // defpackage.wm
    public void j(final boolean z) {
        this.c.execute(new Runnable() { // from class: xi
            @Override // java.lang.Runnable
            public final void run() {
                this.a.W(z);
            }
        });
    }

    public void j0(f fVar, mn.a aVar) {
        k0(fVar, aVar, true);
    }

    @Override // defpackage.wm
    public void k(Collection collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        this.i.P();
        Y(new ArrayList(arrayList));
        final ArrayList arrayList2 = new ArrayList(m0(arrayList));
        try {
            this.c.execute(new Runnable() { // from class: cj
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.N(arrayList2);
                }
            });
        } catch (RejectedExecutionException e2) {
            G("Unable to attach use cases.", e2);
            this.i.y();
        }
    }

    public void k0(f fVar, mn.a aVar, boolean z) {
        wm.a aVar2;
        F("Transitioning camera internal state: " + this.e + " --> " + fVar);
        this.e = fVar;
        switch (c.a[fVar.ordinal()]) {
            case 1:
                aVar2 = wm.a.CLOSED;
                break;
            case 2:
                aVar2 = wm.a.PENDING_OPEN;
                break;
            case 3:
                aVar2 = wm.a.CLOSING;
                break;
            case 4:
                aVar2 = wm.a.OPEN;
                break;
            case 5:
            case 6:
                aVar2 = wm.a.OPENING;
                break;
            case 7:
                aVar2 = wm.a.RELEASING;
                break;
            case 8:
                aVar2 = wm.a.RELEASED;
                break;
            default:
                throw new IllegalStateException("Unknown state: " + fVar);
        }
        this.v.c(this, aVar2, z);
        this.f.g(aVar2);
        this.g.c(aVar2, aVar);
    }

    @Override // defpackage.wm
    public void l(Collection collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        final ArrayList arrayList2 = new ArrayList(m0(arrayList));
        Z(new ArrayList(arrayList));
        this.c.execute(new Runnable() { // from class: bj
            @Override // java.lang.Runnable
            public final void run() {
                this.a.Q(arrayList2);
            }
        });
    }

    public void l0(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ep epVar = (ep) it.next();
            ep.a aVarK = ep.a.k(epVar);
            if (epVar.g() == 5 && epVar.c() != null) {
                aVarK.n(epVar.c());
            }
            if (!epVar.e().isEmpty() || !epVar.h() || A(aVarK)) {
                arrayList.add(aVarK.h());
            }
        }
        F("Issue capture request");
        this.q.f(arrayList);
    }

    @Override // defpackage.wm
    public vm m() {
        return this.m;
    }

    public final Collection m0(Collection collection) {
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(h.b((r) it.next()));
        }
        return arrayList;
    }

    @Override // androidx.camera.core.r.d
    public void n(r rVar) {
        rn1.g(rVar);
        final String strK = K(rVar);
        this.c.execute(new Runnable() { // from class: wi
            @Override // java.lang.Runnable
            public final void run() {
                this.a.S(strK);
            }
        });
    }

    public final void n0(Collection collection) {
        Size sizeD;
        boolean zIsEmpty = this.a.g().isEmpty();
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        Rational rational = null;
        while (it.hasNext()) {
            h hVar = (h) it.next();
            if (!this.a.l(hVar.f())) {
                this.a.r(hVar.f(), hVar.c(), hVar.e());
                arrayList.add(hVar.f());
                if (hVar.g() == m.class && (sizeD = hVar.d()) != null) {
                    rational = new Rational(sizeD.getWidth(), sizeD.getHeight());
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        F("Use cases [" + TextUtils.join(", ", arrayList) + "] now ATTACHED");
        if (zIsEmpty) {
            this.i.h0(true);
            this.i.P();
        }
        z();
        s0();
        r0();
        h0(false);
        if (this.e == f.OPENED) {
            b0();
        } else {
            c0();
        }
        if (rational != null) {
            this.i.i0(rational);
        }
    }

    /* renamed from: o0, reason: merged with bridge method [inline-methods] */
    public final void Q(Collection collection) {
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            h hVar = (h) it.next();
            if (this.a.l(hVar.f())) {
                this.a.p(hVar.f());
                arrayList.add(hVar.f());
                if (hVar.g() == m.class) {
                    z = true;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        F("Use cases [" + TextUtils.join(", ", arrayList) + "] now DETACHED for camera");
        if (z) {
            this.i.i0(null);
        }
        z();
        if (this.a.h().isEmpty()) {
            this.i.k0(false);
        } else {
            s0();
        }
        if (this.a.g().isEmpty()) {
            this.i.y();
            h0(false);
            this.i.h0(false);
            this.q = X();
            C();
            return;
        }
        r0();
        h0(false);
        if (this.e == f.OPENED) {
            b0();
        }
    }

    public void p0(boolean z) {
        F("Attempting to force open the camera.");
        if (this.v.f(this)) {
            a0(z);
        } else {
            F("No cameras available. Waiting for available camera before opening camera.");
            i0(f.PENDING_OPEN);
        }
    }

    public void q0(boolean z) {
        F("Attempting to open the camera.");
        if (this.u.b() && this.v.f(this)) {
            a0(z);
        } else {
            F("No cameras available. Waiting for available camera before opening camera.");
            i0(f.PENDING_OPEN);
        }
    }

    public void r0() {
        i22.g gVarD = this.a.d();
        if (!gVarD.e()) {
            this.i.g0();
            this.q.c(this.i.G());
            return;
        }
        this.i.j0(gVarD.c().l());
        gVarD.a(this.i.G());
        this.q.c(gVarD.c());
    }

    public final void s0() {
        Iterator it = this.a.h().iterator();
        boolean zR = false;
        while (it.hasNext()) {
            zR |= ((nj2) it.next()).r(false);
        }
        this.i.k0(zR);
    }

    public String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.m.a());
    }

    public final void y() {
        if (this.x != null) {
            this.a.r(this.x.c() + this.x.hashCode(), this.x.e(), this.x.f());
            this.a.q(this.x.c() + this.x.hashCode(), this.x.e(), this.x.f());
        }
    }

    public final void z() {
        i22 i22VarC = this.a.f().c();
        ep epVarH = i22VarC.h();
        int size = epVarH.e().size();
        int size2 = i22VarC.k().size();
        if (i22VarC.k().isEmpty()) {
            return;
        }
        if (epVarH.e().isEmpty()) {
            if (this.x == null) {
                this.x = new hb1(this.m.m(), this.E);
            }
            y();
        } else {
            if (size2 == 1 && size == 1) {
                g0();
                return;
            }
            if (size >= 2) {
                g0();
                return;
            }
            b41.a("Camera2CameraImpl", "mMeteringRepeating is ATTACHED, SessionConfig Surfaces: " + size2 + ", CaptureConfig Surfaces: " + size);
        }
    }
}
