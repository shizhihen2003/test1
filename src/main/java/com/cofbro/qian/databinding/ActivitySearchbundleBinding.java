package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class ActivitySearchbundleBinding implements ql2 {
    public final NestedScrollView bottomSheet;
    public final ConstraintLayout content;
    public final EditText etBundleSearch;
    public final LottieAnimationView lottieView;
    public final CoordinatorLayout main;
    public final RecyclerView recyclerView;
    private final CoordinatorLayout rootView;
    public final LinearLayout wrappedLinearLayout;

    private ActivitySearchbundleBinding(CoordinatorLayout coordinatorLayout, NestedScrollView nestedScrollView, ConstraintLayout constraintLayout, EditText editText, LottieAnimationView lottieAnimationView, CoordinatorLayout coordinatorLayout2, RecyclerView recyclerView, LinearLayout linearLayout) {
        this.rootView = coordinatorLayout;
        this.bottomSheet = nestedScrollView;
        this.content = constraintLayout;
        this.etBundleSearch = editText;
        this.lottieView = lottieAnimationView;
        this.main = coordinatorLayout2;
        this.recyclerView = recyclerView;
        this.wrappedLinearLayout = linearLayout;
    }

    public static ActivitySearchbundleBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.bottom_sheet;
        NestedScrollView nestedScrollView = (NestedScrollView) rl2.a(view, i);
        if (nestedScrollView != null) {
            i = R.id.content;
            ConstraintLayout constraintLayout = (ConstraintLayout) rl2.a(view, i);
            if (constraintLayout != null) {
                i = R.id.et_bundle_search;
                EditText editText = (EditText) rl2.a(view, i);
                if (editText != null) {
                    i = R.id.lottie_view;
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) rl2.a(view, i);
                    if (lottieAnimationView != null) {
                        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
                        i = R.id.recyclerView;
                        RecyclerView recyclerView = (RecyclerView) rl2.a(view, i);
                        if (recyclerView != null) {
                            i = R.id.wrappedLinearLayout;
                            LinearLayout linearLayout = (LinearLayout) rl2.a(view, i);
                            if (linearLayout != null) {
                                return new ActivitySearchbundleBinding(coordinatorLayout, nestedScrollView, constraintLayout, editText, lottieAnimationView, coordinatorLayout, recyclerView, linearLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("ixlmhzt7BaG0FWSBO2cH5eYGfJElNRXoshg1vRYvQg==\n", "xnAV9FIVYoE=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ActivitySearchbundleBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public CoordinatorLayout getRoot() {
        return this.rootView;
    }

    public static ActivitySearchbundleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_searchbundle, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
