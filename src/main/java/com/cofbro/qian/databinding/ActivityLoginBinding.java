package com.cofbro.qian.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import com.cofbro.qian.view.InputView;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class ActivityLoginBinding implements ql2 {
    public final InputView ipPassword;
    public final InputView ipUsername;
    public final ImageView logo;
    private final ConstraintLayout rootView;
    public final TextView textView3;
    public final TextView tvCreateNow;
    public final TextView tvForgetPassword;
    public final TextView tvLogin;
    public final TextView tvPhoneLogin;
    public final TextView tvTip;
    public final View view;

    private ActivityLoginBinding(ConstraintLayout constraintLayout, InputView inputView, InputView inputView2, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, View view) {
        this.rootView = constraintLayout;
        this.ipPassword = inputView;
        this.ipUsername = inputView2;
        this.logo = imageView;
        this.textView3 = textView;
        this.tvCreateNow = textView2;
        this.tvForgetPassword = textView3;
        this.tvLogin = textView4;
        this.tvPhoneLogin = textView5;
        this.tvTip = textView6;
        this.view = view;
    }

    public static ActivityLoginBinding bind(View view) {
        View viewA;
        int i = R.id.ip_password;
        InputView inputView = (InputView) rl2.a(view, i);
        if (inputView != null) {
            i = R.id.ip_username;
            InputView inputView2 = (InputView) rl2.a(view, i);
            if (inputView2 != null) {
                i = R.id.logo;
                ImageView imageView = (ImageView) rl2.a(view, i);
                if (imageView != null) {
                    i = R.id.textView3;
                    TextView textView = (TextView) rl2.a(view, i);
                    if (textView != null) {
                        i = R.id.tv_create_now;
                        TextView textView2 = (TextView) rl2.a(view, i);
                        if (textView2 != null) {
                            i = R.id.tv_forget_password;
                            TextView textView3 = (TextView) rl2.a(view, i);
                            if (textView3 != null) {
                                i = R.id.tvLogin;
                                TextView textView4 = (TextView) rl2.a(view, i);
                                if (textView4 != null) {
                                    i = R.id.tv_phone_login;
                                    TextView textView5 = (TextView) rl2.a(view, i);
                                    if (textView5 != null) {
                                        i = R.id.tv_tip;
                                        TextView textView6 = (TextView) rl2.a(view, i);
                                        if (textView6 != null && (viewA = rl2.a(view, (i = R.id.view))) != null) {
                                            return new ActivityLoginBinding((ConstraintLayout) view, inputView, inputView2, imageView, textView, textView2, textView3, textView4, textView5, textView6, viewA);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("lmLgE0LCXhOpbuIVQt5cV/t9+gVcjE5ar2OzKW+WGQ==\n", "2wuTYCusOTM=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ActivityLoginBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityLoginBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_login, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
