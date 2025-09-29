package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.R$styleable;

/* loaded from: classes.dex */
public class MotionTelltales extends MockView {
    public Paint p;
    public MotionLayout q;
    public float[] r;
    public Matrix s;
    public int t;
    public int u;
    public float v;

    public MotionTelltales(Context context) {
        super(context);
        this.p = new Paint();
        this.r = new float[2];
        this.s = new Matrix();
        this.t = 0;
        this.u = -65281;
        this.v = 0.25f;
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MotionTelltales);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R$styleable.MotionTelltales_telltales_tailColor) {
                    this.u = typedArrayObtainStyledAttributes.getColor(index, this.u);
                } else if (index == R$styleable.MotionTelltales_telltales_velocityMode) {
                    this.t = typedArrayObtainStyledAttributes.getInt(index, this.t);
                } else if (index == R$styleable.MotionTelltales_telltales_tailScale) {
                    this.v = typedArrayObtainStyledAttributes.getFloat(index, this.v);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.p.setColor(this.u);
        this.p.setStrokeWidth(5.0f);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // androidx.constraintlayout.utils.widget.MockView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        getMatrix().invert(this.s);
        if (this.q == null) {
            ViewParent parent = getParent();
            if (parent instanceof MotionLayout) {
                this.q = (MotionLayout) parent;
                return;
            }
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float[] fArr = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        for (int i = 0; i < 5; i++) {
            float f = fArr[i];
            for (int i2 = 0; i2 < 5; i2++) {
                float f2 = fArr[i2];
                this.q.T(this, f2, f, this.r, this.t);
                this.s.mapVectors(this.r);
                float f3 = width * f2;
                float f4 = height * f;
                float[] fArr2 = this.r;
                float f5 = fArr2[0];
                float f6 = this.v;
                float f7 = f4 - (fArr2[1] * f6);
                this.s.mapVectors(fArr2);
                canvas.drawLine(f3, f4, f3 - (f5 * f6), f7, this.p);
            }
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        postInvalidate();
    }

    public void setText(CharSequence charSequence) {
        this.f = charSequence.toString();
        requestLayout();
    }

    public MotionTelltales(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.p = new Paint();
        this.r = new float[2];
        this.s = new Matrix();
        this.t = 0;
        this.u = -65281;
        this.v = 0.25f;
        a(context, attributeSet);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.p = new Paint();
        this.r = new float[2];
        this.s = new Matrix();
        this.t = 0;
        this.u = -65281;
        this.v = 0.25f;
        a(context, attributeSet);
    }
}
