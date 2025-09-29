package com.cofbro.qian.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import com.cofbro.qian.R;
import com.cofbro.qian.view.LineWaveVoiceView;
import defpackage.l8;
import defpackage.n72;
import defpackage.rt0;
import defpackage.vt;

/* loaded from: classes.dex */
public final class LineWaveVoiceView extends View implements Runnable {
    public int a;
    public final long b;
    public double c;
    public double d;
    public float e;
    public int f;
    public float g;
    public int i;
    public int j;
    public int m;
    public float n;
    public l8 p;
    public l8 q;
    public Paint r;
    public Handler s;

    public LineWaveVoiceView(Context context) {
        super(context);
        this.b = 150L;
        this.c = 0.600057082078996d;
        this.d = 127.0d;
        this.f = 3;
        this.m = 20;
        this.n = 30.0f;
        this.p = new l8(3);
        this.q = new l8(3);
    }

    public static final void h(LineWaveVoiceView lineWaveVoiceView, int i, ValueAnimator valueAnimator) {
        rt0.f(lineWaveVoiceView, n72.a("h5XNuAiP\n", "8/2kyyy/L30=\n"));
        rt0.f(valueAnimator, n72.a("k2k=\n", "+h24iY+NR9k=\n"));
        Object animatedValue = valueAnimator.getAnimatedValue();
        rt0.d(animatedValue, n72.a("6BQzpJDwcNPoDivo0vYx3ucSK+jE/DHT6Q9ypsX/fZ3yGC+tkPh+yeoIMeb2/37c8g==\n", "hmFfyLCTEb0=\n"));
        lineWaveVoiceView.q.set(i, Float.valueOf(((Float) animatedValue).floatValue()));
        lineWaveVoiceView.invalidate();
    }

    public final void b(double d) {
        float f;
        n72.a("EV+Q\n", "cjfptEIpU58=\n");
        StringBuilder sb = new StringBuilder();
        sb.append(n72.a("vEJqwjyHi+2xCiM=\n", "0zADpVXpq4k=\n"));
        sb.append(d);
        if (this.a <= 15) {
            double dMax = Math.max(this.c, d);
            this.c = dMax;
            this.d = dMax - 5.00001d;
            n72.a("Ewg4\n", "cGBBvsWJ9WI=\n");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(n72.a("blLmVsk=\n", "AzOebOnoeYg=\n"));
            sb2.append(this.c);
            sb2.append(n72.a("V1jJMfvb\n", "dzWgX8H7ZfI=\n"));
            sb2.append(this.d);
            this.a++;
            return;
        }
        double d2 = this.c;
        if (d >= d2) {
            f = this.e;
        } else {
            double d3 = this.d;
            f = d <= d3 ? 10.0f : (float) ((this.e / (d2 - d3)) * ((d - 0.8d) - d3));
        }
        if (this.p.size() == this.f) {
            this.p.removeLast();
            this.p.addFirst(Float.valueOf(f));
        } else {
            this.p.add(Float.valueOf(f));
        }
        n72.a("QPIJ\n", "I5pwVC85qto=\n");
        StringBuilder sb3 = new StringBuilder();
        sb3.append(n72.a("zsJo\n", "pvhIg3pWRDA=\n"));
        sb3.append(f);
    }

    public final void c(Canvas canvas) {
        Paint paint = this.r;
        if (paint != null) {
            float fD = this.e - d(0);
            float f = this.g;
            float fD2 = this.e + d(0);
            float f2 = this.n;
            canvas.drawRoundRect(0.0f, fD, f, fD2, f2, f2, paint);
            float f3 = this.m + this.g;
            float fD3 = this.e - d(1);
            float f4 = 2;
            float f5 = this.m + (this.g * f4);
            float fD4 = this.e + d(1);
            float f6 = this.n;
            canvas.drawRoundRect(f3, fD3, f5, fD4, f6, f6, paint);
            float f7 = f4 * (this.g + this.m);
            float fD5 = this.e - d(2);
            float f8 = (this.m * 2) + (3 * this.g);
            float fD6 = d(2) + this.e;
            float f9 = this.n;
            canvas.drawRoundRect(f7, fD5, f8, fD6, f9, f9, paint);
        }
    }

    public final float d(int i) {
        Float f = (Float) vt.D(this.q, i);
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public final float e(int i) {
        float fFloatValue;
        synchronized (this.p) {
            Float f = (Float) vt.D(this.p, i);
            fFloatValue = f != null ? f.floatValue() : 0.0f;
        }
        return fFloatValue;
    }

    public final void f(AttributeSet attributeSet) {
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setAntiAlias(true);
        paint.setDither(true);
        this.r = paint;
        l8 l8Var = this.p;
        Float fValueOf = Float.valueOf(0.0f);
        l8Var.add(fValueOf);
        this.p.add(fValueOf);
        this.p.add(fValueOf);
        this.q.add(Float.valueOf(35.0f));
        this.q.add(Float.valueOf(10.0f));
        this.q.add(Float.valueOf(45.0f));
        this.s = new Handler(Looper.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.LineWaveVoiceView);
        rt0.e(typedArrayObtainStyledAttributes, n72.a("4pD3+XjMtVv0nub8UNaSXeSQ9ux00c4Bo9yq\n", "jfKDmBGi5i8=\n"));
        Paint paint2 = this.r;
        if (paint2 != null) {
            paint2.setColor(typedArrayObtainStyledAttributes.getColor(R.styleable.LineWaveVoiceView_barColor, -1));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void g() {
        int i = this.f;
        for (final int i2 = 0; i2 < i; i2++) {
            float fD = d(i2);
            float fE = e(i2);
            n72.a("VnM3\n", "NRtOrUJMbDA=\n");
            StringBuilder sb = new StringBuilder();
            sb.append(n72.a("zx0i80ug2RfPSWY=\n", "qnNG0z3BtWI=\n"));
            sb.append(fE);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fD, fE);
            valueAnimatorOfFloat.setDuration(this.b);
            valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: w11
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    LineWaveVoiceView.h(this.a, i2, valueAnimator);
                }
            });
            valueAnimatorOfFloat.start();
        }
    }

    public final void i() {
        Handler handler = this.s;
        if (handler != null) {
            handler.postDelayed(this, this.b);
        }
    }

    public final void j() {
        Handler handler = this.s;
        if (handler != null) {
            handler.removeCallbacks(this);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j();
        this.s = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (canvas != null) {
            c(canvas);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        this.i = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.j = size;
        int i3 = this.i;
        this.g = (i3 - (this.m * 2)) / this.f;
        this.e = size / 2.0f;
        setMeasuredDimension(i3, size);
    }

    @Override // java.lang.Runnable
    public void run() {
        g();
        i();
    }

    public LineWaveVoiceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 150L;
        this.c = 0.600057082078996d;
        this.d = 127.0d;
        this.f = 3;
        this.m = 20;
        this.n = 30.0f;
        this.p = new l8(3);
        this.q = new l8(3);
        f(attributeSet);
    }

    public LineWaveVoiceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = 150L;
        this.c = 0.600057082078996d;
        this.d = 127.0d;
        this.f = 3;
        this.m = 20;
        this.n = 30.0f;
        this.p = new l8(3);
        this.q = new l8(3);
        f(attributeSet);
    }
}
