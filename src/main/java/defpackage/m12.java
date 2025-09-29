package defpackage;

import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public final class m12 extends l12 {
    public final Function1 f;

    public m12(Object obj, mo moVar, Function1 function1) {
        super(obj, moVar);
        this.f = function1;
    }

    @Override // defpackage.j12
    public void C() {
        vh1.b(this.f, z(), this.e.getContext());
    }

    @Override // defpackage.q31
    public boolean t() {
        if (!super.t()) {
            return false;
        }
        C();
        return true;
    }
}
