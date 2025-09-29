package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.R$styleable;

/* loaded from: classes.dex */
public class l7 {
    public final ImageView a;
    public ke2 b;
    public ke2 c;
    public ke2 d;
    public int e = 0;

    public l7(ImageView imageView) {
        this.a = imageView;
    }

    public final boolean a(Drawable drawable) {
        if (this.d == null) {
            this.d = new ke2();
        }
        ke2 ke2Var = this.d;
        ke2Var.a();
        ColorStateList colorStateListA = cr0.a(this.a);
        if (colorStateListA != null) {
            ke2Var.d = true;
            ke2Var.a = colorStateListA;
        }
        PorterDuff.Mode modeB = cr0.b(this.a);
        if (modeB != null) {
            ke2Var.c = true;
            ke2Var.b = modeB;
        }
        if (!ke2Var.d && !ke2Var.c) {
            return false;
        }
        h7.i(drawable, ke2Var, this.a.getDrawableState());
        return true;
    }

    public void b() {
        if (this.a.getDrawable() != null) {
            this.a.getDrawable().setLevel(this.e);
        }
    }

    public void c() {
        Drawable drawable = this.a.getDrawable();
        if (drawable != null) {
            t60.b(drawable);
        }
        if (drawable != null) {
            if (l() && a(drawable)) {
                return;
            }
            ke2 ke2Var = this.c;
            if (ke2Var != null) {
                h7.i(drawable, ke2Var, this.a.getDrawableState());
                return;
            }
            ke2 ke2Var2 = this.b;
            if (ke2Var2 != null) {
                h7.i(drawable, ke2Var2, this.a.getDrawableState());
            }
        }
    }

    public ColorStateList d() {
        ke2 ke2Var = this.c;
        if (ke2Var != null) {
            return ke2Var.a;
        }
        return null;
    }

    public PorterDuff.Mode e() {
        ke2 ke2Var = this.c;
        if (ke2Var != null) {
            return ke2Var.b;
        }
        return null;
    }

    public boolean f() {
        return !(this.a.getBackground() instanceof RippleDrawable);
    }

    public void g(AttributeSet attributeSet, int i) {
        int iN;
        me2 me2VarV = me2.v(this.a.getContext(), attributeSet, R$styleable.AppCompatImageView, i, 0);
        ImageView imageView = this.a;
        tl2.p0(imageView, imageView.getContext(), R$styleable.AppCompatImageView, attributeSet, me2VarV.r(), i, 0);
        try {
            Drawable drawable = this.a.getDrawable();
            if (drawable == null && (iN = me2VarV.n(R$styleable.AppCompatImageView_srcCompat, -1)) != -1 && (drawable = p7.b(this.a.getContext(), iN)) != null) {
                this.a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                t60.b(drawable);
            }
            if (me2VarV.s(R$styleable.AppCompatImageView_tint)) {
                cr0.c(this.a, me2VarV.c(R$styleable.AppCompatImageView_tint));
            }
            if (me2VarV.s(R$styleable.AppCompatImageView_tintMode)) {
                cr0.d(this.a, t60.e(me2VarV.k(R$styleable.AppCompatImageView_tintMode, -1), null));
            }
            me2VarV.w();
        } catch (Throwable th) {
            me2VarV.w();
            throw th;
        }
    }

    public void h(Drawable drawable) {
        this.e = drawable.getLevel();
    }

    public void i(int i) {
        if (i != 0) {
            Drawable drawableB = p7.b(this.a.getContext(), i);
            if (drawableB != null) {
                t60.b(drawableB);
            }
            this.a.setImageDrawable(drawableB);
        } else {
            this.a.setImageDrawable(null);
        }
        c();
    }

    public void j(ColorStateList colorStateList) {
        if (this.c == null) {
            this.c = new ke2();
        }
        ke2 ke2Var = this.c;
        ke2Var.a = colorStateList;
        ke2Var.d = true;
        c();
    }

    public void k(PorterDuff.Mode mode) {
        if (this.c == null) {
            this.c = new ke2();
        }
        ke2 ke2Var = this.c;
        ke2Var.b = mode;
        ke2Var.c = true;
        c();
    }

    public final boolean l() {
        return this.b != null;
    }
}
