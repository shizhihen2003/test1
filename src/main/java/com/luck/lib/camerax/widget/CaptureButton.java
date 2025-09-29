package com.luck.lib.camerax.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.CountDownTimer;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import defpackage.fp;
import defpackage.k42;
import defpackage.lk1;
import defpackage.m50;
import defpackage.qk1;
import defpackage.qn0;

/* loaded from: classes2.dex */
public class CaptureButton extends View {
    public boolean A;
    public final Activity B;
    public int a;
    public int b;
    public int c;
    public float d;
    public Paint e;
    public float f;
    public int g;
    public int i;
    public float j;
    public float m;
    public float n;
    public float p;
    public float q;
    public int r;
    public float s;
    public int t;
    public int u;
    public int v;
    public RectF w;
    public c x;
    public fp y;
    public d z;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            if (CaptureButton.this.y != null) {
                CaptureButton.this.y.f();
            }
            CaptureButton.this.a = 5;
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (m50.a()) {
                return;
            }
            if (CaptureButton.this.a != 3) {
                CaptureButton.this.a = 1;
                return;
            }
            if (CaptureButton.this.y != null) {
                CaptureButton.this.y.d();
            }
            CaptureButton.this.a = 4;
            CaptureButton.this.z.start();
        }
    }

    public class c implements Runnable {

        public class a implements qk1 {
            public a() {
            }

            @Override // defpackage.qk1
            public void a() {
                CaptureButton captureButton = CaptureButton.this;
                captureButton.postDelayed(captureButton.x, 500L);
                CaptureButton.this.getCustomCameraView();
            }

            @Override // defpackage.qk1
            public void b() {
                k42.a(CaptureButton.this.B, 1103);
            }
        }

        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CaptureButton.this.a = 3;
            if (lk1.a(CaptureButton.this.getContext(), new String[]{"android.permission.RECORD_AUDIO"})) {
                CaptureButton captureButton = CaptureButton.this;
                captureButton.B(captureButton.p, CaptureButton.this.p + CaptureButton.this.g, CaptureButton.this.q, CaptureButton.this.q - CaptureButton.this.i);
            } else {
                CaptureButton.this.w();
                CaptureButton.this.s();
                lk1.b().e(CaptureButton.this.B, new String[]{"android.permission.RECORD_AUDIO"}, new a());
            }
        }

        public /* synthetic */ c(CaptureButton captureButton, a aVar) {
            this();
        }
    }

    public class d extends CountDownTimer {
        public d(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            CaptureButton.this.x();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            CaptureButton.this.C(j);
        }
    }

    public CaptureButton(Context context) {
        super(context);
        this.c = -300503530;
        this.A = true;
        this.B = (Activity) context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ViewGroup getCustomCameraView() {
        ComponentCallbacks2 componentCallbacks2 = this.B;
        if (componentCallbacks2 instanceof qn0) {
            return ((qn0) componentCallbacks2).g();
        }
        return null;
    }

    public final void A(float f) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, 0.75f * f, f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ap
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.a.t(valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new a());
        valueAnimatorOfFloat.setDuration(50L);
        valueAnimatorOfFloat.start();
    }

    public final void B(float f, float f2, float f3, float f4) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f3, f4);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: yo
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.a.u(valueAnimator);
            }
        });
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zo
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.a.v(valueAnimator);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new b());
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(100L);
        animatorSet.start();
    }

    public final void C(long j) {
        int i = this.t;
        this.v = (int) (i - j);
        this.s = 360.0f - ((j / i) * 360.0f);
        invalidate();
        fp fpVar = this.y;
        if (fpVar != null) {
            fpVar.a(j);
        }
    }

    public int getButtonFeatures() {
        return this.b;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.e.setStyle(Paint.Style.FILL);
        this.e.setColor(-287515428);
        canvas.drawCircle(this.j, this.m, this.p, this.e);
        this.e.setColor(-1);
        canvas.drawCircle(this.j, this.m, this.q, this.e);
        if (this.a == 4) {
            this.e.setColor(this.c);
            this.e.setStyle(Paint.Style.STROKE);
            this.e.setStrokeWidth(this.f);
            canvas.drawArc(this.w, -90.0f, this.s, false, this.e);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.r;
        int i4 = this.g;
        setMeasuredDimension((i4 * 2) + i3, i3 + (i4 * 2));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        fp fpVar;
        int i;
        if (this.A) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1) {
                    s();
                } else if (action == 2 && (fpVar = this.y) != null && this.a == 4 && ((i = this.b) == 2 || i == 0)) {
                    fpVar.b(this.d - motionEvent.getY());
                }
            } else if (motionEvent.getPointerCount() <= 1 && this.a == 1) {
                this.d = motionEvent.getY();
                this.a = 2;
                if (this.b != 1) {
                    postDelayed(this.x, 500L);
                }
            }
        }
        return true;
    }

    public final void s() {
        int i;
        removeCallbacks(this.x);
        int i2 = this.a;
        if (i2 != 2) {
            if ((i2 == 3 || i2 == 4) && lk1.a(getContext(), new String[]{"android.permission.RECORD_AUDIO"})) {
                this.z.cancel();
                x();
            }
        } else if (this.y == null || !((i = this.b) == 1 || i == 0)) {
            this.a = 1;
        } else {
            A(this.q);
        }
        this.a = 1;
    }

    public void setButtonCaptureEnabled(boolean z) {
        this.A = z;
    }

    public void setButtonFeatures(int i) {
        this.b = i;
    }

    public void setCaptureListener(fp fpVar) {
        this.y = fpVar;
    }

    public void setMaxDuration(int i) {
        this.t = i;
        this.z = new d(this.t, r0 / 360);
    }

    public void setMinDuration(int i) {
        this.u = i;
    }

    public void setProgressColor(int i) {
        this.c = i;
    }

    public final /* synthetic */ void t(ValueAnimator valueAnimator) {
        this.q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate();
    }

    public final /* synthetic */ void u(ValueAnimator valueAnimator) {
        this.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate();
    }

    public final /* synthetic */ void v(ValueAnimator valueAnimator) {
        this.q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate();
    }

    public final void w() {
    }

    public void x() {
        fp fpVar = this.y;
        if (fpVar != null) {
            int i = this.v;
            if (i < this.u) {
                fpVar.c(i);
            } else {
                fpVar.e(i);
            }
        }
        y();
    }

    public final void y() {
        this.a = 5;
        this.s = 0.0f;
        invalidate();
        float f = this.p;
        float f2 = this.n;
        B(f, f2, this.q, 0.75f * f2);
    }

    public void z() {
        this.a = 1;
    }

    public CaptureButton(Context context, int i) {
        super(context);
        this.c = -300503530;
        this.A = true;
        this.B = (Activity) context;
        this.r = i;
        float f = i / 2.0f;
        this.n = f;
        this.p = f;
        this.q = f * 0.75f;
        this.f = i / 15;
        int i2 = i / 8;
        this.g = i2;
        this.i = i2;
        Paint paint = new Paint();
        this.e = paint;
        paint.setAntiAlias(true);
        this.s = 0.0f;
        this.x = new c(this, null);
        this.a = 1;
        this.b = 0;
        this.t = 60500;
        this.u = 1500;
        int i3 = this.r;
        int i4 = this.g;
        this.j = ((i4 * 2) + i3) / 2;
        this.m = (i3 + (i4 * 2)) / 2;
        float f2 = this.j;
        float f3 = this.n;
        int i5 = this.g;
        float f4 = this.f;
        float f5 = this.m;
        this.w = new RectF(f2 - ((i5 + f3) - (f4 / 2.0f)), f5 - ((i5 + f3) - (f4 / 2.0f)), f2 + ((i5 + f3) - (f4 / 2.0f)), f5 + ((f3 + i5) - (f4 / 2.0f)));
        this.z = new d(this.t, r15 / 360);
    }
}
