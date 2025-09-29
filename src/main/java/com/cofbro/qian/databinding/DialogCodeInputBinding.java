package com.cofbro.qian.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class DialogCodeInputBinding implements ql2 {
    private final ConstraintLayout rootView;
    public final EditText tvCodeInput;
    public final TextView tvDialogContent;
    public final TextView tvDialogTitle;
    public final TextView tvNegative;
    public final TextView tvPositive;
    public final View view2;
    public final View view3;

    private DialogCodeInputBinding(ConstraintLayout constraintLayout, EditText editText, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view, View view2) {
        this.rootView = constraintLayout;
        this.tvCodeInput = editText;
        this.tvDialogContent = textView;
        this.tvDialogTitle = textView2;
        this.tvNegative = textView3;
        this.tvPositive = textView4;
        this.view2 = view;
        this.view3 = view2;
    }

    public static DialogCodeInputBinding bind(View view) {
        View viewA;
        View viewA2;
        int i = R.id.tv_code_input;
        EditText editText = (EditText) rl2.a(view, i);
        if (editText != null) {
            i = R.id.tv_dialog_content;
            TextView textView = (TextView) rl2.a(view, i);
            if (textView != null) {
                i = R.id.tv_dialog_title;
                TextView textView2 = (TextView) rl2.a(view, i);
                if (textView2 != null) {
                    i = R.id.tv_negative;
                    TextView textView3 = (TextView) rl2.a(view, i);
                    if (textView3 != null) {
                        i = R.id.tv_positive;
                        TextView textView4 = (TextView) rl2.a(view, i);
                        if (textView4 != null && (viewA = rl2.a(view, (i = R.id.view2))) != null && (viewA2 = rl2.a(view, (i = R.id.view3))) != null) {
                            return new DialogCodeInputBinding((ConstraintLayout) view, editText, textView, textView2, textView3, textView4, viewA, viewA2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("O2hG+sHOnK8EZET8wdKe61Z3XOzfgIzmAmkVwOya2w==\n", "dgE1iaig+48=\n").concat(view.getResources().getResourceName(i)));
    }

    public static DialogCodeInputBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static DialogCodeInputBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_code_input, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
