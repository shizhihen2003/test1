package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.appcompat.R$attr;
import defpackage.ed2;
import defpackage.fn2;
import defpackage.j7;
import defpackage.je2;
import defpackage.r6;
import defpackage.rd2;
import defpackage.s7;

/* loaded from: classes.dex */
public class AppCompatButton extends Button {
    private j7 mAppCompatEmojiTextHelper;
    private final r6 mBackgroundTintHelper;
    private final s7 mTextHelper;

    public AppCompatButton(Context context) {
        this(context, null);
    }

    private j7 getEmojiTextViewHelper() {
        if (this.mAppCompatEmojiTextHelper == null) {
            this.mAppCompatEmojiTextHelper = new j7(this);
        }
        return this.mAppCompatEmojiTextHelper;
    }

    @Override // android.widget.TextView, android.view.View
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

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (fn2.b) {
            return super.getAutoSizeMaxTextSize();
        }
        s7 s7Var = this.mTextHelper;
        if (s7Var != null) {
            return s7Var.e();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (fn2.b) {
            return super.getAutoSizeMinTextSize();
        }
        s7 s7Var = this.mTextHelper;
        if (s7Var != null) {
            return s7Var.f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (fn2.b) {
            return super.getAutoSizeStepGranularity();
        }
        s7 s7Var = this.mTextHelper;
        if (s7Var != null) {
            return s7Var.g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (fn2.b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        s7 s7Var = this.mTextHelper;
        return s7Var != null ? s7Var.h() : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (fn2.b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        s7 s7Var = this.mTextHelper;
        if (s7Var != null) {
            return s7Var.i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return ed2.q(super.getCustomSelectionActionModeCallback());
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

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.k();
    }

    public boolean isEmojiCompatEnabled() {
        return getEmojiTextViewHelper().b();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        s7 s7Var = this.mTextHelper;
        if (s7Var != null) {
            s7Var.o(z, i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        s7 s7Var = this.mTextHelper;
        if (s7Var == null || fn2.b || !s7Var.l()) {
            return;
        }
        this.mTextHelper.c();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        if (fn2.b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        s7 s7Var = this.mTextHelper;
        if (s7Var != null) {
            s7Var.t(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) throws IllegalArgumentException {
        if (fn2.b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        s7 s7Var = this.mTextHelper;
        if (s7Var != null) {
            s7Var.u(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (fn2.b) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        s7 s7Var = this.mTextHelper;
        if (s7Var != null) {
            s7Var.v(i);
        }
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

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(ed2.r(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().e(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z) {
        s7 s7Var = this.mTextHelper;
        if (s7Var != null) {
            s7Var.s(z);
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

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.mTextHelper.w(colorStateList);
        this.mTextHelper.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.mTextHelper.x(mode);
        this.mTextHelper.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        s7 s7Var = this.mTextHelper;
        if (s7Var != null) {
            s7Var.q(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        if (fn2.b) {
            super.setTextSize(i, f);
            return;
        }
        s7 s7Var = this.mTextHelper;
        if (s7Var != null) {
            s7Var.A(i, f);
        }
    }

    public AppCompatButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.buttonStyle);
    }

    public AppCompatButton(Context context, AttributeSet attributeSet, int i) {
        super(je2.b(context), attributeSet, i);
        rd2.a(this, getContext());
        r6 r6Var = new r6(this);
        this.mBackgroundTintHelper = r6Var;
        r6Var.e(attributeSet, i);
        s7 s7Var = new s7(this);
        this.mTextHelper = s7Var;
        s7Var.m(attributeSet, i);
        s7Var.b();
        getEmojiTextViewHelper().c(attributeSet, i);
    }
}
