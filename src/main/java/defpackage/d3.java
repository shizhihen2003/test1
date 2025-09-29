package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.c;
import com.cofbro.qian.R;

/* loaded from: classes.dex */
public final class d3 extends c {
    public TextView a;
    public TextView b;
    public ImageView c;

    public static final void s(tv1 tv1Var, d3 d3Var, ValueAnimator valueAnimator) {
        rt0.f(tv1Var, n72.a("7aaWpNelwcCs\n", "ycLkxaDEo6w=\n"));
        rt0.f(d3Var, n72.a("SqlsuwO2\n", "PsEFyCeGbMI=\n"));
        rt0.f(valueAnimator, n72.a("Yl2XLgY9CqM=\n", "AzP+Q2dJZdE=\n"));
        Object animatedValue = valueAnimator.getAnimatedValue();
        rt0.d(animatedValue, n72.a("Tx9jgVeiA0FPBXvNFaRCTEAZe80DrkJBTgQigwKtDg9VE3+IV6oNW00DYcM+rxY=\n", "IWoP7XfBYi8=\n"));
        i60.n((Drawable) tv1Var.a, ((Integer) animatedValue).intValue());
        ImageView imageView = d3Var.c;
        if (imageView != null) {
            imageView.setImageDrawable((Drawable) tv1Var.a);
        }
    }

    public static final void u(d3 d3Var, View view) {
        rt0.f(d3Var, n72.a("knGf77y8\n", "5hn2nJiMhMQ=\n"));
        d3Var.q(n72.a("S/AIwkPnGYxG\n", "fsY/8HrXK7s=\n"));
    }

    public static final void v(d3 d3Var, View view) {
        rt0.f(d3Var, n72.a("03cTjdMW\n", "px96/vcm+vo=\n"));
        d3Var.q(n72.a("U4j01+/OfbVclfTP6ZZ8+VSRr+TzkjDoVKjlxvHbFvVJneXK85o=\n", "O/yAp5z0Upo=\n"));
    }

    public static final void w(d3 d3Var, View view) {
        rt0.f(d3Var, n72.a("DHNTLvep\n", "eBs6XdOZ6Xc=\n"));
        d3Var.t();
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        rt0.f(context, n72.a("OlSxA1iKnw==\n", "WTvfdz3y6/0=\n"));
        super.onAttach(context);
        r();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View decorView;
        Resources resources;
        DisplayMetrics displayMetrics;
        rt0.f(layoutInflater, n72.a("NvGCqd9YHts=\n", "X5/kxb4se6k=\n"));
        Context context = getContext();
        Integer numValueOf = (context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? null : Integer.valueOf(displayMetrics.heightPixels - 100);
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null && (decorView = window.getDecorView()) != null) {
            decorView.setPadding(0, 0, 0, 0);
        }
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        if (attributes != null) {
            attributes.width = -1;
        }
        if (attributes != null) {
            attributes.height = numValueOf != null ? numValueOf.intValue() : -1;
        }
        if (attributes != null) {
            attributes.gravity = 80;
        }
        if (attributes != null) {
            attributes.windowAnimations = R.style.BottomDialogAnimation;
        }
        if (window != null) {
            window.setAttributes(attributes);
        }
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable());
        }
        View viewInflate = getLayoutInflater().inflate(R.layout.fragment_advice, viewGroup, false);
        this.a = (TextView) viewInflate.findViewById(R.id.tv_qq);
        this.b = (TextView) viewInflate.findViewById(R.id.tv_github);
        this.c = (ImageView) viewInflate.findViewById(R.id.iv_advice_qq_group);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        rt0.f(view, n72.a("cRXApA==\n", "B3yl07/6BY8=\n"));
        TextView textView = this.a;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: z2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    d3.u(this.a, view2);
                }
            });
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: a3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    d3.v(this.a, view2);
                }
            });
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: b3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    d3.w(this.a, view2);
                }
            });
        }
    }

    public final void q(String str) {
        Context context = getContext();
        ClipboardManager clipboardManager = (ClipboardManager) (context != null ? context.getSystemService(n72.a("2beL0Ow9et/e\n", "utvioI5SG60=\n")) : null);
        ClipData clipDataNewPlainText = ClipData.newPlainText(n72.a("lLYw6Q==\n", "5d9Rh3Bm0TM=\n"), str);
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(clipDataNewPlainText);
        }
        af2.g(n72.a("1lq1/WUR+y2FCI+oJi+lQohy4pFreZYi1XC4\n", "M+0HGMGcHqU=\n"));
    }

    public final void r() {
        final tv1 tv1Var = new tv1();
        Context context = getContext();
        rt0.c(context);
        Drawable drawableD = yw.d(context, R.drawable.ic_qq);
        tv1Var.a = drawableD;
        if (drawableD != null) {
            Drawable drawableR = i60.r(drawableD);
            tv1Var.a = drawableR;
            i60.n(drawableR, -65536);
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.setImageDrawable((Drawable) tv1Var.a);
            }
            ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(getResources().getColor(R.color.appColor, null), Color.parseColor(n72.a("yISJAYH6IQ==\n", "67KxNrScR8s=\n")));
            valueAnimatorOfArgb.setRepeatMode(2);
            valueAnimatorOfArgb.setRepeatCount(-1);
            valueAnimatorOfArgb.setDuration(1200L);
            valueAnimatorOfArgb.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: c3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    d3.s(tv1Var, this, valueAnimator);
                }
            });
            valueAnimatorOfArgb.start();
        }
    }

    public final boolean t() {
        String strA = n72.a("x/vcjBhRa52o7OyrBlJhxrzbzKoxeU38q+iL1CBAWZg=\n", "/62+7XQmDKs=\n");
        Intent intent = new Intent();
        intent.setData(Uri.parse(n72.a("7oYOuqVkRSXnnB6lvDsEeeGeBZSyZEUirIYS+qRzFCPxm0K9oXVbc7C2WueTJBkQ8ppRpKQvSDnu\n0k2TtmZCe+GeEfDnR1o7psU5pKckGBDlhRC48DJvN/OHWufjcQ5lx5YRsaduQjKmxUm/oGxbCeWF\nELjwMm8h5pUepbwkGWDo0kyR\n", "g/d/1dUBK1Y=\n") + strA));
        try {
            startActivity(intent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
