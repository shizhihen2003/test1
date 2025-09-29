package com.cofbro.qian.databinding;

import android.content.res.Resources;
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
public final class DialogQuickAnswerWaitingBinding implements ql2 {
    public final LottieAnimationView animationView;
    private final ConstraintLayout rootView;
    public final TextView textView28;
    public final TextView tvQuickAnswerCancel;

    private DialogQuickAnswerWaitingBinding(ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.animationView = lottieAnimationView;
        this.textView28 = textView;
        this.tvQuickAnswerCancel = textView2;
    }

    public static DialogQuickAnswerWaitingBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.animationView;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) rl2.a(view, i);
        if (lottieAnimationView != null) {
            i = R.id.textView28;
            TextView textView = (TextView) rl2.a(view, i);
            if (textView != null) {
                i = R.id.tv_quick_answer_cancel;
                TextView textView2 = (TextView) rl2.a(view, i);
                if (textView2 != null) {
                    return new DialogQuickAnswerWaitingBinding((ConstraintLayout) view, lottieAnimationView, textView, textView2);
                }
            }
        }
        throw new NullPointerException(n72.a("LQsZXq9DsCISBxtYr1+yZkAUA0ixDaBrFApKZIIX9w==\n", "YGJqLcYt1wI=\n").concat(view.getResources().getResourceName(i)));
    }

    public static DialogQuickAnswerWaitingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static DialogQuickAnswerWaitingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_quick_answer_waiting, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
