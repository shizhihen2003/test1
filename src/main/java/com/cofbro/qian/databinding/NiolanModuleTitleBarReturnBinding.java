package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class NiolanModuleTitleBarReturnBinding implements ql2 {
    public final ImageView moduleA3ExtraIcon;
    public final ImageView moduleA3ReturnBtn;
    public final TextView moduleA3ReturnTitle;
    public final ImageView moduleA3RightIvDeriveBtn;
    public final ImageView moduleA3RightIvSettingBtn;
    public final TextView moduleA3RightTvText;
    private final FrameLayout rootView;
    public final FrameLayout titleBar;

    private NiolanModuleTitleBarReturnBinding(FrameLayout frameLayout, ImageView imageView, ImageView imageView2, TextView textView, ImageView imageView3, ImageView imageView4, TextView textView2, FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.moduleA3ExtraIcon = imageView;
        this.moduleA3ReturnBtn = imageView2;
        this.moduleA3ReturnTitle = textView;
        this.moduleA3RightIvDeriveBtn = imageView3;
        this.moduleA3RightIvSettingBtn = imageView4;
        this.moduleA3RightTvText = textView2;
        this.titleBar = frameLayout2;
    }

    public static NiolanModuleTitleBarReturnBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.module_a_3_extra_icon;
        ImageView imageView = (ImageView) rl2.a(view, i);
        if (imageView != null) {
            i = R.id.module_a_3_return_btn;
            ImageView imageView2 = (ImageView) rl2.a(view, i);
            if (imageView2 != null) {
                i = R.id.module_a_3_return_title;
                TextView textView = (TextView) rl2.a(view, i);
                if (textView != null) {
                    i = R.id.module_a_3_right_iv_derive_btn;
                    ImageView imageView3 = (ImageView) rl2.a(view, i);
                    if (imageView3 != null) {
                        i = R.id.module_a_3_right_iv_setting_btn;
                        ImageView imageView4 = (ImageView) rl2.a(view, i);
                        if (imageView4 != null) {
                            i = R.id.module_a_3_right_tv_text;
                            TextView textView2 = (TextView) rl2.a(view, i);
                            if (textView2 != null) {
                                FrameLayout frameLayout = (FrameLayout) view;
                                return new NiolanModuleTitleBarReturnBinding(frameLayout, imageView, imageView2, textView, imageView3, imageView4, textView2, frameLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("15mk5nUj/KTolabgdT/+4LqGvvBrbezt7pj33Fh3uw==\n", "mvDXlRxNm4Q=\n").concat(view.getResources().getResourceName(i)));
    }

    public static NiolanModuleTitleBarReturnBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static NiolanModuleTitleBarReturnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.niolan_module_title_bar_return, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
