package defpackage;

/* loaded from: classes2.dex */
public class m21 extends l {
    public final l21 a = new l21();
    public int b;
    public boolean c;

    public m21(int i) {
        this.b = i;
    }

    @Override // defpackage.l, defpackage.ue
    public boolean a() {
        return true;
    }

    @Override // defpackage.ue
    public re b(xj1 xj1Var) {
        if (!xj1Var.b()) {
            return xj1Var.c() >= this.b ? re.a(xj1Var.getColumn() + this.b) : re.d();
        }
        if (this.a.c() == null) {
            return re.d();
        }
        pe peVarG = xj1Var.e().g();
        this.c = (peVarG instanceof oj1) || (peVarG instanceof l21);
        return re.b(xj1Var.d());
    }

    @Override // defpackage.l, defpackage.ue
    public boolean f(pe peVar) {
        if (!this.c) {
            return true;
        }
        pe peVarF = this.a.f();
        if (!(peVarF instanceof i21)) {
            return true;
        }
        ((i21) peVarF).o(false);
        return true;
    }

    @Override // defpackage.ue
    public pe g() {
        return this.a;
    }
}
