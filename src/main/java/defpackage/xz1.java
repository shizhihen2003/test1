package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public class xz1 extends i01 {
    public final yz1 i;

    public xz1(List list) {
        super(list);
        this.i = new yz1();
    }

    @Override // defpackage.mc
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public yz1 i(h01 h01Var, float f) {
        Object obj;
        yz1 yz1Var;
        Object obj2 = h01Var.b;
        if (obj2 == null || (obj = h01Var.c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        yz1 yz1Var2 = (yz1) obj2;
        yz1 yz1Var3 = (yz1) obj;
        m61 m61Var = this.e;
        if (m61Var != null && (yz1Var = (yz1) m61Var.b(h01Var.g, h01Var.h.floatValue(), yz1Var2, yz1Var3, f, e(), f())) != null) {
            return yz1Var;
        }
        this.i.d(nb1.i(yz1Var2.b(), yz1Var3.b(), f), nb1.i(yz1Var2.c(), yz1Var3.c(), f));
        return this.i;
    }
}
