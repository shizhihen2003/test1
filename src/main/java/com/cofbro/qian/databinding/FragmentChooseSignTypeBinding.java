package com.cofbro.qian.databinding;

import android.content.res.Resources;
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
public final class FragmentChooseSignTypeBinding implements ql2 {
    private final ConstraintLayout rootView;
    public final TextView textView12;
    public final TextView textView15;
    public final TextView tvSignDirectly;
    public final TextView tvSignWithCode;

    private FragmentChooseSignTypeBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = constraintLayout;
        this.textView12 = textView;
        this.textView15 = textView2;
        this.tvSignDirectly = textView3;
        this.tvSignWithCode = textView4;
    }

    public static FragmentChooseSignTypeBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.textView12;
        TextView textView = (TextView) rl2.a(view, i);
        if (textView != null) {
            i = R.id.textView15;
            TextView textView2 = (TextView) rl2.a(view, i);
            if (textView2 != null) {
                i = R.id.tv_sign_directly;
                TextView textView3 = (TextView) rl2.a(view, i);
                if (textView3 != null) {
                    i = R.id.tv_sign_with_code;
                    TextView textView4 = (TextView) rl2.a(view, i);
                    if (textView4 != null) {
                        return new FragmentChooseSignTypeBinding((ConstraintLayout) view, textView, textView2, textView3, textView4);
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("LPxutqIKj/0T8GywohaNuUHjdKC8RJ+0Ff09jI9eyA==\n", "YZUdxctk6N0=\n").concat(view.getResources().getResourceName(i)));
    }

    public static FragmentChooseSignTypeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentChooseSignTypeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_choose_sign_type, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
