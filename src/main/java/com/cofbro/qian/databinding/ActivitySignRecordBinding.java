package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class ActivitySignRecordBinding implements ql2 {
    public final ImageView ivBack;
    public final LottieAnimationView lottieView;
    private final ConstraintLayout rootView;
    public final RecyclerView rvRecord;
    public final ConstraintLayout toolBar;
    public final TextView tvRecordTip;
    public final TextView tvTitle;

    private ActivitySignRecordBinding(ConstraintLayout constraintLayout, ImageView imageView, LottieAnimationView lottieAnimationView, RecyclerView recyclerView, ConstraintLayout constraintLayout2, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.ivBack = imageView;
        this.lottieView = lottieAnimationView;
        this.rvRecord = recyclerView;
        this.toolBar = constraintLayout2;
        this.tvRecordTip = textView;
        this.tvTitle = textView2;
    }

    public static ActivitySignRecordBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.iv_back;
        ImageView imageView = (ImageView) rl2.a(view, i);
        if (imageView != null) {
            i = R.id.lottie_view;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) rl2.a(view, i);
            if (lottieAnimationView != null) {
                i = R.id.rv_record;
                RecyclerView recyclerView = (RecyclerView) rl2.a(view, i);
                if (recyclerView != null) {
                    i = R.id.tool_bar;
                    ConstraintLayout constraintLayout = (ConstraintLayout) rl2.a(view, i);
                    if (constraintLayout != null) {
                        i = R.id.tv_record_tip;
                        TextView textView = (TextView) rl2.a(view, i);
                        if (textView != null) {
                            i = R.id.tv_title;
                            TextView textView2 = (TextView) rl2.a(view, i);
                            if (textView2 != null) {
                                return new ActivitySignRecordBinding((ConstraintLayout) view, imageView, lottieAnimationView, recyclerView, constraintLayout, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("96IufDrs9cvIrix6OvD3j5q9NGokouWCzqN9Rhe4sg==\n", "ustdD1OCkus=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ActivitySignRecordBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivitySignRecordBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_sign_record, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
