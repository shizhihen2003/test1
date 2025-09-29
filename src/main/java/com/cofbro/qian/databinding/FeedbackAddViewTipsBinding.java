package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class FeedbackAddViewTipsBinding implements ql2 {
    public final ImageView image;
    private final LinearLayout rootView;

    private FeedbackAddViewTipsBinding(LinearLayout linearLayout, ImageView imageView) {
        this.rootView = linearLayout;
        this.image = imageView;
    }

    public static FeedbackAddViewTipsBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.image;
        ImageView imageView = (ImageView) rl2.a(view, i);
        if (imageView != null) {
            return new FeedbackAddViewTipsBinding((LinearLayout) view, imageView);
        }
        throw new NullPointerException(n72.a("6Wu2zp7MDJrWZ7TIntAO3oR0rNiAghzT0Grl9LOYSw==\n", "pALFvfeia7o=\n").concat(view.getResources().getResourceName(i)));
    }

    public static FeedbackAddViewTipsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FeedbackAddViewTipsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.feedback_add_view_tips, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
