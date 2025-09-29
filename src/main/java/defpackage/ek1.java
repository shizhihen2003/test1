package defpackage;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* loaded from: classes.dex */
public class ek1 extends i01 {
    public final PointF i;
    public final float[] j;
    public final PathMeasure k;
    public dk1 l;

    public ek1(List list) {
        super(list);
        this.i = new PointF();
        this.j = new float[2];
        this.k = new PathMeasure();
    }

    @Override // defpackage.mc
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF i(h01 h01Var, float f) {
        PointF pointF;
        dk1 dk1Var = (dk1) h01Var;
        Path pathK = dk1Var.k();
        if (pathK == null) {
            return (PointF) h01Var.b;
        }
        m61 m61Var = this.e;
        if (m61Var != null && (pointF = (PointF) m61Var.b(dk1Var.g, dk1Var.h.floatValue(), (PointF) dk1Var.b, (PointF) dk1Var.c, e(), f, f())) != null) {
            return pointF;
        }
        if (this.l != dk1Var) {
            this.k.setPath(pathK, false);
            this.l = dk1Var;
        }
        PathMeasure pathMeasure = this.k;
        pathMeasure.getPosTan(f * pathMeasure.getLength(), this.j, null);
        PointF pointF2 = this.i;
        float[] fArr = this.j;
        pointF2.set(fArr[0], fArr[1]);
        return this.i;
    }
}
