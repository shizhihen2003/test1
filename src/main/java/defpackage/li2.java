package defpackage;

/* loaded from: classes2.dex */
public final class li2 extends h02 {
    public ThreadLocal d;

    /* JADX WARN: Illegal instructions before constructor call */
    public li2(wx wxVar, fx fxVar) {
        ni2 ni2Var = ni2.a;
        super(wxVar.get(ni2Var) == null ? wxVar.plus(ni2Var) : wxVar, fxVar);
        this.d = new ThreadLocal();
        if (fxVar.getContext().get(ix.k) instanceof yx) {
            return;
        }
        Object objC = ud2.c(wxVar, null);
        ud2.a(wxVar, objC);
        C0(wxVar, objC);
    }

    public final boolean B0() {
        if (this.d.get() == null) {
            return false;
        }
        this.d.set(null);
        return true;
    }

    public final void C0(wx wxVar, Object obj) {
        this.d.set(tg2.a(wxVar, obj));
    }

    @Override // defpackage.h02, defpackage.q
    public void x0(Object obj) {
        mj1 mj1Var = (mj1) this.d.get();
        if (mj1Var != null) {
            ud2.a((wx) mj1Var.a(), mj1Var.b());
            this.d.set(null);
        }
        Object objA = vu.a(obj, this.c);
        fx fxVar = this.c;
        wx context = fxVar.getContext();
        Object objC = ud2.c(context, null);
        li2 li2VarG = objC != ud2.a ? xx.g(fxVar, context, objC) : null;
        try {
            this.c.resumeWith(objA);
            pi2 pi2Var = pi2.a;
        } finally {
            if (li2VarG == null || li2VarG.B0()) {
                ud2.a(context, objC);
            }
        }
    }
}
