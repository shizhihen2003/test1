package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.VirtualLayout;
import defpackage.bw;
import defpackage.cm1;
import defpackage.ol0;
import defpackage.un2;

/* loaded from: classes.dex */
public class MotionPlaceholder extends VirtualLayout {
    public cm1 p;

    public MotionPlaceholder(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    public void n(AttributeSet attributeSet) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        super.n(attributeSet);
        this.d = new cm1();
        v();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onMeasure(int i, int i2) {
        w(this.p, i, i2);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void t(bw bwVar, ol0 ol0Var, SparseArray sparseArray) {
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    public void w(un2 un2Var, int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (un2Var == null) {
            setMeasuredDimension(0, 0);
        } else {
            un2Var.G1(mode, size, mode2, size2);
            setMeasuredDimension(un2Var.B1(), un2Var.A1());
        }
    }

    public MotionPlaceholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MotionPlaceholder(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
