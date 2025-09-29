package defpackage;

import android.graphics.Matrix;
import android.graphics.Point;
import android.view.animation.Animation;
import defpackage.rs2;

/* loaded from: classes.dex */
public final class st2 extends p33 {
    public Animation.AnimationListener h;
    public m03 i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public boolean o;
    public boolean p;
    public float q;
    public boolean r;

    public st2(m03 m03Var, Animation.AnimationListener animationListener, int i) {
        super(i < 160 ? 160 : i, 40);
        this.p = false;
        this.q = -1.0f;
        this.r = false;
        this.i = m03Var;
        this.h = animationListener;
        this.e /= 2;
    }

    @Override // defpackage.p33
    public final void a() {
        rs2 rs2Var;
        try {
            m03 m03Var = this.i;
            if (m03Var != null && (rs2Var = m03Var.b) != null) {
                if (this.o) {
                    rs2Var.g.c += this.n;
                } else {
                    rs2Var.g.c -= this.n;
                }
                Matrix matrix = new Matrix();
                float f = this.i.b.g.c;
                matrix.setScale(f, f, this.j, this.k);
                m03 m03Var2 = this.i;
                m03Var2.i0(m03Var2.b.g.c);
                this.i.a0(matrix);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // defpackage.p33
    public final void d() {
        m03 m03Var;
        if (this.p) {
            return;
        }
        try {
            m03Var = this.i;
        } catch (Exception e) {
            ut2.j(e, "ZoomCtlAnim", "onStop");
        }
        if (m03Var != null && m03Var.a() != null) {
            this.i.a().d.d = false;
            if (this.r) {
                Point point = new Point((int) this.j, (int) this.k);
                sr2 sr2VarA = this.i.c().a((int) this.j, (int) this.k);
                this.i.a().g.n = ns2.b(sr2VarA);
                this.i.a().g.i(point);
                this.i.a().b.h(false);
            }
            this.i.u0().b(this.q);
            this.h.onAnimationEnd(null);
            if (this.r) {
                Point point2 = new Point(rs2.c.m() / 2, rs2.c.n() / 2);
                sr2 sr2VarA2 = this.i.c().a(rs2.c.m() / 2, rs2.c.n() / 2);
                this.i.a().g.n = ns2.b(sr2VarA2);
                this.i.a().g.i(point2);
                this.i.a().b.h(false);
            }
            m03 m03Var2 = this.i;
            m03Var2.b.g.c = 1.0f;
            ts2.o = 1.0f;
            m03Var2.a().c(true);
            u33.a().c();
            this.e = 160;
        }
    }

    @Override // defpackage.p33
    public final void f() {
        d();
    }

    public final void q(float f, boolean z, float f2, float f3) {
        m03 m03Var = this.i;
        float[] fArr = m03Var.n;
        float f4 = fArr[1];
        fArr[0] = f4;
        fArr[1] = f;
        if (f4 == f) {
            return;
        }
        m03Var.a().c(this.i.t0());
        if (!l()) {
            if (this.e < 160) {
                this.e = 160;
            }
            s(this.i.B0(), z, f2, f3);
            this.i.a().d.e(true);
            this.i.a().d.d = true;
            this.h.onAnimationStart(null);
            super.g();
            return;
        }
        this.p = true;
        i();
        s(this.m, z, f2, f3);
        this.i.a().d.e(true);
        this.i.a().d.d = true;
        this.h.onAnimationStart(null);
        super.g();
        this.p = false;
    }

    public final void r(int i) {
        this.e = i / 2;
    }

    public final void s(float f, boolean z, float f2, float f3) {
        this.o = z;
        this.j = f2;
        this.k = f3;
        this.l = f;
        this.i.b.g.c = f;
        if (z) {
            this.n = (this.f * f) / this.e;
            this.m = f * 2.0f;
        } else {
            this.n = ((f * 0.5f) * this.f) / this.e;
            this.m = f * 0.5f;
        }
    }
}
