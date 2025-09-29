package com.cofbro.qian.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import com.cofbro.qian.R;
import com.cofbro.qian.view.InputView;
import com.facebook.imageutils.JfifUtil;
import defpackage.fw1;
import defpackage.n72;
import defpackage.rt0;
import defpackage.yw;

/* loaded from: classes.dex */
public final class InputView extends View {
    public final Paint A;
    public final Paint B;
    public boolean a;
    public RectF b;
    public TypedArray c;
    public Bitmap d;
    public boolean e;
    public boolean f;
    public String g;
    public String i;
    public Animator j;
    public int m;
    public float n;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public String w;
    public final Paint x;
    public final Paint y;
    public final Paint z;

    public final class a extends BaseInputConnection {
        public final /* synthetic */ InputView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InputView inputView, View view, boolean z) {
            super(view, z);
            rt0.f(view, n72.a("JdlFwASo3LA0zw==\n", "Ubg3p2Hcitk=\n"));
            this.a = inputView;
        }

        @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
        public boolean commitText(CharSequence charSequence, int i) {
            super.commitText(charSequence, i);
            String strB = new fw1(n72.a("4V4=\n", "vS1jlURd9hU=\n")).b(getEditable().toString(), "");
            if (strB.length() < 23) {
                this.a.g = strB;
            }
            this.a.invalidate();
            return true;
        }

        @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
        public boolean deleteSurroundingText(int i, int i2) {
            if (this.a.g.length() > 0) {
                InputView inputView = this.a;
                String strSubstring = inputView.g.substring(0, this.a.g.length() - 1);
                rt0.e(strSubstring, n72.a("jmmfjmKptJOaNNPTOPI=\n", "/Rz9/Rbb3f0=\n"));
                inputView.g = strSubstring;
            }
            return super.deleteSurroundingText(i, i2);
        }

        @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
        public boolean sendKeyEvent(KeyEvent keyEvent) {
            if (keyEvent != null && keyEvent.getAction() == 0) {
                if (keyEvent.getKeyCode() != 67) {
                    commitText(String.valueOf((char) keyEvent.getUnicodeChar()), 1);
                } else if (this.a.g.length() > 0) {
                    deleteSurroundingText(1, 0);
                }
            }
            this.a.postInvalidate();
            return super.sendKeyEvent(keyEvent);
        }

        @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
        public boolean setComposingText(CharSequence charSequence, int i) {
            super.setComposingText(charSequence, i);
            this.a.g = new fw1(n72.a("FqU=\n", "Stbi+VsggZ0=\n")).b(getEditable().toString(), "");
            this.a.invalidate();
            return true;
        }
    }

    public InputView(Context context) {
        super(context);
        this.g = "";
        this.i = "";
        this.m = JfifUtil.MARKER_FIRST_BYTE;
        this.u = 800.0f;
        this.v = 130.0f;
        this.w = "";
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(Color.parseColor(n72.a("FXNmNxNUsQ==\n", "NhcAUnYy19o=\n")));
        paint.setStrokeWidth(5.0f);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setAntiAlias(true);
        paint.setDither(true);
        this.x = paint;
        Paint paint2 = new Paint();
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        paint2.setStyle(style);
        paint2.setColor(Color.parseColor(n72.a("Udgr0RT/1g==\n", "crtIsnectbw=\n")));
        paint2.setTextSize(40.0f);
        paint2.setStrokeJoin(join);
        paint2.setStrokeCap(cap);
        paint2.setAntiAlias(true);
        paint2.setDither(true);
        this.y = paint2;
        Paint paint3 = new Paint();
        paint3.setStyle(style);
        paint3.setStrokeJoin(join);
        paint3.setStrokeCap(cap);
        paint3.setAntiAlias(true);
        paint3.setDither(true);
        this.z = paint3;
        Paint paint4 = new Paint();
        paint4.setStyle(style);
        paint4.setStrokeWidth(5.0f);
        paint4.setStrokeJoin(join);
        paint4.setStrokeCap(cap);
        paint4.setAntiAlias(true);
        paint4.setDither(true);
        this.A = paint4;
        Paint paint5 = new Paint();
        paint5.setStyle(style);
        paint5.setColor(-16777216);
        paint5.setTextSize(40.0f);
        paint5.setStrokeJoin(join);
        paint5.setStrokeCap(cap);
        paint5.setAntiAlias(true);
        paint5.setDither(true);
        this.B = paint5;
    }

    public static final void p(InputView inputView, ValueAnimator valueAnimator) {
        rt0.f(inputView, n72.a("JFRHqQOI\n", "UDwu2ie4M5Y=\n"));
        rt0.f(valueAnimator, n72.a("MEg=\n", "WTzWDbBDppI=\n"));
        Object animatedValue = valueAnimator.getAnimatedValue();
        rt0.d(animatedValue, n72.a("L48uCcgdkCYvlTZFihvRKyCJNkWcEdEmLpRvC50SnWg1gzIAyBWePC2TLEuuEp4pNQ==\n", "QfpCZeh+8Ug=\n"));
        inputView.p = ((Float) animatedValue).floatValue();
        inputView.invalidate();
    }

    public static final void q(InputView inputView, ValueAnimator valueAnimator) {
        rt0.f(inputView, n72.a("jB4F9pb9\n", "+HZshbLNQcQ=\n"));
        rt0.f(valueAnimator, n72.a("ZeY=\n", "DJKNZqGnQF8=\n"));
        Object animatedValue = valueAnimator.getAnimatedValue();
        rt0.d(animatedValue, n72.a("lvkNd8o+CwyW4xU7iDhKAZn/FTueMkoMl+JMdZ8xBkKM9RF+yjYFFpTlDzWsMQUDjA==\n", "+IxhG+pdamI=\n"));
        inputView.n = ((Float) animatedValue).floatValue();
        inputView.invalidate();
    }

    public static final void v(InputView inputView, ValueAnimator valueAnimator) {
        rt0.f(inputView, n72.a("ngtvVQrC\n", "6mMGJi7ytdE=\n"));
        rt0.f(valueAnimator, n72.a("sr0=\n", "28l2Snb5QMU=\n"));
        Object animatedValue = valueAnimator.getAnimatedValue();
        rt0.d(animatedValue, n72.a("cnwMWeg1LRNyZhQVqjNsHn16FBW8OWwTc2dNW706IF1ocBBQ6D0jCXBgDhuBODg=\n", "HAlgNchWTH0=\n"));
        int iIntValue = ((Integer) animatedValue).intValue();
        inputView.m = iIntValue;
        inputView.A.setColor(Color.argb(iIntValue, 87, 209, 118));
        inputView.invalidate();
    }

    public final Bitmap f(int i) {
        Drawable drawableD = yw.d(getContext(), i);
        rt0.c(drawableD);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawableD.getIntrinsicWidth(), drawableD.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        rt0.e(bitmapCreateBitmap, n72.a("DG18wpih4bsbcnjTxLPKtht3NYOEocq1B2s1g4+rzbQGeDA=\n", "bx8Zo+zEo9I=\n"));
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawableD.setBounds(new Rect(0, 0, drawableD.getIntrinsicWidth(), drawableD.getIntrinsicHeight()));
        drawableD.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final void g(Canvas canvas) {
        Bitmap bitmap = this.d;
        if (bitmap == null || !this.f) {
            return;
        }
        float f = this.s;
        rt0.c(bitmap);
        float width = (f - bitmap.getWidth()) - 25.0f;
        float f2 = this.r;
        float f3 = this.t - f2;
        rt0.c(this.d);
        float height = f2 + ((f3 - r3.getHeight()) / 2.0f);
        rt0.c(this.d);
        rt0.c(this.d);
        this.b = new RectF(width - 8.0f, height - 8.0f, r6.getWidth() + width + 8.0f, r7.getHeight() + height + 8.0f);
        Bitmap bitmap2 = this.d;
        rt0.c(bitmap2);
        canvas.drawBitmap(bitmap2, width, height, this.B);
    }

    public final String getTextString() {
        return this.g;
    }

    public final void h(Canvas canvas) {
        canvas.drawRoundRect(this.q, this.r, this.s, this.t, 30.0f, 30.0f, this.x);
    }

    public final void i(Canvas canvas) {
        float fWidth = this.q + 10.0f;
        float f = this.r;
        float f2 = f + (((this.t - f) - 45.0f) / 2.0f);
        float f3 = f2 + 45.0f;
        if (this.i.length() > 0) {
            Rect rect = new Rect();
            Paint paint = this.B;
            String str = this.i;
            paint.getTextBounds(str, 0, str.length(), rect);
            fWidth += rect.width();
        }
        float f4 = fWidth + 30.0f;
        canvas.drawLine(f4, f2, f4, f3, this.A);
    }

    public final void j(Canvas canvas, String str) {
        this.y.setColor(this.g.length() > 0 ? Color.parseColor(n72.a("VqA3Vq25ww==\n", "dZMDNZqM+gM=\n")) : Color.parseColor(n72.a("Sxxt5iY5jg==\n", "aH8OhUVa7YU=\n")));
        canvas.drawText(str, 0, str.length(), this.q + 30.0f + this.p, m(this.y) - this.n, this.y);
    }

    public final void k(Canvas canvas) {
        String str = this.g;
        this.i = str;
        if (this.e) {
            this.i = "";
            for (int i = 0; i < str.length(); i++) {
                str.charAt(i);
                this.i += '*';
            }
        }
        String str2 = this.i;
        canvas.drawText(str2, 0, str2.length(), this.q + 30.0f, m(this.B), this.B);
    }

    public final void l(Canvas canvas) {
        Rect rect = new Rect();
        Paint paint = this.y;
        String str = this.w;
        paint.getTextBounds(str, 0, str.length(), rect);
        float f = ((this.q + 30.0f) - 10.0f) + this.p;
        float f2 = this.r;
        float fHeight = ((f2 + ((this.t - f2) / 2.0f)) - (rect.height() / 2.0f)) - this.n;
        canvas.drawRect(f, fHeight, rect.width() + f + 20.0f, fHeight + rect.height(), this.z);
    }

    public final float m(Paint paint) {
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f = fontMetrics.bottom;
        return ((getHeight() / 2.0f) + ((Math.abs(fontMetrics.top) + f) / 2.0f)) - f;
    }

    public final void n() {
        Object systemService = getContext().getSystemService(n72.a("BbArRUaGvjYYtjRU\n", "bN5bMDLZ01M=\n"));
        rt0.d(systemService, n72.a("yMtGhmaB+VvI0V7KJIe4VsfNXsoyjbhbydAHhDOO9BXSx1qPZoP2UdTRQ45olPFQ0ZBDhDaX7FjD\nykKFIszRW9bLXqcjlvBawvNLhCeF/Uc=\n", "pr4q6kbimDU=\n"));
        ((InputMethodManager) systemService).hideSoftInputFromWindow(getWindowToken(), 0);
    }

    public final void o(float f, float f2, float f3, float f4) {
        if (getTextString().length() > 0) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setRepeatCount(0);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zs0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                InputView.q(this.a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f3, f4);
        valueAnimatorOfFloat2.setDuration(200L);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.setRepeatCount(0);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: at0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                InputView.p(this.a, valueAnimator);
            }
        });
        valueAnimatorOfFloat2.start();
    }

    @Override // android.view.View
    public boolean onCheckIsTextEditor() {
        return true;
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        rt0.f(editorInfo, n72.a("N9dTCFIGZnk=\n", "WKInSSZyFAo=\n"));
        editorInfo.imeOptions = 268435456;
        editorInfo.inputType = 0;
        return new a(this, this, true);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        rt0.c(canvas);
        h(canvas);
        l(canvas);
        j(canvas, this.w);
        i(canvas);
        k(canvas);
        g(canvas);
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z) {
            t();
            this.x.setColor(Color.parseColor(n72.a("00XHKL1OJQ==\n", "8Hb2H40oQ+w=\n")));
            o(0.0f, (this.t - this.r) / 2.0f, 0.0f, 20.0f);
            u();
            return;
        }
        n();
        this.x.setColor(Color.parseColor(n72.a("PB3U1DNVUw==\n", "H3mysVYzNQ8=\n")));
        o((this.t - this.r) / 2.0f, 0.0f, 20.0f, 0.0f);
        w();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        float f = 50;
        this.u = size - f;
        this.v = size2 - f;
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        this.q = (getWidth() / 2.0f) - (this.u / 2.0f);
        float f = this.v;
        float height = (getHeight() / 2.0f) - (f / 2.0f);
        this.r = height;
        this.s = this.q + this.u;
        this.t = height + f;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f) {
            if (s(this)) {
                t();
            }
            requestFocus();
            return true;
        }
        RectF rectF = null;
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            RectF rectF2 = this.b;
            if (rectF2 == null) {
                rt0.v(n72.a("9GvVwBA3ByD1dg==\n", "lgKhrXFHVUU=\n"));
            } else {
                rectF = rectF2;
            }
            if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                this.d = f(R.drawable.ic_eye_open);
                this.a = true;
                this.e = false;
            } else if (s(this)) {
                t();
            } else {
                requestFocus();
            }
        } else if (numValueOf != null && numValueOf.intValue() == 1) {
            RectF rectF3 = this.b;
            if (rectF3 == null) {
                rt0.v(n72.a("O1sh/U9KIDM6Rg==\n", "WTJVkC46clY=\n"));
            } else {
                rectF = rectF3;
            }
            if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                this.d = f(R.drawable.ic_eye_close);
                this.e = true;
                this.a = false;
            }
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            RectF rectF4 = this.b;
            if (rectF4 == null) {
                rt0.v(n72.a("g3c/tvbRlZKCag==\n", "4R5L25ehx/c=\n"));
            } else {
                rectF = rectF4;
            }
            if (!rectF.contains(motionEvent.getX(), motionEvent.getY()) && this.a) {
                this.d = f(R.drawable.ic_eye_close);
                this.e = true;
            }
        }
        postInvalidate();
        return true;
    }

    public final void r(AttributeSet attributeSet) {
        setFocusable(true);
        setFocusableInTouchMode(true);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.InputView);
        rt0.e(typedArrayObtainStyledAttributes, n72.a("5CZezJekUAXyKE/Jv753A+ImX9mbuStfpWoD\n", "i0Qqrf7KA3E=\n"));
        this.c = typedArrayObtainStyledAttributes;
        Paint paint = this.A;
        TypedArray typedArray = null;
        if (typedArrayObtainStyledAttributes == null) {
            rt0.v(n72.a("NdAjZqSmTXcg0A==\n", "QalTA8DnPwU=\n"));
            typedArrayObtainStyledAttributes = null;
        }
        paint.setColor(typedArrayObtainStyledAttributes.getColor(R.styleable.InputView_cursorColor, Color.parseColor(n72.a("E4ntHxgRlr0G\n", "MLndKi9Vp4o=\n"))));
        Paint paint2 = this.z;
        TypedArray typedArray2 = this.c;
        if (typedArray2 == null) {
            rt0.v(n72.a("1aMNCYRYoP3Aow==\n", "odp9bOAZ0o8=\n"));
            typedArray2 = null;
        }
        paint2.setColor(typedArray2.getColor(R.styleable.InputView_hintBackground, Color.parseColor(n72.a("2ihenwAzKg==\n", "+U44+WZVTFU=\n"))));
        TypedArray typedArray3 = this.c;
        if (typedArray3 == null) {
            rt0.v(n72.a("9zmm+IV7lUDiOQ==\n", "g0DWneE65zI=\n"));
            typedArray3 = null;
        }
        this.w = String.valueOf(typedArray3.getString(R.styleable.InputView_hint));
        TypedArray typedArray4 = this.c;
        if (typedArray4 == null) {
            rt0.v(n72.a("ll40Grjc+3SDXg==\n", "4idEf9ydiQY=\n"));
            typedArray4 = null;
        }
        float dimension = typedArray4.getDimension(R.styleable.InputView_textSize, 40.0f);
        this.y.setTextSize(dimension);
        this.B.setTextSize(dimension);
        TypedArray typedArray5 = this.c;
        if (typedArray5 == null) {
            rt0.v(n72.a("b1oWCJ3MQO16Wg==\n", "GyNmbfmNMp8=\n"));
        } else {
            typedArray = typedArray5;
        }
        if (rt0.a(typedArray.getString(R.styleable.InputView_type), n72.a("Ym0CDfChLFg=\n", "EgxxfofOXjw=\n"))) {
            this.e = true;
        }
        this.f = this.e;
        this.d = f(R.drawable.ic_eye_close);
    }

    public final boolean s(View view) {
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        return rect.height() >= Resources.getSystem().getDisplayMetrics().heightPixels;
    }

    public final void t() {
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        Object systemService = getContext().getSystemService(n72.a("dzQUVZZnIDFqMgtE\n", "HlpkIOI4TVQ=\n"));
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager == null) {
            return;
        }
        inputMethodManager.showSoftInput(this, 2);
    }

    public final void u() {
        if (this.j == null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(JfifUtil.MARKER_FIRST_BYTE, 0);
            valueAnimatorOfInt.setDuration(1000L);
            valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
            valueAnimatorOfInt.setRepeatCount(-1);
            valueAnimatorOfInt.setRepeatMode(1);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: bt0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    InputView.v(this.a, valueAnimator);
                }
            });
            this.j = valueAnimatorOfInt;
        }
        Animator animator = this.j;
        rt0.c(animator);
        animator.start();
    }

    public final void w() {
        Animator animator = this.j;
        if (animator != null) {
            rt0.c(animator);
            animator.cancel();
            this.j = null;
            this.A.setColor(Color.argb(0, 87, 209, 118));
        }
    }

    public InputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = "";
        this.i = "";
        this.m = JfifUtil.MARKER_FIRST_BYTE;
        this.u = 800.0f;
        this.v = 130.0f;
        this.w = "";
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(Color.parseColor(n72.a("UD+EcbDjTQ==\n", "c1viFNWFK4Y=\n")));
        paint.setStrokeWidth(5.0f);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setAntiAlias(true);
        paint.setDither(true);
        this.x = paint;
        Paint paint2 = new Paint();
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        paint2.setStyle(style);
        paint2.setColor(Color.parseColor(n72.a("pAi2alJN2g==\n", "h2vVCTEuuYw=\n")));
        paint2.setTextSize(40.0f);
        paint2.setStrokeJoin(join);
        paint2.setStrokeCap(cap);
        paint2.setAntiAlias(true);
        paint2.setDither(true);
        this.y = paint2;
        Paint paint3 = new Paint();
        paint3.setStyle(style);
        paint3.setStrokeJoin(join);
        paint3.setStrokeCap(cap);
        paint3.setAntiAlias(true);
        paint3.setDither(true);
        this.z = paint3;
        Paint paint4 = new Paint();
        paint4.setStyle(style);
        paint4.setStrokeWidth(5.0f);
        paint4.setStrokeJoin(join);
        paint4.setStrokeCap(cap);
        paint4.setAntiAlias(true);
        paint4.setDither(true);
        this.A = paint4;
        Paint paint5 = new Paint();
        paint5.setStyle(style);
        paint5.setColor(-16777216);
        paint5.setTextSize(40.0f);
        paint5.setStrokeJoin(join);
        paint5.setStrokeCap(cap);
        paint5.setAntiAlias(true);
        paint5.setDither(true);
        this.B = paint5;
        r(attributeSet);
    }

    public InputView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g = "";
        this.i = "";
        this.m = JfifUtil.MARKER_FIRST_BYTE;
        this.u = 800.0f;
        this.v = 130.0f;
        this.w = "";
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(Color.parseColor(n72.a("nB6yAQkJEA==\n", "v3rUZGxvdo8=\n")));
        paint.setStrokeWidth(5.0f);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setAntiAlias(true);
        paint.setDither(true);
        this.x = paint;
        Paint paint2 = new Paint();
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        paint2.setStyle(style);
        paint2.setColor(Color.parseColor(n72.a("zGQkaP50Mg==\n", "7wdHC50XUQQ=\n")));
        paint2.setTextSize(40.0f);
        paint2.setStrokeJoin(join);
        paint2.setStrokeCap(cap);
        paint2.setAntiAlias(true);
        paint2.setDither(true);
        this.y = paint2;
        Paint paint3 = new Paint();
        paint3.setStyle(style);
        paint3.setStrokeJoin(join);
        paint3.setStrokeCap(cap);
        paint3.setAntiAlias(true);
        paint3.setDither(true);
        this.z = paint3;
        Paint paint4 = new Paint();
        paint4.setStyle(style);
        paint4.setStrokeWidth(5.0f);
        paint4.setStrokeJoin(join);
        paint4.setStrokeCap(cap);
        paint4.setAntiAlias(true);
        paint4.setDither(true);
        this.A = paint4;
        Paint paint5 = new Paint();
        paint5.setStyle(style);
        paint5.setColor(-16777216);
        paint5.setTextSize(40.0f);
        paint5.setStrokeJoin(join);
        paint5.setStrokeCap(cap);
        paint5.setAntiAlias(true);
        paint5.setDither(true);
        this.B = paint5;
        r(attributeSet);
    }
}
