package defpackage;

import android.graphics.Point;
import android.graphics.PointF;
import android.os.Message;
import android.os.RemoteException;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.Animation;
import defpackage.rs2;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class hs2 implements View.OnKeyListener {
    public rs2 c;
    public b e;
    public a f;
    public float a = 0.0f;
    public float b = 0.0f;
    public boolean d = false;

    public class a implements mt2 {
        public lt2 a;
        public Message b;
        public Runnable c;

        public a() {
            this.a = null;
            this.b = null;
            this.c = null;
        }

        @Override // defpackage.mt2
        public final void a(sr2 sr2Var) {
            if (hs2.this.c == null) {
                return;
            }
            if (sr2Var.f() != Long.MIN_VALUE && sr2Var.e() != Long.MIN_VALUE) {
                hs2.this.i(sr2Var);
                return;
            }
            rs2 unused = hs2.this.c;
            hs2.this.i(ns2.l(sr2Var));
        }

        public final void b(sr2 sr2Var, int i) {
            if (hs2.this.c != null) {
                hs2.this.c.c.a = true;
                hs2.this.c.g.o = sr2Var.i();
            }
            lt2 lt2VarE = e(sr2Var, i);
            this.a = lt2VarE;
            this.b = null;
            this.c = null;
            if (lt2VarE != null) {
                lt2VarE.g();
            }
        }

        @Override // defpackage.mt2
        public final void c() {
            Message message = this.b;
            if (message != null) {
                message.getTarget().sendMessage(this.b);
            }
            Runnable runnable = this.c;
            if (runnable != null) {
                runnable.run();
            }
            g();
            if (hs2.this.c == null || hs2.this.c.c == null) {
                return;
            }
            hs2.this.c.c.a = false;
        }

        public final boolean d() {
            lt2 lt2Var = this.a;
            if (lt2Var != null) {
                return lt2Var.l();
            }
            return false;
        }

        public final lt2 e(sr2 sr2Var, int i) {
            if (i < 500) {
                i = 500;
            }
            try {
                return new lt2(i, hs2.this.c.g.n, sr2Var, this);
            } catch (Throwable th) {
                ut2.j(th, "MapController", "makeTransTool");
                return null;
            }
        }

        public final void f() {
            lt2 lt2Var = this.a;
            if (lt2Var != null) {
                lt2Var.i();
            }
        }

        public final void g() {
            this.a = null;
            this.b = null;
            this.c = null;
        }

        public /* synthetic */ a(hs2 hs2Var, byte b) {
            this();
        }
    }

    public hs2(rs2 rs2Var) {
        this.c = rs2Var;
        byte b2 = 0;
        this.e = new b(this, b2);
        this.f = new a(this, b2);
    }

    public final boolean A(float f) {
        rs2.c cVar;
        rs2 rs2Var = this.c;
        return (rs2Var == null || (cVar = rs2Var.b) == null || f == cVar.o()) ? false : true;
    }

    public final boolean B(int i) {
        rs2 rs2Var = this.c;
        if (rs2Var == null || rs2Var.b == null) {
            return false;
        }
        return q(rs2.c.m() / 2, rs2.c.n() / 2, true, false, i);
    }

    public final boolean C(int i, int i2) {
        return q(i, i2, true, true, 0);
    }

    public final float D(float f) {
        rs2.c cVar;
        rs2 rs2Var = this.c;
        if (rs2Var == null || (cVar = rs2Var.b) == null) {
            return f;
        }
        if (f < cVar.i()) {
            f = this.c.b.i();
        }
        return f > ((float) this.c.b.a()) ? this.c.b.a() : f;
    }

    public final void E() {
        this.b = 0.0f;
    }

    public final boolean F(int i) {
        rs2 rs2Var = this.c;
        if (rs2Var == null || rs2Var.b == null) {
            return false;
        }
        return q(rs2.c.m() / 2, rs2.c.n() / 2, false, false, i);
    }

    public final boolean G() {
        return n(0);
    }

    public final boolean H() {
        return w(0);
    }

    public final void I() {
        this.e.a();
        this.f.f();
    }

    public final void J() {
        this.d = true;
    }

    public final boolean K() {
        return this.f.d();
    }

    public final void L() {
        this.f.f();
    }

    public final float a() {
        return this.a;
    }

    public final float b(float f) {
        if (!A(f)) {
            return f;
        }
        s(f);
        return f;
    }

    public final float c(float f, int i) {
        int i2 = z33.c;
        if (f >= i2) {
            f = i2;
        }
        int i3 = z33.d;
        if (f <= i3) {
            f = i3;
        }
        if (!A(f)) {
            return f;
        }
        v(f, i);
        return f;
    }

    public final Pair d(float f, float f2, int i, int i2, int i3, int i4) {
        rs2 rs2Var;
        rs2.c cVar;
        float f3;
        if (f > 0.0f && f2 > 0.0f && (rs2Var = this.c) != null && (cVar = rs2Var.b) != null && rs2Var.a != null) {
            try {
                cVar.o();
                int iF = this.c.a.f(i, i2, i3);
                int iD = this.c.a.d(i, i2, i4);
                if (iF == 0 && iD == 0) {
                    this.a = f;
                    this.b = f2;
                    return null;
                }
                double d = iF / f2;
                double dMin = Math.min(iD / f, d);
                ns2 ns2Var = this.c.g;
                double d2 = ns2Var.m / dMin;
                double d3 = ns2Var.f;
                int i5 = 0;
                while (true) {
                    d3 /= 2.0d;
                    if (d3 <= d2) {
                        break;
                    }
                    i5++;
                }
                float fD = D((float) (i5 + (Math.log((this.c.g.f / (1 << i5)) / d2) / Math.log(2.0d))));
                float f4 = (int) fD;
                double d4 = fD - f4;
                double d5 = rs2.h;
                if (d4 > 1.0d - ((1.0d - d5) * 0.4d)) {
                    f3 = (float) d5;
                    fD = f3 + f4;
                } else if (d4 > d5) {
                    d5 -= 9.999999747378752E-5d;
                    f3 = (float) d5;
                    fD = f3 + f4;
                } else if (Math.abs(d4 - d5) <= 9.999999747378752E-5d) {
                    f3 = (float) (rs2.h - 9.999999747378752E-5d);
                    fD = f3 + f4;
                }
                return new Pair(Float.valueOf(fD), Boolean.valueOf(dMin == d));
            } catch (Exception e) {
                ut2.j(e, "MapController", "zoomToSpan");
            }
        }
        return null;
    }

    public final void f(float f, float f2) {
        t(f, f2);
    }

    public final void g(int i, int i2, float f, boolean z, boolean z2, int i3) {
        this.e.d(i, i2, f, z, z2, i3);
    }

    public final void h(int i, int i2, int i3) {
        if (this.d) {
            this.d = false;
            return;
        }
        if ((i == 0 && i2 == 0) || this.c == null) {
            return;
        }
        try {
            if (z33.s) {
                k(this.c.g.n(new PointF(0.0f, 0.0f), new PointF(i, i2)), i3);
            }
            this.c.b.h(false);
        } catch (Throwable th) {
            ut2.j(th, "MapController", "scrollBy");
        }
    }

    public final void i(sr2 sr2Var) {
        if (x(sr2Var)) {
            z(sr2Var);
        }
    }

    public final void j(sr2 sr2Var, float f) {
        if (x(sr2Var) || A(f)) {
            z(sr2Var);
            s(f);
        }
    }

    public final void k(sr2 sr2Var, int i) {
        this.f.b(sr2Var, i);
    }

    public final void l(boolean z) {
        this.c.b.q().H0();
        float fN = this.c.b.q().N(z ? this.c.b.o() + 1.0f : this.c.b.o() - 1.0f);
        if (fN != this.c.b.o()) {
            b(fN);
        }
    }

    public final boolean m(float f, int i, int i2, int i3) {
        return p(i, i2, f, i3);
    }

    public final boolean n(int i) {
        return B(i);
    }

    public final boolean o(int i, int i2) {
        return C(i, i2);
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return false;
        }
        switch (i) {
            case 19:
                u(0, -10);
                return true;
            case 20:
                u(0, 10);
                return true;
            case 21:
                u(-10, 0);
                return true;
            case 22:
                u(10, 0);
                return true;
            default:
                return false;
        }
    }

    public final boolean p(int i, int i2, float f, int i3) {
        rs2.c cVar;
        rs2 rs2Var = this.c;
        boolean z = false;
        if (rs2Var != null && (cVar = rs2Var.b) != null) {
            cVar.q().H0();
            float fO = this.c.b.o();
            if (f != fO) {
                this.e.c(i, i2, f, fO, i3);
                z = true;
            }
            try {
                if (this.c.f.e0().d()) {
                    this.c.f.K0();
                }
            } catch (RemoteException e) {
                ut2.j(e, "MapController", "zoomToAnimation");
            }
        }
        return z;
    }

    public final boolean q(int i, int i2, boolean z, boolean z2, int i3) {
        rs2.c cVar;
        rs2 rs2Var = this.c;
        boolean z3 = false;
        if (rs2Var != null && (cVar = rs2Var.b) != null) {
            cVar.q().H0();
            float fN = this.c.b.q().N(z ? this.c.b.o() + 1.0f : this.c.b.o() - 1.0f);
            if (fN != this.c.b.o()) {
                g(i, i2, fN, z, z2, i3);
                z3 = true;
            }
            try {
                if (this.c.f.e0().d()) {
                    this.c.f.K0();
                }
            } catch (RemoteException e) {
                ut2.j(e, "MapController", "zoomWithAnimation");
            }
        }
        return z3;
    }

    public final float r() {
        return this.b;
    }

    public final float s(float f) {
        rs2.c cVar;
        rs2 rs2Var = this.c;
        if (rs2Var != null && (cVar = rs2Var.b) != null) {
            m03 m03VarQ = cVar.q();
            m03VarQ.H0();
            f = m03VarQ.N(f);
            this.c.b.c(f);
            try {
                if (this.c.f.e0().d()) {
                    this.c.f.K0();
                }
            } catch (RemoteException e) {
                ut2.j(e, "MapController", "setZoom");
            }
        }
        return f;
    }

    public final void t(float f, float f2) {
        rs2 rs2Var;
        rs2.c cVar;
        float f3;
        float fO;
        int i;
        int iF;
        int iD;
        float f4;
        double d;
        double d2;
        float fD = 0.0f;
        if (f <= 0.0f || f2 <= 0.0f || (rs2Var = this.c) == null || (cVar = rs2Var.b) == null || rs2Var.a == null) {
            return;
        }
        try {
            fO = cVar.o();
            i = 0;
            iF = this.c.a.f(0, 0, 0);
            iD = this.c.a.d(0, 0, 0);
        } catch (Exception e) {
            e = e;
        }
        if (iF == 0 && iD == 0) {
            this.a = f;
            this.b = f2;
            return;
        }
        try {
            double dMin = Math.min(iD / f, iF / f2);
            ns2 ns2Var = this.c.g;
            double d3 = ns2Var.m / dMin;
            double d4 = ns2Var.f;
            while (true) {
                d4 /= 2.0d;
                if (d4 <= d3) {
                    break;
                } else {
                    i++;
                }
            }
            fD = D((float) (i + (Math.log((this.c.g.f / (1 << i)) / d3) / Math.log(2.0d))));
            f4 = (int) fD;
            d = fD - f4;
            d2 = rs2.h;
        } catch (Exception e2) {
            e = e2;
            fD = fO;
            ut2.j(e, "MapController", "zoomToSpan");
            f3 = fD;
            b(f3);
        }
        if (d <= 1.0d - ((1.0d - d2) * 0.4d)) {
            if (d <= d2) {
                if (Math.abs(d - d2) <= 9.999999747378752E-5d) {
                    fD = f4 + ((float) (rs2.h - 9.999999747378752E-5d));
                }
                f3 = fD;
                b(f3);
            }
            d2 -= 9.999999747378752E-5d;
        }
        f3 = f4 + ((float) d2);
        b(f3);
    }

    public final void u(int i, int i2) {
        if (this.d) {
            this.d = false;
            return;
        }
        if ((i == 0 && i2 == 0) || this.c == null) {
            return;
        }
        try {
            if (z33.s) {
                PointF pointF = new PointF(0.0f, 0.0f);
                PointF pointF2 = new PointF(i, i2);
                rs2 rs2Var = this.c;
                ns2 ns2Var = rs2Var.g;
                rs2Var.b.o();
                ns2Var.j(pointF, pointF2);
            }
            this.c.b.h(false);
        } catch (Throwable th) {
            ut2.j(th, "MapController", "scrollBy");
        }
    }

    public final boolean v(float f, int i) {
        return p(rs2.c.m() / 2, rs2.c.n() / 2, f, i);
    }

    public final boolean w(int i) {
        return F(i);
    }

    public final boolean x(sr2 sr2Var) {
        rs2 rs2Var;
        rs2.c cVar;
        sr2 sr2VarP;
        if (sr2Var == null || (rs2Var = this.c) == null || (cVar = rs2Var.b) == null || (sr2VarP = cVar.p()) == null) {
            return false;
        }
        return (sr2Var.c() == sr2VarP.c() && sr2Var.a() == sr2VarP.a()) ? false : true;
    }

    public final void y() {
        this.a = 0.0f;
    }

    public final void z(sr2 sr2Var) {
        rs2.c cVar;
        m03 m03Var;
        rs2 rs2Var = this.c;
        if (rs2Var != null && (m03Var = rs2Var.f) != null) {
            m03Var.H0();
        }
        rs2 rs2Var2 = this.c;
        if (rs2Var2 == null || (cVar = rs2Var2.b) == null) {
            return;
        }
        cVar.f(sr2Var);
    }

    public class b implements Animation.AnimationListener {
        public LinkedList a;
        public st2 b;

        public b() {
            this.a = new LinkedList();
            this.b = null;
        }

        public final void a() {
            this.a.clear();
        }

        public final void b(float f, int i, int i2, boolean z, int i3) {
            try {
                if (this.b != null || hs2.this.c == null || hs2.this.c.b == null) {
                    st2 st2Var = this.b;
                    if (i3 <= 160) {
                        i3 = 160;
                    }
                    st2Var.r(i3);
                } else {
                    this.b = new st2(hs2.this.c.b.q(), this, i3);
                }
                st2 st2Var2 = this.b;
                if (st2Var2 != null) {
                    st2Var2.r = z;
                    st2Var2.q = f;
                    st2Var2.q(f, false, i, i2);
                }
            } catch (Throwable th) {
                ut2.j(th, "MapController", "doZoomOut");
            }
        }

        public final void c(int i, int i2, float f, float f2, int i3) {
            try {
                st2 st2Var = this.b;
                if (st2Var == null) {
                    this.b = new st2(hs2.this.c.b.q(), this, i3);
                } else {
                    if (i3 <= 160) {
                        i3 = 160;
                    }
                    st2Var.r(i3);
                }
                st2 st2Var2 = this.b;
                st2Var2.q = f;
                st2Var2.q(f, f > f2, i, i2);
            } catch (Throwable th) {
                ut2.j(th, "MapController", "zoomTo");
            }
        }

        public final void d(int i, int i2, float f, boolean z, boolean z2, int i3) {
            if (z) {
                e(f, i, i2, z2, i3);
            } else {
                b(f, i, i2, z2, i3);
            }
        }

        public final void e(float f, int i, int i2, boolean z, int i3) {
            try {
                st2 st2Var = this.b;
                if (st2Var == null) {
                    this.b = new st2(hs2.this.c.b.q(), this, i3);
                } else {
                    if (i3 <= 160) {
                        i3 = 160;
                    }
                    st2Var.r(i3);
                }
                st2 st2Var2 = this.b;
                st2Var2.q = f;
                st2Var2.r = z;
                if (z) {
                    Point point = new Point(i, i2);
                    sr2 sr2VarA = hs2.this.c.b.q().c().a(i, i2);
                    ns2 ns2Var = hs2.this.c.g;
                    rs2 unused = hs2.this.c;
                    ns2Var.n = ns2.b(sr2VarA);
                    hs2.this.c.g.i(point);
                }
                this.b.q(f, true, i, i2);
            } catch (Throwable th) {
                ut2.j(th, "MapController", "doZoomIn");
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            if (hs2.this.c == null) {
                return;
            }
            if (this.a.size() == 0) {
                hs2.this.c.d.j();
            } else {
                hs2.this.c.b.q().startAnimation((Animation) this.a.remove());
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }

        public /* synthetic */ b(hs2 hs2Var, byte b) {
            this();
        }
    }
}
