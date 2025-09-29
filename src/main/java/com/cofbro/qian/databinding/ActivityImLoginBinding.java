package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class ActivityImLoginBinding implements ql2 {
    public final EditText etImEmail;
    public final EditText etImPassword;
    public final EditText etImUsername;
    public final ConstraintLayout imLoginContainer;
    public final LinearLayout registerTipsGroup;
    private final ConstraintLayout rootView;
    public final TextView textView19;
    public final TextView textView21;
    public final TextView textView22;
    public final TextView tvImLogin;
    public final TextView tvImRegister;
    public final TextView tvRegisterBottomTip;

    private ActivityImLoginBinding(ConstraintLayout constraintLayout, EditText editText, EditText editText2, EditText editText3, ConstraintLayout constraintLayout2, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.rootView = constraintLayout;
        this.etImEmail = editText;
        this.etImPassword = editText2;
        this.etImUsername = editText3;
        this.imLoginContainer = constraintLayout2;
        this.registerTipsGroup = linearLayout;
        this.textView19 = textView;
        this.textView21 = textView2;
        this.textView22 = textView3;
        this.tvImLogin = textView4;
        this.tvImRegister = textView5;
        this.tvRegisterBottomTip = textView6;
    }

    public static ActivityImLoginBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.et_im_email;
        EditText editText = (EditText) rl2.a(view, i);
        if (editText != null) {
            i = R.id.et_im_password;
            EditText editText2 = (EditText) rl2.a(view, i);
            if (editText2 != null) {
                i = R.id.et_im_username;
                EditText editText3 = (EditText) rl2.a(view, i);
                if (editText3 != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i = R.id.register_tips_group;
                    LinearLayout linearLayout = (LinearLayout) rl2.a(view, i);
                    if (linearLayout != null) {
                        i = R.id.textView19;
                        TextView textView = (TextView) rl2.a(view, i);
                        if (textView != null) {
                            i = R.id.textView21;
                            TextView textView2 = (TextView) rl2.a(view, i);
                            if (textView2 != null) {
                                i = R.id.textView22;
                                TextView textView3 = (TextView) rl2.a(view, i);
                                if (textView3 != null) {
                                    i = R.id.tv_im_login;
                                    TextView textView4 = (TextView) rl2.a(view, i);
                                    if (textView4 != null) {
                                        i = R.id.tv_im_register;
                                        TextView textView5 = (TextView) rl2.a(view, i);
                                        if (textView5 != null) {
                                            i = R.id.tv_register_bottom_tip;
                                            TextView textView6 = (TextView) rl2.a(view, i);
                                            if (textView6 != null) {
                                                return new ActivityImLoginBinding(constraintLayout, editText, editText2, editText3, constraintLayout, linearLayout, textView, textView2, textView3, textView4, textView5, textView6);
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
        throw new NullPointerException(n72.a("EN3viuuB1rgv0e2M653U/H3C9Zz1z8bxKdy8sMbVkQ==\n", "XbSc+YLvsZg=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ActivityImLoginBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityImLoginBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_im_login, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
