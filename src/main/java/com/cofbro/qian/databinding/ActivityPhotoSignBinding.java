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
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class ActivityPhotoSignBinding implements ql2 {
    public final ConstraintLayout appToolBar;
    public final ImageView ivBack;
    public final ImageView ivPhotoGallery;
    public final LottieAnimationView lottieView;
    public final SmartRefreshLayout refreshLayout;
    private final ConstraintLayout rootView;
    public final RecyclerView rvAttendance;
    public final TextView tvWorkTitle;

    private ActivityPhotoSignBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, ImageView imageView2, LottieAnimationView lottieAnimationView, SmartRefreshLayout smartRefreshLayout, RecyclerView recyclerView, TextView textView) {
        this.rootView = constraintLayout;
        this.appToolBar = constraintLayout2;
        this.ivBack = imageView;
        this.ivPhotoGallery = imageView2;
        this.lottieView = lottieAnimationView;
        this.refreshLayout = smartRefreshLayout;
        this.rvAttendance = recyclerView;
        this.tvWorkTitle = textView;
    }

    public static ActivityPhotoSignBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.app_tool_bar;
        ConstraintLayout constraintLayout = (ConstraintLayout) rl2.a(view, i);
        if (constraintLayout != null) {
            i = R.id.iv_back;
            ImageView imageView = (ImageView) rl2.a(view, i);
            if (imageView != null) {
                i = R.id.iv_photo_gallery;
                ImageView imageView2 = (ImageView) rl2.a(view, i);
                if (imageView2 != null) {
                    i = R.id.lottie_view;
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) rl2.a(view, i);
                    if (lottieAnimationView != null) {
                        i = R.id.refreshLayout;
                        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) rl2.a(view, i);
                        if (smartRefreshLayout != null) {
                            i = R.id.rv_attendance;
                            RecyclerView recyclerView = (RecyclerView) rl2.a(view, i);
                            if (recyclerView != null) {
                                i = R.id.tv_work_title;
                                TextView textView = (TextView) rl2.a(view, i);
                                if (textView != null) {
                                    return new ActivityPhotoSignBinding((ConstraintLayout) view, constraintLayout, imageView, imageView2, lottieAnimationView, smartRefreshLayout, recyclerView, textView);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("dXqxR/qUgb9KdrNB+oiD+xhlq1Hk2pH2THvifdfAxg==\n", "OBPCNJP65p8=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ActivityPhotoSignBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityPhotoSignBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_photo_sign, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
