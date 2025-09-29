package defpackage;

import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public abstract class q extends oy0 implements fx, ey {
    public final wx b;

    public q(wx wxVar, boolean z, boolean z2) {
        super(z2);
        if (z) {
            U((dy0) wxVar.get(dy0.o));
        }
        this.b = wxVar.plus(this);
    }

    public final void A0(iy iyVar, Object obj, Function2 function2) throws Throwable {
        iyVar.b(function2, obj, this);
    }

    @Override // defpackage.oy0
    public String E() {
        return yz.a(this) + " was cancelled";
    }

    @Override // defpackage.oy0
    public final void T(Throwable th) {
        cy.a(this.b, th);
    }

    @Override // defpackage.oy0, defpackage.dy0
    public boolean a() {
        return super.a();
    }

    @Override // defpackage.oy0
    public String c0() {
        String strB = xx.b(this.b);
        if (strB == null) {
            return super.c0();
        }
        return '\"' + strB + "\":" + super.c0();
    }

    @Override // defpackage.fx
    public final wx getContext() {
        return this.b;
    }

    @Override // defpackage.ey
    public wx getCoroutineContext() {
        return this.b;
    }

    @Override // defpackage.oy0
    public final void h0(Object obj) {
        if (!(obj instanceof ru)) {
            z0(obj);
        } else {
            ru ruVar = (ru) obj;
            y0(ruVar.a, ruVar.a());
        }
    }

    @Override // defpackage.fx
    public final void resumeWith(Object obj) {
        Object objA0 = a0(vu.d(obj, null, 1, null));
        if (objA0 == py0.b) {
            return;
        }
        x0(objA0);
    }

    public void x0(Object obj) {
        y(obj);
    }

    public void y0(Throwable th, boolean z) {
    }

    public void z0(Object obj) {
    }
}
