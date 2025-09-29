package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.R$styleable;
import defpackage.p7;

/* loaded from: classes.dex */
public class ImageFilterButton extends AppCompatImageButton {
    public ImageFilterView.c a;
    public float b;
    public float c;
    public float d;
    public Path e;
    public ViewOutlineProvider f;
    public RectF g;
    public Drawable[] i;
    public LayerDrawable j;
    public boolean m;
    public Drawable n;
    public Drawable p;
    public float q;
    public float r;
    public float s;
    public float t;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), (Math.min(r3, r4) * ImageFilterButton.this.c) / 2.0f);
        }
    }

    public class b extends ViewOutlineProvider {
        public b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), ImageFilterButton.this.d);
        }
    }

    public ImageFilterButton(Context context) {
        super(context);
        this.a = new ImageFilterView.c();
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = Float.NaN;
        this.i = new Drawable[2];
        this.m = true;
        this.n = null;
        this.p = null;
        this.q = Float.NaN;
        this.r = Float.NaN;
        this.s = Float.NaN;
        this.t = Float.NaN;
        c(context, null);
    }

    private void setOverlay(boolean z) {
        this.m = z;
    }

    public final void c(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ImageFilterView);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            this.n = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ImageFilterView_altSrc);
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R$styleable.ImageFilterView_crossfade) {
                    this.b = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == R$styleable.ImageFilterView_warmth) {
                    setWarmth(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_saturation) {
                    setSaturation(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_contrast) {
                    setContrast(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_round) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_roundPercent) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_overlay) {
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.m));
                } else if (index == R$styleable.ImageFilterView_imagePanX) {
                    setImagePanX(typedArrayObtainStyledAttributes.getFloat(index, this.q));
                } else if (index == R$styleable.ImageFilterView_imagePanY) {
                    setImagePanY(typedArrayObtainStyledAttributes.getFloat(index, this.r));
                } else if (index == R$styleable.ImageFilterView_imageRotate) {
                    setImageRotate(typedArrayObtainStyledAttributes.getFloat(index, this.t));
                } else if (index == R$styleable.ImageFilterView_imageZoom) {
                    setImageZoom(typedArrayObtainStyledAttributes.getFloat(index, this.s));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.p = drawable;
            if (this.n == null || drawable == null) {
                Drawable drawable2 = getDrawable();
                this.p = drawable2;
                if (drawable2 != null) {
                    Drawable[] drawableArr = this.i;
                    Drawable drawableMutate = drawable2.mutate();
                    this.p = drawableMutate;
                    drawableArr[0] = drawableMutate;
                    return;
                }
                return;
            }
            Drawable[] drawableArr2 = this.i;
            Drawable drawableMutate2 = getDrawable().mutate();
            this.p = drawableMutate2;
            drawableArr2[0] = drawableMutate2;
            this.i[1] = this.n.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(this.i);
            this.j = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.b * 255.0f));
            if (!this.m) {
                this.j.getDrawable(0).setAlpha((int) ((1.0f - this.b) * 255.0f));
            }
            super.setImageDrawable(this.j);
        }
    }

    public final void d() {
        if (Float.isNaN(this.q) && Float.isNaN(this.r) && Float.isNaN(this.s) && Float.isNaN(this.t)) {
            return;
        }
        float f = Float.isNaN(this.q) ? 0.0f : this.q;
        float f2 = Float.isNaN(this.r) ? 0.0f : this.r;
        float f3 = Float.isNaN(this.s) ? 1.0f : this.s;
        float f4 = Float.isNaN(this.t) ? 0.0f : this.t;
        Matrix matrix = new Matrix();
        matrix.reset();
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float width = getWidth();
        float height = getHeight();
        float f5 = f3 * (intrinsicWidth * height < intrinsicHeight * width ? width / intrinsicWidth : height / intrinsicHeight);
        matrix.postScale(f5, f5);
        float f6 = intrinsicWidth * f5;
        float f7 = f5 * intrinsicHeight;
        matrix.postTranslate((((f * (width - f6)) + width) - f6) * 0.5f, (((f2 * (height - f7)) + height) - f7) * 0.5f);
        matrix.postRotate(f4, width / 2.0f, height / 2.0f);
        setImageMatrix(matrix);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public final void e() {
        if (Float.isNaN(this.q) && Float.isNaN(this.r) && Float.isNaN(this.s) && Float.isNaN(this.t)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            d();
        }
    }

    public float getContrast() {
        return this.a.f;
    }

    public float getCrossfade() {
        return this.b;
    }

    public float getImagePanX() {
        return this.q;
    }

    public float getImagePanY() {
        return this.r;
    }

    public float getImageRotate() {
        return this.t;
    }

    public float getImageZoom() {
        return this.s;
    }

    public float getRound() {
        return this.d;
    }

    public float getRoundPercent() {
        return this.c;
    }

    public float getSaturation() {
        return this.a.e;
    }

    public float getWarmth() {
        return this.a.g;
    }

    @Override // android.view.View
    public void layout(int i, int i2, int i3, int i4) {
        super.layout(i, i2, i3, i4);
        d();
    }

    public void setAltImageResource(int i) {
        Drawable drawableMutate = p7.b(getContext(), i).mutate();
        this.n = drawableMutate;
        Drawable[] drawableArr = this.i;
        drawableArr[0] = this.p;
        drawableArr[1] = drawableMutate;
        LayerDrawable layerDrawable = new LayerDrawable(this.i);
        this.j = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.b);
    }

    public void setBrightness(float f) {
        ImageFilterView.c cVar = this.a;
        cVar.d = f;
        cVar.c(this);
    }

    public void setContrast(float f) {
        ImageFilterView.c cVar = this.a;
        cVar.f = f;
        cVar.c(this);
    }

    public void setCrossfade(float f) {
        this.b = f;
        if (this.i != null) {
            if (!this.m) {
                this.j.getDrawable(0).setAlpha((int) ((1.0f - this.b) * 255.0f));
            }
            this.j.getDrawable(1).setAlpha((int) (this.b * 255.0f));
            super.setImageDrawable(this.j);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.n == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.p = drawableMutate;
        Drawable[] drawableArr = this.i;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.n;
        LayerDrawable layerDrawable = new LayerDrawable(this.i);
        this.j = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.b);
    }

    public void setImagePanX(float f) {
        this.q = f;
        e();
    }

    public void setImagePanY(float f) {
        this.r = f;
        e();
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageResource(int i) {
        if (this.n == null) {
            super.setImageResource(i);
            return;
        }
        Drawable drawableMutate = p7.b(getContext(), i).mutate();
        this.p = drawableMutate;
        Drawable[] drawableArr = this.i;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.n;
        LayerDrawable layerDrawable = new LayerDrawable(this.i);
        this.j = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.b);
    }

    public void setImageRotate(float f) {
        this.t = f;
        e();
    }

    public void setImageZoom(float f) {
        this.s = f;
        e();
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.d = f;
            float f2 = this.c;
            this.c = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.d != f;
        this.d = f;
        if (f != 0.0f) {
            if (this.e == null) {
                this.e = new Path();
            }
            if (this.g == null) {
                this.g = new RectF();
            }
            if (this.f == null) {
                b bVar = new b();
                this.f = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.g.set(0.0f, 0.0f, getWidth(), getHeight());
            this.e.reset();
            Path path = this.e;
            RectF rectF = this.g;
            float f3 = this.d;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f) {
        boolean z = this.c != f;
        this.c = f;
        if (f != 0.0f) {
            if (this.e == null) {
                this.e = new Path();
            }
            if (this.g == null) {
                this.g = new RectF();
            }
            if (this.f == null) {
                a aVar = new a();
                this.f = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.c) / 2.0f;
            this.g.set(0.0f, 0.0f, width, height);
            this.e.reset();
            this.e.addRoundRect(this.g, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f) {
        ImageFilterView.c cVar = this.a;
        cVar.e = f;
        cVar.c(this);
    }

    public void setWarmth(float f) {
        ImageFilterView.c cVar = this.a;
        cVar.g = f;
        cVar.c(this);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ImageFilterView.c();
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = Float.NaN;
        this.i = new Drawable[2];
        this.m = true;
        this.n = null;
        this.p = null;
        this.q = Float.NaN;
        this.r = Float.NaN;
        this.s = Float.NaN;
        this.t = Float.NaN;
        c(context, attributeSet);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new ImageFilterView.c();
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = Float.NaN;
        this.i = new Drawable[2];
        this.m = true;
        this.n = null;
        this.p = null;
        this.q = Float.NaN;
        this.r = Float.NaN;
        this.s = Float.NaN;
        this.t = Float.NaN;
        c(context, attributeSet);
    }
}
