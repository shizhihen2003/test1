package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.R$styleable;

/* loaded from: classes.dex */
public class r6 {
    public final View a;
    public ke2 d;
    public ke2 e;
    public ke2 f;
    public int c = -1;
    public final h7 b = h7.b();

    public r6(View view) {
        this.a = view;
    }

    public final boolean a(Drawable drawable) {
        if (this.f == null) {
            this.f = new ke2();
        }
        ke2 ke2Var = this.f;
        ke2Var.a();
        ColorStateList colorStateListS = tl2.s(this.a);
        if (colorStateListS != null) {
            ke2Var.d = true;
            ke2Var.a = colorStateListS;
        }
        PorterDuff.Mode modeT = tl2.t(this.a);
        if (modeT != null) {
            ke2Var.c = true;
            ke2Var.b = modeT;
        }
        if (!ke2Var.d && !ke2Var.c) {
            return false;
        }
        h7.i(drawable, ke2Var, this.a.getDrawableState());
        return true;
    }

    public void b() {
        Drawable background = this.a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            ke2 ke2Var = this.e;
            if (ke2Var != null) {
                h7.i(background, ke2Var, this.a.getDrawableState());
                return;
            }
            ke2 ke2Var2 = this.d;
            if (ke2Var2 != null) {
                h7.i(background, ke2Var2, this.a.getDrawableState());
            }
        }
    }

    public ColorStateList c() {
        ke2 ke2Var = this.e;
        if (ke2Var != null) {
            return ke2Var.a;
        }
        return null;
    }

    public PorterDuff.Mode d() {
        ke2 ke2Var = this.e;
        if (ke2Var != null) {
            return ke2Var.b;
        }
        return null;
    }

    public void e(AttributeSet attributeSet, int i) {
        me2 me2VarV = me2.v(this.a.getContext(), attributeSet, R$styleable.ViewBackgroundHelper, i, 0);
        View view = this.a;
        tl2.p0(view, view.getContext(), R$styleable.ViewBackgroundHelper, attributeSet, me2VarV.r(), i, 0);
        try {
            if (me2VarV.s(R$styleable.ViewBackgroundHelper_android_background)) {
                this.c = me2VarV.n(R$styleable.ViewBackgroundHelper_android_background, -1);
                ColorStateList colorStateListF = this.b.f(this.a.getContext(), this.c);
                if (colorStateListF != null) {
                    h(colorStateListF);
                }
            }
            if (me2VarV.s(R$styleable.ViewBackgroundHelper_backgroundTint)) {
                tl2.w0(this.a, me2VarV.c(R$styleable.ViewBackgroundHelper_backgroundTint));
            }
            if (me2VarV.s(R$styleable.ViewBackgroundHelper_backgroundTintMode)) {
                tl2.x0(this.a, t60.e(me2VarV.k(R$styleable.ViewBackgroundHelper_backgroundTintMode, -1), null));
            }
            me2VarV.w();
        } catch (Throwable th) {
            me2VarV.w();
            throw th;
        }
    }

    public void f(Drawable drawable) {
        this.c = -1;
        h(null);
        b();
    }

    public void g(int i) {
        this.c = i;
        h7 h7Var = this.b;
        h(h7Var != null ? h7Var.f(this.a.getContext(), i) : null);
        b();
    }

    public void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.d == null) {
                this.d = new ke2();
            }
            ke2 ke2Var = this.d;
            ke2Var.a = colorStateList;
            ke2Var.d = true;
        } else {
            this.d = null;
        }
        b();
    }

    public void i(ColorStateList colorStateList) {
        if (this.e == null) {
            this.e = new ke2();
        }
        ke2 ke2Var = this.e;
        ke2Var.a = colorStateList;
        ke2Var.d = true;
        b();
    }

    public void j(PorterDuff.Mode mode) {
        if (this.e == null) {
            this.e = new ke2();
        }
        ke2 ke2Var = this.e;
        ke2Var.b = mode;
        ke2Var.c = true;
        b();
    }

    public final boolean k() {
        return this.d != null;
    }
}
