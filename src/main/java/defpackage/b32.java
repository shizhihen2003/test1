package defpackage;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class b32 {
    public final List a;
    public PointF b;
    public boolean c;

    public b32(PointF pointF, boolean z, List list) {
        this.b = pointF;
        this.c = z;
        this.a = new ArrayList(list);
    }

    public List a() {
        return this.a;
    }

    public PointF b() {
        return this.b;
    }

    public void c(b32 b32Var, b32 b32Var2, float f) {
        if (this.b == null) {
            this.b = new PointF();
        }
        this.c = b32Var.d() || b32Var2.d();
        if (b32Var.a().size() != b32Var2.a().size()) {
            z31.c("Curves must have the same number of control points. Shape 1: " + b32Var.a().size() + "\tShape 2: " + b32Var2.a().size());
        }
        int iMin = Math.min(b32Var.a().size(), b32Var2.a().size());
        if (this.a.size() < iMin) {
            for (int size = this.a.size(); size < iMin; size++) {
                this.a.add(new ry());
            }
        } else if (this.a.size() > iMin) {
            for (int size2 = this.a.size() - 1; size2 >= iMin; size2--) {
                List list = this.a;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFB = b32Var.b();
        PointF pointFB2 = b32Var2.b();
        f(nb1.i(pointFB.x, pointFB2.x, f), nb1.i(pointFB.y, pointFB2.y, f));
        for (int size3 = this.a.size() - 1; size3 >= 0; size3--) {
            ry ryVar = (ry) b32Var.a().get(size3);
            ry ryVar2 = (ry) b32Var2.a().get(size3);
            PointF pointFA = ryVar.a();
            PointF pointFB3 = ryVar.b();
            PointF pointFC = ryVar.c();
            PointF pointFA2 = ryVar2.a();
            PointF pointFB4 = ryVar2.b();
            PointF pointFC2 = ryVar2.c();
            ((ry) this.a.get(size3)).d(nb1.i(pointFA.x, pointFA2.x, f), nb1.i(pointFA.y, pointFA2.y, f));
            ((ry) this.a.get(size3)).e(nb1.i(pointFB3.x, pointFB4.x, f), nb1.i(pointFB3.y, pointFB4.y, f));
            ((ry) this.a.get(size3)).f(nb1.i(pointFC.x, pointFC2.x, f), nb1.i(pointFC.y, pointFC2.y, f));
        }
    }

    public boolean d() {
        return this.c;
    }

    public void e(boolean z) {
        this.c = z;
    }

    public void f(float f, float f2) {
        if (this.b == null) {
            this.b = new PointF();
        }
        this.b.set(f, f2);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.a.size() + "closed=" + this.c + '}';
    }

    public b32() {
        this.a = new ArrayList();
    }
}
