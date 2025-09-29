package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public class wt extends i01 {
    public wt(List list) {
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
        return (m61Var == null || (num = (Integer) m61Var.b(h01Var.g, h01Var.h.floatValue(), (Integer) h01Var.b, (Integer) h01Var.c, f, e(), f())) == null) ? si0.c(nb1.b(f, 0.0f, 1.0f), ((Integer) h01Var.b).intValue(), ((Integer) h01Var.c).intValue()) : num.intValue();
    }

    @Override // defpackage.mc
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Integer i(h01 h01Var, float f) {
        return Integer.valueOf(q(h01Var, f));
    }
}
