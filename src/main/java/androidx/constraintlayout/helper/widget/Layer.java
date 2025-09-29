package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R$styleable;
import defpackage.aw;

/* loaded from: classes.dex */
public class Layer extends ConstraintHelper {
    public View[] A;
    public float B;
    public float C;
    public boolean D;
    public boolean E;
    public float m;
    public float n;
    public float p;
    public ConstraintLayout q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public float w;
    public float x;
    public float y;
    public boolean z;

    public Layer(Context context) {
        super(context);
        this.m = Float.NaN;
        this.n = Float.NaN;
        this.p = Float.NaN;
        this.r = 1.0f;
        this.s = 1.0f;
        this.t = Float.NaN;
        this.u = Float.NaN;
        this.v = Float.NaN;
        this.w = Float.NaN;
        this.x = Float.NaN;
        this.y = Float.NaN;
        this.z = true;
        this.A = null;
        this.B = 0.0f;
        this.C = 0.0f;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void i(ConstraintLayout constraintLayout) {
        h(constraintLayout);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void n(AttributeSet attributeSet) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        super.n(attributeSet);
        this.e = false;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R$styleable.ConstraintLayout_Layout_android_visibility) {
                    this.D = true;
                } else if (index == R$styleable.ConstraintLayout_Layout_android_elevation) {
                    this.E = true;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        super.onAttachedToWindow();
        this.q = (ConstraintLayout) getParent();
        if (this.D || this.E) {
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i = 0; i < this.b; i++) {
                View viewById = this.q.getViewById(this.a[i]);
                if (viewById != null) {
                    if (this.D) {
                        viewById.setVisibility(visibility);
                    }
                    if (this.E && elevation > 0.0f) {
                        viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void q(ConstraintLayout constraintLayout) {
        x();
        this.t = Float.NaN;
        this.u = Float.NaN;
        aw awVarB = ((ConstraintLayout.b) getLayoutParams()).b();
        awVarB.o1(0);
        awVarB.P0(0);
        w();
        layout(((int) this.x) - getPaddingLeft(), ((int) this.y) - getPaddingTop(), ((int) this.v) + getPaddingRight(), ((int) this.w) + getPaddingBottom());
        y();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void s(ConstraintLayout constraintLayout) {
        this.q = constraintLayout;
        float rotation = getRotation();
        if (rotation != 0.0f) {
            this.p = rotation;
        } else {
            if (Float.isNaN(this.p)) {
                return;
            }
            this.p = rotation;
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        g();
    }

    @Override // android.view.View
    public void setPivotX(float f) {
        this.m = f;
        y();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        this.n = f;
        y();
    }

    @Override // android.view.View
    public void setRotation(float f) {
        this.p = f;
        y();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        this.r = f;
        y();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        this.s = f;
        y();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        this.B = f;
        y();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        this.C = f;
        y();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        g();
    }

    public void w() {
        if (this.q == null) {
            return;
        }
        if (this.z || Float.isNaN(this.t) || Float.isNaN(this.u)) {
            if (!Float.isNaN(this.m) && !Float.isNaN(this.n)) {
                this.u = this.n;
                this.t = this.m;
                return;
            }
            View[] viewArrM = m(this.q);
            int left = viewArrM[0].getLeft();
            int top2 = viewArrM[0].getTop();
            int right = viewArrM[0].getRight();
            int bottom = viewArrM[0].getBottom();
            for (int i = 0; i < this.b; i++) {
                View view = viewArrM[i];
                left = Math.min(left, view.getLeft());
                top2 = Math.min(top2, view.getTop());
                right = Math.max(right, view.getRight());
                bottom = Math.max(bottom, view.getBottom());
            }
            this.v = right;
            this.w = bottom;
            this.x = left;
            this.y = top2;
            if (Float.isNaN(this.m)) {
                this.t = (left + right) / 2;
            } else {
                this.t = this.m;
            }
            if (Float.isNaN(this.n)) {
                this.u = (top2 + bottom) / 2;
            } else {
                this.u = this.n;
            }
        }
    }

    public final void x() {
        int i;
        if (this.q == null || (i = this.b) == 0) {
            return;
        }
        View[] viewArr = this.A;
        if (viewArr == null || viewArr.length != i) {
            this.A = new View[i];
        }
        for (int i2 = 0; i2 < this.b; i2++) {
            this.A[i2] = this.q.getViewById(this.a[i2]);
        }
    }

    public final void y() {
        if (this.q == null) {
            return;
        }
        if (this.A == null) {
            x();
        }
        w();
        double radians = Float.isNaN(this.p) ? 0.0d : Math.toRadians(this.p);
        float fSin = (float) Math.sin(radians);
        float fCos = (float) Math.cos(radians);
        float f = this.r;
        float f2 = f * fCos;
        float f3 = this.s;
        float f4 = (-f3) * fSin;
        float f5 = f * fSin;
        float f6 = f3 * fCos;
        for (int i = 0; i < this.b; i++) {
            View view = this.A[i];
            int left = (view.getLeft() + view.getRight()) / 2;
            int top2 = (view.getTop() + view.getBottom()) / 2;
            float f7 = left - this.t;
            float f8 = top2 - this.u;
            float f9 = (((f2 * f7) + (f4 * f8)) - f7) + this.B;
            float f10 = (((f7 * f5) + (f6 * f8)) - f8) + this.C;
            view.setTranslationX(f9);
            view.setTranslationY(f10);
            view.setScaleY(this.s);
            view.setScaleX(this.r);
            if (!Float.isNaN(this.p)) {
                view.setRotation(this.p);
            }
        }
    }

    public Layer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = Float.NaN;
        this.n = Float.NaN;
        this.p = Float.NaN;
        this.r = 1.0f;
        this.s = 1.0f;
        this.t = Float.NaN;
        this.u = Float.NaN;
        this.v = Float.NaN;
        this.w = Float.NaN;
        this.x = Float.NaN;
        this.y = Float.NaN;
        this.z = true;
        this.A = null;
        this.B = 0.0f;
        this.C = 0.0f;
    }

    public Layer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = Float.NaN;
        this.n = Float.NaN;
        this.p = Float.NaN;
        this.r = 1.0f;
        this.s = 1.0f;
        this.t = Float.NaN;
        this.u = Float.NaN;
        this.v = Float.NaN;
        this.w = Float.NaN;
        this.x = Float.NaN;
        this.y = Float.NaN;
        this.z = true;
        this.A = null;
        this.B = 0.0f;
        this.C = 0.0f;
    }
}
