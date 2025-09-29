package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.ArrayMap;
import android.util.Rational;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.am;
import defpackage.bm;
import defpackage.ep;
import defpackage.hk;
import defpackage.i22;
import defpackage.nh;
import defpackage.rp;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public class ti implements bm {
    public final b b;
    public final Executor c;
    public final Object d = new Object();
    public final sl e;
    public final bm.c f;
    public final i22.b g;
    public final rf0 h;
    public final dr2 i;
    public final mf2 j;
    public final za0 k;
    public gr2 l;
    public final ei m;
    public final pj n;
    public int o;
    public volatile boolean p;
    public volatile int q;
    public final e3 r;
    public final fa s;
    public final AtomicLong t;
    public volatile ListenableFuture u;
    public int v;
    public long w;
    public final a x;

    public static final class a extends ok {
        public Set a = new HashSet();
        public Map b = new ArrayMap();

        @Override // defpackage.ok
        public void a() {
            for (final ok okVar : this.a) {
                try {
                    ((Executor) this.b.get(okVar)).execute(new Runnable() { // from class: ri
                        @Override // java.lang.Runnable
                        public final void run() {
                            okVar.a();
                        }
                    });
                } catch (RejectedExecutionException e) {
                    b41.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCancelled.", e);
                }
            }
        }

        @Override // defpackage.ok
        public void b(final vk vkVar) {
            for (final ok okVar : this.a) {
                try {
                    ((Executor) this.b.get(okVar)).execute(new Runnable() { // from class: si
                        @Override // java.lang.Runnable
                        public final void run() {
                            okVar.b(vkVar);
                        }
                    });
                } catch (RejectedExecutionException e) {
                    b41.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCompleted.", e);
                }
            }
        }

        @Override // defpackage.ok
        public void c(final pk pkVar) {
            for (final ok okVar : this.a) {
                try {
                    ((Executor) this.b.get(okVar)).execute(new Runnable() { // from class: qi
                        @Override // java.lang.Runnable
                        public final void run() {
                            okVar.c(pkVar);
                        }
                    });
                } catch (RejectedExecutionException e) {
                    b41.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureFailed.", e);
                }
            }
        }

        public void g(Executor executor, ok okVar) {
            this.a.add(okVar);
            this.b.put(okVar, executor);
        }

        public void k(ok okVar) {
            this.a.remove(okVar);
            this.b.remove(okVar);
        }
    }

    public static final class b extends CameraCaptureSession.CaptureCallback {
        public final Set a = new HashSet();
        public final Executor b;

        public b(Executor executor) {
            this.b = executor;
        }

        public void b(c cVar) {
            this.a.add(cVar);
        }

        public final /* synthetic */ void c(TotalCaptureResult totalCaptureResult) {
            HashSet hashSet = new HashSet();
            for (c cVar : this.a) {
                if (cVar.a(totalCaptureResult)) {
                    hashSet.add(cVar);
                }
            }
            if (hashSet.isEmpty()) {
                return;
            }
            this.a.removeAll(hashSet);
        }

        public void d(c cVar) {
            this.a.remove(cVar);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, final TotalCaptureResult totalCaptureResult) {
            this.b.execute(new Runnable() { // from class: ui
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c(totalCaptureResult);
                }
            });
        }
    }

    public interface c {
        boolean a(TotalCaptureResult totalCaptureResult);
    }

    public ti(sl slVar, ScheduledExecutorService scheduledExecutorService, Executor executor, bm.c cVar, rr1 rr1Var) {
        i22.b bVar = new i22.b();
        this.g = bVar;
        this.o = 0;
        this.p = false;
        this.q = 2;
        this.t = new AtomicLong(0L);
        this.u = ri0.h(null);
        this.v = 1;
        this.w = 0L;
        a aVar = new a();
        this.x = aVar;
        this.e = slVar;
        this.f = cVar;
        this.c = executor;
        b bVar2 = new b(executor);
        this.b = bVar2;
        bVar.s(this.v);
        bVar.i(cp.d(bVar2));
        bVar.i(aVar);
        this.k = new za0(this, slVar, executor);
        this.h = new rf0(this, scheduledExecutorService, executor, rr1Var);
        this.i = new dr2(this, slVar, executor);
        this.j = new mf2(this, slVar, executor);
        this.l = new kr2(slVar);
        this.r = new e3(rr1Var);
        this.s = new fa(rr1Var);
        this.m = new ei(this, executor);
        this.n = new pj(this, slVar, rr1Var, executor);
        executor.execute(new Runnable() { // from class: ki
            @Override // java.lang.Runnable
            public final void run() {
                this.a.X();
            }
        });
    }

    public static boolean S(TotalCaptureResult totalCaptureResult, long j) {
        Long l;
        if (totalCaptureResult.getRequest() == null) {
            return false;
        }
        Object tag = totalCaptureResult.getRequest().getTag();
        return (tag instanceof hb2) && (l = (Long) ((hb2) tag).c("CameraControlSessionUpdateId")) != null && l.longValue() >= j;
    }

    public static /* synthetic */ void U() {
    }

    public static /* synthetic */ void W() {
    }

    public static /* synthetic */ boolean c0(long j, nh.a aVar, TotalCaptureResult totalCaptureResult) {
        if (!S(totalCaptureResult, j)) {
            return false;
        }
        aVar.c(null);
        return true;
    }

    public Rect A() {
        return this.i.g();
    }

    public int B() {
        return this.q;
    }

    public rf0 C() {
        return this.h;
    }

    public int D() {
        Integer num = (Integer) this.e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AE);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public int E() {
        Integer num = (Integer) this.e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public int F() {
        Integer num = (Integer) this.e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AWB);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public i22 G() {
        this.g.s(this.v);
        this.g.q(H());
        Object objO = this.m.k().O(null);
        if (objO != null && (objO instanceof Integer)) {
            this.g.l("Camera2CameraControl", objO);
        }
        this.g.l("CameraControlSessionUpdateId", Long.valueOf(this.w));
        return this.g.m();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0070 A[LOOP:0: B:12:0x006a->B:14:0x0070, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.ov H() {
        /*
            r7 = this;
            hk$a r0 = new hk$a
            r0.<init>()
            android.hardware.camera2.CaptureRequest$Key r1 = android.hardware.camera2.CaptureRequest.CONTROL_MODE
            r2 = 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r0.d(r1, r3)
            rf0 r1 = r7.h
            r1.k(r0)
            e3 r1 = r7.r
            r1.a(r0)
            dr2 r1 = r7.i
            r1.e(r0)
            boolean r1 = r7.p
            r3 = 2
            if (r1 == 0) goto L2d
            android.hardware.camera2.CaptureRequest$Key r1 = android.hardware.camera2.CaptureRequest.FLASH_MODE
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.d(r1, r3)
            goto L33
        L2d:
            int r1 = r7.q
            if (r1 == 0) goto L37
            if (r1 == r2) goto L35
        L33:
            r1 = r2
            goto L3d
        L35:
            r1 = 3
            goto L3d
        L37:
            fa r1 = r7.s
            int r1 = r1.a(r3)
        L3d:
            android.hardware.camera2.CaptureRequest$Key r3 = android.hardware.camera2.CaptureRequest.CONTROL_AE_MODE
            int r1 = r7.I(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.d(r3, r1)
            android.hardware.camera2.CaptureRequest$Key r1 = android.hardware.camera2.CaptureRequest.CONTROL_AWB_MODE
            int r2 = r7.K(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.d(r1, r2)
            za0 r1 = r7.k
            r1.c(r0)
            ei r1 = r7.m
            hk r1 = r1.k()
            java.util.Set r2 = r1.d()
            java.util.Iterator r2 = r2.iterator()
        L6a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L84
            java.lang.Object r3 = r2.next()
            ov$a r3 = (ov.a) r3
            mc1 r4 = r0.b()
            ov$c r5 = ov.c.ALWAYS_OVERRIDE
            java.lang.Object r6 = r1.f(r3)
            r4.C(r3, r5, r6)
            goto L6a
        L84:
            hk r0 = r0.a()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti.H():ov");
    }

    public int I(int i) {
        int[] iArr = (int[]) this.e.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        return R(i, iArr) ? i : R(1, iArr) ? 1 : 0;
    }

    public int J(int i) {
        int[] iArr = (int[]) this.e.a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (R(i, iArr)) {
            return i;
        }
        if (R(4, iArr)) {
            return 4;
        }
        return R(1, iArr) ? 1 : 0;
    }

    public final int K(int i) {
        int[] iArr = (int[]) this.e.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        return R(i, iArr) ? i : R(1, iArr) ? 1 : 0;
    }

    public mf2 L() {
        return this.j;
    }

    public int M() {
        int i;
        synchronized (this.d) {
            i = this.o;
        }
        return i;
    }

    public dr2 N() {
        return this.i;
    }

    public gr2 O() {
        return this.l;
    }

    public void P() {
        synchronized (this.d) {
            this.o++;
        }
    }

    public final boolean Q() {
        return M() > 0;
    }

    public final boolean R(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i == i2) {
                return true;
            }
        }
        return false;
    }

    public boolean T() {
        return this.p;
    }

    public final /* synthetic */ void V(Executor executor, ok okVar) {
        this.x.g(executor, okVar);
    }

    public final /* synthetic */ void X() {
        w(this.m.l());
    }

    public final /* synthetic */ void Y(ok okVar) {
        this.x.k(okVar);
    }

    public final /* synthetic */ ListenableFuture Z(List list, int i, int i2, int i3, Void r5) {
        return this.n.e(list, i, i2, i3);
    }

    @Override // defpackage.bm
    public void a(i22.b bVar) {
        this.l.a(bVar);
    }

    public final /* synthetic */ void a0(nh.a aVar) {
        ri0.k(p0(o0()), aVar);
    }

    @Override // defpackage.am
    public ListenableFuture b(boolean z) {
        return !Q() ? ri0.f(new am.a("Camera is not active.")) : ri0.j(this.j.d(z));
    }

    public final /* synthetic */ Object b0(final nh.a aVar) {
        this.c.execute(new Runnable() { // from class: mi
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a0(aVar);
            }
        });
        return "updateSessionConfigAsync";
    }

    @Override // defpackage.am
    public ListenableFuture c(float f) {
        return !Q() ? ri0.f(new am.a("Camera is not active.")) : ri0.j(this.i.q(f));
    }

    @Override // defpackage.bm
    public void d(ov ovVar) {
        this.m.g(rp.a.e(ovVar).d()).addListener(new Runnable() { // from class: li
            @Override // java.lang.Runnable
            public final void run() {
                ti.U();
            }
        }, go.a());
    }

    public final /* synthetic */ Object d0(final long j, final nh.a aVar) {
        w(new c() { // from class: gi
            @Override // ti.c
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                return ti.c0(j, aVar, totalCaptureResult);
            }
        });
        return "waitForSessionUpdateId:" + j;
    }

    @Override // defpackage.bm
    public ListenableFuture e(final List list, final int i, final int i2) {
        if (Q()) {
            final int iB = B();
            return oi0.a(ri0.j(this.u)).e(new u9() { // from class: ji
                @Override // defpackage.u9
                public final ListenableFuture apply(Object obj) {
                    return this.a.Z(list, i, iB, i2, (Void) obj);
                }
            }, this.c);
        }
        b41.k("Camera2CameraControlImp", "Camera is not active.");
        return ri0.f(new am.a("Camera is not active."));
    }

    public void e0(c cVar) {
        this.b.d(cVar);
    }

    @Override // defpackage.am
    public ListenableFuture f() {
        return !Q() ? ri0.f(new am.a("Camera is not active.")) : ri0.j(this.h.m());
    }

    public void f0(final ok okVar) {
        this.c.execute(new Runnable() { // from class: pi
            @Override // java.lang.Runnable
            public final void run() {
                this.a.Y(okVar);
            }
        });
    }

    @Override // defpackage.am
    public ListenableFuture g(float f) {
        return !Q() ? ri0.f(new am.a("Camera is not active.")) : ri0.j(this.i.r(f));
    }

    public void g0() {
        j0(1);
    }

    @Override // defpackage.bm
    public Rect h() {
        return (Rect) rn1.g((Rect) this.e.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }

    public void h0(boolean z) {
        this.h.P(z);
        this.i.p(z);
        this.j.j(z);
        this.k.b(z);
        this.m.s(z);
    }

    @Override // defpackage.bm
    public void i(int i) {
        if (!Q()) {
            b41.k("Camera2CameraControlImp", "Camera is not active.");
            return;
        }
        this.q = i;
        gr2 gr2Var = this.l;
        boolean z = true;
        if (this.q != 1 && this.q != 0) {
            z = false;
        }
        gr2Var.d(z);
        this.u = n0();
    }

    public void i0(Rational rational) {
        this.h.Q(rational);
    }

    @Override // defpackage.bm
    public ov j() {
        return this.m.k();
    }

    public void j0(int i) {
        this.v = i;
        this.h.R(i);
        this.n.d(this.v);
    }

    @Override // defpackage.am
    public ListenableFuture k(gf0 gf0Var) {
        return !Q() ? ri0.f(new am.a("Camera is not active.")) : ri0.j(this.h.T(gf0Var));
    }

    public void k0(boolean z) {
        this.l.e(z);
    }

    @Override // defpackage.bm
    public void l() {
        this.m.i().addListener(new Runnable() { // from class: hi
            @Override // java.lang.Runnable
            public final void run() {
                ti.W();
            }
        }, go.a());
    }

    public void l0(List list) {
        this.f.b(list);
    }

    public void m0() {
        this.c.execute(new Runnable() { // from class: ni
            @Override // java.lang.Runnable
            public final void run() {
                this.a.o0();
            }
        });
    }

    public ListenableFuture n0() {
        return ri0.j(nh.a(new nh.c() { // from class: fi
            @Override // nh.c
            public final Object a(nh.a aVar) {
                return this.a.b0(aVar);
            }
        }));
    }

    public long o0() {
        this.w = this.t.getAndIncrement();
        this.f.a();
        return this.w;
    }

    public final ListenableFuture p0(final long j) {
        return nh.a(new nh.c() { // from class: oi
            @Override // nh.c
            public final Object a(nh.a aVar) {
                return this.a.d0(j, aVar);
            }
        });
    }

    public void w(c cVar) {
        this.b.b(cVar);
    }

    public void x(final Executor executor, final ok okVar) {
        this.c.execute(new Runnable() { // from class: ii
            @Override // java.lang.Runnable
            public final void run() {
                this.a.V(executor, okVar);
            }
        });
    }

    public void y() {
        synchronized (this.d) {
            try {
                int i = this.o;
                if (i == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                this.o = i - 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void z(boolean z) {
        this.p = z;
        if (!z) {
            ep.a aVar = new ep.a();
            aVar.p(this.v);
            aVar.q(true);
            hk.a aVar2 = new hk.a();
            aVar2.d(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(I(1)));
            aVar2.d(CaptureRequest.FLASH_MODE, 0);
            aVar.e(aVar2.a());
            l0(Collections.singletonList(aVar.h()));
        }
        o0();
    }
}
