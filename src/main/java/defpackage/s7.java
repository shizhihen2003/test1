package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.appcompat.R$styleable;
import defpackage.ey1;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* loaded from: classes.dex */
public class s7 {
    public final TextView a;
    public ke2 b;
    public ke2 c;
    public ke2 d;
    public ke2 e;
    public ke2 f;
    public ke2 g;
    public ke2 h;
    public final t7 i;
    public int j = 0;
    public int k = -1;
    public Typeface l;
    public boolean m;

    public class a extends ey1.e {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ WeakReference c;

        public a(int i, int i2, WeakReference weakReference) {
            this.a = i;
            this.b = i2;
            this.c = weakReference;
        }

        @Override // ey1.e
        /* renamed from: onFontRetrievalFailed */
        public void c(int i) {
        }

        @Override // ey1.e
        /* renamed from: onFontRetrieved */
        public void d(Typeface typeface) {
            int i;
            if (Build.VERSION.SDK_INT >= 28 && (i = this.a) != -1) {
                typeface = f.a(typeface, i, (this.b & 2) != 0);
            }
            s7.this.n(this.c, typeface);
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ TextView a;
        public final /* synthetic */ Typeface b;
        public final /* synthetic */ int c;

        public b(TextView textView, Typeface typeface, int i) {
            this.a = textView;
            this.b = typeface;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.setTypeface(this.b, this.c);
        }
    }

    public static class c {
        public static Drawable[] a(TextView textView) {
            return textView.getCompoundDrawablesRelative();
        }

        public static void b(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        }

        public static void c(TextView textView, Locale locale) {
            textView.setTextLocale(locale);
        }
    }

    public static class d {
        public static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        public static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    public static class e {
        public static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        public static void b(TextView textView, int i, int i2, int i3, int i4) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
        }

        public static void c(TextView textView, int[] iArr, int i) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
        }

        public static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    public static class f {
        public static Typeface a(Typeface typeface, int i, boolean z) {
            return Typeface.create(typeface, i, z);
        }
    }

    public s7(TextView textView) {
        this.a = textView;
        this.i = new t7(textView);
    }

    public static ke2 d(Context context, h7 h7Var, int i) {
        ColorStateList colorStateListF = h7Var.f(context, i);
        if (colorStateListF == null) {
            return null;
        }
        ke2 ke2Var = new ke2();
        ke2Var.d = true;
        ke2Var.a = colorStateListF;
        return ke2Var;
    }

    public void A(int i, float f2) {
        if (fn2.b || l()) {
            return;
        }
        B(i, f2);
    }

    public final void B(int i, float f2) {
        this.i.t(i, f2);
    }

    public final void C(Context context, me2 me2Var) {
        String strO;
        this.j = me2Var.k(R$styleable.TextAppearance_android_textStyle, this.j);
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            int iK = me2Var.k(R$styleable.TextAppearance_android_textFontWeight, -1);
            this.k = iK;
            if (iK != -1) {
                this.j &= 2;
            }
        }
        if (!me2Var.s(R$styleable.TextAppearance_android_fontFamily) && !me2Var.s(R$styleable.TextAppearance_fontFamily)) {
            if (me2Var.s(R$styleable.TextAppearance_android_typeface)) {
                this.m = false;
                int iK2 = me2Var.k(R$styleable.TextAppearance_android_typeface, 1);
                if (iK2 == 1) {
                    this.l = Typeface.SANS_SERIF;
                    return;
                } else if (iK2 == 2) {
                    this.l = Typeface.SERIF;
                    return;
                } else {
                    if (iK2 != 3) {
                        return;
                    }
                    this.l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.l = null;
        int i2 = me2Var.s(R$styleable.TextAppearance_fontFamily) ? R$styleable.TextAppearance_fontFamily : R$styleable.TextAppearance_android_fontFamily;
        int i3 = this.k;
        int i4 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceJ = me2Var.j(i2, this.j, new a(i3, i4, new WeakReference(this.a)));
                if (typefaceJ != null) {
                    if (i < 28 || this.k == -1) {
                        this.l = typefaceJ;
                    } else {
                        this.l = f.a(Typeface.create(typefaceJ, 0), this.k, (this.j & 2) != 0);
                    }
                }
                this.m = this.l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.l != null || (strO = me2Var.o(i2)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.k == -1) {
            this.l = Typeface.create(strO, this.j);
        } else {
            this.l = f.a(Typeface.create(strO, 0), this.k, (this.j & 2) != 0);
        }
    }

    public final void a(Drawable drawable, ke2 ke2Var) {
        if (drawable == null || ke2Var == null) {
            return;
        }
        h7.i(drawable, ke2Var, this.a.getDrawableState());
    }

    public void b() {
        if (this.b != null || this.c != null || this.d != null || this.e != null) {
            Drawable[] compoundDrawables = this.a.getCompoundDrawables();
            a(compoundDrawables[0], this.b);
            a(compoundDrawables[1], this.c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.e);
        }
        if (this.f == null && this.g == null) {
            return;
        }
        Drawable[] drawableArrA = c.a(this.a);
        a(drawableArrA[0], this.f);
        a(drawableArrA[2], this.g);
    }

    public void c() {
        this.i.a();
    }

    public int e() {
        return this.i.f();
    }

    public int f() {
        return this.i.g();
    }

    public int g() {
        return this.i.h();
    }

    public int[] h() {
        return this.i.i();
    }

    public int i() {
        return this.i.j();
    }

    public ColorStateList j() {
        ke2 ke2Var = this.h;
        if (ke2Var != null) {
            return ke2Var.a;
        }
        return null;
    }

    public PorterDuff.Mode k() {
        ke2 ke2Var = this.h;
        if (ke2Var != null) {
            return ke2Var.b;
        }
        return null;
    }

    public boolean l() {
        return this.i.n();
    }

    public void m(AttributeSet attributeSet, int i) {
        boolean zA;
        boolean z;
        String strO;
        String strO2;
        boolean z2;
        Context context = this.a.getContext();
        h7 h7VarB = h7.b();
        me2 me2VarV = me2.v(context, attributeSet, R$styleable.AppCompatTextHelper, i, 0);
        TextView textView = this.a;
        tl2.p0(textView, textView.getContext(), R$styleable.AppCompatTextHelper, attributeSet, me2VarV.r(), i, 0);
        int iN = me2VarV.n(R$styleable.AppCompatTextHelper_android_textAppearance, -1);
        if (me2VarV.s(R$styleable.AppCompatTextHelper_android_drawableLeft)) {
            this.b = d(context, h7VarB, me2VarV.n(R$styleable.AppCompatTextHelper_android_drawableLeft, 0));
        }
        if (me2VarV.s(R$styleable.AppCompatTextHelper_android_drawableTop)) {
            this.c = d(context, h7VarB, me2VarV.n(R$styleable.AppCompatTextHelper_android_drawableTop, 0));
        }
        if (me2VarV.s(R$styleable.AppCompatTextHelper_android_drawableRight)) {
            this.d = d(context, h7VarB, me2VarV.n(R$styleable.AppCompatTextHelper_android_drawableRight, 0));
        }
        if (me2VarV.s(R$styleable.AppCompatTextHelper_android_drawableBottom)) {
            this.e = d(context, h7VarB, me2VarV.n(R$styleable.AppCompatTextHelper_android_drawableBottom, 0));
        }
        int i2 = Build.VERSION.SDK_INT;
        if (me2VarV.s(R$styleable.AppCompatTextHelper_android_drawableStart)) {
            this.f = d(context, h7VarB, me2VarV.n(R$styleable.AppCompatTextHelper_android_drawableStart, 0));
        }
        if (me2VarV.s(R$styleable.AppCompatTextHelper_android_drawableEnd)) {
            this.g = d(context, h7VarB, me2VarV.n(R$styleable.AppCompatTextHelper_android_drawableEnd, 0));
        }
        me2VarV.w();
        boolean z3 = this.a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (iN != -1) {
            me2 me2VarT = me2.t(context, iN, R$styleable.TextAppearance);
            if (z3 || !me2VarT.s(R$styleable.TextAppearance_textAllCaps)) {
                zA = false;
                z = false;
            } else {
                zA = me2VarT.a(R$styleable.TextAppearance_textAllCaps, false);
                z = true;
            }
            C(context, me2VarT);
            strO2 = me2VarT.s(R$styleable.TextAppearance_textLocale) ? me2VarT.o(R$styleable.TextAppearance_textLocale) : null;
            strO = (i2 < 26 || !me2VarT.s(R$styleable.TextAppearance_fontVariationSettings)) ? null : me2VarT.o(R$styleable.TextAppearance_fontVariationSettings);
            me2VarT.w();
        } else {
            zA = false;
            z = false;
            strO = null;
            strO2 = null;
        }
        me2 me2VarV2 = me2.v(context, attributeSet, R$styleable.TextAppearance, i, 0);
        if (z3 || !me2VarV2.s(R$styleable.TextAppearance_textAllCaps)) {
            z2 = z;
        } else {
            zA = me2VarV2.a(R$styleable.TextAppearance_textAllCaps, false);
            z2 = true;
        }
        if (me2VarV2.s(R$styleable.TextAppearance_textLocale)) {
            strO2 = me2VarV2.o(R$styleable.TextAppearance_textLocale);
        }
        if (i2 >= 26 && me2VarV2.s(R$styleable.TextAppearance_fontVariationSettings)) {
            strO = me2VarV2.o(R$styleable.TextAppearance_fontVariationSettings);
        }
        if (i2 >= 28 && me2VarV2.s(R$styleable.TextAppearance_android_textSize) && me2VarV2.f(R$styleable.TextAppearance_android_textSize, -1) == 0) {
            this.a.setTextSize(0, 0.0f);
        }
        C(context, me2VarV2);
        me2VarV2.w();
        if (!z3 && z2) {
            s(zA);
        }
        Typeface typeface = this.l;
        if (typeface != null) {
            if (this.k == -1) {
                this.a.setTypeface(typeface, this.j);
            } else {
                this.a.setTypeface(typeface);
            }
        }
        if (strO != null) {
            e.d(this.a, strO);
        }
        if (strO2 != null) {
            d.b(this.a, d.a(strO2));
        }
        this.i.o(attributeSet, i);
        if (fn2.b && this.i.j() != 0) {
            int[] iArrI = this.i.i();
            if (iArrI.length > 0) {
                if (e.a(this.a) != -1.0f) {
                    e.b(this.a, this.i.g(), this.i.f(), this.i.h(), 0);
                } else {
                    e.c(this.a, iArrI, 0);
                }
            }
        }
        me2 me2VarU = me2.u(context, attributeSet, R$styleable.AppCompatTextView);
        int iN2 = me2VarU.n(R$styleable.AppCompatTextView_drawableLeftCompat, -1);
        Drawable drawableC = iN2 != -1 ? h7VarB.c(context, iN2) : null;
        int iN3 = me2VarU.n(R$styleable.AppCompatTextView_drawableTopCompat, -1);
        Drawable drawableC2 = iN3 != -1 ? h7VarB.c(context, iN3) : null;
        int iN4 = me2VarU.n(R$styleable.AppCompatTextView_drawableRightCompat, -1);
        Drawable drawableC3 = iN4 != -1 ? h7VarB.c(context, iN4) : null;
        int iN5 = me2VarU.n(R$styleable.AppCompatTextView_drawableBottomCompat, -1);
        Drawable drawableC4 = iN5 != -1 ? h7VarB.c(context, iN5) : null;
        int iN6 = me2VarU.n(R$styleable.AppCompatTextView_drawableStartCompat, -1);
        Drawable drawableC5 = iN6 != -1 ? h7VarB.c(context, iN6) : null;
        int iN7 = me2VarU.n(R$styleable.AppCompatTextView_drawableEndCompat, -1);
        y(drawableC, drawableC2, drawableC3, drawableC4, drawableC5, iN7 != -1 ? h7VarB.c(context, iN7) : null);
        if (me2VarU.s(R$styleable.AppCompatTextView_drawableTint)) {
            ed2.h(this.a, me2VarU.c(R$styleable.AppCompatTextView_drawableTint));
        }
        if (me2VarU.s(R$styleable.AppCompatTextView_drawableTintMode)) {
            ed2.i(this.a, t60.e(me2VarU.k(R$styleable.AppCompatTextView_drawableTintMode, -1), null));
        }
        int iF = me2VarU.f(R$styleable.AppCompatTextView_firstBaselineToTopHeight, -1);
        int iF2 = me2VarU.f(R$styleable.AppCompatTextView_lastBaselineToBottomHeight, -1);
        int iF3 = me2VarU.f(R$styleable.AppCompatTextView_lineHeight, -1);
        me2VarU.w();
        if (iF != -1) {
            ed2.k(this.a, iF);
        }
        if (iF2 != -1) {
            ed2.l(this.a, iF2);
        }
        if (iF3 != -1) {
            ed2.m(this.a, iF3);
        }
    }

    public void n(WeakReference weakReference, Typeface typeface) {
        if (this.m) {
            this.l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                if (tl2.U(textView)) {
                    textView.post(new b(textView, typeface, this.j));
                } else {
                    textView.setTypeface(typeface, this.j);
                }
            }
        }
    }

    public void o(boolean z, int i, int i2, int i3, int i4) {
        if (fn2.b) {
            return;
        }
        c();
    }

    public void p() {
        b();
    }

    public void q(Context context, int i) {
        String strO;
        me2 me2VarT = me2.t(context, i, R$styleable.TextAppearance);
        if (me2VarT.s(R$styleable.TextAppearance_textAllCaps)) {
            s(me2VarT.a(R$styleable.TextAppearance_textAllCaps, false));
        }
        int i2 = Build.VERSION.SDK_INT;
        if (me2VarT.s(R$styleable.TextAppearance_android_textSize) && me2VarT.f(R$styleable.TextAppearance_android_textSize, -1) == 0) {
            this.a.setTextSize(0, 0.0f);
        }
        C(context, me2VarT);
        if (i2 >= 26 && me2VarT.s(R$styleable.TextAppearance_fontVariationSettings) && (strO = me2VarT.o(R$styleable.TextAppearance_fontVariationSettings)) != null) {
            e.d(this.a, strO);
        }
        me2VarT.w();
        Typeface typeface = this.l;
        if (typeface != null) {
            this.a.setTypeface(typeface, this.j);
        }
    }

    public void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        n70.f(editorInfo, textView.getText());
    }

    public void s(boolean z) {
        this.a.setAllCaps(z);
    }

    public void t(int i, int i2, int i3, int i4) {
        this.i.p(i, i2, i3, i4);
    }

    public void u(int[] iArr, int i) {
        this.i.q(iArr, i);
    }

    public void v(int i) {
        this.i.r(i);
    }

    public void w(ColorStateList colorStateList) {
        if (this.h == null) {
            this.h = new ke2();
        }
        ke2 ke2Var = this.h;
        ke2Var.a = colorStateList;
        ke2Var.d = colorStateList != null;
        z();
    }

    public void x(PorterDuff.Mode mode) {
        if (this.h == null) {
            this.h = new ke2();
        }
        ke2 ke2Var = this.h;
        ke2Var.b = mode;
        ke2Var.c = mode != null;
        z();
    }

    public final void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] drawableArrA = c.a(this.a);
            TextView textView = this.a;
            if (drawable5 == null) {
                drawable5 = drawableArrA[0];
            }
            if (drawable2 == null) {
                drawable2 = drawableArrA[1];
            }
            if (drawable6 == null) {
                drawable6 = drawableArrA[2];
            }
            if (drawable4 == null) {
                drawable4 = drawableArrA[3];
            }
            c.b(textView, drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] drawableArrA2 = c.a(this.a);
        Drawable drawable7 = drawableArrA2[0];
        if (drawable7 != null || drawableArrA2[2] != null) {
            TextView textView2 = this.a;
            if (drawable2 == null) {
                drawable2 = drawableArrA2[1];
            }
            Drawable drawable8 = drawableArrA2[2];
            if (drawable4 == null) {
                drawable4 = drawableArrA2[3];
            }
            c.b(textView2, drawable7, drawable2, drawable8, drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.a.getCompoundDrawables();
        TextView textView3 = this.a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    public final void z() {
        ke2 ke2Var = this.h;
        this.b = ke2Var;
        this.c = ke2Var;
        this.d = ke2Var;
        this.e = ke2Var;
        this.f = ke2Var;
        this.g = ke2Var;
    }
}
