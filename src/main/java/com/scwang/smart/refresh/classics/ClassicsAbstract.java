package com.scwang.smart.refresh.classics;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.footer.classics.R$id;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import defpackage.cw1;
import defpackage.dw1;
import defpackage.h52;
import defpackage.lj1;
import defpackage.z52;

/* loaded from: classes2.dex */
public abstract class ClassicsAbstract<T extends ClassicsAbstract<?>> extends SimpleComponent {
    public static final int u = R$id.srl_classics_title;
    public static final int v = R$id.srl_classics_arrow;
    public static final int w = R$id.srl_classics_progress;
    public TextView d;
    public ImageView e;
    public ImageView f;
    public cw1 g;
    public lj1 i;
    public lj1 j;
    public boolean m;
    public boolean n;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;

    public ClassicsAbstract(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.q = 500;
        this.r = 20;
        this.s = 20;
        this.t = 0;
        this.b = z52.d;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.xv1
    public void c(cw1 cw1Var, int i, int i2) {
        this.g = cw1Var;
        cw1Var.e(this, this.p);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.xv1
    public int e(dw1 dw1Var, boolean z) {
        ImageView imageView = this.f;
        Object drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        } else {
            imageView.animate().rotation(0.0f).setDuration(0L);
        }
        imageView.setVisibility(8);
        return this.q;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.xv1
    public void f(dw1 dw1Var, int i, int i2) {
        h(dw1Var, i, i2);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.xv1
    public void h(dw1 dw1Var, int i, int i2) {
        ImageView imageView = this.f;
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
            Object drawable = this.f.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            } else {
                imageView.animate().rotation(36000.0f).setDuration(100000L);
            }
        }
    }

    public ClassicsAbstract j() {
        return this;
    }

    public ClassicsAbstract k(int i) {
        this.m = true;
        this.d.setTextColor(i);
        lj1 lj1Var = this.i;
        if (lj1Var != null) {
            lj1Var.a(i);
            this.e.invalidateDrawable(this.i);
        }
        lj1 lj1Var2 = this.j;
        if (lj1Var2 != null) {
            lj1Var2.a(i);
            this.f.invalidateDrawable(this.j);
        }
        return j();
    }

    public ClassicsAbstract l(int i) {
        this.n = true;
        this.p = i;
        cw1 cw1Var = this.g;
        if (cw1Var != null) {
            cw1Var.e(this, i);
        }
        return j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageView imageView = this.e;
        ImageView imageView2 = this.f;
        imageView.animate().cancel();
        imageView2.animate().cancel();
        Object drawable = this.f.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.t == 0) {
            this.r = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            this.s = paddingBottom;
            if (this.r == 0 || paddingBottom == 0) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int iC = this.r;
                if (iC == 0) {
                    iC = h52.c(20.0f);
                }
                this.r = iC;
                int iC2 = this.s;
                if (iC2 == 0) {
                    iC2 = h52.c(20.0f);
                }
                this.s = iC2;
                setPadding(paddingLeft, this.r, paddingRight, iC2);
            }
            setClipToPadding(false);
        }
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            int size = View.MeasureSpec.getSize(i2);
            int i3 = this.t;
            if (size < i3) {
                int i4 = (size - i3) / 2;
                setPadding(getPaddingLeft(), i4, getPaddingRight(), i4);
            } else {
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
        } else {
            setPadding(getPaddingLeft(), this.r, getPaddingRight(), this.s);
        }
        super.onMeasure(i, i2);
        if (this.t == 0) {
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                int measuredHeight = getChildAt(i5).getMeasuredHeight();
                if (this.t < measuredHeight) {
                    this.t = measuredHeight;
                }
            }
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.xv1
    public void setPrimaryColors(int... iArr) {
        if (iArr.length > 0) {
            if (!(getBackground() instanceof BitmapDrawable) && !this.n) {
                l(iArr[0]);
                this.n = false;
            }
            if (this.m) {
                return;
            }
            if (iArr.length > 1) {
                k(iArr[1]);
            }
            this.m = false;
        }
    }
}
