package com.yalantis.ucrop.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import com.facebook.imageutils.JfifUtil;
import com.yalantis.ucrop.R$color;
import com.yalantis.ucrop.R$dimen;
import com.yalantis.ucrop.R$styleable;
import defpackage.dj1;
import defpackage.h20;
import defpackage.iv1;

/* loaded from: classes2.dex */
public class OverlayView extends View {
    public int A;
    public int B;
    public int C;
    public int D;
    public boolean E;
    public dj1 F;
    public ValueAnimator G;
    public boolean H;
    public final RectF a;
    public final RectF b;
    public int c;
    public int d;
    public float[] e;
    public float[] f;
    public int g;
    public int i;
    public float j;
    public float[] m;
    public boolean n;
    public boolean p;
    public boolean q;
    public int r;
    public Path s;
    public Paint t;
    public Paint u;
    public Paint v;
    public Paint w;
    public int x;
    public float y;
    public float z;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (OverlayView.this.F != null) {
                OverlayView.this.F.b(OverlayView.this.a);
            }
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        public float a = 0.0f;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ RectF d;

        public b(int i, int i2, RectF rectF) {
            this.b = i;
            this.c = i2;
            this.d = rectF;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = this.b * ((Float) valueAnimator.getAnimatedValue()).floatValue();
            float fFloatValue2 = this.c * ((Float) valueAnimator.getAnimatedValue()).floatValue();
            RectF rectF = OverlayView.this.a;
            RectF rectF2 = this.d;
            rectF.set(new RectF(rectF2.left + fFloatValue, rectF2.top + fFloatValue2, rectF2.right + fFloatValue, rectF2.bottom + fFloatValue2));
            OverlayView.this.n();
            OverlayView.this.postInvalidate();
            if (OverlayView.this.F != null) {
                OverlayView.this.F.a(this.b * (((Float) valueAnimator.getAnimatedValue()).floatValue() - this.a), this.c * (((Float) valueAnimator.getAnimatedValue()).floatValue() - this.a));
            }
            this.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        }
    }

    public OverlayView(Context context) {
        this(context, null);
    }

    public void d(Canvas canvas) {
        if (this.p) {
            if (this.m == null && !this.a.isEmpty()) {
                this.m = new float[(this.g * 4) + (this.i * 4)];
                int i = 0;
                for (int i2 = 0; i2 < this.g; i2++) {
                    float[] fArr = this.m;
                    RectF rectF = this.a;
                    fArr[i] = rectF.left;
                    float f = i2 + 1.0f;
                    float fHeight = rectF.height() * (f / (this.g + 1));
                    RectF rectF2 = this.a;
                    fArr[i + 1] = fHeight + rectF2.top;
                    float[] fArr2 = this.m;
                    int i3 = i + 3;
                    fArr2[i + 2] = rectF2.right;
                    i += 4;
                    fArr2[i3] = (rectF2.height() * (f / (this.g + 1))) + this.a.top;
                }
                for (int i4 = 0; i4 < this.i; i4++) {
                    float[] fArr3 = this.m;
                    float f2 = i4 + 1.0f;
                    float fWidth = this.a.width() * (f2 / (this.i + 1));
                    RectF rectF3 = this.a;
                    fArr3[i] = fWidth + rectF3.left;
                    float[] fArr4 = this.m;
                    fArr4[i + 1] = rectF3.top;
                    int i5 = i + 3;
                    float fWidth2 = rectF3.width() * (f2 / (this.i + 1));
                    RectF rectF4 = this.a;
                    fArr4[i + 2] = fWidth2 + rectF4.left;
                    i += 4;
                    this.m[i5] = rectF4.bottom;
                }
            }
            float[] fArr5 = this.m;
            if (fArr5 != null) {
                canvas.drawLines(fArr5, this.u);
            }
        }
        if (this.n) {
            canvas.drawRect(this.a, this.v);
        }
        if (this.x != 0) {
            canvas.save();
            this.b.set(this.a);
            this.b.inset(this.D, -r1);
            RectF rectF5 = this.b;
            Region.Op op = Region.Op.DIFFERENCE;
            canvas.clipRect(rectF5, op);
            this.b.set(this.a);
            this.b.inset(-r2, this.D);
            canvas.clipRect(this.b, op);
            canvas.drawRect(this.a, this.w);
            canvas.restore();
        }
    }

    public void e(Canvas canvas) {
        canvas.save();
        if (this.q) {
            canvas.clipPath(this.s, Region.Op.DIFFERENCE);
        } else {
            canvas.clipRect(this.a, Region.Op.DIFFERENCE);
        }
        canvas.drawColor(this.r);
        canvas.restore();
        if (this.q) {
            canvas.drawCircle(this.a.centerX(), this.a.centerY(), Math.min(this.a.width(), this.a.height()) / 2.0f, this.t);
        }
    }

    public final int f(float f, float f2) {
        double d = this.B;
        int i = -1;
        for (int i2 = 0; i2 < 8; i2 += 2) {
            double dSqrt = Math.sqrt(Math.pow(f - this.e[i2], 2.0d) + Math.pow(f2 - this.e[i2 + 1], 2.0d));
            if (dSqrt < d) {
                i = i2 / 2;
                d = dSqrt;
            }
        }
        if (this.x == 1 && i < 0 && this.a.contains(f, f2)) {
            return 4;
        }
        return i;
    }

    public void g() {
    }

    public RectF getCropViewRect() {
        return this.a;
    }

    public int getFreestyleCropMode() {
        return this.x;
    }

    public dj1 getOverlayViewChangeListener() {
        return this.F;
    }

    public final void h(TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(R$styleable.ucrop_UCropView_ucrop_frame_stroke_size, getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_frame_stoke_width));
        int color = typedArray.getColor(R$styleable.ucrop_UCropView_ucrop_frame_color, getResources().getColor(R$color.ucrop_color_default_crop_frame));
        this.v.setStrokeWidth(dimensionPixelSize);
        this.v.setColor(color);
        Paint paint = this.v;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.w.setStrokeWidth(dimensionPixelSize * 3);
        this.w.setColor(color);
        this.w.setStyle(style);
    }

    public final void i(TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(R$styleable.ucrop_UCropView_ucrop_grid_stroke_size, getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_grid_stoke_width));
        int color = typedArray.getColor(R$styleable.ucrop_UCropView_ucrop_grid_color, getResources().getColor(R$color.ucrop_color_default_crop_grid));
        this.u.setStrokeWidth(dimensionPixelSize);
        this.u.setColor(color);
        this.g = typedArray.getInt(R$styleable.ucrop_UCropView_ucrop_grid_row_count, 2);
        this.i = typedArray.getInt(R$styleable.ucrop_UCropView_ucrop_grid_column_count, 2);
    }

    public void j(TypedArray typedArray) {
        this.q = typedArray.getBoolean(R$styleable.ucrop_UCropView_ucrop_circle_dimmed_layer, false);
        int color = typedArray.getColor(R$styleable.ucrop_UCropView_ucrop_dimmed_color, getResources().getColor(R$color.ucrop_color_default_dimmed));
        this.r = color;
        this.t.setColor(color);
        this.t.setStyle(Paint.Style.STROKE);
        this.t.setStrokeWidth(h20.a(getContext(), 1.0f));
        h(typedArray);
        this.n = typedArray.getBoolean(R$styleable.ucrop_UCropView_ucrop_show_frame, true);
        i(typedArray);
        this.p = typedArray.getBoolean(R$styleable.ucrop_UCropView_ucrop_show_grid, true);
    }

    public void k() {
        int i = this.c;
        float f = this.j;
        int i2 = (int) (i / f);
        int i3 = this.d;
        if (i2 > i3) {
            int i4 = (i - ((int) (i3 * f))) / 2;
            this.a.set(getPaddingLeft() + i4, getPaddingTop(), getPaddingLeft() + r1 + i4, getPaddingTop() + this.d);
        } else {
            int i5 = (i3 - i2) / 2;
            this.a.set(getPaddingLeft(), getPaddingTop() + i5, getPaddingLeft() + this.c, getPaddingTop() + i2 + i5);
        }
        dj1 dj1Var = this.F;
        if (dj1Var != null) {
            dj1Var.b(this.a);
        }
        n();
    }

    public final void l() {
        Point point = new Point((getRight() + getLeft()) / 2, (getTop() + getBottom()) / 2);
        int iCenterY = (int) (point.y - this.a.centerY());
        int iCenterX = (int) (point.x - this.a.centerX());
        RectF rectF = new RectF(this.a);
        new RectF(this.a).offset(iCenterX, iCenterY);
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1000L);
        this.G.setInterpolator(new OvershootInterpolator(1.0f));
        this.G.addListener(new a());
        this.G.addUpdateListener(new b(iCenterX, iCenterY, rectF));
        this.G.start();
    }

    public final void m(float f, float f2) {
        this.b.set(this.a);
        int i = this.A;
        if (i == 0) {
            RectF rectF = this.b;
            RectF rectF2 = this.a;
            rectF.set(f, f2, rectF2.right, rectF2.bottom);
        } else if (i == 1) {
            RectF rectF3 = this.b;
            RectF rectF4 = this.a;
            rectF3.set(rectF4.left, f2, f, rectF4.bottom);
        } else if (i == 2) {
            RectF rectF5 = this.b;
            RectF rectF6 = this.a;
            rectF5.set(rectF6.left, rectF6.top, f, f2);
        } else if (i == 3) {
            RectF rectF7 = this.b;
            RectF rectF8 = this.a;
            rectF7.set(f, rectF8.top, rectF8.right, f2);
        } else if (i == 4) {
            this.b.offset(f - this.y, f2 - this.z);
            if (this.b.left <= getLeft() || this.b.top <= getTop() || this.b.right >= getRight() || this.b.bottom >= getBottom()) {
                return;
            }
            this.a.set(this.b);
            n();
            postInvalidate();
            return;
        }
        boolean z = this.b.height() >= ((float) this.C);
        boolean z2 = this.b.width() >= ((float) this.C);
        RectF rectF9 = this.a;
        rectF9.set(z2 ? this.b.left : rectF9.left, z ? this.b.top : rectF9.top, z2 ? this.b.right : rectF9.right, z ? this.b.bottom : rectF9.bottom);
        if (z || z2) {
            n();
            postInvalidate();
        }
    }

    public final void n() {
        this.e = iv1.b(this.a);
        this.f = iv1.a(this.a);
        this.m = null;
        this.s.reset();
        this.s.addCircle(this.a.centerX(), this.a.centerY(), Math.min(this.a.width(), this.a.height()) / 2.0f, Path.Direction.CW);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        e(canvas);
        d(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            this.c = width - paddingLeft;
            this.d = height - paddingTop;
            if (this.H) {
                this.H = false;
                setTargetAspectRatio(this.j);
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a.isEmpty() && this.x != 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if ((motionEvent.getAction() & JfifUtil.MARKER_FIRST_BYTE) == 0) {
                int iF = f(x, y);
                this.A = iF;
                boolean z = iF != -1;
                if (!z) {
                    this.y = -1.0f;
                    this.z = -1.0f;
                } else if (this.y < 0.0f) {
                    this.y = x;
                    this.z = y;
                }
                return z;
            }
            if ((motionEvent.getAction() & JfifUtil.MARKER_FIRST_BYTE) == 2 && motionEvent.getPointerCount() == 1 && this.A != -1) {
                float fMin = Math.min(Math.max(x, getPaddingLeft()), getWidth() - getPaddingRight());
                float fMin2 = Math.min(Math.max(y, getPaddingTop()), getHeight() - getPaddingBottom());
                m(fMin, fMin2);
                this.y = fMin;
                this.z = fMin2;
                return true;
            }
            if ((motionEvent.getAction() & JfifUtil.MARKER_FIRST_BYTE) == 1) {
                this.y = -1.0f;
                this.z = -1.0f;
                this.A = -1;
                dj1 dj1Var = this.F;
                if (dj1Var != null) {
                    dj1Var.b(this.a);
                }
                if (this.E) {
                    l();
                }
            }
        }
        return false;
    }

    public void setCircleDimmedLayer(boolean z) {
        this.q = z;
    }

    public void setCircleStrokeColor(int i) {
        this.t.setColor(i);
    }

    public void setCropFrameColor(int i) {
        this.v.setColor(i);
    }

    public void setCropFrameStrokeWidth(int i) {
        this.v.setStrokeWidth(i);
    }

    public void setCropGridColor(int i) {
        this.u.setColor(i);
    }

    public void setCropGridColumnCount(int i) {
        this.i = i;
        this.m = null;
    }

    public void setCropGridRowCount(int i) {
        this.g = i;
        this.m = null;
    }

    public void setCropGridStrokeWidth(int i) {
        this.u.setStrokeWidth(i);
    }

    public void setDimmedColor(int i) {
        this.r = i;
    }

    public void setDimmedStrokeWidth(int i) {
        this.t.setStrokeWidth(i);
    }

    public void setDragSmoothToCenter(boolean z) {
        this.E = z;
    }

    @Deprecated
    public void setFreestyleCropEnabled(boolean z) {
        this.x = z ? 1 : 0;
    }

    public void setFreestyleCropMode(int i) {
        this.x = i;
        postInvalidate();
    }

    public void setOverlayViewChangeListener(dj1 dj1Var) {
        this.F = dj1Var;
    }

    public void setShowCropFrame(boolean z) {
        this.n = z;
    }

    public void setShowCropGrid(boolean z) {
        this.p = z;
    }

    public void setTargetAspectRatio(float f) {
        this.j = f;
        if (this.c <= 0) {
            this.H = true;
        } else {
            k();
            postInvalidate();
        }
    }

    public OverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OverlayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new RectF();
        this.b = new RectF();
        this.m = null;
        this.s = new Path();
        this.t = new Paint(1);
        this.u = new Paint(1);
        this.v = new Paint(1);
        this.w = new Paint(1);
        this.x = 0;
        this.y = -1.0f;
        this.z = -1.0f;
        this.A = -1;
        this.B = getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_rect_corner_touch_threshold);
        this.C = getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_rect_min_size);
        this.D = getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_rect_corner_touch_area_line_length);
        g();
    }
}
