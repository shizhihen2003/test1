package com.cofbro.qian.rndevelop.searchbundle;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import com.cofbro.hymvvmutils.base.BaseActivity;
import com.cofbro.qian.databinding.ActivitySearchbundleBinding;
import com.cofbro.qian.rndevelop.searchbundle.SearchBundleActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import defpackage.af2;
import defpackage.e60;
import defpackage.g01;
import defpackage.ik2;
import defpackage.n72;
import defpackage.rt0;

/* loaded from: classes.dex */
public final class SearchBundleActivity extends BaseActivity<SearchBundleViewModel, ActivitySearchbundleBinding> {
    public BottomSheetBehavior a;
    public int b;

    public static final class a implements g01.a {
        public final /* synthetic */ ViewGroup.MarginLayoutParams a;
        public final /* synthetic */ SearchBundleActivity b;

        public a(ViewGroup.MarginLayoutParams marginLayoutParams, SearchBundleActivity searchBundleActivity) {
            this.a = marginLayoutParams;
            this.b = searchBundleActivity;
        }

        @Override // g01.a
        public void a(int i) {
            ViewGroup.MarginLayoutParams marginLayoutParams = this.a;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = i;
            }
            ActivitySearchbundleBinding activitySearchbundleBindingJ = SearchBundleActivity.J(this.b);
            CoordinatorLayout root = activitySearchbundleBindingJ != null ? activitySearchbundleBindingJ.getRoot() : null;
            if (root == null) {
                return;
            }
            root.setLayoutParams(this.a);
        }
    }

    public static final /* synthetic */ ActivitySearchbundleBinding J(SearchBundleActivity searchBundleActivity) {
        return searchBundleActivity.getBinding();
    }

    public static final boolean L(SearchBundleActivity searchBundleActivity, TextView textView, int i, KeyEvent keyEvent) {
        rt0.f(searchBundleActivity, n72.a("+RmGKh1o\n", "jXHvWTlYPZ8=\n"));
        if (i != 3) {
            return false;
        }
        searchBundleActivity.M();
        return false;
    }

    private final void N() {
        CoordinatorLayout root;
        ActivitySearchbundleBinding binding = getBinding();
        ViewGroup.LayoutParams layoutParams = (binding == null || (root = binding.getRoot()) == null) ? null : root.getLayoutParams();
        g01.a.n(this, new a(layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null, this));
    }

    public final void K() {
        EditText editText;
        NestedScrollView nestedScrollView;
        this.b = ik2.a(this) + e60.a(this, 50);
        ActivitySearchbundleBinding binding = getBinding();
        if (binding != null && (nestedScrollView = binding.bottomSheet) != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(nestedScrollView);
            this.a = bottomSheetBehaviorFrom;
            if (bottomSheetBehaviorFrom != null) {
                bottomSheetBehaviorFrom.setFitToContents(false);
                bottomSheetBehaviorFrom.setExpandedOffset(this.b);
                bottomSheetBehaviorFrom.setHalfExpandedRatio(0.5f);
                bottomSheetBehaviorFrom.setHideable(false);
                bottomSheetBehaviorFrom.setDraggable(true);
                bottomSheetBehaviorFrom.setPeekHeight(120);
                bottomSheetBehaviorFrom.setState(5);
            }
        }
        ActivitySearchbundleBinding binding2 = getBinding();
        if (binding2 == null || (editText = binding2.etBundleSearch) == null) {
            return;
        }
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: o02
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return SearchBundleActivity.L(this.a, textView, i, keyEvent);
            }
        });
    }

    public final void M() {
        af2.g(n72.a("ErZrocVK\n", "9gvLRGD3r5w=\n"));
    }

    @Override // com.cofbro.hymvvmutils.base.BaseActivity
    public void onActivityCreated(Bundle bundle) {
        N();
        K();
    }
}
