package com.scwang.smart.refresh.header;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import cn.leancloud.websocket.OKWebSocketClient;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.views.text.ReactBaseTextShadowNode;
import com.scwang.smart.refresh.header.radar.R$styleable;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import defpackage.bw1;
import defpackage.dw1;
import defpackage.ew1;
import defpackage.h52;
import defpackage.z52;

/* loaded from: classes2.dex */
public class BezierRadarHeader extends SimpleComponent implements bw1 {
    public float A;
    public Animator B;
    public RectF C;
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean i;
    public boolean j;
    public Path m;
    public Paint n;
    public int p;
    public int q;
    public int r;
    public int s;
    public float t;
    public float u;
    public float v;
    public float w;
    public int x;
    public float y;
    public float z;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ew1.values().length];
            a = iArr;
            try {
                iArr[ew1.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ew1.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        public byte a;

        public b(byte b) {
            this.a = b;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            byte b = this.a;
            if (b == 0) {
                BezierRadarHeader.this.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (1 == b) {
                BezierRadarHeader bezierRadarHeader = BezierRadarHeader.this;
                if (bezierRadarHeader.i) {
                    valueAnimator.cancel();
                    return;
                }
                bezierRadarHeader.q = ((Integer) valueAnimator.getAnimatedValue()).intValue() / 2;
            } else if (2 == b) {
                BezierRadarHeader.this.t = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (3 == b) {
                BezierRadarHeader.this.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (4 == b) {
                BezierRadarHeader.this.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            }
            BezierRadarHeader.this.invalidate();
        }
    }

    public BezierRadarHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.xv1
    public void b(float f, int i, int i2) {
        this.r = i;
        invalidate();
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.xv1
    public boolean d() {
        return this.j;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = isInEditMode() ? getHeight() : this.s;
        m(canvas, width);
        j(canvas, width, height);
        k(canvas, width, height);
        l(canvas, width, height);
        super.dispatchDraw(canvas);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.xv1
    public int e(dw1 dw1Var, boolean z) {
        Animator animator = this.B;
        if (animator != null) {
            animator.removeAllListeners();
            this.B.end();
            this.B = null;
        }
        int width = getWidth();
        int i = this.s;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.y, (float) Math.sqrt((width * width) + (i * i)));
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.addUpdateListener(new b((byte) 3));
        valueAnimatorOfFloat.start();
        return 400;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.xv1
    public void f(dw1 dw1Var, int i, int i2) {
        this.p = i - 1;
        this.i = false;
        h52 h52Var = new h52(h52.c);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setInterpolator(h52Var);
        valueAnimatorOfFloat.addUpdateListener(new b((byte) 2));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(h52Var);
        valueAnimatorOfFloat2.addUpdateListener(new b((byte) 0));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 360);
        valueAnimatorOfInt.setDuration(720L);
        valueAnimatorOfInt.setRepeatCount(-1);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new b((byte) 4));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfInt);
        animatorSet.start();
        int i3 = this.q;
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(i3, 0, -((int) (i3 * 0.8f)), 0, -((int) (i3 * 0.4f)), 0);
        valueAnimatorOfInt2.addUpdateListener(new b((byte) 1));
        valueAnimatorOfInt2.setInterpolator(new h52(h52.c));
        valueAnimatorOfInt2.setDuration(800L);
        valueAnimatorOfInt2.start();
        this.B = animatorSet;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.xv1
    public void g(boolean z, float f, int i, int i2, int i3) {
        this.s = i;
        if (z || this.i) {
            this.i = true;
            this.p = Math.min(i2, i);
            this.q = (int) (Math.max(0, i - i2) * 1.9f);
            this.u = f;
            invalidate();
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.th1
    public void i(dw1 dw1Var, ew1 ew1Var, ew1 ew1Var2) {
        int i = a.a[ew1Var2.ordinal()];
        if (i == 1 || i == 2) {
            this.t = 1.0f;
            this.A = 0.0f;
            this.w = 0.0f;
        }
    }

    public void j(Canvas canvas, int i, int i2) {
        if (this.t > 0.0f) {
            this.n.setColor(this.d);
            float fI = h52.i(i2);
            float f = i;
            float f2 = 7.0f;
            float f3 = (f * 1.0f) / 7.0f;
            float f4 = this.u;
            float f5 = (f3 * f4) - (f4 > 1.0f ? ((f4 - 1.0f) * f3) / f4 : 0.0f);
            float f6 = i2;
            float f7 = f6 - (f4 > 1.0f ? (((f4 - 1.0f) * f6) / 2.0f) / f4 : 0.0f);
            int i3 = 0;
            while (i3 < 7) {
                this.n.setAlpha((int) (this.t * (1.0f - ((Math.abs(r7) / f2) * 2.0f)) * 255.0f * (1.0d - (1.0d / Math.pow((fI / 800.0d) + 1.0d, 15.0d)))));
                float f8 = this.v * (1.0f - (1.0f / ((fI / 10.0f) + 1.0f)));
                canvas.drawCircle(((f / 2.0f) - (f8 / 2.0f)) + (f5 * ((i3 + 1.0f) - 4.0f)), f7 / 2.0f, f8, this.n);
                i3++;
                f2 = 7.0f;
            }
            this.n.setAlpha(JfifUtil.MARKER_FIRST_BYTE);
        }
    }

    public void k(Canvas canvas, int i, int i2) {
        if (this.B != null || isInEditMode()) {
            float f = this.y;
            float f2 = this.A;
            float f3 = f * f2;
            float f4 = this.z * f2;
            this.n.setColor(this.d);
            Paint paint = this.n;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            float f5 = i / 2.0f;
            float f6 = i2 / 2.0f;
            canvas.drawCircle(f5, f6, f3, this.n);
            Paint paint2 = this.n;
            Paint.Style style2 = Paint.Style.STROKE;
            paint2.setStyle(style2);
            float f7 = f3 + f4;
            canvas.drawCircle(f5, f6, f7, this.n);
            this.n.setColor((this.e & 16777215) | ReactBaseTextShadowNode.DEFAULT_TEXT_SHADOW_COLOR);
            this.n.setStyle(style);
            this.C.set(f5 - f3, f6 - f3, f5 + f3, f3 + f6);
            canvas.drawArc(this.C, 270.0f, this.x, true, this.n);
            this.n.setStyle(style2);
            this.C.set(f5 - f7, f6 - f7, f5 + f7, f6 + f7);
            canvas.drawArc(this.C, 270.0f, this.x, false, this.n);
            this.n.setStyle(style);
        }
    }

    public void l(Canvas canvas, int i, int i2) {
        if (this.w > 0.0f) {
            this.n.setColor(this.d);
            canvas.drawCircle(i / 2.0f, i2 / 2.0f, this.w, this.n);
        }
    }

    public void m(Canvas canvas, int i) {
        this.m.reset();
        this.m.lineTo(0.0f, this.p);
        Path path = this.m;
        int i2 = this.r;
        float f = i2 >= 0 ? i2 : i / 2.0f;
        float f2 = i;
        path.quadTo(f, this.q + r3, f2, this.p);
        this.m.lineTo(f2, 0.0f);
        this.n.setColor(this.e);
        canvas.drawPath(this.m, this.n);
    }

    public BezierRadarHeader n(int i) {
        this.d = i;
        this.g = true;
        return this;
    }

    public BezierRadarHeader o(int i) {
        this.e = i;
        this.f = true;
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.B;
        if (animator != null) {
            animator.removeAllListeners();
            this.B.end();
            this.B = null;
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.xv1
    @Deprecated
    public void setPrimaryColors(int... iArr) {
        if (iArr.length > 0 && !this.f) {
            o(iArr[0]);
            this.f = false;
        }
        if (iArr.length <= 1 || this.g) {
            return;
        }
        n(iArr[1]);
        this.g = false;
    }

    public BezierRadarHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.j = false;
        this.r = -1;
        this.s = 0;
        this.x = 0;
        this.C = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.b = z52.f;
        this.m = new Path();
        Paint paint = new Paint();
        this.n = paint;
        paint.setAntiAlias(true);
        this.v = h52.c(7.0f);
        this.y = h52.c(20.0f);
        this.z = h52.c(7.0f);
        this.n.setStrokeWidth(h52.c(3.0f));
        setMinimumHeight(h52.c(100.0f));
        if (isInEditMode()) {
            this.p = OKWebSocketClient.CODE.NORMAL_CLOSE;
            this.A = 1.0f;
            this.x = RotationOptions.ROTATE_270;
        } else {
            this.A = 0.0f;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BezierRadarHeader);
        this.j = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BezierRadarHeader_srlEnableHorizontalDrag, this.j);
        n(typedArrayObtainStyledAttributes.getColor(R$styleable.BezierRadarHeader_srlAccentColor, -1));
        o(typedArrayObtainStyledAttributes.getColor(R$styleable.BezierRadarHeader_srlPrimaryColor, -14540254));
        this.g = typedArrayObtainStyledAttributes.hasValue(R$styleable.BezierRadarHeader_srlAccentColor);
        this.f = typedArrayObtainStyledAttributes.hasValue(R$styleable.BezierRadarHeader_srlPrimaryColor);
        typedArrayObtainStyledAttributes.recycle();
    }
}
