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
public final class ItemSearchfrendsListBinding implements ql2 {
    public final ImageView ivFriendIcon;
    private final ConstraintLayout rootView;
    public final TextView tvAddFriend;
    public final TextView tvFriendName;
    public final TextView tvFriendTip;

    private ItemSearchfrendsListBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.ivFriendIcon = imageView;
        this.tvAddFriend = textView;
        this.tvFriendName = textView2;
        this.tvFriendTip = textView3;
    }

    public static ItemSearchfrendsListBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.iv_friend_icon;
        ImageView imageView = (ImageView) rl2.a(view, i);
        if (imageView != null) {
            i = R.id.tv_add_friend;
            TextView textView = (TextView) rl2.a(view, i);
            if (textView != null) {
                i = R.id.tv_friend_name;
                TextView textView2 = (TextView) rl2.a(view, i);
                if (textView2 != null) {
                    i = R.id.tv_friend_tip;
                    TextView textView3 = (TextView) rl2.a(view, i);
                    if (textView3 != null) {
                        return new ItemSearchfrendsListBinding((ConstraintLayout) view, imageView, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("VJ/XtBpf9EVrk9WyGkP2ATmAzaIEEeQMbZ6EjjcLsw==\n", "Gfakx3Mxk2U=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ItemSearchfrendsListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemSearchfrendsListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_searchfrends_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
