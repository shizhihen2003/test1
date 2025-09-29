package com.cofbro.qian.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class DialogWaitBinding implements ql2 {
    public final LottieAnimationView animationView;
    public final ConstraintLayout csBottom;
    private final ConstraintLayout rootView;
    public final TextView tvCookieSignDialogContent;
    public final TextView tvCookieSignDialogTitle;
    public final TextView tvCookieSignNegative;
    public final TextView tvCookieSignPositive;
    public final TextView tvTipSure;
    public final View view4;

    private DialogWaitBinding(ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, View view) {
        this.rootView = constraintLayout;
        this.animationView = lottieAnimationView;
        this.csBottom = constraintLayout2;
        this.tvCookieSignDialogContent = textView;
        this.tvCookieSignDialogTitle = textView2;
        this.tvCookieSignNegative = textView3;
        this.tvCookieSignPositive = textView4;
        this.tvTipSure = textView5;
        this.view4 = view;
    }

    public static DialogWaitBinding bind(View view) {
        View viewA;
        int i = R.id.animationView;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) rl2.a(view, i);
        if (lottieAnimationView != null) {
            i = R.id.cs_bottom;
            ConstraintLayout constraintLayout = (ConstraintLayout) rl2.a(view, i);
            if (constraintLayout != null) {
                i = R.id.tv_cookie_sign_dialog_content;
                TextView textView = (TextView) rl2.a(view, i);
                if (textView != null) {
                    i = R.id.tv_cookie_sign_dialog_title;
                    TextView textView2 = (TextView) rl2.a(view, i);
                    if (textView2 != null) {
                        i = R.id.tv_cookie_sign_negative;
                        TextView textView3 = (TextView) rl2.a(view, i);
                        if (textView3 != null) {
                            i = R.id.tv_cookie_sign_positive;
                            TextView textView4 = (TextView) rl2.a(view, i);
                            if (textView4 != null) {
                                i = R.id.tv_tip_sure;
                                TextView textView5 = (TextView) rl2.a(view, i);
                                if (textView5 != null && (viewA = rl2.a(view, (i = R.id.view4))) != null) {
                                    return new DialogWaitBinding((ConstraintLayout) view, lottieAnimationView, constraintLayout, textView, textView2, textView3, textView4, textView5, viewA);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("qzzmG7drIqmUMOQdt3cg7cYj/A2pJTLgkj21IZo/ZQ==\n", "5lWVaN4FRYk=\n").concat(view.getResources().getResourceName(i)));
    }

    public static DialogWaitBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static DialogWaitBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_wait, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
