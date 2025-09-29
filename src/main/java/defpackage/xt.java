package defpackage;

import android.graphics.Color;
import defpackage.zy0;

/* loaded from: classes.dex */
public class xt implements mk2 {
    public static final xt a = new xt();

    @Override // defpackage.mk2
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer a(zy0 zy0Var, float f) {
        boolean z = zy0Var.p() == zy0.b.BEGIN_ARRAY;
        if (z) {
            zy0Var.b();
        }
        double dK = zy0Var.k();
        double dK2 = zy0Var.k();
        double dK3 = zy0Var.k();
        double dK4 = zy0Var.p() == zy0.b.NUMBER ? zy0Var.k() : 1.0d;
        if (z) {
            zy0Var.e();
        }
        if (dK <= 1.0d && dK2 <= 1.0d && dK3 <= 1.0d) {
            dK *= 255.0d;
            dK2 *= 255.0d;
            dK3 *= 255.0d;
            if (dK4 <= 1.0d) {
                dK4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dK4, (int) dK, (int) dK2, (int) dK3));
    }
}
