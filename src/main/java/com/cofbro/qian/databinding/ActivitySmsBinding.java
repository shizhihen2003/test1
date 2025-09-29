package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import com.cofbro.qian.view.VerifyCodeView;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class ActivitySmsBinding implements ql2 {
    public final ImageView ivBack;
    private final ConstraintLayout rootView;
    public final TextView textView6;
    public final TextView textView7;
    public final TextView textView8;
    public final TextView tvCodeResend;
    public final TextView tvPhoneNumber;
    public final VerifyCodeView verifyCodeView;

    private ActivitySmsBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, VerifyCodeView verifyCodeView) {
        this.rootView = constraintLayout;
        this.ivBack = imageView;
        this.textView6 = textView;
        this.textView7 = textView2;
        this.textView8 = textView3;
        this.tvCodeResend = textView4;
        this.tvPhoneNumber = textView5;
        this.verifyCodeView = verifyCodeView;
    }

    public static ActivitySmsBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.iv_back;
        ImageView imageView = (ImageView) rl2.a(view, i);
        if (imageView != null) {
            i = R.id.textView6;
            TextView textView = (TextView) rl2.a(view, i);
            if (textView != null) {
                i = R.id.textView7;
                TextView textView2 = (TextView) rl2.a(view, i);
                if (textView2 != null) {
                    i = R.id.textView8;
                    TextView textView3 = (TextView) rl2.a(view, i);
                    if (textView3 != null) {
                        i = R.id.tv_code_resend;
                        TextView textView4 = (TextView) rl2.a(view, i);
                        if (textView4 != null) {
                            i = R.id.tv_phone_number;
                            TextView textView5 = (TextView) rl2.a(view, i);
                            if (textView5 != null) {
                                i = R.id.verifyCodeView;
                                VerifyCodeView verifyCodeView = (VerifyCodeView) rl2.a(view, i);
                                if (verifyCodeView != null) {
                                    return new ActivitySmsBinding((ConstraintLayout) view, imageView, textView, textView2, textView3, textView4, textView5, verifyCodeView);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("Z2mMu4T6qcRYZY69hOargAp2lq2atLmNXmjfgamu7g==\n", "KgD/yO2UzuQ=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ActivitySmsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivitySmsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_sms, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
