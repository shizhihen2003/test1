package defpackage;

import android.graphics.PointF;
import java.util.List;

/* loaded from: classes.dex */
public class qm1 extends i01 {
    public final PointF i;

    public qm1(List list) {
        super(list);
        this.i = new PointF();
    }

    @Override // defpackage.mc
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF i(h01 h01Var, float f) {
        return j(h01Var, f, f, f);
    }

    @Override // defpackage.mc
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public PointF j(h01 h01Var, float f, float f2, float f3) {
        Object obj;
        PointF pointF;
        Object obj2 = h01Var.b;
        if (obj2 == null || (obj = h01Var.c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF2 = (PointF) obj2;
        PointF pointF3 = (PointF) obj;
        m61 m61Var = this.e;
        if (m61Var != null && (pointF = (PointF) m61Var.b(h01Var.g, h01Var.h.floatValue(), pointF2, pointF3, f, e(), f())) != null) {
            return pointF;
        }
        PointF pointF4 = this.i;
        float f4 = pointF2.x;
        float f5 = f4 + (f2 * (pointF3.x - f4));
        float f6 = pointF2.y;
        pointF4.set(f5, f6 + (f3 * (pointF3.y - f6)));
        return this.i;
    }
}
