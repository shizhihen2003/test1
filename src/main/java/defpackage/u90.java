package defpackage;

import com.facebook.common.time.Clock;

/* loaded from: classes2.dex */
public abstract class u90 extends yx {
    public long a;
    public boolean b;
    public t8 c;

    public static /* synthetic */ void i(u90 u90Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        u90Var.g(z);
    }

    public static /* synthetic */ void t(u90 u90Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        u90Var.s(z);
    }

    public boolean A() {
        return false;
    }

    public final void g(boolean z) {
        long jK = this.a - k(z);
        this.a = jK;
        if (jK <= 0 && this.b) {
            shutdown();
        }
    }

    public final long k(boolean z) {
        return z ? 4294967296L : 1L;
    }

    public final void l(o40 o40Var) {
        t8 t8Var = this.c;
        if (t8Var == null) {
            t8Var = new t8();
            this.c = t8Var;
        }
        t8Var.a(o40Var);
    }

    @Override // defpackage.yx
    public final yx limitedParallelism(int i) {
        v11.a(i);
        return this;
    }

    public long n() {
        t8 t8Var = this.c;
        if (t8Var == null || t8Var.c()) {
            return Clock.MAX_TIME;
        }
        return 0L;
    }

    public final void s(boolean z) {
        this.a += k(z);
        if (z) {
            return;
        }
        this.b = true;
    }

    public abstract void shutdown();

    public final boolean u() {
        return this.a >= k(true);
    }

    public final boolean v() {
        t8 t8Var = this.c;
        if (t8Var != null) {
            return t8Var.c();
        }
        return true;
    }

    public abstract long y();

    public final boolean z() {
        o40 o40Var;
        t8 t8Var = this.c;
        if (t8Var == null || (o40Var = (o40) t8Var.d()) == null) {
            return false;
        }
        o40Var.run();
        return true;
    }
}
