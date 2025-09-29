package com.cofbro.qian.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class DialogTipBinding implements ql2 {
    private final ConstraintLayout rootView;
    public final TextView tvNegative;
    public final TextView tvPositive;
    public final TextView tvTipDialogContent;
    public final TextView tvTipDialogTitle;
    public final View view2;
    public final View view3;

    private DialogTipBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view, View view2) {
        this.rootView = constraintLayout;
        this.tvNegative = textView;
        this.tvPositive = textView2;
        this.tvTipDialogContent = textView3;
        this.tvTipDialogTitle = textView4;
        this.view2 = view;
        this.view3 = view2;
    }

    public static DialogTipBinding bind(View view) {
        View viewA;
        View viewA2;
        int i = R.id.tv_negative;
        TextView textView = (TextView) rl2.a(view, i);
        if (textView != null) {
            i = R.id.tv_positive;
            TextView textView2 = (TextView) rl2.a(view, i);
            if (textView2 != null) {
                i = R.id.tv_tip_dialog_content;
                TextView textView3 = (TextView) rl2.a(view, i);
                if (textView3 != null) {
                    i = R.id.tv_tip_dialog_title;
                    TextView textView4 = (TextView) rl2.a(view, i);
                    if (textView4 != null && (viewA = rl2.a(view, (i = R.id.view2))) != null && (viewA2 = rl2.a(view, (i = R.id.view3))) != null) {
                        return new DialogTipBinding((ConstraintLayout) view, textView, textView2, textView3, textView4, viewA, viewA2);
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("3pZ2+XZBv4zhmnT/dl29yLOJbO9oD6/F55clw1sV+A==\n", "k/8Fih8v2Kw=\n").concat(view.getResources().getResourceName(i)));
    }

    public static DialogTipBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static DialogTipBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_tip, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
