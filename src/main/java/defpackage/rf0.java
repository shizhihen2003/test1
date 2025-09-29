package defpackage;

import android.graphics.PointF;
import android.graphics.Rect;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.util.Rational;
import cn.leancloud.websocket.OKWebSocketClient;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.am;
import defpackage.bm;
import defpackage.ep;
import defpackage.hk;
import defpackage.nh;
import defpackage.ti;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class rf0 {
    public static final MeteringRectangle[] v = new MeteringRectangle[0];
    public final ti a;
    public final Executor b;
    public final ScheduledExecutorService c;
    public final fb1 f;
    public ScheduledFuture i;
    public ScheduledFuture j;
    public MeteringRectangle[] q;
    public MeteringRectangle[] r;
    public MeteringRectangle[] s;
    public nh.a t;
    public nh.a u;
    public volatile boolean d = false;
    public volatile Rational e = null;
    public boolean g = false;
    public Integer h = 0;
    public long k = 0;
    public boolean l = false;
    public boolean m = false;
    public int n = 1;
    public ti.c o = null;
    public ti.c p = null;

    public class a extends ok {
        public final /* synthetic */ nh.a a;

        public a(nh.a aVar) {
            this.a = aVar;
        }

        @Override // defpackage.ok
        public void a() {
            nh.a aVar = this.a;
            if (aVar != null) {
                aVar.f(new am.a("Camera is closed"));
            }
        }

        @Override // defpackage.ok
        public void b(vk vkVar) {
            nh.a aVar = this.a;
            if (aVar != null) {
                aVar.c(vkVar);
            }
        }

        @Override // defpackage.ok
        public void c(pk pkVar) {
            nh.a aVar = this.a;
            if (aVar != null) {
                aVar.f(new bm.b(pkVar));
            }
        }
    }

    public class b extends ok {
        public final /* synthetic */ nh.a a;

        public b(nh.a aVar) {
            this.a = aVar;
        }

        @Override // defpackage.ok
        public void a() {
            nh.a aVar = this.a;
            if (aVar != null) {
                aVar.f(new am.a("Camera is closed"));
            }
        }

        @Override // defpackage.ok
        public void b(vk vkVar) {
            nh.a aVar = this.a;
            if (aVar != null) {
                aVar.c(null);
            }
        }

        @Override // defpackage.ok
        public void c(pk pkVar) {
            nh.a aVar = this.a;
            if (aVar != null) {
                aVar.f(new bm.b(pkVar));
            }
        }
    }

    public rf0(ti tiVar, ScheduledExecutorService scheduledExecutorService, Executor executor, rr1 rr1Var) {
        MeteringRectangle[] meteringRectangleArr = v;
        this.q = meteringRectangleArr;
        this.r = meteringRectangleArr;
        this.s = meteringRectangleArr;
        this.t = null;
        this.u = null;
        this.a = tiVar;
        this.b = executor;
        this.c = scheduledExecutorService;
        this.f = new fb1(rr1Var);
    }

    public static boolean D(db1 db1Var) {
        return db1Var.c() >= 0.0f && db1Var.c() <= 1.0f && db1Var.d() >= 0.0f && db1Var.d() <= 1.0f;
    }

    public static int O(int i, int i2, int i3) {
        return Math.min(Math.max(i, i3), i2);
    }

    public static PointF y(db1 db1Var, Rational rational, Rational rational2, int i, fb1 fb1Var) {
        if (db1Var.b() != null) {
            rational2 = db1Var.b();
        }
        PointF pointFA = fb1Var.a(db1Var, i);
        if (!rational2.equals(rational)) {
            if (rational2.compareTo(rational) > 0) {
                float fDoubleValue = (float) (rational2.doubleValue() / rational.doubleValue());
                pointFA.y = (((float) ((fDoubleValue - 1.0d) / 2.0d)) + pointFA.y) * (1.0f / fDoubleValue);
            } else {
                float fDoubleValue2 = (float) (rational.doubleValue() / rational2.doubleValue());
                pointFA.x = (((float) ((fDoubleValue2 - 1.0d) / 2.0d)) + pointFA.x) * (1.0f / fDoubleValue2);
            }
        }
        return pointFA;
    }

    public static MeteringRectangle z(db1 db1Var, PointF pointF, Rect rect) {
        int iWidth = (int) (rect.left + (pointF.x * rect.width()));
        int iHeight = (int) (rect.top + (pointF.y * rect.height()));
        int iA = ((int) (db1Var.a() * rect.width())) / 2;
        int iA2 = ((int) (db1Var.a() * rect.height())) / 2;
        Rect rect2 = new Rect(iWidth - iA, iHeight - iA2, iWidth + iA, iHeight + iA2);
        rect2.left = O(rect2.left, rect.right, rect.left);
        rect2.right = O(rect2.right, rect.right, rect.left);
        rect2.top = O(rect2.top, rect.bottom, rect.top);
        rect2.bottom = O(rect2.bottom, rect.bottom, rect.top);
        return new MeteringRectangle(rect2, OKWebSocketClient.CODE.NORMAL_CLOSE);
    }

    public final List A(List list, int i, Rational rational, Rect rect, int i2) {
        if (list.isEmpty() || i == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Rational rational2 = new Rational(rect.width(), rect.height());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            db1 db1Var = (db1) it.next();
            if (arrayList.size() == i) {
                break;
            }
            if (D(db1Var)) {
                MeteringRectangle meteringRectangleZ = z(db1Var, y(db1Var, rational2, rational, i2, this.f), rect);
                if (meteringRectangleZ.getWidth() != 0 && meteringRectangleZ.getHeight() != 0) {
                    arrayList.add(meteringRectangleZ);
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final boolean B() {
        return this.a.J(1) == 1;
    }

    public boolean C(gf0 gf0Var) {
        Rect rectA = this.a.A();
        Rational rationalX = x();
        return (A(gf0Var.c(), this.a.E(), rationalX, rectA, 1).isEmpty() && A(gf0Var.b(), this.a.D(), rationalX, rectA, 2).isEmpty() && A(gf0Var.d(), this.a.F(), rationalX, rectA, 4).isEmpty()) ? false : true;
    }

    public final /* synthetic */ Object F(final nh.a aVar) {
        this.b.execute(new Runnable() { // from class: nf0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.E(aVar);
            }
        });
        return "cancelFocusAndMetering";
    }

    public final /* synthetic */ boolean G(int i, long j, TotalCaptureResult totalCaptureResult) {
        if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)).intValue() != i || !ti.S(totalCaptureResult, j)) {
            return false;
        }
        r();
        return true;
    }

    public final /* synthetic */ boolean H(boolean z, long j, TotalCaptureResult totalCaptureResult) {
        Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
        if (S()) {
            if (!z || num == null) {
                this.m = true;
                this.l = true;
            } else if (this.h.intValue() == 3) {
                if (num.intValue() == 4) {
                    this.m = true;
                    this.l = true;
                } else if (num.intValue() == 5) {
                    this.m = false;
                    this.l = true;
                }
            }
        }
        if (this.l && ti.S(totalCaptureResult, j)) {
            q(this.m);
            return true;
        }
        if (!this.h.equals(num) && num != null) {
            this.h = num;
        }
        return false;
    }

    public final /* synthetic */ void I(long j) {
        if (j == this.k) {
            this.m = false;
            q(false);
        }
    }

    public final /* synthetic */ void J(final long j) {
        this.b.execute(new Runnable() { // from class: if0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.I(j);
            }
        });
    }

    public final /* synthetic */ void K(long j) {
        if (j == this.k) {
            o();
        }
    }

    public final /* synthetic */ void L(final long j) {
        this.b.execute(new Runnable() { // from class: hf0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.K(j);
            }
        });
    }

    public final /* synthetic */ Object N(final gf0 gf0Var, final long j, final nh.a aVar) {
        this.b.execute(new Runnable() { // from class: mf0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.M(aVar, gf0Var, j);
            }
        });
        return "startFocusAndMetering";
    }

    public void P(boolean z) {
        if (z == this.d) {
            return;
        }
        this.d = z;
        if (this.d) {
            return;
        }
        o();
    }

    public void Q(Rational rational) {
        this.e = rational;
    }

    public void R(int i) {
        this.n = i;
    }

    public final boolean S() {
        return this.q.length > 0;
    }

    public ListenableFuture T(gf0 gf0Var) {
        return U(gf0Var, 5000L);
    }

    public ListenableFuture U(final gf0 gf0Var, final long j) {
        return nh.a(new nh.c() { // from class: jf0
            @Override // nh.c
            public final Object a(nh.a aVar) {
                return this.a.N(gf0Var, j, aVar);
            }
        });
    }

    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public void M(nh.a aVar, gf0 gf0Var, long j) {
        if (!this.d) {
            aVar.f(new am.a("Camera is not active."));
            return;
        }
        Rect rectA = this.a.A();
        Rational rationalX = x();
        List listA = A(gf0Var.c(), this.a.E(), rationalX, rectA, 1);
        List listA2 = A(gf0Var.b(), this.a.D(), rationalX, rectA, 2);
        List listA3 = A(gf0Var.d(), this.a.F(), rationalX, rectA, 4);
        if (listA.isEmpty() && listA2.isEmpty() && listA3.isEmpty()) {
            aVar.f(new IllegalArgumentException("None of the specified AF/AE/AWB MeteringPoints is supported on this camera."));
            return;
        }
        u("Cancelled by another startFocusAndMetering()");
        v("Cancelled by another startFocusAndMetering()");
        s();
        this.t = aVar;
        MeteringRectangle[] meteringRectangleArr = v;
        t((MeteringRectangle[]) listA.toArray(meteringRectangleArr), (MeteringRectangle[]) listA2.toArray(meteringRectangleArr), (MeteringRectangle[]) listA3.toArray(meteringRectangleArr), gf0Var, j);
    }

    public void W(nh.a aVar) {
        if (!this.d) {
            if (aVar != null) {
                aVar.f(new am.a("Camera is not active."));
                return;
            }
            return;
        }
        ep.a aVar2 = new ep.a();
        aVar2.p(this.n);
        aVar2.q(true);
        hk.a aVar3 = new hk.a();
        aVar3.d(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
        aVar2.e(aVar3.a());
        aVar2.c(new b(aVar));
        this.a.l0(Collections.singletonList(aVar2.h()));
    }

    public void X(nh.a aVar, boolean z) {
        if (!this.d) {
            if (aVar != null) {
                aVar.f(new am.a("Camera is not active."));
                return;
            }
            return;
        }
        ep.a aVar2 = new ep.a();
        aVar2.p(this.n);
        aVar2.q(true);
        hk.a aVar3 = new hk.a();
        aVar3.d(CaptureRequest.CONTROL_AF_TRIGGER, 1);
        if (z) {
            aVar3.d(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(this.a.I(1)));
        }
        aVar2.e(aVar3.a());
        aVar2.c(new a(aVar));
        this.a.l0(Collections.singletonList(aVar2.h()));
    }

    public void k(hk.a aVar) {
        aVar.d(CaptureRequest.CONTROL_AF_MODE, Integer.valueOf(this.a.J(this.g ? 1 : w())));
        MeteringRectangle[] meteringRectangleArr = this.q;
        if (meteringRectangleArr.length != 0) {
            aVar.d(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr);
        }
        MeteringRectangle[] meteringRectangleArr2 = this.r;
        if (meteringRectangleArr2.length != 0) {
            aVar.d(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr2);
        }
        MeteringRectangle[] meteringRectangleArr3 = this.s;
        if (meteringRectangleArr3.length != 0) {
            aVar.d(CaptureRequest.CONTROL_AWB_REGIONS, meteringRectangleArr3);
        }
    }

    public void l(boolean z, boolean z2) {
        if (this.d) {
            ep.a aVar = new ep.a();
            aVar.q(true);
            aVar.p(this.n);
            hk.a aVar2 = new hk.a();
            if (z) {
                aVar2.d(CaptureRequest.CONTROL_AF_TRIGGER, 2);
            }
            if (z2) {
                aVar2.d(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 2);
            }
            aVar.e(aVar2.a());
            this.a.l0(Collections.singletonList(aVar.h()));
        }
    }

    public ListenableFuture m() {
        return nh.a(new nh.c() { // from class: kf0
            @Override // nh.c
            public final Object a(nh.a aVar) {
                return this.a.F(aVar);
            }
        });
    }

    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void E(nh.a aVar) {
        v("Cancelled by another cancelFocusAndMetering()");
        u("Cancelled by cancelFocusAndMetering()");
        this.u = aVar;
        s();
        p();
        if (S()) {
            l(true, false);
        }
        MeteringRectangle[] meteringRectangleArr = v;
        this.q = meteringRectangleArr;
        this.r = meteringRectangleArr;
        this.s = meteringRectangleArr;
        this.g = false;
        final long jO0 = this.a.o0();
        if (this.u != null) {
            final int iJ = this.a.J(w());
            ti.c cVar = new ti.c() { // from class: lf0
                @Override // ti.c
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    return this.a.G(iJ, jO0, totalCaptureResult);
                }
            };
            this.p = cVar;
            this.a.w(cVar);
        }
    }

    public void o() {
        E(null);
    }

    public final void p() {
        ScheduledFuture scheduledFuture = this.j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.j = null;
        }
    }

    public void q(boolean z) {
        p();
        nh.a aVar = this.t;
        if (aVar != null) {
            aVar.c(sf0.a(z));
            this.t = null;
        }
    }

    public final void r() {
        nh.a aVar = this.u;
        if (aVar != null) {
            aVar.c(null);
            this.u = null;
        }
    }

    public final void s() {
        ScheduledFuture scheduledFuture = this.i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.i = null;
        }
    }

    public final void t(MeteringRectangle[] meteringRectangleArr, MeteringRectangle[] meteringRectangleArr2, MeteringRectangle[] meteringRectangleArr3, gf0 gf0Var, long j) {
        final long jO0;
        this.a.e0(this.o);
        s();
        p();
        this.q = meteringRectangleArr;
        this.r = meteringRectangleArr2;
        this.s = meteringRectangleArr3;
        if (S()) {
            this.g = true;
            this.l = false;
            this.m = false;
            jO0 = this.a.o0();
            X(null, true);
        } else {
            this.g = false;
            this.l = true;
            this.m = false;
            jO0 = this.a.o0();
        }
        this.h = 0;
        final boolean zB = B();
        ti.c cVar = new ti.c() { // from class: of0
            @Override // ti.c
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                return this.a.H(zB, jO0, totalCaptureResult);
            }
        };
        this.o = cVar;
        this.a.w(cVar);
        final long j2 = this.k + 1;
        this.k = j2;
        Runnable runnable = new Runnable() { // from class: pf0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.J(j2);
            }
        };
        ScheduledExecutorService scheduledExecutorService = this.c;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.j = scheduledExecutorService.schedule(runnable, j, timeUnit);
        if (gf0Var.e()) {
            this.i = this.c.schedule(new Runnable() { // from class: qf0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.L(j2);
                }
            }, gf0Var.a(), timeUnit);
        }
    }

    public final void u(String str) {
        this.a.e0(this.o);
        nh.a aVar = this.t;
        if (aVar != null) {
            aVar.f(new am.a(str));
            this.t = null;
        }
    }

    public final void v(String str) {
        this.a.e0(this.p);
        nh.a aVar = this.u;
        if (aVar != null) {
            aVar.f(new am.a(str));
            this.u = null;
        }
    }

    public int w() {
        return this.n != 3 ? 4 : 3;
    }

    public final Rational x() {
        if (this.e != null) {
            return this.e;
        }
        Rect rectA = this.a.A();
        return new Rational(rectA.width(), rectA.height());
    }
}
