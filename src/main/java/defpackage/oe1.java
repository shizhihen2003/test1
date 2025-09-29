package defpackage;

/* loaded from: classes2.dex */
public abstract class oe1 {
    public oe1 a = null;
    public oe1 b = null;
    public oe1 c = null;
    public oe1 d = null;
    public oe1 e = null;

    public abstract void a(wn2 wn2Var);

    public void b(oe1 oe1Var) {
        oe1Var.l();
        oe1Var.j(this);
        oe1 oe1Var2 = this.c;
        if (oe1Var2 == null) {
            this.b = oe1Var;
            this.c = oe1Var;
        } else {
            oe1Var2.e = oe1Var;
            oe1Var.d = oe1Var2;
            this.c = oe1Var;
        }
    }

    public oe1 c() {
        return this.b;
    }

    public oe1 d() {
        return this.c;
    }

    public oe1 e() {
        return this.e;
    }

    public oe1 f() {
        return this.a;
    }

    public oe1 g() {
        return this.d;
    }

    public void h(oe1 oe1Var) {
        oe1Var.l();
        oe1 oe1Var2 = this.e;
        oe1Var.e = oe1Var2;
        if (oe1Var2 != null) {
            oe1Var2.d = oe1Var;
        }
        oe1Var.d = this;
        this.e = oe1Var;
        oe1 oe1Var3 = this.a;
        oe1Var.a = oe1Var3;
        if (oe1Var.e == null) {
            oe1Var3.c = oe1Var;
        }
    }

    public void i(oe1 oe1Var) {
        oe1Var.l();
        oe1 oe1Var2 = this.d;
        oe1Var.d = oe1Var2;
        if (oe1Var2 != null) {
            oe1Var2.e = oe1Var;
        }
        oe1Var.e = this;
        this.d = oe1Var;
        oe1 oe1Var3 = this.a;
        oe1Var.a = oe1Var3;
        if (oe1Var.d == null) {
            oe1Var3.b = oe1Var;
        }
    }

    public void j(oe1 oe1Var) {
        this.a = oe1Var;
    }

    public String k() {
        return "";
    }

    public void l() {
        oe1 oe1Var = this.d;
        if (oe1Var != null) {
            oe1Var.e = this.e;
        } else {
            oe1 oe1Var2 = this.a;
            if (oe1Var2 != null) {
                oe1Var2.b = this.e;
            }
        }
        oe1 oe1Var3 = this.e;
        if (oe1Var3 != null) {
            oe1Var3.d = oe1Var;
        } else {
            oe1 oe1Var4 = this.a;
            if (oe1Var4 != null) {
                oe1Var4.c = oe1Var;
            }
        }
        this.a = null;
        this.e = null;
        this.d = null;
    }

    public String toString() {
        return getClass().getSimpleName() + "{" + k() + "}";
    }
}
