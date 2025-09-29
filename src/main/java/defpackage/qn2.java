package defpackage;

import android.graphics.Matrix;
import android.view.View;

/* loaded from: classes.dex */
public class qn2 extends pn2 {
    @Override // defpackage.in2, defpackage.rn2
    public float b(View view) {
        return view.getTransitionAlpha();
    }

    @Override // defpackage.nn2, defpackage.rn2
    public void d(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // defpackage.in2, defpackage.rn2
    public void e(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // defpackage.pn2, defpackage.rn2
    public void f(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // defpackage.ln2, defpackage.rn2
    public void g(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // defpackage.ln2, defpackage.rn2
    public void h(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
