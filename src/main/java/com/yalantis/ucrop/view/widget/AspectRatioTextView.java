package com.yalantis.ucrop.view.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.yalantis.ucrop.R$color;
import com.yalantis.ucrop.R$dimen;
import com.yalantis.ucrop.R$styleable;
import com.yalantis.ucrop.model.AspectRatio;
import defpackage.yw;
import java.util.Locale;

/* loaded from: classes2.dex */
public class AspectRatioTextView extends AppCompatTextView {
    public final float a;
    public final Rect b;
    public Paint c;
    public int d;
    public float e;
    public String f;
    public float g;
    public float i;

    public AspectRatioTextView(Context context) {
        this(context, null);
    }

    public final void d(int i) {
        Paint paint = this.c;
        if (paint != null) {
            paint.setColor(i);
        }
        setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_selected}, new int[]{0}}, new int[]{i, yw.b(getContext(), R$color.ucrop_color_widget)}));
    }

    public float e(boolean z) {
        if (z) {
            h();
            g();
        }
        return this.e;
    }

    public final void f(TypedArray typedArray) {
        setGravity(1);
        this.f = typedArray.getString(R$styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_title);
        this.g = typedArray.getFloat(R$styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_x, 0.0f);
        float f = typedArray.getFloat(R$styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_y, 0.0f);
        this.i = f;
        float f2 = this.g;
        if (f2 == 0.0f || f == 0.0f) {
            this.e = 0.0f;
        } else {
            this.e = f2 / f;
        }
        this.d = getContext().getResources().getDimensionPixelSize(R$dimen.ucrop_size_dot_scale_text_view);
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStyle(Paint.Style.FILL);
        g();
        d(getResources().getColor(R$color.ucrop_color_widget_active));
        typedArray.recycle();
    }

    public final void g() {
        if (TextUtils.isEmpty(this.f)) {
            setText(String.format(Locale.US, "%d:%d", Integer.valueOf((int) this.g), Integer.valueOf((int) this.i)));
        } else {
            setText(this.f);
        }
    }

    public final void h() {
        if (this.e != 0.0f) {
            float f = this.g;
            float f2 = this.i;
            this.g = f2;
            this.i = f;
            this.e = f2 / f;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isSelected()) {
            canvas.getClipBounds(this.b);
            Rect rect = this.b;
            float f = (rect.right - rect.left) / 2.0f;
            float f2 = rect.bottom - (rect.top / 2.0f);
            int i = this.d;
            canvas.drawCircle(f, f2 - (i * 1.5f), i / 2.0f, this.c);
        }
    }

    public void setActiveColor(int i) {
        d(i);
        invalidate();
    }

    public void setAspectRatio(AspectRatio aspectRatio) {
        this.f = aspectRatio.b();
        this.g = aspectRatio.c();
        float fD = aspectRatio.d();
        this.i = fD;
        float f = this.g;
        if (f == 0.0f || fD == 0.0f) {
            this.e = 0.0f;
        } else {
            this.e = f / fD;
        }
        g();
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 1.5f;
        this.b = new Rect();
        f(context.obtainStyledAttributes(attributeSet, R$styleable.ucrop_AspectRatioTextView));
    }
}
