package com.cofbro.qian.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.cofbro.qian.R;
import com.cofbro.qian.view.LoadingView;
import defpackage.a11;
import defpackage.f11;
import defpackage.n72;
import defpackage.rt0;
import defpackage.u01;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class LoadingView extends View {
    public TypedArray a;
    public float b;
    public float c;
    public float d;
    public final int e;
    public int f;
    public int g;
    public int i;
    public float j;
    public float m;
    public float n;
    public float p;
    public float q;
    public float r;
    public ValueAnimator s;
    public ValueAnimator t;
    public float u;
    public float v;
    public float w;
    public float x;
    public final a11 y;
    public final a11 z;

    public static final class a extends u01 implements Function0 {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Paint invoke() {
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setAntiAlias(true);
            paint.setDither(true);
            return paint;
        }
    }

    public static final class b extends u01 implements Function0 {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Paint invoke() {
            Paint paint = new Paint();
            LoadingView loadingView = LoadingView.this;
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
            paint.setColor(loadingView.i);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setAntiAlias(true);
            paint.setDither(true);
            return paint;
        }
    }

    public LoadingView(Context context) {
        super(context);
        this.e = -16776961;
        this.f = -16776961;
        this.g = -16776961;
        this.i = -16776961;
        this.q = 100.0f;
        this.r = 100.0f;
        this.y = f11.a(a.a);
        this.z = f11.a(new b());
    }

    private final Paint getLeftPointPaint() {
        return (Paint) this.y.getValue();
    }

    private final Paint getRightPointPaint() {
        return (Paint) this.z.getValue();
    }

    public static final void j(LoadingView loadingView, ValueAnimator valueAnimator) {
        rt0.f(loadingView, n72.a("RPCUvpJO\n", "MJj9zbZ+a0E=\n"));
        rt0.f(valueAnimator, n72.a("amw=\n", "AxhFuf1Ijlg=\n"));
        Object animatedValue = valueAnimator.getAnimatedValue();
        rt0.d(animatedValue, n72.a("h+/hhCPuDJ2H9fnIYehNkIjp+ch34k2dhvSghnbhAdOd4/2NI+YCh4Xz48ZF4QKSnQ==\n", "6ZqN6AONbfM=\n"));
        float fFloatValue = ((Float) animatedValue).floatValue();
        loadingView.u = fFloatValue;
        loadingView.c = loadingView.d * fFloatValue;
        loadingView.postInvalidate();
    }

    public static final void l(LoadingView loadingView, ValueAnimator valueAnimator) {
        rt0.f(loadingView, n72.a("2zELeOZw\n", "r1liC8JAkR0=\n"));
        rt0.f(valueAnimator, n72.a("ETU=\n", "eEEqLlwVjQs=\n"));
        Object animatedValue = valueAnimator.getAnimatedValue();
        rt0.d(animatedValue, n72.a("h5a4PKg8SJiHjKBw6joJlYiQoHD8MAmYho35Pv0zRdadmqQ1qDRGgoWKun7OM0aXnQ==\n", "6ePUUIhfKfY=\n"));
        loadingView.x = ((Float) animatedValue).floatValue();
        loadingView.postInvalidate();
    }

    public final void d(Canvas canvas) {
        float f = this.j;
        float height = getHeight() / 2.0f;
        float f2 = this.j;
        float f3 = this.c;
        Paint leftPointPaint = getLeftPointPaint();
        leftPointPaint.setShader(new LinearGradient(f, height, f2 + f3, height + f3, this.f, this.g, Shader.TileMode.MIRROR));
        float f4 = this.j + (this.c / 2.0f);
        this.v = f4;
        if (canvas != null) {
            canvas.drawCircle(f4 + this.x, getHeight() / 2.0f, this.c / 2.0f, leftPointPaint);
        }
    }

    public final void e(Canvas canvas) {
        this.w = this.n - (this.c / 2.0f);
        Paint rightPointPaint = getRightPointPaint();
        if (canvas != null) {
            canvas.drawCircle(this.w - this.x, getHeight() / 2.0f, this.c / 2.0f, rightPointPaint);
        }
    }

    public final void f(AttributeSet attributeSet) {
        this.a = getContext().obtainStyledAttributes(attributeSet, R.styleable.LoadingView);
        g();
        h();
        TypedArray typedArray = this.a;
        if (typedArray != null) {
            typedArray.recycle();
        }
    }

    public final void g() {
        TypedArray typedArray = this.a;
        this.f = typedArray != null ? typedArray.getColor(R.styleable.LoadingView_startColor, this.e) : this.e;
        TypedArray typedArray2 = this.a;
        this.g = typedArray2 != null ? typedArray2.getColor(R.styleable.LoadingView_endColor, this.e) : this.e;
        TypedArray typedArray3 = this.a;
        this.i = typedArray3 != null ? typedArray3.getColor(R.styleable.LoadingView_rightPointColor, this.e) : this.e;
        TypedArray typedArray4 = this.a;
        float dimension = typedArray4 != null ? typedArray4.getDimension(R.styleable.LoadingView_pointSize, 0.0f) : 0.0f;
        this.c = dimension;
        this.d = dimension;
    }

    public final void h() {
    }

    public final void i() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.25f, 0.75f, 1.25f);
        valueAnimatorOfFloat.setDuration(800L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(2);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: c31
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                LoadingView.j(this.a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
        this.s = valueAnimatorOfFloat;
    }

    public final void k() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, (this.n - this.j) - this.c);
        valueAnimatorOfFloat.setDuration(800L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(2);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: b31
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                LoadingView.l(this.a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
        this.t = valueAnimatorOfFloat;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
        ValueAnimator valueAnimator2 = this.t;
        if (valueAnimator2 != null) {
            valueAnimator2.pause();
        }
        this.s = null;
        this.t = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (canvas != null) {
            d(canvas);
            e(canvas);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.q = size - 60.0f;
        this.r = size2 - 60.0f;
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        this.j = (getWidth() / 2.0f) - (this.q / 2.0f);
        float f = this.r;
        float height = (getHeight() / 2.0f) - (f / 2.0f);
        this.m = height;
        this.n = this.j + this.q;
        this.p = height + f;
        float f2 = 2;
        if ((this.c * f2) + 60.0f > getWidth()) {
            float width = (getWidth() - 30.0f) / f2;
            this.c = width;
            this.d = width;
        }
        float width2 = getWidth();
        float f3 = this.c;
        float f4 = width2 - ((30.0f + f3) * f2);
        this.b = f4;
        float f5 = 3;
        if (f4 * f2 > f3 * f5) {
            float f6 = (f5 * f3) / f2;
            this.b = f6;
            float f7 = this.j;
            float f8 = this.q;
            this.j = ((f7 + ((f8 - f6) / f2)) - f3) - (f6 / f2);
            this.n = (this.n - ((f8 - f6) / f2)) + f3 + (f6 / f2);
        }
        i();
        k();
    }

    public LoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = -16776961;
        this.f = -16776961;
        this.g = -16776961;
        this.i = -16776961;
        this.q = 100.0f;
        this.r = 100.0f;
        this.y = f11.a(a.a);
        this.z = f11.a(new b());
        f(attributeSet);
    }

    public LoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = -16776961;
        this.f = -16776961;
        this.g = -16776961;
        this.i = -16776961;
        this.q = 100.0f;
        this.r = 100.0f;
        this.y = f11.a(a.a);
        this.z = f11.a(new b());
        f(attributeSet);
    }
}
