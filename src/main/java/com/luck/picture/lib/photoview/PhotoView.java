package com.luck.picture.lib.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import defpackage.bh1;
import defpackage.bl1;
import defpackage.ch1;
import defpackage.rh1;
import defpackage.sh1;
import defpackage.wh1;
import defpackage.xh1;
import defpackage.yg1;

/* loaded from: classes2.dex */
public class PhotoView extends AppCompatImageView {
    public bl1 a;
    public ImageView.ScaleType b;

    public PhotoView(Context context) {
        this(context, null);
    }

    private void c() {
        this.a = new bl1(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.b;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.b = null;
        }
    }

    public bl1 getAttacher() {
        return this.a;
    }

    public RectF getDisplayRect() {
        return this.a.B();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.a.E();
    }

    public float getMaximumScale() {
        return this.a.H();
    }

    public float getMediumScale() {
        return this.a.I();
    }

    public float getMinimumScale() {
        return this.a.J();
    }

    public float getScale() {
        return this.a.K();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.a.L();
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.a.O(z);
    }

    @Override // android.widget.ImageView
    public boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        if (frame) {
            this.a.b0();
        }
        return frame;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        bl1 bl1Var = this.a;
        if (bl1Var != null) {
            bl1Var.b0();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        bl1 bl1Var = this.a;
        if (bl1Var != null) {
            bl1Var.b0();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        bl1 bl1Var = this.a;
        if (bl1Var != null) {
            bl1Var.b0();
        }
    }

    public void setMaximumScale(float f) {
        this.a.Q(f);
    }

    public void setMediumScale(float f) {
        this.a.R(f);
    }

    public void setMinimumScale(float f) {
        this.a.S(f);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.a.setOnDoubleTapListener(onDoubleTapListener);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.a.setOnLongClickListener(onLongClickListener);
    }

    public void setOnMatrixChangeListener(yg1 yg1Var) {
        this.a.setOnMatrixChangeListener(yg1Var);
    }

    public void setOnOutsidePhotoTapListener(bh1 bh1Var) {
        this.a.setOnOutsidePhotoTapListener(bh1Var);
    }

    public void setOnPhotoTapListener(ch1 ch1Var) {
        this.a.setOnPhotoTapListener(ch1Var);
    }

    public void setOnScaleChangeListener(rh1 rh1Var) {
        this.a.setOnScaleChangeListener(rh1Var);
    }

    public void setOnSingleFlingListener(sh1 sh1Var) {
        this.a.setOnSingleFlingListener(sh1Var);
    }

    public void setOnViewDragListener(wh1 wh1Var) {
        this.a.setOnViewDragListener(wh1Var);
    }

    public void setOnViewTapListener(xh1 xh1Var) {
        this.a.setOnViewTapListener(xh1Var);
    }

    public void setRotationBy(float f) {
        this.a.T(f);
    }

    public void setRotationTo(float f) {
        this.a.U(f);
    }

    public void setScale(float f) {
        this.a.V(f);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        bl1 bl1Var = this.a;
        if (bl1Var == null) {
            this.b = scaleType;
        } else {
            bl1Var.Y(scaleType);
        }
    }

    public void setZoomTransitionDuration(int i) {
        this.a.Z(i);
    }

    public void setZoomable(boolean z) {
        this.a.a0(z);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        c();
    }
}
