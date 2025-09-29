package com.scwang.smart.refresh.header;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.scwang.smart.refresh.header.material.CircleImageView;
import com.scwang.smart.refresh.header.material.R$styleable;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import defpackage.bw1;
import defpackage.cw1;
import defpackage.dw1;
import defpackage.ew1;
import defpackage.h52;
import defpackage.m91;
import defpackage.z52;

/* loaded from: classes2.dex */
public class MaterialHeader extends SimpleComponent implements bw1 {
    public boolean d;
    public int e;
    public ImageView f;
    public cw1 g;
    public m91 i;
    public int j;
    public int m;
    public int n;
    public Path p;
    public Paint q;
    public ew1 r;
    public boolean s;
    public boolean t;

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
                a[ew1.ReleaseToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ew1.Refreshing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ew1.PullDownToRefresh.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public MaterialHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.xv1
    public void c(cw1 cw1Var, int i, int i2) {
        if (!this.s) {
            cw1Var.f(this, false);
        }
        if (isInEditMode()) {
            int i3 = i / 2;
            this.m = i3;
            this.j = i3;
        }
        this.g = cw1Var;
        this.n = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.s) {
            this.p.reset();
            this.p.lineTo(0.0f, this.m);
            this.p.quadTo(getMeasuredWidth() / 2.0f, this.m + (this.j * 1.9f), getMeasuredWidth(), this.m);
            this.p.lineTo(getMeasuredWidth(), 0.0f);
            canvas.drawPath(this.p, this.q);
        }
        super.dispatchDraw(canvas);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.xv1
    public int e(dw1 dw1Var, boolean z) {
        ImageView imageView = this.f;
        this.i.stop();
        imageView.animate().scaleX(0.0f).scaleY(0.0f);
        this.d = true;
        return 0;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.xv1
    public void g(boolean z, float f, int i, int i2, int i3) {
        ew1 ew1Var = this.r;
        ew1 ew1Var2 = ew1.Refreshing;
        if (ew1Var == ew1Var2) {
            return;
        }
        if (this.s) {
            this.m = Math.min(i, i2);
            this.j = Math.max(0, i - i2);
            postInvalidate();
        }
        if (z || !(this.i.isRunning() || this.d)) {
            if (this.r != ew1Var2) {
                float f2 = i2;
                float fMax = (((float) Math.max(Math.min(1.0f, Math.abs((i * 1.0f) / f2)) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
                double dMax = Math.max(0.0f, Math.min(Math.abs(i) - i2, f2 * 2.0f) / f2) / 4.0f;
                float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
                this.i.k(true);
                this.i.i(0.0f, Math.min(0.8f, fMax * 0.8f));
                this.i.d(Math.min(1.0f, fMax));
                this.i.f((((fMax * 0.4f) - 0.25f) + (fPow * 2.0f)) * 0.5f);
            }
            ImageView imageView = this.f;
            float f3 = i;
            imageView.setTranslationY(Math.min(f3, (f3 / 2.0f) + (this.e / 2.0f)));
            imageView.setAlpha(Math.min(1.0f, (f3 * 4.0f) / this.e));
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.xv1
    public void h(dw1 dw1Var, int i, int i2) {
        this.i.start();
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.th1
    public void i(dw1 dw1Var, ew1 ew1Var, ew1 ew1Var2) {
        ImageView imageView = this.f;
        this.r = ew1Var2;
        if (a.a[ew1Var2.ordinal()] != 4) {
            return;
        }
        this.d = false;
        imageView.setVisibility(0);
        imageView.setTranslationY(0.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        if (getChildCount() == 0) {
            return;
        }
        ImageView imageView = this.f;
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = imageView.getMeasuredWidth();
        int measuredHeight = imageView.getMeasuredHeight();
        if (!isInEditMode() || (i5 = this.m) <= 0) {
            int i6 = measuredWidth / 2;
            int i7 = measuredWidth2 / 2;
            imageView.layout(i6 - i7, -measuredHeight, i6 + i7, 0);
            return;
        }
        int i8 = i5 - (measuredHeight / 2);
        int i9 = measuredWidth / 2;
        int i10 = measuredWidth2 / 2;
        imageView.layout(i9 - i10, i8, i9 + i10, measuredHeight + i8);
        this.i.k(true);
        this.i.i(0.0f, 0.8f);
        this.i.d(1.0f);
        imageView.setAlpha(1.0f);
        imageView.setVisibility(0);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        this.f.measure(View.MeasureSpec.makeMeasureSpec(this.e, 1073741824), View.MeasureSpec.makeMeasureSpec(this.e, 1073741824));
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.xv1
    @Deprecated
    public void setPrimaryColors(int... iArr) {
        if (iArr.length > 0) {
            this.q.setColor(iArr[0]);
        }
    }

    public MaterialHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.s = false;
        this.t = true;
        this.b = z52.h;
        setMinimumHeight(h52.c(100.0f));
        m91 m91Var = new m91(this);
        this.i = m91Var;
        m91Var.e(-16737844, -48060, -10053376, -5609780, -30720);
        CircleImageView circleImageView = new CircleImageView(context, -328966);
        this.f = circleImageView;
        circleImageView.setImageDrawable(this.i);
        this.f.setAlpha(0.0f);
        addView(this.f);
        this.e = (int) (getResources().getDisplayMetrics().density * 40.0f);
        this.p = new Path();
        Paint paint = new Paint();
        this.q = paint;
        paint.setAntiAlias(true);
        this.q.setStyle(Paint.Style.FILL);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MaterialHeader);
        this.s = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MaterialHeader_srlShowBezierWave, this.s);
        this.t = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MaterialHeader_srlScrollableWhenRefreshing, this.t);
        this.q.setColor(typedArrayObtainStyledAttributes.getColor(R$styleable.MaterialHeader_srlPrimaryColor, -15614977));
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.MaterialHeader_srlShadowRadius)) {
            this.q.setShadowLayer(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialHeader_srlShadowRadius, 0), 0.0f, 0.0f, typedArrayObtainStyledAttributes.getColor(R$styleable.MaterialHeader_mhShadowColor, -16777216));
            setLayerType(1, null);
        }
        this.s = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MaterialHeader_mhShowBezierWave, this.s);
        this.t = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MaterialHeader_mhScrollableWhenRefreshing, this.t);
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.MaterialHeader_mhPrimaryColor)) {
            this.q.setColor(typedArrayObtainStyledAttributes.getColor(R$styleable.MaterialHeader_mhPrimaryColor, -15614977));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.MaterialHeader_mhShadowRadius)) {
            this.q.setShadowLayer(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialHeader_mhShadowRadius, 0), 0.0f, 0.0f, typedArrayObtainStyledAttributes.getColor(R$styleable.MaterialHeader_mhShadowColor, -16777216));
            setLayerType(1, null);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
