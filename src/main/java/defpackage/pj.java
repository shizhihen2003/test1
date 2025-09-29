package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import androidx.arch.core.util.Function;
import androidx.camera.core.j;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.ep;
import defpackage.hk;
import defpackage.nh;
import defpackage.pj;
import defpackage.ti;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class pj {
    public static final Set g = Collections.unmodifiableSet(EnumSet.of(sk.PASSIVE_FOCUSED, sk.PASSIVE_NOT_FOCUSED, sk.LOCKED_FOCUSED, sk.LOCKED_NOT_FOCUSED));
    public static final Set h = Collections.unmodifiableSet(EnumSet.of(tk.CONVERGED, tk.UNKNOWN));
    public static final Set i;
    public static final Set j;
    public final ti a;
    public final sj2 b;
    public final rr1 c;
    public final Executor d;
    public final boolean e;
    public int f = 1;

    public static class a implements d {
        public final ti a;
        public final ej1 b;
        public final int c;
        public boolean d = false;

        public a(ti tiVar, int i, ej1 ej1Var) {
            this.a = tiVar;
            this.c = i;
            this.b = ej1Var;
        }

        public static /* synthetic */ Boolean g(Void r0) {
            return Boolean.TRUE;
        }

        @Override // pj.d
        public ListenableFuture a(TotalCaptureResult totalCaptureResult) {
            if (!pj.b(this.c, totalCaptureResult)) {
                return ri0.h(Boolean.FALSE);
            }
            b41.a("Camera2CapturePipeline", "Trigger AE");
            this.d = true;
            return oi0.a(nh.a(new nh.c() { // from class: nj
                @Override // nh.c
                public final Object a(nh.a aVar) {
                    return this.a.f(aVar);
                }
            })).d(new Function() { // from class: oj
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return pj.a.g((Void) obj);
                }
            }, go.a());
        }

        @Override // pj.d
        public boolean b() {
            return this.c == 0;
        }

        @Override // pj.d
        public void c() {
            if (this.d) {
                b41.a("Camera2CapturePipeline", "cancel TriggerAePreCapture");
                this.a.C().l(false, true);
                this.b.a();
            }
        }

        public final /* synthetic */ Object f(nh.a aVar) {
            this.a.C().W(aVar);
            this.b.b();
            return "AePreCapture";
        }
    }

    public static class b implements d {
        public final ti a;
        public boolean b = false;

        public b(ti tiVar) {
            this.a = tiVar;
        }

        @Override // pj.d
        public ListenableFuture a(TotalCaptureResult totalCaptureResult) {
            Integer num;
            ListenableFuture listenableFutureH = ri0.h(Boolean.TRUE);
            if (totalCaptureResult == null || (num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)) == null) {
                return listenableFutureH;
            }
            int iIntValue = num.intValue();
            if (iIntValue == 1 || iIntValue == 2) {
                b41.a("Camera2CapturePipeline", "TriggerAf? AF mode auto");
                Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num2 != null && num2.intValue() == 0) {
                    b41.a("Camera2CapturePipeline", "Trigger AF");
                    this.b = true;
                    this.a.C().X(null, false);
                }
            }
            return listenableFutureH;
        }

        @Override // pj.d
        public boolean b() {
            return true;
        }

        @Override // pj.d
        public void c() {
            if (this.b) {
                b41.a("Camera2CapturePipeline", "cancel TriggerAF");
                this.a.C().l(true, false);
            }
        }
    }

    public static class c {
        public static final long i;
        public static final long j;
        public final int a;
        public final Executor b;
        public final ti c;
        public final ej1 d;
        public final boolean e;
        public long f = i;
        public final List g = new ArrayList();
        public final d h = new a();

        public class a implements d {
            public a() {
            }

            public static /* synthetic */ Boolean e(List list) {
                return Boolean.valueOf(list.contains(Boolean.TRUE));
            }

            @Override // pj.d
            public ListenableFuture a(TotalCaptureResult totalCaptureResult) {
                ArrayList arrayList = new ArrayList();
                Iterator it = c.this.g.iterator();
                while (it.hasNext()) {
                    arrayList.add(((d) it.next()).a(totalCaptureResult));
                }
                return ri0.o(ri0.c(arrayList), new Function() { // from class: wj
                    @Override // androidx.arch.core.util.Function
                    public final Object apply(Object obj) {
                        return pj.c.a.e((List) obj);
                    }
                }, go.a());
            }

            @Override // pj.d
            public boolean b() {
                Iterator it = c.this.g.iterator();
                while (it.hasNext()) {
                    if (((d) it.next()).b()) {
                        return true;
                    }
                }
                return false;
            }

            @Override // pj.d
            public void c() {
                Iterator it = c.this.g.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).c();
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
                this.a.f(new mp0(3, "Capture request is cancelled because camera is closed", null));
            }

            @Override // defpackage.ok
            public void b(vk vkVar) {
                this.a.c(null);
            }

            @Override // defpackage.ok
            public void c(pk pkVar) {
                this.a.f(new mp0(2, "Capture request failed with reason " + pkVar.a(), null));
            }
        }

        static {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            i = timeUnit.toNanos(1L);
            j = timeUnit.toNanos(5L);
        }

        public c(int i2, Executor executor, ti tiVar, boolean z, ej1 ej1Var) {
            this.a = i2;
            this.b = executor;
            this.c = tiVar;
            this.e = z;
            this.d = ej1Var;
        }

        public static /* synthetic */ boolean k(TotalCaptureResult totalCaptureResult) {
            return pj.a(totalCaptureResult, false);
        }

        public void f(d dVar) {
            this.g.add(dVar);
        }

        public final void g(ep.a aVar) {
            hk.a aVar2 = new hk.a();
            aVar2.d(CaptureRequest.CONTROL_AE_MODE, 3);
            aVar.e(aVar2.a());
        }

        public final void h(ep.a aVar, ep epVar) {
            int i2 = (this.a != 3 || this.e) ? (epVar.g() == -1 || epVar.g() == 5) ? 2 : -1 : 4;
            if (i2 != -1) {
                aVar.p(i2);
            }
        }

        public ListenableFuture i(final List list, final int i2) {
            ListenableFuture listenableFutureH = ri0.h(null);
            if (!this.g.isEmpty()) {
                listenableFutureH = oi0.a(this.h.b() ? pj.f(0L, this.c, null) : ri0.h(null)).e(new u9() { // from class: qj
                    @Override // defpackage.u9
                    public final ListenableFuture apply(Object obj) {
                        return this.a.j(i2, (TotalCaptureResult) obj);
                    }
                }, this.b).e(new u9() { // from class: rj
                    @Override // defpackage.u9
                    public final ListenableFuture apply(Object obj) {
                        return this.a.l((Boolean) obj);
                    }
                }, this.b);
            }
            oi0 oi0VarE = oi0.a(listenableFutureH).e(new u9() { // from class: sj
                @Override // defpackage.u9
                public final ListenableFuture apply(Object obj) {
                    return this.a.m(list, i2, (TotalCaptureResult) obj);
                }
            }, this.b);
            final d dVar = this.h;
            Objects.requireNonNull(dVar);
            oi0VarE.addListener(new Runnable() { // from class: tj
                @Override // java.lang.Runnable
                public final void run() {
                    dVar.c();
                }
            }, this.b);
            return oi0VarE;
        }

        public final /* synthetic */ ListenableFuture j(int i2, TotalCaptureResult totalCaptureResult) {
            if (pj.b(i2, totalCaptureResult)) {
                o(j);
            }
            return this.h.a(totalCaptureResult);
        }

        public final /* synthetic */ ListenableFuture l(Boolean bool) {
            return Boolean.TRUE.equals(bool) ? pj.f(this.f, this.c, new e.a() { // from class: vj
                @Override // pj.e.a
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    return pj.c.k(totalCaptureResult);
                }
            }) : ri0.h(null);
        }

        public final /* synthetic */ ListenableFuture m(List list, int i2, TotalCaptureResult totalCaptureResult) {
            return p(list, i2);
        }

        public final /* synthetic */ Object n(ep.a aVar, nh.a aVar2) {
            aVar.c(new b(aVar2));
            return "submitStillCapture";
        }

        public final void o(long j2) {
            this.f = j2;
        }

        public ListenableFuture p(List list, int i2) {
            j jVarF;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ep epVar = (ep) it.next();
                final ep.a aVarK = ep.a.k(epVar);
                vk vkVarA = (epVar.g() != 5 || this.c.O().c() || this.c.O().b() || (jVarF = this.c.O().f()) == null || !this.c.O().g(jVarF)) ? null : xk.a(jVarF.getImageInfo());
                if (vkVarA != null) {
                    aVarK.n(vkVarA);
                } else {
                    h(aVarK, epVar);
                }
                if (this.d.c(i2)) {
                    g(aVarK);
                }
                arrayList.add(nh.a(new nh.c() { // from class: uj
                    @Override // nh.c
                    public final Object a(nh.a aVar) {
                        return this.a.n(aVarK, aVar);
                    }
                }));
                arrayList2.add(aVarK.h());
            }
            this.c.l0(arrayList2);
            return ri0.c(arrayList);
        }
    }

    public interface d {
        ListenableFuture a(TotalCaptureResult totalCaptureResult);

        boolean b();

        void c();
    }

    public static class e implements ti.c {
        public nh.a a;
        public final long c;
        public final a d;
        public final ListenableFuture b = nh.a(new nh.c() { // from class: xj
            @Override // nh.c
            public final Object a(nh.a aVar) {
                return this.a.d(aVar);
            }
        });
        public volatile Long e = null;

        public interface a {
            boolean a(TotalCaptureResult totalCaptureResult);
        }

        public e(long j, a aVar) {
            this.c = j;
            this.d = aVar;
        }

        @Override // ti.c
        public boolean a(TotalCaptureResult totalCaptureResult) {
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l != null && this.e == null) {
                this.e = l;
            }
            Long l2 = this.e;
            if (0 == this.c || l2 == null || l == null || l.longValue() - l2.longValue() <= this.c) {
                a aVar = this.d;
                if (aVar != null && !aVar.a(totalCaptureResult)) {
                    return false;
                }
                this.a.c(totalCaptureResult);
                return true;
            }
            this.a.c(null);
            b41.a("Camera2CapturePipeline", "Wait for capture result timeout, current:" + l + " first: " + l2);
            return true;
        }

        public ListenableFuture c() {
            return this.b;
        }

        public final /* synthetic */ Object d(nh.a aVar) {
            this.a = aVar;
            return "waitFor3AResult";
        }
    }

    public static class f implements d {
        public static final long e = TimeUnit.SECONDS.toNanos(2);
        public final ti a;
        public final int b;
        public boolean c = false;
        public final Executor d;

        public f(ti tiVar, int i, Executor executor) {
            this.a = tiVar;
            this.b = i;
            this.d = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object h(nh.a aVar) {
            this.a.L().g(aVar, true);
            return "TorchOn";
        }

        public static /* synthetic */ boolean i(TotalCaptureResult totalCaptureResult) {
            return pj.a(totalCaptureResult, true);
        }

        public static /* synthetic */ Boolean k(TotalCaptureResult totalCaptureResult) {
            return Boolean.FALSE;
        }

        @Override // pj.d
        public ListenableFuture a(TotalCaptureResult totalCaptureResult) {
            if (pj.b(this.b, totalCaptureResult)) {
                if (!this.a.T()) {
                    b41.a("Camera2CapturePipeline", "Turn on torch");
                    this.c = true;
                    return oi0.a(nh.a(new nh.c() { // from class: yj
                        @Override // nh.c
                        public final Object a(nh.a aVar) {
                            return this.a.h(aVar);
                        }
                    })).e(new u9() { // from class: zj
                        @Override // defpackage.u9
                        public final ListenableFuture apply(Object obj) {
                            return this.a.j((Void) obj);
                        }
                    }, this.d).d(new Function() { // from class: ak
                        @Override // androidx.arch.core.util.Function
                        public final Object apply(Object obj) {
                            return pj.f.k((TotalCaptureResult) obj);
                        }
                    }, go.a());
                }
                b41.a("Camera2CapturePipeline", "Torch already on, not turn on");
            }
            return ri0.h(Boolean.FALSE);
        }

        @Override // pj.d
        public boolean b() {
            return this.b == 0;
        }

        @Override // pj.d
        public void c() {
            if (this.c) {
                this.a.L().g(null, false);
                b41.a("Camera2CapturePipeline", "Turn off torch");
            }
        }

        public final /* synthetic */ ListenableFuture j(Void r4) {
            return pj.f(e, this.a, new e.a() { // from class: bk
                @Override // pj.e.a
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    return pj.f.i(totalCaptureResult);
                }
            });
        }
    }

    static {
        qk qkVar = qk.CONVERGED;
        qk qkVar2 = qk.FLASH_REQUIRED;
        qk qkVar3 = qk.UNKNOWN;
        Set setUnmodifiableSet = Collections.unmodifiableSet(EnumSet.of(qkVar, qkVar2, qkVar3));
        i = setUnmodifiableSet;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) setUnmodifiableSet);
        enumSetCopyOf.remove(qkVar2);
        enumSetCopyOf.remove(qkVar3);
        j = Collections.unmodifiableSet(enumSetCopyOf);
    }

    public pj(ti tiVar, sl slVar, rr1 rr1Var, Executor executor) {
        this.a = tiVar;
        Integer num = (Integer) slVar.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        this.e = num != null && num.intValue() == 2;
        this.d = executor;
        this.c = rr1Var;
        this.b = new sj2(rr1Var);
    }

    public static boolean a(TotalCaptureResult totalCaptureResult, boolean z) {
        if (totalCaptureResult == null) {
            return false;
        }
        xh xhVar = new xh(totalCaptureResult);
        boolean z2 = xhVar.h() == rk.OFF || xhVar.h() == rk.UNKNOWN || g.contains(xhVar.g());
        boolean z3 = ((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE)).intValue() == 0;
        boolean z4 = !z ? !(z3 || i.contains(xhVar.e())) : !(z3 || j.contains(xhVar.e()));
        boolean z5 = ((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AWB_MODE)).intValue() == 0 || h.contains(xhVar.c());
        b41.a("Camera2CapturePipeline", "checkCaptureResult, AE=" + xhVar.e() + " AF =" + xhVar.g() + " AWB=" + xhVar.c());
        return z2 && z4 && z5;
    }

    public static boolean b(int i2, TotalCaptureResult totalCaptureResult) {
        if (i2 == 0) {
            Integer num = totalCaptureResult != null ? (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE) : null;
            return num != null && num.intValue() == 4;
        }
        if (i2 == 1) {
            return true;
        }
        if (i2 == 2) {
            return false;
        }
        throw new AssertionError(i2);
    }

    public static ListenableFuture f(long j2, ti tiVar, e.a aVar) {
        e eVar = new e(j2, aVar);
        tiVar.w(eVar);
        return eVar.c();
    }

    public final boolean c(int i2) {
        return this.b.a() || this.f == 3 || i2 == 1;
    }

    public void d(int i2) {
        this.f = i2;
    }

    public ListenableFuture e(List list, int i2, int i3, int i4) {
        ej1 ej1Var = new ej1(this.c);
        c cVar = new c(this.f, this.d, this.a, this.e, ej1Var);
        if (i2 == 0) {
            cVar.f(new b(this.a));
        }
        if (c(i4)) {
            cVar.f(new f(this.a, i3, this.d));
        } else {
            cVar.f(new a(this.a, i3, ej1Var));
        }
        return ri0.j(cVar.i(list, i3));
    }
}
