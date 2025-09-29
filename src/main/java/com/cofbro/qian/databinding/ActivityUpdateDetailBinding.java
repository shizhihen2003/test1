package com.cofbro.qian.databinding;

import android.content.res.Resources;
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
public final class ActivityUpdateDetailBinding implements ql2 {
    public final ConstraintLayout appTool;
    private final ConstraintLayout rootView;
    public final TextView textView23;
    public final ImageView tvDetailBack;
    public final TextView tvVersionDetailDetail;
    public final ImageView tvVersionDetailMask;
    public final TextView tvVersionDetailNumber;
    public final TextView tvVersionDetailTip;
    public final TextView tvVersionDetailTitle;
    public final TextView tvVersionDetailUpdate;

    private ActivityUpdateDetailBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, ImageView imageView, TextView textView2, ImageView imageView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.rootView = constraintLayout;
        this.appTool = constraintLayout2;
        this.textView23 = textView;
        this.tvDetailBack = imageView;
        this.tvVersionDetailDetail = textView2;
        this.tvVersionDetailMask = imageView2;
        this.tvVersionDetailNumber = textView3;
        this.tvVersionDetailTip = textView4;
        this.tvVersionDetailTitle = textView5;
        this.tvVersionDetailUpdate = textView6;
    }

    public static ActivityUpdateDetailBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.app_tool;
        ConstraintLayout constraintLayout = (ConstraintLayout) rl2.a(view, i);
        if (constraintLayout != null) {
            i = R.id.textView23;
            TextView textView = (TextView) rl2.a(view, i);
            if (textView != null) {
                i = R.id.tv_detail_back;
                ImageView imageView = (ImageView) rl2.a(view, i);
                if (imageView != null) {
                    i = R.id.tv_version_detail_detail;
                    TextView textView2 = (TextView) rl2.a(view, i);
                    if (textView2 != null) {
                        i = R.id.tv_version_detail_mask;
                        ImageView imageView2 = (ImageView) rl2.a(view, i);
                        if (imageView2 != null) {
                            i = R.id.tv_version_detail_number;
                            TextView textView3 = (TextView) rl2.a(view, i);
                            if (textView3 != null) {
                                i = R.id.tv_version_detail_tip;
                                TextView textView4 = (TextView) rl2.a(view, i);
                                if (textView4 != null) {
                                    i = R.id.tv_version_detail_title;
                                    TextView textView5 = (TextView) rl2.a(view, i);
                                    if (textView5 != null) {
                                        i = R.id.tv_version_detail_update;
                                        TextView textView6 = (TextView) rl2.a(view, i);
                                        if (textView6 != null) {
                                            return new ActivityUpdateDetailBinding((ConstraintLayout) view, constraintLayout, textView, imageView, textView2, imageView2, textView3, textView4, textView5, textView6);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("FVSzTPwTex0qWLFK/A95WXhLqVriXWtULFXgdtFHPA==\n", "WD3AP5V9HD0=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ActivityUpdateDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityUpdateDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_update_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
