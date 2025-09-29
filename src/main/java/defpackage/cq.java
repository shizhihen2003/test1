package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* loaded from: classes.dex */
public class cq implements eq {
    @Override // defpackage.eq
    public void a(dq dqVar, float f) {
        p(dqVar).h(f);
    }

    @Override // defpackage.eq
    public float b(dq dqVar) {
        return e(dqVar) * 2.0f;
    }

    @Override // defpackage.eq
    public void c(dq dqVar) {
        o(dqVar, i(dqVar));
    }

    @Override // defpackage.eq
    public void d(dq dqVar) {
        if (!dqVar.c()) {
            dqVar.setShadowPadding(0, 0, 0, 0);
            return;
        }
        float fI = i(dqVar);
        float fE = e(dqVar);
        int iCeil = (int) Math.ceil(xy1.a(fI, fE, dqVar.b()));
        int iCeil2 = (int) Math.ceil(xy1.b(fI, fE, dqVar.b()));
        dqVar.setShadowPadding(iCeil, iCeil2, iCeil, iCeil2);
    }

    @Override // defpackage.eq
    public float e(dq dqVar) {
        return p(dqVar).d();
    }

    @Override // defpackage.eq
    public ColorStateList f(dq dqVar) {
        return p(dqVar).b();
    }

    @Override // defpackage.eq
    public float g(dq dqVar) {
        return e(dqVar) * 2.0f;
    }

    @Override // defpackage.eq
    public void h(dq dqVar, float f) {
        dqVar.e().setElevation(f);
    }

    @Override // defpackage.eq
    public float i(dq dqVar) {
        return p(dqVar).c();
    }

    @Override // defpackage.eq
    public void j(dq dqVar) {
        o(dqVar, i(dqVar));
    }

    @Override // defpackage.eq
    public float k(dq dqVar) {
        return dqVar.e().getElevation();
    }

    @Override // defpackage.eq
    public void l() {
    }

    @Override // defpackage.eq
    public void m(dq dqVar, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        dqVar.a(new wy1(colorStateList, f));
        View viewE = dqVar.e();
        viewE.setClipToOutline(true);
        viewE.setElevation(f2);
        o(dqVar, f3);
    }

    @Override // defpackage.eq
    public void n(dq dqVar, ColorStateList colorStateList) {
        p(dqVar).f(colorStateList);
    }

    @Override // defpackage.eq
    public void o(dq dqVar, float f) {
        p(dqVar).g(f, dqVar.c(), dqVar.b());
        d(dqVar);
    }

    public final wy1 p(dq dqVar) {
        return (wy1) dqVar.d();
    }
}
