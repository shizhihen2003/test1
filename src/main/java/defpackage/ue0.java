package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public class ue0 extends i01 {
    public ue0(List list) {
        super(list);
    }

    public float p() {
        return q(b(), d());
    }

    public float q(h01 h01Var, float f) {
        Float f2;
        if (h01Var.b == null || h01Var.c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        m61 m61Var = this.e;
        return (m61Var == null || (f2 = (Float) m61Var.b(h01Var.g, h01Var.h.floatValue(), (Float) h01Var.b, (Float) h01Var.c, f, e(), f())) == null) ? nb1.i(h01Var.g(), h01Var.d(), f) : f2.floatValue();
    }

    @Override // defpackage.mc
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Float i(h01 h01Var, float f) {
        return Float.valueOf(q(h01Var, f));
    }
}
