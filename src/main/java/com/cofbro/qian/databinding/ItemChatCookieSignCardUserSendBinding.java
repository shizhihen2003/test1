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
public final class ItemChatCookieSignCardUserSendBinding implements ql2 {
    public final ImageView avatar;
    public final ImageView imageView9;
    private final ConstraintLayout rootView;
    public final TextView textView17;
    public final TextView textView18;
    public final TextView tvCookieCardContent;
    public final ConstraintLayout tvMessage;
    public final TextView tvTime;

    private ItemChatCookieSignCardUserSendBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3, ConstraintLayout constraintLayout2, TextView textView4) {
        this.rootView = constraintLayout;
        this.avatar = imageView;
        this.imageView9 = imageView2;
        this.textView17 = textView;
        this.textView18 = textView2;
        this.tvCookieCardContent = textView3;
        this.tvMessage = constraintLayout2;
        this.tvTime = textView4;
    }

    public static ItemChatCookieSignCardUserSendBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.avatar;
        ImageView imageView = (ImageView) rl2.a(view, i);
        if (imageView != null) {
            i = R.id.imageView9;
            ImageView imageView2 = (ImageView) rl2.a(view, i);
            if (imageView2 != null) {
                i = R.id.textView17;
                TextView textView = (TextView) rl2.a(view, i);
                if (textView != null) {
                    i = R.id.textView18;
                    TextView textView2 = (TextView) rl2.a(view, i);
                    if (textView2 != null) {
                        i = R.id.tv_cookie_card_content;
                        TextView textView3 = (TextView) rl2.a(view, i);
                        if (textView3 != null) {
                            i = R.id.tv_message;
                            ConstraintLayout constraintLayout = (ConstraintLayout) rl2.a(view, i);
                            if (constraintLayout != null) {
                                i = R.id.tv_time;
                                TextView textView4 = (TextView) rl2.a(view, i);
                                if (textView4 != null) {
                                    return new ItemChatCookieSignCardUserSendBinding((ConstraintLayout) view, imageView, imageView2, textView, textView2, textView3, constraintLayout, textView4);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("wuXrkO4vaED96emW7jNqBK/68YbwYXgJ++S4qsN7Lw==\n", "j4yY44dBD2A=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ItemChatCookieSignCardUserSendBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemChatCookieSignCardUserSendBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_chat_cookie_sign_card_user_send, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
