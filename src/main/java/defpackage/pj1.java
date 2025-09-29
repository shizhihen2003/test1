package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public class pj1 extends l {
    public final oj1 a = new oj1();
    public c21 b = new c21();

    @Override // defpackage.ue
    public re b(xj1 xj1Var) {
        return !xj1Var.b() ? re.b(xj1Var.a()) : re.d();
    }

    @Override // defpackage.l, defpackage.ue
    public void c() {
        if (this.b.d().length() == 0) {
            this.a.l();
        }
    }

    @Override // defpackage.l, defpackage.ue
    public void d(hs0 hs0Var) {
        CharSequence charSequenceD = this.b.d();
        if (charSequenceD.length() > 0) {
            hs0Var.a(charSequenceD.toString(), this.a);
        }
    }

    @Override // defpackage.l, defpackage.ue
    public boolean e() {
        return true;
    }

    @Override // defpackage.ue
    public pe g() {
        return this.a;
    }

    @Override // defpackage.l, defpackage.ue
    public void h(CharSequence charSequence) {
        this.b.f(charSequence);
    }

    public CharSequence i() {
        return this.b.d();
    }

    public List j() {
        return this.b.c();
    }
}
