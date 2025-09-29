package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import com.cofbro.qian.view.HandledScrollView;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class FragmentProfileBinding implements ql2 {
    public final ConstraintLayout advice;
    public final TextView aiChat;
    public final ConstraintLayout allNotification;
    public final ConstraintLayout bindAccounts;
    public final ConstraintLayout checkUpdate;
    public final ConstraintLayout constraintLayout23;
    public final ConstraintLayout csMyInfo;
    public final HandledScrollView handledScrollView;
    public final ImageView imageView;
    public final ImageView imageView10;
    public final ImageView imageView11;
    public final ImageView imageView19;
    public final ImageView imageView2;
    public final ImageView imageView20;
    public final ImageView imageView21;
    public final ImageView ivProfileUserIcon;
    public final ConstraintLayout moreOptions;
    public final LinearLayout profileContainer;
    private final HandledScrollView rootView;
    public final ConstraintLayout signRecords;
    public final SwitchCompat signWithButton;
    public final TextView textView36;
    public final TextView textView43;
    public final TextView textView44;
    public final TextView textView46;
    public final TextView textView47;
    public final TextView tvLogin;
    public final TextView tvProfileEmail;
    public final TextView tvProfileId;
    public final TextView tvProfileUsername;

    private FragmentProfileBinding(HandledScrollView handledScrollView, ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, ConstraintLayout constraintLayout6, HandledScrollView handledScrollView2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, ImageView imageView8, ConstraintLayout constraintLayout7, LinearLayout linearLayout, ConstraintLayout constraintLayout8, SwitchCompat switchCompat, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10) {
        this.rootView = handledScrollView;
        this.advice = constraintLayout;
        this.aiChat = textView;
        this.allNotification = constraintLayout2;
        this.bindAccounts = constraintLayout3;
        this.checkUpdate = constraintLayout4;
        this.constraintLayout23 = constraintLayout5;
        this.csMyInfo = constraintLayout6;
        this.handledScrollView = handledScrollView2;
        this.imageView = imageView;
        this.imageView10 = imageView2;
        this.imageView11 = imageView3;
        this.imageView19 = imageView4;
        this.imageView2 = imageView5;
        this.imageView20 = imageView6;
        this.imageView21 = imageView7;
        this.ivProfileUserIcon = imageView8;
        this.moreOptions = constraintLayout7;
        this.profileContainer = linearLayout;
        this.signRecords = constraintLayout8;
        this.signWithButton = switchCompat;
        this.textView36 = textView2;
        this.textView43 = textView3;
        this.textView44 = textView4;
        this.textView46 = textView5;
        this.textView47 = textView6;
        this.tvLogin = textView7;
        this.tvProfileEmail = textView8;
        this.tvProfileId = textView9;
        this.tvProfileUsername = textView10;
    }

    public static FragmentProfileBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.advice;
        ConstraintLayout constraintLayout = (ConstraintLayout) rl2.a(view, i);
        if (constraintLayout != null) {
            i = R.id.aiChat;
            TextView textView = (TextView) rl2.a(view, i);
            if (textView != null) {
                i = R.id.all_notification;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) rl2.a(view, i);
                if (constraintLayout2 != null) {
                    i = R.id.bind_accounts;
                    ConstraintLayout constraintLayout3 = (ConstraintLayout) rl2.a(view, i);
                    if (constraintLayout3 != null) {
                        i = R.id.check_update;
                        ConstraintLayout constraintLayout4 = (ConstraintLayout) rl2.a(view, i);
                        if (constraintLayout4 != null) {
                            i = R.id.constraintLayout23;
                            ConstraintLayout constraintLayout5 = (ConstraintLayout) rl2.a(view, i);
                            if (constraintLayout5 != null) {
                                i = R.id.cs_my_info;
                                ConstraintLayout constraintLayout6 = (ConstraintLayout) rl2.a(view, i);
                                if (constraintLayout6 != null) {
                                    HandledScrollView handledScrollView = (HandledScrollView) view;
                                    i = R.id.imageView;
                                    ImageView imageView = (ImageView) rl2.a(view, i);
                                    if (imageView != null) {
                                        i = R.id.imageView10;
                                        ImageView imageView2 = (ImageView) rl2.a(view, i);
                                        if (imageView2 != null) {
                                            i = R.id.imageView11;
                                            ImageView imageView3 = (ImageView) rl2.a(view, i);
                                            if (imageView3 != null) {
                                                i = R.id.imageView19;
                                                ImageView imageView4 = (ImageView) rl2.a(view, i);
                                                if (imageView4 != null) {
                                                    i = R.id.imageView2;
                                                    ImageView imageView5 = (ImageView) rl2.a(view, i);
                                                    if (imageView5 != null) {
                                                        i = R.id.imageView20;
                                                        ImageView imageView6 = (ImageView) rl2.a(view, i);
                                                        if (imageView6 != null) {
                                                            i = R.id.imageView21;
                                                            ImageView imageView7 = (ImageView) rl2.a(view, i);
                                                            if (imageView7 != null) {
                                                                i = R.id.iv_profile_user_icon;
                                                                ImageView imageView8 = (ImageView) rl2.a(view, i);
                                                                if (imageView8 != null) {
                                                                    i = R.id.more_options;
                                                                    ConstraintLayout constraintLayout7 = (ConstraintLayout) rl2.a(view, i);
                                                                    if (constraintLayout7 != null) {
                                                                        i = R.id.profile_container;
                                                                        LinearLayout linearLayout = (LinearLayout) rl2.a(view, i);
                                                                        if (linearLayout != null) {
                                                                            i = R.id.sign_records;
                                                                            ConstraintLayout constraintLayout8 = (ConstraintLayout) rl2.a(view, i);
                                                                            if (constraintLayout8 != null) {
                                                                                i = R.id.sign_with_button;
                                                                                SwitchCompat switchCompat = (SwitchCompat) rl2.a(view, i);
                                                                                if (switchCompat != null) {
                                                                                    i = R.id.textView36;
                                                                                    TextView textView2 = (TextView) rl2.a(view, i);
                                                                                    if (textView2 != null) {
                                                                                        i = R.id.textView43;
                                                                                        TextView textView3 = (TextView) rl2.a(view, i);
                                                                                        if (textView3 != null) {
                                                                                            i = R.id.textView44;
                                                                                            TextView textView4 = (TextView) rl2.a(view, i);
                                                                                            if (textView4 != null) {
                                                                                                i = R.id.textView46;
                                                                                                TextView textView5 = (TextView) rl2.a(view, i);
                                                                                                if (textView5 != null) {
                                                                                                    i = R.id.textView47;
                                                                                                    TextView textView6 = (TextView) rl2.a(view, i);
                                                                                                    if (textView6 != null) {
                                                                                                        i = R.id.tvLogin;
                                                                                                        TextView textView7 = (TextView) rl2.a(view, i);
                                                                                                        if (textView7 != null) {
                                                                                                            i = R.id.tv_profile_email;
                                                                                                            TextView textView8 = (TextView) rl2.a(view, i);
                                                                                                            if (textView8 != null) {
                                                                                                                i = R.id.tv_profile_id;
                                                                                                                TextView textView9 = (TextView) rl2.a(view, i);
                                                                                                                if (textView9 != null) {
                                                                                                                    i = R.id.tv_profile_username;
                                                                                                                    TextView textView10 = (TextView) rl2.a(view, i);
                                                                                                                    if (textView10 != null) {
                                                                                                                        return new FragmentProfileBinding(handledScrollView, constraintLayout, textView, constraintLayout2, constraintLayout3, constraintLayout4, constraintLayout5, constraintLayout6, handledScrollView, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7, imageView8, constraintLayout7, linearLayout, constraintLayout8, switchCompat, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10);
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
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("lKtVHjJktCerp1cYMni2Y/m0TwgsKqRuraoGJB8w8w==\n", "2cImbVsK0wc=\n").concat(view.getResources().getResourceName(i)));
    }

    public static FragmentProfileBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public HandledScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentProfileBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_profile, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
