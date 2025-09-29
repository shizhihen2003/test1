package defpackage;

/* loaded from: classes2.dex */
public abstract class ny0 extends tu implements u40, rr0 {
    public oy0 d;

    public final void A(oy0 oy0Var) {
        this.d = oy0Var;
    }

    @Override // defpackage.rr0
    public boolean a() {
        return true;
    }

    @Override // defpackage.rr0
    public pe1 d() {
        return null;
    }

    @Override // defpackage.u40
    public void dispose() {
        z().l0(this);
    }

    @Override // defpackage.q31
    public String toString() {
        return yz.a(this) + '@' + yz.b(this) + "[job@" + yz.b(z()) + ']';
    }

    public final oy0 z() {
        oy0 oy0Var = this.d;
        if (oy0Var != null) {
            return oy0Var;
        }
        rt0.v("job");
        return null;
    }
}
