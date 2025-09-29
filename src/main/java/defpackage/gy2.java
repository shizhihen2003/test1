package defpackage;

/* loaded from: classes.dex */
public abstract class gy2 {
    public gy2 a;

    public gy2() {
    }

    public void a(int i) {
        gy2 gy2Var = this.a;
        if (gy2Var != null) {
            gy2Var.a(i);
        }
    }

    public void b(boolean z) {
        gy2 gy2Var = this.a;
        if (gy2Var != null) {
            gy2Var.b(z);
        }
    }

    public abstract boolean c();

    public int d() {
        gy2 gy2Var = this.a;
        return Math.min(Integer.MAX_VALUE, gy2Var != null ? gy2Var.d() : Integer.MAX_VALUE);
    }

    public final boolean e() {
        gy2 gy2Var = this.a;
        if (gy2Var == null || gy2Var.e()) {
            return c();
        }
        return false;
    }

    public gy2(gy2 gy2Var) {
        this.a = gy2Var;
    }
}
