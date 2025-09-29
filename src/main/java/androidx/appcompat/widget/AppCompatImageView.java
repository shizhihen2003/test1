package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import defpackage.je2;
import defpackage.l7;
import defpackage.r6;
import defpackage.rd2;

/* loaded from: classes.dex */
public class AppCompatImageView extends ImageView {
    private final r6 mBackgroundTintHelper;
    private boolean mHasLevel;
    private final l7 mImageHelper;

    public AppCompatImageView(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        r6 r6Var = this.mBackgroundTintHelper;
        if (r6Var != null) {
            r6Var.b();
        }
        l7 l7Var = this.mImageHelper;
        if (l7Var != null) {
            l7Var.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        r6 r6Var = this.mBackgroundTintHelper;
        if (r6Var != null) {
            return r6Var.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        r6 r6Var = this.mBackgroundTintHelper;
        if (r6Var != null) {
            return r6Var.d();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        l7 l7Var = this.mImageHelper;
        if (l7Var != null) {
            return l7Var.d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        l7 l7Var = this.mImageHelper;
        if (l7Var != null) {
            return l7Var.e();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.mImageHelper.f() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        r6 r6Var = this.mBackgroundTintHelper;
        if (r6Var != null) {
            r6Var.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        r6 r6Var = this.mBackgroundTintHelper;
        if (r6Var != null) {
            r6Var.g(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        l7 l7Var = this.mImageHelper;
        if (l7Var != null) {
            l7Var.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        l7 l7Var = this.mImageHelper;
        if (l7Var != null && drawable != null && !this.mHasLevel) {
            l7Var.h(drawable);
        }
        super.setImageDrawable(drawable);
        l7 l7Var2 = this.mImageHelper;
        if (l7Var2 != null) {
            l7Var2.c();
            if (this.mHasLevel) {
                return;
            }
            this.mImageHelper.b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.mHasLevel = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        l7 l7Var = this.mImageHelper;
        if (l7Var != null) {
            l7Var.i(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        l7 l7Var = this.mImageHelper;
        if (l7Var != null) {
            l7Var.c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        r6 r6Var = this.mBackgroundTintHelper;
        if (r6Var != null) {
            r6Var.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        r6 r6Var = this.mBackgroundTintHelper;
        if (r6Var != null) {
            r6Var.j(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        l7 l7Var = this.mImageHelper;
        if (l7Var != null) {
            l7Var.j(colorStateList);
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        l7 l7Var = this.mImageHelper;
        if (l7Var != null) {
            l7Var.k(mode);
        }
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet, int i) {
        super(je2.b(context), attributeSet, i);
        this.mHasLevel = false;
        rd2.a(this, getContext());
        r6 r6Var = new r6(this);
        this.mBackgroundTintHelper = r6Var;
        r6Var.e(attributeSet, i);
        l7 l7Var = new l7(this);
        this.mImageHelper = l7Var;
        l7Var.g(attributeSet, i);
    }
}
