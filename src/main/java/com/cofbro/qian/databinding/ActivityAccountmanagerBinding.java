package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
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
public final class ActivityAccountmanagerBinding implements ql2 {
    public final NestedScrollView bottomSheet;
    public final ConstraintLayout constraintLayout;
    public final ConstraintLayout constraintLayout2;
    public final ConstraintLayout constraintLayout3;
    public final ConstraintLayout constraintLayout5;
    public final ConstraintLayout constraintLayout6;
    public final ConstraintLayout content;
    public final CoordinatorLayout coordinator;
    public final ConstraintLayout csContent;
    public final EditText etPassword;
    public final EditText etUsername;
    public final ImageView imageView19;
    public final ImageView imageView5;
    public final LottieAnimationView lottieView;
    public final RecyclerView recyclerView;
    private final CoordinatorLayout rootView;
    public final TextView textView4;
    public final TextView textView6;
    public final TextView textView7;
    public final TextView textView8;
    public final TextView textView9;
    public final ConstraintLayout toolbar;
    public final ImageView tvBack;
    public final TextView tvBinding;
    public final TextView tvTips;
    public final LinearLayout wrappedLinearLayout;

    private ActivityAccountmanagerBinding(CoordinatorLayout coordinatorLayout, NestedScrollView nestedScrollView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, ConstraintLayout constraintLayout6, CoordinatorLayout coordinatorLayout2, ConstraintLayout constraintLayout7, EditText editText, EditText editText2, ImageView imageView, ImageView imageView2, LottieAnimationView lottieAnimationView, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, ConstraintLayout constraintLayout8, ImageView imageView3, TextView textView6, TextView textView7, LinearLayout linearLayout) {
        this.rootView = coordinatorLayout;
        this.bottomSheet = nestedScrollView;
        this.constraintLayout = constraintLayout;
        this.constraintLayout2 = constraintLayout2;
        this.constraintLayout3 = constraintLayout3;
        this.constraintLayout5 = constraintLayout4;
        this.constraintLayout6 = constraintLayout5;
        this.content = constraintLayout6;
        this.coordinator = coordinatorLayout2;
        this.csContent = constraintLayout7;
        this.etPassword = editText;
        this.etUsername = editText2;
        this.imageView19 = imageView;
        this.imageView5 = imageView2;
        this.lottieView = lottieAnimationView;
        this.recyclerView = recyclerView;
        this.textView4 = textView;
        this.textView6 = textView2;
        this.textView7 = textView3;
        this.textView8 = textView4;
        this.textView9 = textView5;
        this.toolbar = constraintLayout8;
        this.tvBack = imageView3;
        this.tvBinding = textView6;
        this.tvTips = textView7;
        this.wrappedLinearLayout = linearLayout;
    }

    public static ActivityAccountmanagerBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.bottom_sheet;
        NestedScrollView nestedScrollView = (NestedScrollView) rl2.a(view, i);
        if (nestedScrollView != null) {
            i = R.id.constraintLayout;
            ConstraintLayout constraintLayout = (ConstraintLayout) rl2.a(view, i);
            if (constraintLayout != null) {
                i = R.id.constraintLayout2;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) rl2.a(view, i);
                if (constraintLayout2 != null) {
                    i = R.id.constraintLayout3;
                    ConstraintLayout constraintLayout3 = (ConstraintLayout) rl2.a(view, i);
                    if (constraintLayout3 != null) {
                        i = R.id.constraintLayout5;
                        ConstraintLayout constraintLayout4 = (ConstraintLayout) rl2.a(view, i);
                        if (constraintLayout4 != null) {
                            i = R.id.constraintLayout6;
                            ConstraintLayout constraintLayout5 = (ConstraintLayout) rl2.a(view, i);
                            if (constraintLayout5 != null) {
                                i = R.id.content;
                                ConstraintLayout constraintLayout6 = (ConstraintLayout) rl2.a(view, i);
                                if (constraintLayout6 != null) {
                                    CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
                                    i = R.id.cs_content;
                                    ConstraintLayout constraintLayout7 = (ConstraintLayout) rl2.a(view, i);
                                    if (constraintLayout7 != null) {
                                        i = R.id.et_password;
                                        EditText editText = (EditText) rl2.a(view, i);
                                        if (editText != null) {
                                            i = R.id.et_username;
                                            EditText editText2 = (EditText) rl2.a(view, i);
                                            if (editText2 != null) {
                                                i = R.id.imageView19;
                                                ImageView imageView = (ImageView) rl2.a(view, i);
                                                if (imageView != null) {
                                                    i = R.id.imageView5;
                                                    ImageView imageView2 = (ImageView) rl2.a(view, i);
                                                    if (imageView2 != null) {
                                                        i = R.id.lottie_view;
                                                        LottieAnimationView lottieAnimationView = (LottieAnimationView) rl2.a(view, i);
                                                        if (lottieAnimationView != null) {
                                                            i = R.id.recyclerView;
                                                            RecyclerView recyclerView = (RecyclerView) rl2.a(view, i);
                                                            if (recyclerView != null) {
                                                                i = R.id.textView4;
                                                                TextView textView = (TextView) rl2.a(view, i);
                                                                if (textView != null) {
                                                                    i = R.id.textView6;
                                                                    TextView textView2 = (TextView) rl2.a(view, i);
                                                                    if (textView2 != null) {
                                                                        i = R.id.textView7;
                                                                        TextView textView3 = (TextView) rl2.a(view, i);
                                                                        if (textView3 != null) {
                                                                            i = R.id.textView8;
                                                                            TextView textView4 = (TextView) rl2.a(view, i);
                                                                            if (textView4 != null) {
                                                                                i = R.id.textView9;
                                                                                TextView textView5 = (TextView) rl2.a(view, i);
                                                                                if (textView5 != null) {
                                                                                    i = R.id.toolbar;
                                                                                    ConstraintLayout constraintLayout8 = (ConstraintLayout) rl2.a(view, i);
                                                                                    if (constraintLayout8 != null) {
                                                                                        i = R.id.tv_back;
                                                                                        ImageView imageView3 = (ImageView) rl2.a(view, i);
                                                                                        if (imageView3 != null) {
                                                                                            i = R.id.tv_binding;
                                                                                            TextView textView6 = (TextView) rl2.a(view, i);
                                                                                            if (textView6 != null) {
                                                                                                i = R.id.tv_tips;
                                                                                                TextView textView7 = (TextView) rl2.a(view, i);
                                                                                                if (textView7 != null) {
                                                                                                    i = R.id.wrappedLinearLayout;
                                                                                                    LinearLayout linearLayout = (LinearLayout) rl2.a(view, i);
                                                                                                    if (linearLayout != null) {
                                                                                                        return new ActivityAccountmanagerBinding(coordinatorLayout, nestedScrollView, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, constraintLayout5, constraintLayout6, coordinatorLayout, constraintLayout7, editText, editText2, imageView, imageView2, lottieAnimationView, recyclerView, textView, textView2, textView3, textView4, textView5, constraintLayout8, imageView3, textView6, textView7, linearLayout);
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
            }
        }
        throw new NullPointerException(n72.a("YQfjqg3uVG9eC+GsDfJWKwwY+bwToEQmWAawkCC6Ew==\n", "LG6Q2WSAM08=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ActivityAccountmanagerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public CoordinatorLayout getRoot() {
        return this.rootView;
    }

    public static ActivityAccountmanagerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_accountmanager, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
