package com.yalantis.ucrop.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import defpackage.be;
import defpackage.de;
import defpackage.de0;
import defpackage.iv1;
import defpackage.oa0;
import defpackage.ub0;

/* loaded from: classes2.dex */
public class TransformImageView extends AppCompatImageView {
    public final float[] a;
    public final float[] b;
    public final float[] c;
    public Matrix d;
    public int e;
    public int f;
    public b g;
    public float[] i;
    public float[] j;
    public boolean m;
    public boolean n;
    public int p;
    public String q;
    public String r;
    public Uri s;
    public Uri t;
    public oa0 u;

    public class a implements be {
        public a() {
        }

        @Override // defpackage.be
        public void a(Bitmap bitmap, oa0 oa0Var, Uri uri, Uri uri2) {
            TransformImageView.this.k(bitmap, oa0Var, uri, uri2);
        }

        @Override // defpackage.be
        public void onFailure(Exception exc) {
            b bVar = TransformImageView.this.g;
            if (bVar != null) {
                bVar.c(exc);
            }
        }
    }

    public interface b {
        void a(float f);

        void b();

        void c(Exception exc);

        void d(float f);
    }

    public TransformImageView(Context context) {
        this(context, null);
    }

    public float c(Matrix matrix) {
        return (float) (-(Math.atan2(e(matrix, 1), e(matrix, 0)) * 57.29577951308232d));
    }

    public float d(Matrix matrix) {
        return (float) Math.sqrt(Math.pow(e(matrix, 0), 2.0d) + Math.pow(e(matrix, 3), 2.0d));
    }

    public float e(Matrix matrix, int i) {
        matrix.getValues(this.c);
        return this.c[i];
    }

    public void f() {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public void g() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        String.format("Image size: [%d:%d]", Integer.valueOf((int) intrinsicWidth), Integer.valueOf((int) intrinsicHeight));
        RectF rectF = new RectF(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
        this.i = iv1.b(rectF);
        this.j = iv1.a(rectF);
        this.n = true;
        b bVar = this.g;
        if (bVar != null) {
            bVar.b();
        }
    }

    public float getCurrentAngle() {
        return c(this.d);
    }

    public float getCurrentScale() {
        return d(this.d);
    }

    public oa0 getExifInfo() {
        return this.u;
    }

    public String getImageInputPath() {
        return this.q;
    }

    public Uri getImageInputUri() {
        return this.s;
    }

    public String getImageOutputPath() {
        return this.r;
    }

    public Uri getImageOutputUri() {
        return this.t;
    }

    public int getMaxBitmapSize() {
        if (this.p <= 0) {
            this.p = de.a(getContext());
        }
        return this.p;
    }

    public Bitmap getViewBitmap() {
        if (getDrawable() == null || !(getDrawable() instanceof ub0)) {
            return null;
        }
        return ((ub0) getDrawable()).a();
    }

    public void h(float f, float f2, float f3) {
        if (f != 0.0f) {
            this.d.postRotate(f, f2, f3);
            setImageMatrix(this.d);
            b bVar = this.g;
            if (bVar != null) {
                bVar.a(c(this.d));
            }
        }
    }

    public void i(float f, float f2, float f3) {
        if (f != 0.0f) {
            this.d.postScale(f, f, f2, f3);
            setImageMatrix(this.d);
            b bVar = this.g;
            if (bVar != null) {
                bVar.d(d(this.d));
            }
        }
    }

    public void j(float f, float f2) {
        if (f == 0.0f && f2 == 0.0f) {
            return;
        }
        this.d.postTranslate(f, f2);
        setImageMatrix(this.d);
    }

    public void k(Bitmap bitmap, oa0 oa0Var, Uri uri, Uri uri2) {
        this.s = uri;
        this.t = uri2;
        this.q = de0.j(uri.toString()) ? uri.toString() : uri.getPath();
        this.r = uri2 != null ? de0.j(uri2.toString()) ? uri2.toString() : uri2.getPath() : null;
        this.u = oa0Var;
        this.m = true;
        setImageBitmap(bitmap);
    }

    public void l(Uri uri, Uri uri2, boolean z) {
        n(uri, uri2);
    }

    public final void m() {
        this.d.mapPoints(this.a, this.i);
        this.d.mapPoints(this.b, this.j);
    }

    public final void n(Uri uri, Uri uri2) {
        int maxBitmapSize = getMaxBitmapSize();
        de.e(getContext(), uri, uri2, maxBitmapSize, maxBitmapSize, new a());
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z || (this.m && !this.n)) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            this.e = width - paddingLeft;
            this.f = height - paddingTop;
            g();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        setImageDrawable(new ub0(bitmap));
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        super.setImageMatrix(matrix);
        this.d.set(matrix);
        m();
    }

    public void setMaxBitmapSize(int i) {
        this.p = i;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.MATRIX) {
            super.setScaleType(scaleType);
        }
    }

    public void setTransformImageListener(b bVar) {
        this.g = bVar;
    }

    public TransformImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TransformImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new float[8];
        this.b = new float[2];
        this.c = new float[9];
        this.d = new Matrix();
        this.m = false;
        this.n = false;
        this.p = 0;
        f();
    }
}
