package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.util.AttributeSet;
import com.yalantis.ucrop.R$styleable;
import com.yalantis.ucrop.view.TransformImageView;
import defpackage.iv1;
import defpackage.oy;
import defpackage.py;
import defpackage.qd;
import defpackage.rd;
import defpackage.sy;
import defpackage.zq0;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class CropImageView extends TransformImageView {
    public Runnable A;
    public Runnable B;
    public float C;
    public float D;
    public int E;
    public int F;
    public long G;
    public final RectF v;
    public final Matrix w;
    public float x;
    public float y;
    public oy z;

    public static class a implements Runnable {
        public final WeakReference a;
        public final long b;
        public final long c = System.currentTimeMillis();
        public final float d;
        public final float e;
        public final float f;
        public final float g;
        public final float i;
        public final float j;
        public final boolean m;

        public a(CropImageView cropImageView, long j, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
            this.a = new WeakReference(cropImageView);
            this.b = j;
            this.d = f;
            this.e = f2;
            this.f = f3;
            this.g = f4;
            this.i = f5;
            this.j = f6;
            this.m = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            CropImageView cropImageView = (CropImageView) this.a.get();
            if (cropImageView == null) {
                return;
            }
            float fMin = Math.min(this.b, System.currentTimeMillis() - this.c);
            float fB = sy.b(fMin, 0.0f, this.f, this.b);
            float fB2 = sy.b(fMin, 0.0f, this.g, this.b);
            float fA = sy.a(fMin, 0.0f, this.j, this.b);
            if (fMin < this.b) {
                float[] fArr = cropImageView.b;
                cropImageView.j(fB - (fArr[0] - this.d), fB2 - (fArr[1] - this.e));
                if (!this.m) {
                    cropImageView.C(this.i + fA, cropImageView.v.centerX(), cropImageView.v.centerY());
                }
                if (cropImageView.u()) {
                    return;
                }
                cropImageView.post(this);
            }
        }
    }

    public static class b implements Runnable {
        public final WeakReference a;
        public final long b;
        public final long c = System.currentTimeMillis();
        public final float d;
        public final float e;
        public final float f;
        public final float g;

        public b(CropImageView cropImageView, long j, float f, float f2, float f3, float f4) {
            this.a = new WeakReference(cropImageView);
            this.b = j;
            this.d = f;
            this.e = f2;
            this.f = f3;
            this.g = f4;
        }

        @Override // java.lang.Runnable
        public void run() {
            CropImageView cropImageView = (CropImageView) this.a.get();
            if (cropImageView == null) {
                return;
            }
            float fMin = Math.min(this.b, System.currentTimeMillis() - this.c);
            float fA = sy.a(fMin, 0.0f, this.e, this.b);
            if (fMin >= this.b) {
                cropImageView.y();
            } else {
                cropImageView.C(this.d + fA, this.f, this.g);
                cropImageView.post(this);
            }
        }
    }

    public CropImageView(Context context) {
        this(context, null);
    }

    public void A(float f, float f2, float f3, long j) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        float currentScale = getCurrentScale();
        b bVar = new b(this, j, currentScale, f - currentScale, f2, f3);
        this.B = bVar;
        post(bVar);
    }

    public void B(float f) {
        C(f, this.v.centerX(), this.v.centerY());
    }

    public void C(float f, float f2, float f3) {
        if (f <= getMaxScale()) {
            i(f / getCurrentScale(), f2, f3);
        }
    }

    public void D(float f) {
        E(f, this.v.centerX(), this.v.centerY());
    }

    public void E(float f, float f2, float f3) {
        if (f >= getMinScale()) {
            i(f / getCurrentScale(), f2, f3);
        }
    }

    @Override // com.yalantis.ucrop.view.TransformImageView
    public void g() {
        super.g();
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        if (this.x == 0.0f) {
            this.x = intrinsicWidth / intrinsicHeight;
        }
        int i = this.e;
        float f = this.x;
        int i2 = (int) (i / f);
        int i3 = this.f;
        if (i2 > i3) {
            this.v.set((i - ((int) (i3 * f))) / 2, 0.0f, r4 + r2, i3);
        } else {
            this.v.set(0.0f, (i3 - i2) / 2, i, i2 + r6);
        }
        r(intrinsicWidth, intrinsicHeight);
        z(intrinsicWidth, intrinsicHeight);
        oy oyVar = this.z;
        if (oyVar != null) {
            oyVar.a(this.x);
        }
        TransformImageView.b bVar = this.g;
        if (bVar != null) {
            bVar.d(getCurrentScale());
            this.g.a(getCurrentAngle());
        }
    }

    public oy getCropBoundsChangeListener() {
        return this.z;
    }

    public float getMaxScale() {
        return this.C;
    }

    public float getMinScale() {
        return this.D;
    }

    public float getTargetAspectRatio() {
        return this.x;
    }

    @Override // com.yalantis.ucrop.view.TransformImageView
    public void i(float f, float f2, float f3) {
        if (f > 1.0f && getCurrentScale() * f <= getMaxScale()) {
            super.i(f, f2, f3);
        } else {
            if (f >= 1.0f || getCurrentScale() * f < getMinScale()) {
                return;
            }
            super.i(f, f2, f3);
        }
    }

    public final float[] p() {
        this.w.reset();
        this.w.setRotate(-getCurrentAngle());
        float[] fArr = this.a;
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        float[] fArrB = iv1.b(this.v);
        this.w.mapPoints(fArrCopyOf);
        this.w.mapPoints(fArrB);
        RectF rectFD = iv1.d(fArrCopyOf);
        RectF rectFD2 = iv1.d(fArrB);
        float f = rectFD.left - rectFD2.left;
        float f2 = rectFD.top - rectFD2.top;
        float f3 = rectFD.right - rectFD2.right;
        float f4 = rectFD.bottom - rectFD2.bottom;
        float[] fArr2 = new float[4];
        if (f <= 0.0f) {
            f = 0.0f;
        }
        fArr2[0] = f;
        if (f2 <= 0.0f) {
            f2 = 0.0f;
        }
        fArr2[1] = f2;
        if (f3 >= 0.0f) {
            f3 = 0.0f;
        }
        fArr2[2] = f3;
        if (f4 >= 0.0f) {
            f4 = 0.0f;
        }
        fArr2[3] = f4;
        this.w.reset();
        this.w.setRotate(getCurrentAngle());
        this.w.mapPoints(fArr2);
        return fArr2;
    }

    public final void q() {
        if (getDrawable() == null) {
            return;
        }
        r(r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
    }

    public final void r(float f, float f2) {
        float fMin = Math.min(Math.min(this.v.width() / f, this.v.width() / f2), Math.min(this.v.height() / f2, this.v.height() / f));
        this.D = fMin;
        this.C = fMin * this.y;
    }

    public void s() {
        removeCallbacks(this.A);
        removeCallbacks(this.B);
    }

    public void setCropBoundsChangeListener(oy oyVar) {
        this.z = oyVar;
    }

    public void setCropRect(RectF rectF) {
        this.x = rectF.width() / rectF.height();
        this.v.set(rectF.left - getPaddingLeft(), rectF.top - getPaddingTop(), rectF.right - getPaddingRight(), rectF.bottom - getPaddingBottom());
        q();
        y();
    }

    public void setImageToWrapCropBounds(boolean z) {
        float f;
        float fMax;
        float f2;
        if (!this.n || u()) {
            return;
        }
        float[] fArr = this.b;
        float f3 = fArr[0];
        float f4 = fArr[1];
        float currentScale = getCurrentScale();
        float fCenterX = this.v.centerX() - f3;
        float fCenterY = this.v.centerY() - f4;
        this.w.reset();
        this.w.setTranslate(fCenterX, fCenterY);
        float[] fArr2 = this.a;
        float[] fArrCopyOf = Arrays.copyOf(fArr2, fArr2.length);
        this.w.mapPoints(fArrCopyOf);
        boolean zV = v(fArrCopyOf);
        if (zV) {
            float[] fArrP = p();
            float f5 = -(fArrP[0] + fArrP[2]);
            f2 = -(fArrP[1] + fArrP[3]);
            f = f5;
            fMax = 0.0f;
        } else {
            RectF rectF = new RectF(this.v);
            this.w.reset();
            this.w.setRotate(getCurrentAngle());
            this.w.mapRect(rectF);
            float[] fArrC = iv1.c(this.a);
            f = fCenterX;
            fMax = (Math.max(rectF.width() / fArrC[0], rectF.height() / fArrC[1]) * currentScale) - currentScale;
            f2 = fCenterY;
        }
        if (z) {
            a aVar = new a(this, this.G, f3, f4, f, f2, currentScale, fMax, zV);
            this.A = aVar;
            post(aVar);
        } else {
            j(f, f2);
            if (zV) {
                return;
            }
            C(currentScale + fMax, this.v.centerX(), this.v.centerY());
        }
    }

    public void setImageToWrapCropBoundsAnimDuration(long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("Animation duration cannot be negative value.");
        }
        this.G = j;
    }

    public void setMaxResultImageSizeX(int i) {
        this.E = i;
    }

    public void setMaxResultImageSizeY(int i) {
        this.F = i;
    }

    public void setMaxScaleMultiplier(float f) {
        this.y = f;
    }

    public void setTargetAspectRatio(float f) {
        if (getDrawable() == null) {
            this.x = f;
            return;
        }
        if (f == 0.0f) {
            this.x = r0.getIntrinsicWidth() / r0.getIntrinsicHeight();
        } else {
            this.x = f;
        }
        oy oyVar = this.z;
        if (oyVar != null) {
            oyVar.a(this.x);
        }
    }

    public void t(Bitmap.CompressFormat compressFormat, int i, qd qdVar) {
        s();
        setImageToWrapCropBounds(false);
        zq0 zq0Var = new zq0(this.v, iv1.d(this.a), getCurrentScale(), getCurrentAngle());
        py pyVar = new py(this.E, this.F, compressFormat, i, getImageInputPath(), getImageOutputPath(), getExifInfo());
        pyVar.j(getImageInputUri());
        pyVar.k(getImageOutputUri());
        new rd(getContext(), getViewBitmap(), zq0Var, pyVar, qdVar).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public boolean u() {
        return v(this.a);
    }

    public boolean v(float[] fArr) {
        this.w.reset();
        this.w.setRotate(-getCurrentAngle());
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        this.w.mapPoints(fArrCopyOf);
        float[] fArrB = iv1.b(this.v);
        this.w.mapPoints(fArrB);
        return iv1.d(fArrCopyOf).contains(iv1.d(fArrB));
    }

    public void w(float f) {
        h(f, this.v.centerX(), this.v.centerY());
    }

    public void x(TypedArray typedArray) {
        float fAbs = Math.abs(typedArray.getFloat(R$styleable.ucrop_UCropView_ucrop_aspect_ratio_x, 0.0f));
        float fAbs2 = Math.abs(typedArray.getFloat(R$styleable.ucrop_UCropView_ucrop_aspect_ratio_y, 0.0f));
        if (fAbs == 0.0f || fAbs2 == 0.0f) {
            this.x = 0.0f;
        } else {
            this.x = fAbs / fAbs2;
        }
    }

    public void y() {
        setImageToWrapCropBounds(true);
    }

    public final void z(float f, float f2) {
        float fWidth = this.v.width();
        float fHeight = this.v.height();
        float fMax = Math.max(this.v.width() / f, this.v.height() / f2);
        RectF rectF = this.v;
        float f3 = ((fWidth - (f * fMax)) / 2.0f) + rectF.left;
        float f4 = ((fHeight - (f2 * fMax)) / 2.0f) + rectF.top;
        this.d.reset();
        this.d.postScale(fMax, fMax);
        this.d.postTranslate(f3, f4);
        setImageMatrix(this.d);
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.v = new RectF();
        this.w = new Matrix();
        this.y = 10.0f;
        this.B = null;
        this.E = 0;
        this.F = 0;
        this.G = 500L;
    }
}
