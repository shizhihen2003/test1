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
public final class ItemFriendListBinding implements ql2 {
    public final ImageView ivAvatar;
    private final ConstraintLayout rootView;
    public final TextView tvUsername;

    private ItemFriendListBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView) {
        this.rootView = constraintLayout;
        this.ivAvatar = imageView;
        this.tvUsername = textView;
    }

    public static ItemFriendListBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.iv_avatar;
        ImageView imageView = (ImageView) rl2.a(view, i);
        if (imageView != null) {
            i = R.id.tv_username;
            TextView textView = (TextView) rl2.a(view, i);
            if (textView != null) {
                return new ItemFriendListBinding((ConstraintLayout) view, imageView, textView);
            }
        }
        throw new NullPointerException(n72.a("I71OyqS7THMcsUzMpKdON06iVNy69Vw6Grwd8InvCw==\n", "btQ9uc3VK1M=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ItemFriendListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemFriendListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_friend_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
