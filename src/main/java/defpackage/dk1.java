package defpackage;

import android.graphics.Path;
import android.graphics.PointF;

/* loaded from: classes.dex */
public class dk1 extends h01 {
    public Path q;
    public final h01 r;

    public dk1(w41 w41Var, h01 h01Var) {
        super(w41Var, (PointF) h01Var.b, (PointF) h01Var.c, h01Var.d, h01Var.e, h01Var.f, h01Var.g, h01Var.h);
        this.r = h01Var;
        j();
    }

    public void j() {
        Object obj;
        Object obj2;
        Object obj3 = this.c;
        boolean z = (obj3 == null || (obj2 = this.b) == null || !((PointF) obj2).equals(((PointF) obj3).x, ((PointF) obj3).y)) ? false : true;
        Object obj4 = this.b;
        if (obj4 == null || (obj = this.c) == null || z) {
            return;
        }
        h01 h01Var = this.r;
        this.q = gk2.d((PointF) obj4, (PointF) obj, h01Var.o, h01Var.p);
    }

    public Path k() {
        return this.q;
    }
}
