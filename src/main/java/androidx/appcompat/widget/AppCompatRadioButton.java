package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import androidx.appcompat.R$attr;
import defpackage.j7;
import defpackage.je2;
import defpackage.ne2;
import defpackage.p7;
import defpackage.r6;
import defpackage.rd2;
import defpackage.s7;
import defpackage.u6;

/* loaded from: classes.dex */
public class AppCompatRadioButton extends RadioButton implements ne2 {
    private j7 mAppCompatEmojiTextHelper;
    private final r6 mBackgroundTintHelper;
    private final u6 mCompoundButtonHelper;
    private final s7 mTextHelper;

    public AppCompatRadioButton(Context context) {
        this(context, null);
    }

    private j7 getEmojiTextViewHelper() {
        if (this.mAppCompatEmojiTextHelper == null) {
            this.mAppCompatEmojiTextHelper = new j7(this);
        }
        return this.mAppCompatEmojiTextHelper;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        r6 r6Var = this.mBackgroundTintHelper;
        if (r6Var != null) {
            r6Var.b();
        }
        s7 s7Var = this.mTextHelper;
        if (s7Var != null) {
            s7Var.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        u6 u6Var = this.mCompoundButtonHelper;
        return u6Var != null ? u6Var.b(compoundPaddingLeft) : compoundPaddingLeft;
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

    @Override // defpackage.ne2
    public ColorStateList getSupportButtonTintList() {
        u6 u6Var = this.mCompoundButtonHelper;
        if (u6Var != null) {
            return u6Var.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        u6 u6Var = this.mCompoundButtonHelper;
        if (u6Var != null) {
            return u6Var.d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.k();
    }

    public boolean isEmojiCompatEnabled() {
        return getEmojiTextViewHelper().b();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().d(z);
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

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        u6 u6Var = this.mCompoundButtonHelper;
        if (u6Var != null) {
            u6Var.f();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        s7 s7Var = this.mTextHelper;
        if (s7Var != null) {
            s7Var.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        s7 s7Var = this.mTextHelper;
        if (s7Var != null) {
            s7Var.p();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().e(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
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

    @Override // defpackage.ne2
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        u6 u6Var = this.mCompoundButtonHelper;
        if (u6Var != null) {
            u6Var.g(colorStateList);
        }
    }

    @Override // defpackage.ne2
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        u6 u6Var = this.mCompoundButtonHelper;
        if (u6Var != null) {
            u6Var.h(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.mTextHelper.w(colorStateList);
        this.mTextHelper.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.mTextHelper.x(mode);
        this.mTextHelper.b();
    }

    public AppCompatRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.radioButtonStyle);
    }

    public AppCompatRadioButton(Context context, AttributeSet attributeSet, int i) {
        super(je2.b(context), attributeSet, i);
        rd2.a(this, getContext());
        u6 u6Var = new u6(this);
        this.mCompoundButtonHelper = u6Var;
        u6Var.e(attributeSet, i);
        r6 r6Var = new r6(this);
        this.mBackgroundTintHelper = r6Var;
        r6Var.e(attributeSet, i);
        s7 s7Var = new s7(this);
        this.mTextHelper = s7Var;
        s7Var.m(attributeSet, i);
        getEmojiTextViewHelper().c(attributeSet, i);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(p7.b(getContext(), i));
    }
}
