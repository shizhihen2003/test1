package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import androidx.camera.core.p;
import androidx.camera.core.q;
import defpackage.a92;
import defpackage.bq;
import defpackage.dq0;
import defpackage.fq0;
import defpackage.go;
import defpackage.i22;
import defpackage.jp;
import defpackage.k92;
import defpackage.mc1;
import defpackage.n92;
import defpackage.nc1;
import defpackage.nj2;
import defpackage.np1;
import defpackage.oj2;
import defpackage.ov;
import defpackage.r10;
import defpackage.rn1;
import defpackage.si1;
import defpackage.tb2;
import defpackage.vm;
import defpackage.wm;
import defpackage.yn1;
import defpackage.z22;
import defpackage.zd2;
import java.util.Collections;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class m extends r {
    public static final b t = new b();
    public static final Executor u = go.d();
    public c m;
    public Executor n;
    public r10 o;
    public q p;
    public Size q;
    public k92 r;
    public n92 s;

    public static final class a implements nj2.a, fq0.a {
        public final nc1 a;

        public a() {
            this(nc1.P());
        }

        public static a f(ov ovVar) {
            return new a(nc1.Q(ovVar));
        }

        @Override // defpackage.cb0
        public mc1 b() {
            return this.a;
        }

        public m e() {
            if (b().c(fq0.g, null) == null || b().c(fq0.j, null) == null) {
                return new m(c());
            }
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }

        @Override // nj2.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public yn1 c() {
            return new yn1(si1.N(this.a));
        }

        public a h(int i) {
            b().o(nj2.v, Integer.valueOf(i));
            return this;
        }

        public a i(int i) {
            b().o(fq0.g, Integer.valueOf(i));
            return this;
        }

        public a j(Class cls) {
            b().o(tb2.p, cls);
            if (b().c(tb2.o, null) == null) {
                k(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public a k(String str) {
            b().o(tb2.o, str);
            return this;
        }

        @Override // fq0.a
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public a a(Size size) {
            b().o(fq0.j, size);
            return this;
        }

        @Override // fq0.a
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public a d(int i) {
            b().o(fq0.h, Integer.valueOf(i));
            b().o(fq0.i, Integer.valueOf(i));
            return this;
        }

        public a(nc1 nc1Var) {
            this.a = nc1Var;
            Class cls = (Class) nc1Var.c(tb2.p, null);
            if (cls == null || cls.equals(m.class)) {
                j(m.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    public static final class b {
        public static final yn1 a = new a().h(2).i(0).c();

        public yn1 a() {
            return a;
        }
    }

    public interface c {
        void a(q qVar);
    }

    public m(yn1 yn1Var) {
        super(yn1Var);
        this.n = u;
    }

    private void P() {
        r10 r10Var = this.o;
        if (r10Var != null) {
            r10Var.c();
            this.o = null;
        }
        n92 n92Var = this.s;
        if (n92Var != null) {
            n92Var.f();
            this.s = null;
        }
        this.p = null;
    }

    @Override // androidx.camera.core.r
    public void B() {
        P();
    }

    @Override // androidx.camera.core.r
    public nj2 C(vm vmVar, nj2.a aVar) {
        if (aVar.b().c(yn1.C, null) != null) {
            aVar.b().o(dq0.f, 35);
        } else {
            aVar.b().o(dq0.f, 34);
        }
        return aVar.c();
    }

    @Override // androidx.camera.core.r
    public Size F(Size size) {
        this.q = size;
        a0(f(), (yn1) g(), this.q);
        return size;
    }

    @Override // androidx.camera.core.r
    public void J(Rect rect) {
        super.J(rect);
        W();
    }

    public final void O(i22.b bVar, final String str, final yn1 yn1Var, final Size size) {
        if (this.m != null) {
            bVar.k(this.o);
        }
        bVar.f(new i22.c() { // from class: wn1
            @Override // i22.c
            public final void a(i22 i22Var, i22.f fVar) {
                this.a.T(str, yn1Var, size, i22Var, fVar);
            }
        });
    }

    public i22.b Q(String str, yn1 yn1Var, Size size) {
        if (this.r != null) {
            return R(str, yn1Var, size);
        }
        zd2.a();
        i22.b bVarO = i22.b.o(yn1Var);
        jp jpVarL = yn1Var.L(null);
        P();
        q qVar = new q(size, d(), yn1Var.N(false));
        this.p = qVar;
        if (this.m != null) {
            V();
        }
        if (jpVarL != null) {
            bq.a aVar = new bq.a();
            final HandlerThread handlerThread = new HandlerThread("CameraX-preview_processing");
            handlerThread.start();
            String string = Integer.toString(aVar.hashCode());
            np1 np1Var = new np1(size.getWidth(), size.getHeight(), yn1Var.p(), new Handler(handlerThread.getLooper()), aVar, jpVarL, qVar.k(), string);
            bVarO.d(np1Var.s());
            np1Var.i().addListener(new Runnable() { // from class: un1
                @Override // java.lang.Runnable
                public final void run() {
                    handlerThread.quitSafely();
                }
            }, go.a());
            this.o = np1Var;
            bVarO.l(string, Integer.valueOf(aVar.getId()));
        } else {
            yn1Var.M(null);
            this.o = qVar.k();
        }
        O(bVarO, str, yn1Var, size);
        return bVarO;
    }

    public final i22.b R(String str, yn1 yn1Var, Size size) {
        zd2.a();
        rn1.g(this.r);
        wm wmVarD = d();
        rn1.g(wmVarD);
        P();
        this.s = new n92(wmVarD, p.b.USE_SURFACE_TEXTURE_TRANSFORM, this.r);
        Matrix matrix = new Matrix();
        Rect rectS = S(size);
        Objects.requireNonNull(rectS);
        z22 z22Var = new z22(1, size, 34, matrix, true, rectS, k(wmVarD), false);
        z22 z22Var2 = (z22) this.s.i(a92.a(Collections.singletonList(z22Var))).b().get(0);
        this.o = z22Var;
        this.p = z22Var2.u(wmVarD);
        if (this.m != null) {
            V();
        }
        i22.b bVarO = i22.b.o(yn1Var);
        O(bVarO, str, yn1Var, size);
        return bVarO;
    }

    public final Rect S(Size size) {
        if (p() != null) {
            return p();
        }
        if (size != null) {
            return new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        return null;
    }

    public final /* synthetic */ void T(String str, yn1 yn1Var, Size size, i22 i22Var, i22.f fVar) {
        if (q(str)) {
            K(Q(str, yn1Var, size).m());
            u();
        }
    }

    public final void V() {
        final c cVar = (c) rn1.g(this.m);
        final q qVar = (q) rn1.g(this.p);
        this.n.execute(new Runnable() { // from class: vn1
            @Override // java.lang.Runnable
            public final void run() {
                cVar.a(qVar);
            }
        });
        W();
    }

    public final void W() {
        wm wmVarD = d();
        c cVar = this.m;
        Rect rectS = S(this.q);
        q qVar = this.p;
        if (wmVarD == null || cVar == null || rectS == null || qVar == null) {
            return;
        }
        qVar.x(q.g.d(rectS, k(wmVarD), b()));
    }

    public void X(k92 k92Var) {
    }

    public void Y(c cVar) {
        Z(u, cVar);
    }

    public void Z(Executor executor, c cVar) {
        zd2.a();
        if (cVar == null) {
            this.m = null;
            t();
            return;
        }
        this.m = cVar;
        this.n = executor;
        s();
        if (c() != null) {
            a0(f(), (yn1) g(), c());
            u();
        }
    }

    public final void a0(String str, yn1 yn1Var, Size size) {
        K(Q(str, yn1Var, size).m());
    }

    @Override // androidx.camera.core.r
    public nj2 h(boolean z, oj2 oj2Var) {
        ov ovVarA = oj2Var.a(oj2.b.PREVIEW, 1);
        if (z) {
            ovVarA = ov.w(ovVarA, t.a());
        }
        if (ovVarA == null) {
            return null;
        }
        return o(ovVarA).c();
    }

    @Override // androidx.camera.core.r
    public nj2.a o(ov ovVar) {
        return a.f(ovVar);
    }

    public String toString() {
        return "Preview:" + j();
    }
}
