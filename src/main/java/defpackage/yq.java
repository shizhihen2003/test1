package defpackage;

import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public abstract class yq extends xq {
    public final Function2 d;

    public yq(Function2 function2, wx wxVar, int i, qf qfVar) {
        super(wxVar, i, qfVar);
        this.d = function2;
    }

    public static /* synthetic */ Object h(yq yqVar, rp1 rp1Var, fx fxVar) {
        Object objInvoke = yqVar.d.invoke(rp1Var, fxVar);
        return objInvoke == ut0.c() ? objInvoke : pi2.a;
    }

    @Override // defpackage.xq
    public Object d(rp1 rp1Var, fx fxVar) {
        return h(this, rp1Var, fxVar);
    }

    @Override // defpackage.xq
    public String toString() {
        return "block[" + this.d + "] -> " + super.toString();
    }
}
