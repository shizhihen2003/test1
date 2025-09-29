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
public final class ItemChatNormalFriendBinding implements ql2 {
    public final ImageView avatar;
    private final ConstraintLayout rootView;
    public final TextView tvMessage;
    public final TextView tvTime;

    private ItemChatNormalFriendBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.avatar = imageView;
        this.tvMessage = textView;
        this.tvTime = textView2;
    }

    public static ItemChatNormalFriendBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.avatar;
        ImageView imageView = (ImageView) rl2.a(view, i);
        if (imageView != null) {
            i = R.id.tv_message;
            TextView textView = (TextView) rl2.a(view, i);
            if (textView != null) {
                i = R.id.tv_time;
                TextView textView2 = (TextView) rl2.a(view, i);
                if (textView2 != null) {
                    return new ItemChatNormalFriendBinding((ConstraintLayout) view, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException(n72.a("jVI/d1N3W1GyXj1xU2tZFeBNJWFNOUsYtFNsTX4jHA==\n", "wDtMBDoZPHE=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ItemChatNormalFriendBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemChatNormalFriendBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_chat_normal_friend, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
