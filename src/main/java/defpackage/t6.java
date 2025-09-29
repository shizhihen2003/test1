package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import androidx.appcompat.R$styleable;

/* loaded from: classes.dex */
public class t6 {
    public final CheckedTextView a;
    public ColorStateList b = null;
    public PorterDuff.Mode c = null;
    public boolean d = false;
    public boolean e = false;
    public boolean f;

    public t6(CheckedTextView checkedTextView) {
        this.a = checkedTextView;
    }

    public void a() {
        Drawable drawableA = wr.a(this.a);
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
                this.a.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    public ColorStateList b() {
        return this.b;
    }

    public PorterDuff.Mode c() {
        return this.c;
    }

    public void d(AttributeSet attributeSet, int i) {
        int iN;
        int iN2;
        me2 me2VarV = me2.v(this.a.getContext(), attributeSet, R$styleable.CheckedTextView, i, 0);
        CheckedTextView checkedTextView = this.a;
        tl2.p0(checkedTextView, checkedTextView.getContext(), R$styleable.CheckedTextView, attributeSet, me2VarV.r(), i, 0);
        try {
            if (me2VarV.s(R$styleable.CheckedTextView_checkMarkCompat) && (iN2 = me2VarV.n(R$styleable.CheckedTextView_checkMarkCompat, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.a;
                    checkedTextView2.setCheckMarkDrawable(p7.b(checkedTextView2.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                }
            } else if (me2VarV.s(R$styleable.CheckedTextView_android_checkMark) && (iN = me2VarV.n(R$styleable.CheckedTextView_android_checkMark, 0)) != 0) {
                CheckedTextView checkedTextView3 = this.a;
                checkedTextView3.setCheckMarkDrawable(p7.b(checkedTextView3.getContext(), iN));
            }
            if (me2VarV.s(R$styleable.CheckedTextView_checkMarkTint)) {
                wr.b(this.a, me2VarV.c(R$styleable.CheckedTextView_checkMarkTint));
            }
            if (me2VarV.s(R$styleable.CheckedTextView_checkMarkTintMode)) {
                wr.c(this.a, t60.e(me2VarV.k(R$styleable.CheckedTextView_checkMarkTintMode, -1), null));
            }
        } finally {
            me2VarV.w();
        }
    }

    public void e() {
        if (this.f) {
            this.f = false;
        } else {
            this.f = true;
            a();
        }
    }

    public void f(ColorStateList colorStateList) {
        this.b = colorStateList;
        this.d = true;
        a();
    }

    public void g(PorterDuff.Mode mode) {
        this.c = mode;
        this.e = true;
        a();
    }
}
