package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public class nt0 extends i01 {
    public nt0(List list) {
        super(list);
    }

    public int p() {
        return q(b(), d());
    }

    public int q(h01 h01Var, float f) {
        Integer num;
        if (h01Var.b == null || h01Var.c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        m61 m61Var = this.e;
        return (m61Var == null || (num = (Integer) m61Var.b(h01Var.g, h01Var.h.floatValue(), (Integer) h01Var.b, (Integer) h01Var.c, f, e(), f())) == null) ? nb1.j(h01Var.h(), h01Var.e(), f) : num.intValue();
    }

    @Override // defpackage.mc
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Integer i(h01 h01Var, float f) {
        return Integer.valueOf(q(h01Var, f));
    }
}
