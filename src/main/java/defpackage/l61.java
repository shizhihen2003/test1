package defpackage;

import android.view.Choreographer;

/* loaded from: classes.dex */
public class l61 extends sc implements Choreographer.FrameCallback {
    public w41 p;
    public float d = 1.0f;
    public boolean e = false;
    public long f = 0;
    public float g = 0.0f;
    public float i = 0.0f;
    public int j = 0;
    public float m = -2.14748365E9f;
    public float n = 2.14748365E9f;
    public boolean q = false;
    public boolean r = false;

    public void A(float f, float f2) {
        if (f > f2) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
        }
        w41 w41Var = this.p;
        float fP = w41Var == null ? -3.4028235E38f : w41Var.p();
        w41 w41Var2 = this.p;
        float f3 = w41Var2 == null ? Float.MAX_VALUE : w41Var2.f();
        float fB = nb1.b(f, fP, f3);
        float fB2 = nb1.b(f2, fP, f3);
        if (fB == this.m && fB2 == this.n) {
            return;
        }
        this.m = fB;
        this.n = fB2;
        y((int) nb1.b(this.i, fB, fB2));
    }

    public void B(int i) {
        A(i, (int) this.n);
    }

    public void C(float f) {
        this.d = f;
    }

    public void D(boolean z) {
        this.r = z;
    }

    public final void E() {
        if (this.p == null) {
            return;
        }
        float f = this.i;
        if (f < this.m || f > this.n) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.m), Float.valueOf(this.n), Float.valueOf(this.i)));
        }
    }

    @Override // defpackage.sc
    public void a() {
        super.a();
        b(p());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        a();
        t();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        s();
        if (this.p == null || !isRunning()) {
            return;
        }
        p01.b("LottieValueAnimator#doFrame");
        float fL = (this.f != 0 ? j - r1 : 0L) / l();
        float f = this.g;
        if (p()) {
            fL = -fL;
        }
        float f2 = f + fL;
        boolean z = !nb1.d(f2, n(), m());
        float f3 = this.g;
        float fB = nb1.b(f2, n(), m());
        this.g = fB;
        if (this.r) {
            fB = (float) Math.floor(fB);
        }
        this.i = fB;
        this.f = j;
        if (!this.r || this.g != f3) {
            g();
        }
        if (z) {
            if (getRepeatCount() == -1 || this.j < getRepeatCount()) {
                d();
                this.j++;
                if (getRepeatMode() == 2) {
                    this.e = !this.e;
                    w();
                } else {
                    float fM = p() ? m() : n();
                    this.g = fM;
                    this.i = fM;
                }
                this.f = j;
            } else {
                float fN = this.d < 0.0f ? n() : m();
                this.g = fN;
                this.i = fN;
                t();
                b(p());
            }
        }
        E();
        p01.c("LottieValueAnimator#doFrame");
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fN;
        float fM;
        float fN2;
        if (this.p == null) {
            return 0.0f;
        }
        if (p()) {
            fN = m() - this.i;
            fM = m();
            fN2 = n();
        } else {
            fN = this.i - n();
            fM = m();
            fN2 = n();
        }
        return fN / (fM - fN2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(j());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        w41 w41Var = this.p;
        if (w41Var == null) {
            return 0L;
        }
        return (long) w41Var.d();
    }

    public void h() {
        this.p = null;
        this.m = -2.14748365E9f;
        this.n = 2.14748365E9f;
    }

    public void i() {
        t();
        b(p());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.q;
    }

    public float j() {
        w41 w41Var = this.p;
        if (w41Var == null) {
            return 0.0f;
        }
        return (this.i - w41Var.p()) / (this.p.f() - this.p.p());
    }

    public float k() {
        return this.i;
    }

    public final float l() {
        w41 w41Var = this.p;
        if (w41Var == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / w41Var.i()) / Math.abs(this.d);
    }

    public float m() {
        w41 w41Var = this.p;
        if (w41Var == null) {
            return 0.0f;
        }
        float f = this.n;
        return f == 2.14748365E9f ? w41Var.f() : f;
    }

    public float n() {
        w41 w41Var = this.p;
        if (w41Var == null) {
            return 0.0f;
        }
        float f = this.m;
        return f == -2.14748365E9f ? w41Var.p() : f;
    }

    public float o() {
        return this.d;
    }

    public final boolean p() {
        return o() < 0.0f;
    }

    public void q() {
        t();
        c();
    }

    public void r() {
        this.q = true;
        f(p());
        y((int) (p() ? m() : n()));
        this.f = 0L;
        this.j = 0;
        s();
    }

    public void s() {
        if (isRunning()) {
            u(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.e) {
            return;
        }
        this.e = false;
        w();
    }

    public void t() {
        u(true);
    }

    public void u(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.q = false;
        }
    }

    public void v() {
        this.q = true;
        s();
        this.f = 0L;
        if (p() && k() == n()) {
            y(m());
        } else if (!p() && k() == m()) {
            y(n());
        }
        e();
    }

    public void w() {
        C(-o());
    }

    public void x(w41 w41Var) {
        boolean z = this.p == null;
        this.p = w41Var;
        if (z) {
            A(Math.max(this.m, w41Var.p()), Math.min(this.n, w41Var.f()));
        } else {
            A((int) w41Var.p(), (int) w41Var.f());
        }
        float f = this.i;
        this.i = 0.0f;
        this.g = 0.0f;
        y((int) f);
        g();
    }

    public void y(float f) {
        if (this.g == f) {
            return;
        }
        float fB = nb1.b(f, n(), m());
        this.g = fB;
        if (this.r) {
            fB = (float) Math.floor(fB);
        }
        this.i = fB;
        this.f = 0L;
        g();
    }

    public void z(float f) {
        A(this.m, f);
    }
}
