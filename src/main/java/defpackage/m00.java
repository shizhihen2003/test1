package defpackage;

/* loaded from: classes2.dex */
public class m00 implements zm0 {
    @Override // defpackage.zm0
    public zm0 a() {
        return new m00();
    }

    @Override // defpackage.zm0
    public boolean b(String str) {
        return true;
    }

    @Override // defpackage.zm0
    public void c(th0 th0Var) throws xt0 {
        if (th0Var.a() || th0Var.b() || th0Var.d()) {
            throw new xt0("bad rsv RSV1: " + th0Var.a() + " RSV2: " + th0Var.b() + " RSV3: " + th0Var.d());
        }
    }

    @Override // defpackage.zm0
    public boolean d(String str) {
        return true;
    }

    @Override // defpackage.zm0
    public String e() {
        return "";
    }

    public boolean equals(Object obj) {
        return this == obj || (obj != null && getClass() == obj.getClass());
    }

    @Override // defpackage.zm0
    public void f(th0 th0Var) {
    }

    @Override // defpackage.zm0
    public void g(th0 th0Var) {
    }

    @Override // defpackage.zm0
    public String h() {
        return "";
    }

    public int hashCode() {
        return getClass().hashCode();
    }

    @Override // defpackage.zm0
    public void reset() {
    }

    @Override // defpackage.zm0
    public String toString() {
        return getClass().getSimpleName();
    }
}
