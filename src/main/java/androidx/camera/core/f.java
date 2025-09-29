package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.f;
import androidx.camera.core.j;
import com.hyphenate.util.ImageUtils;
import defpackage.fq0;
import defpackage.go;
import defpackage.i22;
import defpackage.lr0;
import defpackage.mc1;
import defpackage.mo0;
import defpackage.nc1;
import defpackage.nj2;
import defpackage.no0;
import defpackage.oj2;
import defpackage.ov;
import defpackage.r10;
import defpackage.rn1;
import defpackage.si1;
import defpackage.tb2;
import defpackage.tq0;
import defpackage.vm;
import defpackage.wm;
import defpackage.yh1;
import defpackage.zd2;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.UUID;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class f extends r {
    public static final d q = new d();
    public static final Boolean r = null;
    public final g m;
    public final Object n;
    public a o;
    public r10 p;

    public interface a {
        default Size a() {
            return null;
        }

        void b(j jVar);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public static final class c implements fq0.a, nj2.a {
        public final nc1 a;

        public c() {
            this(nc1.P());
        }

        public static c f(ov ovVar) {
            return new c(nc1.Q(ovVar));
        }

        @Override // defpackage.cb0
        public mc1 b() {
            return this.a;
        }

        public f e() {
            if (b().c(fq0.g, null) == null || b().c(fq0.j, null) == null) {
                return new f(c());
            }
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }

        @Override // nj2.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public no0 c() {
            return new no0(si1.N(this.a));
        }

        public c h(int i) {
            b().o(no0.B, Integer.valueOf(i));
            return this;
        }

        public c i(Size size) {
            b().o(fq0.k, size);
            return this;
        }

        public c j(int i) {
            b().o(no0.E, Integer.valueOf(i));
            return this;
        }

        public c k(int i) {
            b().o(nj2.v, Integer.valueOf(i));
            return this;
        }

        public c l(int i) {
            b().o(fq0.g, Integer.valueOf(i));
            return this;
        }

        public c m(Class cls) {
            b().o(tb2.p, cls);
            if (b().c(tb2.o, null) == null) {
                n(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public c n(String str) {
            b().o(tb2.o, str);
            return this;
        }

        @Override // fq0.a
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public c a(Size size) {
            b().o(fq0.j, size);
            return this;
        }

        @Override // fq0.a
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public c d(int i) {
            b().o(fq0.h, Integer.valueOf(i));
            return this;
        }

        public c(nc1 nc1Var) {
            this.a = nc1Var;
            Class cls = (Class) nc1Var.c(tb2.p, null);
            if (cls == null || cls.equals(f.class)) {
                m(f.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    public static final class d {
        public static final Size a;
        public static final no0 b;

        static {
            Size size = new Size(ImageUtils.SCALE_IMAGE_WIDTH, 480);
            a = size;
            b = new c().i(size).k(1).l(0).c();
        }

        public no0 a() {
            return b;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    public f(no0 no0Var) {
        super(no0Var);
        this.n = new Object();
        if (((no0) g()).L(0) == 1) {
            this.m = new mo0();
        } else {
            this.m = new h(no0Var.G(go.b()));
        }
        this.m.t(U());
        this.m.u(W());
    }

    public static /* synthetic */ void X(o oVar, o oVar2) {
        oVar.m();
        if (oVar2 != null) {
            oVar2.m();
        }
    }

    @Override // androidx.camera.core.r
    public void B() {
        P();
        this.m.j();
    }

    @Override // androidx.camera.core.r
    public nj2 C(vm vmVar, nj2.a aVar) {
        Size sizeA;
        Boolean boolT = T();
        boolean zA = vmVar.h().a(yh1.class);
        g gVar = this.m;
        if (boolT != null) {
            zA = boolT.booleanValue();
        }
        gVar.s(zA);
        synchronized (this.n) {
            try {
                a aVar2 = this.o;
                sizeA = aVar2 != null ? aVar2.a() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (sizeA != null) {
            nj2 nj2VarC = aVar.c();
            ov.a aVar3 = fq0.j;
            if (!nj2VarC.g(aVar3)) {
                aVar.b().o(aVar3, sizeA);
            }
        }
        return aVar.c();
    }

    @Override // androidx.camera.core.r
    public Size F(Size size) {
        K(Q(f(), (no0) g(), size).m());
        return size;
    }

    @Override // androidx.camera.core.r
    public void H(Matrix matrix) {
        super.H(matrix);
        this.m.x(matrix);
    }

    @Override // androidx.camera.core.r
    public void J(Rect rect) {
        super.J(rect);
        this.m.y(rect);
    }

    public void P() {
        zd2.a();
        r10 r10Var = this.p;
        if (r10Var != null) {
            r10Var.c();
            this.p = null;
        }
    }

    public i22.b Q(final String str, final no0 no0Var, final Size size) {
        zd2.a();
        Executor executor = (Executor) rn1.g(no0Var.G(go.b()));
        boolean z = true;
        int iS = R() == 1 ? S() : 4;
        no0Var.N();
        final o oVar = new o(tq0.a(size.getWidth(), size.getHeight(), i(), iS));
        boolean zV = d() != null ? V(d()) : false;
        int height = zV ? size.getHeight() : size.getWidth();
        int width = zV ? size.getWidth() : size.getHeight();
        int i = U() == 2 ? 1 : 35;
        boolean z2 = i() == 35 && U() == 2;
        if (i() != 35 || ((d() == null || k(d()) == 0) && !Boolean.TRUE.equals(T()))) {
            z = false;
        }
        final o oVar2 = (z2 || z) ? new o(tq0.a(height, width, i, oVar.g())) : null;
        if (oVar2 != null) {
            this.m.v(oVar2);
        }
        c0();
        oVar.f(this.m, executor);
        i22.b bVarO = i22.b.o(no0Var);
        r10 r10Var = this.p;
        if (r10Var != null) {
            r10Var.c();
        }
        lr0 lr0Var = new lr0(oVar.a(), size, i());
        this.p = lr0Var;
        lr0Var.i().addListener(new Runnable() { // from class: ho0
            @Override // java.lang.Runnable
            public final void run() {
                f.X(oVar, oVar2);
            }
        }, go.d());
        bVarO.k(this.p);
        bVarO.f(new i22.c() { // from class: io0
            @Override // i22.c
            public final void a(i22 i22Var, i22.f fVar) {
                this.a.Y(str, no0Var, size, i22Var, fVar);
            }
        });
        return bVarO;
    }

    public int R() {
        return ((no0) g()).L(0);
    }

    public int S() {
        return ((no0) g()).M(6);
    }

    public Boolean T() {
        return ((no0) g()).O(r);
    }

    public int U() {
        return ((no0) g()).P(1);
    }

    public final boolean V(wm wmVar) {
        return W() && k(wmVar) % 180 != 0;
    }

    public boolean W() {
        return ((no0) g()).Q(Boolean.FALSE).booleanValue();
    }

    public final /* synthetic */ void Y(String str, no0 no0Var, Size size, i22 i22Var, i22.f fVar) {
        P();
        this.m.g();
        if (q(str)) {
            K(Q(str, no0Var, size).m());
            u();
        }
    }

    public void a0(Executor executor, final a aVar) {
        synchronized (this.n) {
            try {
                this.m.r(executor, new a() { // from class: jo0
                    @Override // androidx.camera.core.f.a
                    public final void b(j jVar) {
                        aVar.b(jVar);
                    }
                });
                if (this.o == null) {
                    s();
                }
                this.o = aVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b0(int i) {
        if (I(i)) {
            c0();
        }
    }

    public final void c0() {
        wm wmVarD = d();
        if (wmVarD != null) {
            this.m.w(k(wmVarD));
        }
    }

    @Override // androidx.camera.core.r
    public nj2 h(boolean z, oj2 oj2Var) {
        ov ovVarA = oj2Var.a(oj2.b.IMAGE_ANALYSIS, 1);
        if (z) {
            ovVarA = ov.w(ovVarA, q.a());
        }
        if (ovVarA == null) {
            return null;
        }
        return o(ovVarA).c();
    }

    @Override // androidx.camera.core.r
    public nj2.a o(ov ovVar) {
        return c.f(ovVar);
    }

    public String toString() {
        return "ImageAnalysis:" + j();
    }

    @Override // androidx.camera.core.r
    public void y() {
        this.m.f();
    }
}
