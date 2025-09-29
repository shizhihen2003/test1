package defpackage;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class mc {
    public final d c;
    public m61 e;
    public final List a = new ArrayList(1);
    public boolean b = false;
    public float d = 0.0f;
    public Object f = null;
    public float g = -1.0f;
    public float h = -1.0f;

    public interface b {
        void a();
    }

    public static final class c implements d {
        public c() {
        }

        @Override // mc.d
        public boolean a(float f) {
            throw new IllegalStateException("not implemented");
        }

        @Override // mc.d
        public h01 b() {
            throw new IllegalStateException("not implemented");
        }

        @Override // mc.d
        public boolean c(float f) {
            return false;
        }

        @Override // mc.d
        public float d() {
            return 1.0f;
        }

        @Override // mc.d
        public float e() {
            return 0.0f;
        }

        @Override // mc.d
        public boolean isEmpty() {
            return true;
        }
    }

    public interface d {
        boolean a(float f);

        h01 b();

        boolean c(float f);

        float d();

        float e();

        boolean isEmpty();
    }

    public static final class e implements d {
        public final List a;
        public h01 c = null;
        public float d = -1.0f;
        public h01 b = f(0.0f);

        public e(List list) {
            this.a = list;
        }

        @Override // mc.d
        public boolean a(float f) {
            h01 h01Var = this.c;
            h01 h01Var2 = this.b;
            if (h01Var == h01Var2 && this.d == f) {
                return true;
            }
            this.c = h01Var2;
            this.d = f;
            return false;
        }

        @Override // mc.d
        public h01 b() {
            return this.b;
        }

        @Override // mc.d
        public boolean c(float f) {
            if (this.b.a(f)) {
                return !this.b.i();
            }
            this.b = f(f);
            return true;
        }

        @Override // mc.d
        public float d() {
            return ((h01) this.a.get(r0.size() - 1)).c();
        }

        @Override // mc.d
        public float e() {
            return ((h01) this.a.get(0)).f();
        }

        public final h01 f(float f) {
            List list = this.a;
            h01 h01Var = (h01) list.get(list.size() - 1);
            if (f >= h01Var.f()) {
                return h01Var;
            }
            for (int size = this.a.size() - 2; size >= 1; size--) {
                h01 h01Var2 = (h01) this.a.get(size);
                if (this.b != h01Var2 && h01Var2.a(f)) {
                    return h01Var2;
                }
            }
            return (h01) this.a.get(0);
        }

        @Override // mc.d
        public boolean isEmpty() {
            return false;
        }
    }

    public static final class f implements d {
        public final h01 a;
        public float b = -1.0f;

        public f(List list) {
            this.a = (h01) list.get(0);
        }

        @Override // mc.d
        public boolean a(float f) {
            if (this.b == f) {
                return true;
            }
            this.b = f;
            return false;
        }

        @Override // mc.d
        public h01 b() {
            return this.a;
        }

        @Override // mc.d
        public boolean c(float f) {
            return !this.a.i();
        }

        @Override // mc.d
        public float d() {
            return this.a.c();
        }

        @Override // mc.d
        public float e() {
            return this.a.f();
        }

        @Override // mc.d
        public boolean isEmpty() {
            return false;
        }
    }

    public mc(List list) {
        this.c = o(list);
    }

    public static d o(List list) {
        return list.isEmpty() ? new c() : list.size() == 1 ? new f(list) : new e(list);
    }

    public void a(b bVar) {
        this.a.add(bVar);
    }

    public h01 b() {
        p01.b("BaseKeyframeAnimation#getCurrentKeyframe");
        h01 h01VarB = this.c.b();
        p01.c("BaseKeyframeAnimation#getCurrentKeyframe");
        return h01VarB;
    }

    public float c() {
        if (this.h == -1.0f) {
            this.h = this.c.d();
        }
        return this.h;
    }

    public float d() {
        h01 h01VarB = b();
        if (h01VarB == null || h01VarB.i()) {
            return 0.0f;
        }
        return h01VarB.d.getInterpolation(e());
    }

    public float e() {
        if (this.b) {
            return 0.0f;
        }
        h01 h01VarB = b();
        if (h01VarB.i()) {
            return 0.0f;
        }
        return (this.d - h01VarB.f()) / (h01VarB.c() - h01VarB.f());
    }

    public float f() {
        return this.d;
    }

    public final float g() {
        if (this.g == -1.0f) {
            this.g = this.c.e();
        }
        return this.g;
    }

    public Object h() {
        float fE = e();
        if (this.e == null && this.c.a(fE)) {
            return this.f;
        }
        h01 h01VarB = b();
        Interpolator interpolator = h01VarB.e;
        Object objI = (interpolator == null || h01VarB.f == null) ? i(h01VarB, d()) : j(h01VarB, fE, interpolator.getInterpolation(fE), h01VarB.f.getInterpolation(fE));
        this.f = objI;
        return objI;
    }

    public abstract Object i(h01 h01Var, float f2);

    public Object j(h01 h01Var, float f2, float f3, float f4) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void k() {
        p01.b("BaseKeyframeAnimation#notifyListeners");
        for (int i = 0; i < this.a.size(); i++) {
            ((b) this.a.get(i)).a();
        }
        p01.c("BaseKeyframeAnimation#notifyListeners");
    }

    public void l() {
        this.b = true;
    }

    public void m(float f2) {
        p01.b("BaseKeyframeAnimation#setProgress");
        if (this.c.isEmpty()) {
            p01.c("BaseKeyframeAnimation#setProgress");
            return;
        }
        if (f2 < g()) {
            f2 = g();
        } else if (f2 > c()) {
            f2 = c();
        }
        if (f2 == this.d) {
            p01.c("BaseKeyframeAnimation#setProgress");
            return;
        }
        this.d = f2;
        if (this.c.c(f2)) {
            k();
        }
        p01.c("BaseKeyframeAnimation#setProgress");
    }

    public void n(m61 m61Var) {
        m61 m61Var2 = this.e;
        if (m61Var2 != null) {
            m61Var2.c(null);
        }
        this.e = m61Var;
        if (m61Var != null) {
            m61Var.c(this);
        }
    }
}
