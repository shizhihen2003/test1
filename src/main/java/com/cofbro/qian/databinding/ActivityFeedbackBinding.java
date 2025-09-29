package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import com.cofbro.qian.feedback.view.ImagePickerPreview;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class ActivityFeedbackBinding implements ql2 {
    public final EditText content;
    public final EditText emilorphone;
    public final ConstraintLayout feedToolBar;
    public final FrameLayout flSelectPictureAndVideo;
    public final ImagePickerPreview imagePickPreview;
    public final ImageView ivBack;
    public final LinearLayout llType;
    public final Spinner problemFrequncyTvType;
    private final LinearLayout rootView;
    public final ConstraintLayout subLlType;
    public final TextView subLlTypeTitle;
    public final Spinner subTvType;
    public final TextView textView31;
    public final ConstraintLayout timeSelectLl;
    public final TextView tvCommonSubmit;
    public final TextView tvFeedSendLogAndSubmit;
    public final TextView tvType;
    public final TextView tvWorkTitle;

    private ActivityFeedbackBinding(LinearLayout linearLayout, EditText editText, EditText editText2, ConstraintLayout constraintLayout, FrameLayout frameLayout, ImagePickerPreview imagePickerPreview, ImageView imageView, LinearLayout linearLayout2, Spinner spinner, ConstraintLayout constraintLayout2, TextView textView, Spinner spinner2, TextView textView2, ConstraintLayout constraintLayout3, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.rootView = linearLayout;
        this.content = editText;
        this.emilorphone = editText2;
        this.feedToolBar = constraintLayout;
        this.flSelectPictureAndVideo = frameLayout;
        this.imagePickPreview = imagePickerPreview;
        this.ivBack = imageView;
        this.llType = linearLayout2;
        this.problemFrequncyTvType = spinner;
        this.subLlType = constraintLayout2;
        this.subLlTypeTitle = textView;
        this.subTvType = spinner2;
        this.textView31 = textView2;
        this.timeSelectLl = constraintLayout3;
        this.tvCommonSubmit = textView3;
        this.tvFeedSendLogAndSubmit = textView4;
        this.tvType = textView5;
        this.tvWorkTitle = textView6;
    }

    public static ActivityFeedbackBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.content;
        EditText editText = (EditText) rl2.a(view, i);
        if (editText != null) {
            i = R.id.emilorphone;
            EditText editText2 = (EditText) rl2.a(view, i);
            if (editText2 != null) {
                i = R.id.feed_tool_bar;
                ConstraintLayout constraintLayout = (ConstraintLayout) rl2.a(view, i);
                if (constraintLayout != null) {
                    i = R.id.fl_select_picture_and_video;
                    FrameLayout frameLayout = (FrameLayout) rl2.a(view, i);
                    if (frameLayout != null) {
                        i = R.id.image_pick_preview;
                        ImagePickerPreview imagePickerPreview = (ImagePickerPreview) rl2.a(view, i);
                        if (imagePickerPreview != null) {
                            i = R.id.iv_back;
                            ImageView imageView = (ImageView) rl2.a(view, i);
                            if (imageView != null) {
                                i = R.id.llType;
                                LinearLayout linearLayout = (LinearLayout) rl2.a(view, i);
                                if (linearLayout != null) {
                                    i = R.id.problem_frequncy_tvType;
                                    Spinner spinner = (Spinner) rl2.a(view, i);
                                    if (spinner != null) {
                                        i = R.id.sub_llType;
                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) rl2.a(view, i);
                                        if (constraintLayout2 != null) {
                                            i = R.id.sub_llType_title;
                                            TextView textView = (TextView) rl2.a(view, i);
                                            if (textView != null) {
                                                i = R.id.sub_tvType;
                                                Spinner spinner2 = (Spinner) rl2.a(view, i);
                                                if (spinner2 != null) {
                                                    i = R.id.textView31;
                                                    TextView textView2 = (TextView) rl2.a(view, i);
                                                    if (textView2 != null) {
                                                        i = R.id.time_select_ll;
                                                        ConstraintLayout constraintLayout3 = (ConstraintLayout) rl2.a(view, i);
                                                        if (constraintLayout3 != null) {
                                                            i = R.id.tv_common_submit;
                                                            TextView textView3 = (TextView) rl2.a(view, i);
                                                            if (textView3 != null) {
                                                                i = R.id.tv_feed_send_log_and_submit;
                                                                TextView textView4 = (TextView) rl2.a(view, i);
                                                                if (textView4 != null) {
                                                                    i = R.id.tvType;
                                                                    TextView textView5 = (TextView) rl2.a(view, i);
                                                                    if (textView5 != null) {
                                                                        i = R.id.tv_work_title;
                                                                        TextView textView6 = (TextView) rl2.a(view, i);
                                                                        if (textView6 != null) {
                                                                            return new ActivityFeedbackBinding((LinearLayout) view, editText, editText2, constraintLayout, frameLayout, imagePickerPreview, imageView, linearLayout, spinner, constraintLayout2, textView, spinner2, textView2, constraintLayout3, textView3, textView4, textView5, textView6);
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
        throw new NullPointerException(n72.a("3oMfYKg1Gbjhjx1mqCkb/LOcBXa2ewnx54JMWoVhXg==\n", "k+psE8Fbfpg=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ActivityFeedbackBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ActivityFeedbackBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_feedback, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
