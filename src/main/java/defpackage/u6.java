package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.appcompat.R$styleable;

/* loaded from: classes.dex */
public class u6 {
    public final CompoundButton a;
    public ColorStateList b = null;
    public PorterDuff.Mode c = null;
    public boolean d = false;
    public boolean e = false;
    public boolean f;

    public u6(CompoundButton compoundButton) {
        this.a = compoundButton;
    }

    public void a() {
        Drawable drawableA = fv.a(this.a);
        if (drawableA != null) {
            if (this.d || this.e) {
                Drawable drawableMutate = i60.r(drawableA).mutate();
                if (this.d) {
                    i60.o(drawableMutate, this.b);
                }
                if (this.e) {
                    i60.p(drawableMutate, this.c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.a.getDrawableState());
                }
                this.a.setButtonDrawable(drawableMutate);
            }
        }
    }

    public int b(int i) {
        return i;
    }

    public ColorStateList c() {
        return this.b;
    }

    public PorterDuff.Mode d() {
        return this.c;
    }

    public void e(AttributeSet attributeSet, int i) {
        int iN;
        int iN2;
        me2 me2VarV = me2.v(this.a.getContext(), attributeSet, R$styleable.CompoundButton, i, 0);
        CompoundButton compoundButton = this.a;
        tl2.p0(compoundButton, compoundButton.getContext(), R$styleable.CompoundButton, attributeSet, me2VarV.r(), i, 0);
        try {
            if (me2VarV.s(R$styleable.CompoundButton_buttonCompat) && (iN2 = me2VarV.n(R$styleable.CompoundButton_buttonCompat, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.a;
                    compoundButton2.setButtonDrawable(p7.b(compoundButton2.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                }
            } else if (me2VarV.s(R$styleable.CompoundButton_android_button) && (iN = me2VarV.n(R$styleable.CompoundButton_android_button, 0)) != 0) {
                CompoundButton compoundButton3 = this.a;
                compoundButton3.setButtonDrawable(p7.b(compoundButton3.getContext(), iN));
            }
            if (me2VarV.s(R$styleable.CompoundButton_buttonTint)) {
                fv.d(this.a, me2VarV.c(R$styleable.CompoundButton_buttonTint));
            }
            if (me2VarV.s(R$styleable.CompoundButton_buttonTintMode)) {
                fv.e(this.a, t60.e(me2VarV.k(R$styleable.CompoundButton_buttonTintMode, -1), null));
            }
        } finally {
            me2VarV.w();
        }
    }

    public void f() {
        if (this.f) {
            this.f = false;
        } else {
            this.f = true;
            a();
        }
    }

    public void g(ColorStateList colorStateList) {
        this.b = colorStateList;
        this.d = true;
        a();
    }

    public void h(PorterDuff.Mode mode) {
        this.c = mode;
        this.e = true;
        a();
    }
}
