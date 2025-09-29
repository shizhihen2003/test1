package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import defpackage.bm;
import defpackage.fq0;
import defpackage.i22;
import defpackage.nc1;
import defpackage.nj2;
import defpackage.oj2;
import defpackage.ov;
import defpackage.pj2;
import defpackage.r10;
import defpackage.rn1;
import defpackage.tb2;
import defpackage.vm;
import defpackage.wm;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class r {
    public nj2 d;
    public nj2 e;
    public nj2 f;
    public Size g;
    public nj2 h;
    public Rect i;
    public wm k;
    public final Set a = new HashSet();
    public final Object b = new Object();
    public c c = c.INACTIVE;
    public Matrix j = new Matrix();
    public i22 l = i22.a();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.values().length];
            a = iArr;
            try {
                iArr[c.INACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[c.ACTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface b {
    }

    public enum c {
        ACTIVE,
        INACTIVE
    }

    public interface d {
        void d(r rVar);

        void e(r rVar);

        void f(r rVar);

        void n(r rVar);
    }

    public r(nj2 nj2Var) {
        this.e = nj2Var;
        this.f = nj2Var;
    }

    public void A(wm wmVar) {
        B();
        this.f.H(null);
        synchronized (this.b) {
            rn1.a(wmVar == this.k);
            G(this.k);
            this.k = null;
        }
        this.g = null;
        this.i = null;
        this.f = this.e;
        this.d = null;
        this.h = null;
    }

    public abstract void B();

    public nj2 C(vm vmVar, nj2.a aVar) {
        return aVar.c();
    }

    public void D() {
        z();
    }

    public void E() {
    }

    public abstract Size F(Size size);

    public final void G(d dVar) {
        this.a.remove(dVar);
    }

    public void H(Matrix matrix) {
        this.j = new Matrix(matrix);
    }

    public boolean I(int i) {
        int I = ((fq0) g()).I(-1);
        if (I != -1 && I == i) {
            return false;
        }
        nj2.a aVarO = o(this.e);
        pj2.a(aVarO, i);
        this.e = aVarO.c();
        wm wmVarD = d();
        if (wmVarD == null) {
            this.f = this.e;
            return true;
        }
        this.f = r(wmVarD.m(), this.d, this.h);
        return true;
    }

    public void J(Rect rect) {
        this.i = rect;
    }

    public void K(i22 i22Var) {
        this.l = i22Var;
        for (r10 r10Var : i22Var.k()) {
            if (r10Var.e() == null) {
                r10Var.o(getClass());
            }
        }
    }

    public void L(Size size) {
        this.g = F(size);
    }

    public final void a(d dVar) {
        this.a.add(dVar);
    }

    public int b() {
        return ((fq0) this.f).t(-1);
    }

    public Size c() {
        return this.g;
    }

    public wm d() {
        wm wmVar;
        synchronized (this.b) {
            wmVar = this.k;
        }
        return wmVar;
    }

    public bm e() {
        synchronized (this.b) {
            try {
                wm wmVar = this.k;
                if (wmVar == null) {
                    return bm.a;
                }
                return wmVar.h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String f() {
        return ((wm) rn1.h(d(), "No camera attached to use case: " + this)).m().a();
    }

    public nj2 g() {
        return this.f;
    }

    public abstract nj2 h(boolean z, oj2 oj2Var);

    public int i() {
        return this.f.p();
    }

    public String j() {
        String strU = this.f.u("<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(strU);
        return strU;
    }

    public int k(wm wmVar) {
        return wmVar.m().f(n());
    }

    public Matrix l() {
        return this.j;
    }

    public i22 m() {
        return this.l;
    }

    public int n() {
        return ((fq0) this.f).I(0);
    }

    public abstract nj2.a o(ov ovVar);

    public Rect p() {
        return this.i;
    }

    public boolean q(String str) {
        if (d() == null) {
            return false;
        }
        return Objects.equals(str, f());
    }

    public nj2 r(vm vmVar, nj2 nj2Var, nj2 nj2Var2) {
        nc1 nc1VarP;
        if (nj2Var2 != null) {
            nc1VarP = nc1.Q(nj2Var2);
            nc1VarP.R(tb2.o);
        } else {
            nc1VarP = nc1.P();
        }
        for (ov.a aVar : this.e.d()) {
            nc1VarP.C(aVar, this.e.h(aVar), this.e.f(aVar));
        }
        if (nj2Var != null) {
            for (ov.a aVar2 : nj2Var.d()) {
                if (!aVar2.c().equals(tb2.o.c())) {
                    nc1VarP.C(aVar2, nj2Var.h(aVar2), nj2Var.f(aVar2));
                }
            }
        }
        if (nc1VarP.g(fq0.j)) {
            ov.a aVar3 = fq0.g;
            if (nc1VarP.g(aVar3)) {
                nc1VarP.R(aVar3);
            }
        }
        return C(vmVar, o(nc1VarP));
    }

    public final void s() {
        this.c = c.ACTIVE;
        v();
    }

    public final void t() {
        this.c = c.INACTIVE;
        v();
    }

    public final void u() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((d) it.next()).e(this);
        }
    }

    public final void v() {
        int i = a.a[this.c.ordinal()];
        if (i == 1) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((d) it.next()).n(this);
            }
        } else {
            if (i != 2) {
                return;
            }
            Iterator it2 = this.a.iterator();
            while (it2.hasNext()) {
                ((d) it2.next()).d(this);
            }
        }
    }

    public final void w() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((d) it.next()).f(this);
        }
    }

    public void x(wm wmVar, nj2 nj2Var, nj2 nj2Var2) {
        synchronized (this.b) {
            this.k = wmVar;
            a(wmVar);
        }
        this.d = nj2Var;
        this.h = nj2Var2;
        nj2 nj2VarR = r(wmVar.m(), this.d, this.h);
        this.f = nj2VarR;
        nj2VarR.H(null);
        y();
    }

    public void y() {
    }

    public void z() {
    }
}
