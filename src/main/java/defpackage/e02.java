package defpackage;

/* loaded from: classes2.dex */
public abstract class e02 extends ia0 {
    public final int b;
    public final int c;
    public final long d;
    public final String e;
    public dy f = g();

    public e02(int i, int i2, long j, String str) {
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = str;
    }

    @Override // defpackage.yx
    public void dispatch(wx wxVar, Runnable runnable) {
        dy.g(this.f, runnable, null, false, 6, null);
    }

    @Override // defpackage.yx
    public void dispatchYield(wx wxVar, Runnable runnable) {
        dy.g(this.f, runnable, null, true, 2, null);
    }

    public final dy g() {
        return new dy(this.b, this.c, this.d, this.e);
    }

    public final void i(Runnable runnable, cc2 cc2Var, boolean z) {
        this.f.f(runnable, cc2Var, z);
    }
}
