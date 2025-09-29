package defpackage;

import defpackage.zy0;

/* loaded from: classes.dex */
public class zz1 implements mk2 {
    public static final zz1 a = new zz1();

    @Override // defpackage.mk2
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public yz1 a(zy0 zy0Var, float f) {
        boolean z = zy0Var.p() == zy0.b.BEGIN_ARRAY;
        if (z) {
            zy0Var.b();
        }
        float fK = (float) zy0Var.k();
        float fK2 = (float) zy0Var.k();
        while (zy0Var.h()) {
            zy0Var.t();
        }
        if (z) {
            zy0Var.e();
        }
        return new yz1((fK / 100.0f) * f, (fK2 / 100.0f) * f);
    }
}
