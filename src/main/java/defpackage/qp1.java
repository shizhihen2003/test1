package defpackage;

import defpackage.k12;

/* loaded from: classes2.dex */
public final class qp1 extends wq implements rp1 {
    public qp1(wx wxVar, vq vqVar) {
        super(wxVar, vqVar, true, true);
    }

    @Override // defpackage.q
    /* renamed from: C0, reason: merged with bridge method [inline-methods] */
    public void z0(pi2 pi2Var) {
        k12.a.a(B0(), null, 1, null);
    }

    @Override // defpackage.q, defpackage.oy0, defpackage.dy0
    public boolean a() {
        return super.a();
    }

    @Override // defpackage.q
    public void y0(Throwable th, boolean z) {
        if (B0().l(th) || z) {
            return;
        }
        cy.a(getContext(), th);
    }
}
