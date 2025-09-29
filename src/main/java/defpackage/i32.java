package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class i32 extends oc {
    public final gw D;
    public final ev E;

    public i32(x51 x51Var, v01 v01Var, ev evVar, w41 w41Var) {
        super(x51Var, v01Var);
        this.E = evVar;
        gw gwVar = new gw(x51Var, this, new f32("__container", v01Var.n(), false), w41Var);
        this.D = gwVar;
        gwVar.c(Collections.emptyList(), Collections.emptyList());
    }

    @Override // defpackage.oc
    public void I(wz0 wz0Var, int i, List list, wz0 wz0Var2) {
        this.D.h(wz0Var, i, list, wz0Var2);
    }

    @Override // defpackage.oc, defpackage.w60
    public void e(RectF rectF, Matrix matrix, boolean z) {
        super.e(rectF, matrix, z);
        this.D.e(rectF, this.o, z);
    }

    @Override // defpackage.oc
    public void u(Canvas canvas, Matrix matrix, int i) {
        this.D.i(canvas, matrix, i);
    }

    @Override // defpackage.oc
    public ef w() {
        ef efVarW = super.w();
        return efVarW != null ? efVarW : this.E.w();
    }

    @Override // defpackage.oc
    public z60 y() {
        z60 z60VarY = super.y();
        return z60VarY != null ? z60VarY : this.E.y();
    }
}
