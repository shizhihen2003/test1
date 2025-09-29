package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class FragmentHomeBinding implements ql2 {
    public final ConstraintLayout appToolBar;
    public final ConstraintLayout csCourseSearchContainer;
    public final ConstraintLayout csUserInfoContainer;
    public final EditText etCourseSearch;
    public final ImageView ivScanBtn;
    public final ImageView ivUserAvtar;
    private final ConstraintLayout rootView;
    public final RecyclerView rvCourseList;
    public final TextView tvSearchCancel;
    public final TextView tvUserName;

    private FragmentHomeBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, EditText editText, ImageView imageView, ImageView imageView2, RecyclerView recyclerView, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.appToolBar = constraintLayout2;
        this.csCourseSearchContainer = constraintLayout3;
        this.csUserInfoContainer = constraintLayout4;
        this.etCourseSearch = editText;
        this.ivScanBtn = imageView;
        this.ivUserAvtar = imageView2;
        this.rvCourseList = recyclerView;
        this.tvSearchCancel = textView;
        this.tvUserName = textView2;
    }

    public static FragmentHomeBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.app_tool_bar;
        ConstraintLayout constraintLayout = (ConstraintLayout) rl2.a(view, i);
        if (constraintLayout != null) {
            i = R.id.cs_course_search_container;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) rl2.a(view, i);
            if (constraintLayout2 != null) {
                i = R.id.cs_user_info_container;
                ConstraintLayout constraintLayout3 = (ConstraintLayout) rl2.a(view, i);
                if (constraintLayout3 != null) {
                    i = R.id.et_course_search;
                    EditText editText = (EditText) rl2.a(view, i);
                    if (editText != null) {
                        i = R.id.iv_scan_btn;
                        ImageView imageView = (ImageView) rl2.a(view, i);
                        if (imageView != null) {
                            i = R.id.iv_user_avtar;
                            ImageView imageView2 = (ImageView) rl2.a(view, i);
                            if (imageView2 != null) {
                                i = R.id.rv_course_list;
                                RecyclerView recyclerView = (RecyclerView) rl2.a(view, i);
                                if (recyclerView != null) {
                                    i = R.id.tv_search_cancel;
                                    TextView textView = (TextView) rl2.a(view, i);
                                    if (textView != null) {
                                        i = R.id.tv_user_name;
                                        TextView textView2 = (TextView) rl2.a(view, i);
                                        if (textView2 != null) {
                                            return new FragmentHomeBinding((ConstraintLayout) view, constraintLayout, constraintLayout2, constraintLayout3, editText, imageView, imageView2, recyclerView, textView, textView2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("tPPjYUG64HWL/+FnQabiMdns+Xdf9PA8jfKwW2zupw==\n", "+ZqQEijUh1U=\n").concat(view.getResources().getResourceName(i)));
    }

    public static FragmentHomeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentHomeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_home, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
