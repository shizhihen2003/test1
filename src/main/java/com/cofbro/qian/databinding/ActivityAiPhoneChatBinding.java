package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.cofbro.qian.R;
import com.cofbro.qian.view.LineWaveVoiceView;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class ActivityAiPhoneChatBinding implements ql2 {
    public final ConstraintLayout aiVoiceContainer;
    public final LineWaveVoiceView aiVoiceView;
    public final ImageView ivChatControl;
    public final ImageView ivChatFinish;
    public final LottieAnimationView lottieView;
    private final ConstraintLayout rootView;
    public final TextView textView32;
    public final LottieAnimationView thinking;
    public final TextView tvAiChatTip;
    public final TextView tvChatStatus;
    public final LineWaveVoiceView userVoiceView;

    private ActivityAiPhoneChatBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, LineWaveVoiceView lineWaveVoiceView, ImageView imageView, ImageView imageView2, LottieAnimationView lottieAnimationView, TextView textView, LottieAnimationView lottieAnimationView2, TextView textView2, TextView textView3, LineWaveVoiceView lineWaveVoiceView2) {
        this.rootView = constraintLayout;
        this.aiVoiceContainer = constraintLayout2;
        this.aiVoiceView = lineWaveVoiceView;
        this.ivChatControl = imageView;
        this.ivChatFinish = imageView2;
        this.lottieView = lottieAnimationView;
        this.textView32 = textView;
        this.thinking = lottieAnimationView2;
        this.tvAiChatTip = textView2;
        this.tvChatStatus = textView3;
        this.userVoiceView = lineWaveVoiceView2;
    }

    public static ActivityAiPhoneChatBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.aiVoiceContainer;
        ConstraintLayout constraintLayout = (ConstraintLayout) rl2.a(view, i);
        if (constraintLayout != null) {
            i = R.id.aiVoiceView;
            LineWaveVoiceView lineWaveVoiceView = (LineWaveVoiceView) rl2.a(view, i);
            if (lineWaveVoiceView != null) {
                i = R.id.iv_chat_control;
                ImageView imageView = (ImageView) rl2.a(view, i);
                if (imageView != null) {
                    i = R.id.iv_chat_finish;
                    ImageView imageView2 = (ImageView) rl2.a(view, i);
                    if (imageView2 != null) {
                        i = R.id.lottie_view;
                        LottieAnimationView lottieAnimationView = (LottieAnimationView) rl2.a(view, i);
                        if (lottieAnimationView != null) {
                            i = R.id.textView32;
                            TextView textView = (TextView) rl2.a(view, i);
                            if (textView != null) {
                                i = R.id.thinking;
                                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) rl2.a(view, i);
                                if (lottieAnimationView2 != null) {
                                    i = R.id.tv_ai_chat_tip;
                                    TextView textView2 = (TextView) rl2.a(view, i);
                                    if (textView2 != null) {
                                        i = R.id.tv_chat_status;
                                        TextView textView3 = (TextView) rl2.a(view, i);
                                        if (textView3 != null) {
                                            i = R.id.userVoiceView;
                                            LineWaveVoiceView lineWaveVoiceView2 = (LineWaveVoiceView) rl2.a(view, i);
                                            if (lineWaveVoiceView2 != null) {
                                                return new ActivityAiPhoneChatBinding((ConstraintLayout) view, constraintLayout, lineWaveVoiceView, imageView, imageView2, lottieAnimationView, textView, lottieAnimationView2, textView2, textView3, lineWaveVoiceView2);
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
        throw new NullPointerException(n72.a("teakBGjF/lyK6qYCaNn8GNj5vhJ2i+4VjOf3PkWRuQ==\n", "+I/XdwGrmXw=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ActivityAiPhoneChatBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityAiPhoneChatBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_ai_phone_chat, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
