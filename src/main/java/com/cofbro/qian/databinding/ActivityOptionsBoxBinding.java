package com.cofbro.qian.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class ActivityOptionsBoxBinding implements ql2 {
    public final ConstraintLayout groupChatSign;
    public final ImageView imageView12;
    public final ImageView imageView13;
    public final FloatingActionButton optionsBoxSetting;
    public final ConstraintLayout quickAnswer;
    private final ConstraintLayout rootView;
    public final TextView textView26;
    public final TextView textView27;
    public final TextView tvImConnectStatus;
    public final View tvImLine;

    private ActivityOptionsBoxBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, ImageView imageView2, FloatingActionButton floatingActionButton, ConstraintLayout constraintLayout3, TextView textView, TextView textView2, TextView textView3, View view) {
        this.rootView = constraintLayout;
        this.groupChatSign = constraintLayout2;
        this.imageView12 = imageView;
        this.imageView13 = imageView2;
        this.optionsBoxSetting = floatingActionButton;
        this.quickAnswer = constraintLayout3;
        this.textView26 = textView;
        this.textView27 = textView2;
        this.tvImConnectStatus = textView3;
        this.tvImLine = view;
    }

    public static ActivityOptionsBoxBinding bind(View view) {
        View viewA;
        int i = R.id.group_chat_sign;
        ConstraintLayout constraintLayout = (ConstraintLayout) rl2.a(view, i);
        if (constraintLayout != null) {
            i = R.id.imageView12;
            ImageView imageView = (ImageView) rl2.a(view, i);
            if (imageView != null) {
                i = R.id.imageView13;
                ImageView imageView2 = (ImageView) rl2.a(view, i);
                if (imageView2 != null) {
                    i = R.id.options_box_setting;
                    FloatingActionButton floatingActionButton = (FloatingActionButton) rl2.a(view, i);
                    if (floatingActionButton != null) {
                        i = R.id.quick_answer;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) rl2.a(view, i);
                        if (constraintLayout2 != null) {
                            i = R.id.textView26;
                            TextView textView = (TextView) rl2.a(view, i);
                            if (textView != null) {
                                i = R.id.textView27;
                                TextView textView2 = (TextView) rl2.a(view, i);
                                if (textView2 != null) {
                                    i = R.id.tv_im_connect_status;
                                    TextView textView3 = (TextView) rl2.a(view, i);
                                    if (textView3 != null && (viewA = rl2.a(view, (i = R.id.tv_im_line))) != null) {
                                        return new ActivityOptionsBoxBinding((ConstraintLayout) view, constraintLayout, imageView, imageView2, floatingActionButton, constraintLayout2, textView, textView2, textView3, viewA);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("sVbOY3VDTOeOWsxldV9Oo9xJ1HVrDVyuiFedWVgXCw==\n", "/D+9EBwtK8c=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ActivityOptionsBoxBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityOptionsBoxBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_options_box, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
