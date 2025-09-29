package com.cofbro.qian.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class FragmentAdviceBinding implements ql2 {
    public final ImageView imageView8;
    public final ImageView ivAdviceQqGroup;
    public final ImageView ivRight;
    private final ConstraintLayout rootView;
    public final TextView textView10;
    public final TextView textView11;
    public final TextView textView13;
    public final TextView textView14;
    public final TextView textView16;
    public final TextView tvGithub;
    public final TextView tvQq;
    public final TextView tvTitle;
    public final View view5;

    private FragmentAdviceBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, View view) {
        this.rootView = constraintLayout;
        this.imageView8 = imageView;
        this.ivAdviceQqGroup = imageView2;
        this.ivRight = imageView3;
        this.textView10 = textView;
        this.textView11 = textView2;
        this.textView13 = textView3;
        this.textView14 = textView4;
        this.textView16 = textView5;
        this.tvGithub = textView6;
        this.tvQq = textView7;
        this.tvTitle = textView8;
        this.view5 = view;
    }

    public static FragmentAdviceBinding bind(View view) {
        View viewA;
        int i = R.id.imageView8;
        ImageView imageView = (ImageView) rl2.a(view, i);
        if (imageView != null) {
            i = R.id.iv_advice_qq_group;
            ImageView imageView2 = (ImageView) rl2.a(view, i);
            if (imageView2 != null) {
                i = R.id.iv_right;
                ImageView imageView3 = (ImageView) rl2.a(view, i);
                if (imageView3 != null) {
                    i = R.id.textView10;
                    TextView textView = (TextView) rl2.a(view, i);
                    if (textView != null) {
                        i = R.id.textView11;
                        TextView textView2 = (TextView) rl2.a(view, i);
                        if (textView2 != null) {
                            i = R.id.textView13;
                            TextView textView3 = (TextView) rl2.a(view, i);
                            if (textView3 != null) {
                                i = R.id.textView14;
                                TextView textView4 = (TextView) rl2.a(view, i);
                                if (textView4 != null) {
                                    i = R.id.textView16;
                                    TextView textView5 = (TextView) rl2.a(view, i);
                                    if (textView5 != null) {
                                        i = R.id.tv_github;
                                        TextView textView6 = (TextView) rl2.a(view, i);
                                        if (textView6 != null) {
                                            i = R.id.tv_qq;
                                            TextView textView7 = (TextView) rl2.a(view, i);
                                            if (textView7 != null) {
                                                i = R.id.tv_title;
                                                TextView textView8 = (TextView) rl2.a(view, i);
                                                if (textView8 != null && (viewA = rl2.a(view, (i = R.id.view5))) != null) {
                                                    return new FragmentAdviceBinding((ConstraintLayout) view, imageView, imageView2, imageView3, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, viewA);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("SHvM1/Ao7nZ3d87R8DTsMiVk1sHuZv4/cXqf7d18qQ==\n", "BRK/pJlGiVY=\n").concat(view.getResources().getResourceName(i)));
    }

    public static FragmentAdviceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentAdviceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_advice, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
