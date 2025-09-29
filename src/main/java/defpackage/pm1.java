package defpackage;

import android.graphics.PointF;
import defpackage.zy0;

/* loaded from: classes.dex */
public class pm1 implements mk2 {
    public static final pm1 a = new pm1();

    @Override // defpackage.mk2
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF a(zy0 zy0Var, float f) {
        zy0.b bVarP = zy0Var.p();
        if (bVarP == zy0.b.BEGIN_ARRAY) {
            return cz0.e(zy0Var, f);
        }
        if (bVarP == zy0.b.BEGIN_OBJECT) {
            return cz0.e(zy0Var, f);
        }
        if (bVarP == zy0.b.NUMBER) {
            PointF pointF = new PointF(((float) zy0Var.k()) * f, ((float) zy0Var.k()) * f);
            while (zy0Var.h()) {
                zy0Var.t();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + bVarP);
    }
}
