package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import defpackage.f70;

/* loaded from: classes.dex */
public final class d62 extends f70 {
    public e62 A;
    public float B;
    public boolean C;

    public d62(Object obj, xe0 xe0Var) {
        super(obj, xe0Var);
        this.A = null;
        this.B = Float.MAX_VALUE;
        this.C = false;
    }

    @Override // defpackage.f70
    public void k() {
        q();
        this.A.g(e());
        super.k();
    }

    @Override // defpackage.f70
    public boolean m(long j) {
        if (this.C) {
            float f = this.B;
            if (f != Float.MAX_VALUE) {
                this.A.e(f);
                this.B = Float.MAX_VALUE;
            }
            this.b = this.A.a();
            this.a = 0.0f;
            this.C = false;
            return true;
        }
        if (this.B != Float.MAX_VALUE) {
            this.A.a();
            long j2 = j / 2;
            f70.o oVarH = this.A.h(this.b, this.a, j2);
            this.A.e(this.B);
            this.B = Float.MAX_VALUE;
            f70.o oVarH2 = this.A.h(oVarH.a, oVarH.b, j2);
            this.b = oVarH2.a;
            this.a = oVarH2.b;
        } else {
            f70.o oVarH3 = this.A.h(this.b, this.a, j);
            this.b = oVarH3.a;
            this.a = oVarH3.b;
        }
        float fMax = Math.max(this.b, this.h);
        this.b = fMax;
        float fMin = Math.min(fMax, this.g);
        this.b = fMin;
        if (!p(fMin, this.a)) {
            return false;
        }
        this.b = this.A.a();
        this.a = 0.0f;
        return true;
    }

    public void n(float f) {
        if (f()) {
            this.B = f;
            return;
        }
        if (this.A == null) {
            this.A = new e62(f);
        }
        this.A.e(f);
        k();
    }

    public boolean o() {
        return this.A.b > 0.0d;
    }

    public boolean p(float f, float f2) {
        return this.A.c(f, f2);
    }

    public final void q() {
        e62 e62Var = this.A;
        if (e62Var == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double dA = e62Var.a();
        if (dA > this.g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (dA < this.h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    public d62 r(e62 e62Var) {
        this.A = e62Var;
        return this;
    }

    public void s() {
        if (!o()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f) {
            this.C = true;
        }
    }
}
