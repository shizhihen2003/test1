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
public final class ItemMessageListBinding implements ql2 {
    public final ImageView ivAvatar;
    private final ConstraintLayout rootView;
    public final TextView tvLastMessage;
    public final TextView tvTime;
    public final TextView tvUnreadMsgCount;
    public final TextView tvUsername;

    private ItemMessageListBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = constraintLayout;
        this.ivAvatar = imageView;
        this.tvLastMessage = textView;
        this.tvTime = textView2;
        this.tvUnreadMsgCount = textView3;
        this.tvUsername = textView4;
    }

    public static ItemMessageListBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.iv_avatar;
        ImageView imageView = (ImageView) rl2.a(view, i);
        if (imageView != null) {
            i = R.id.tv_last_message;
            TextView textView = (TextView) rl2.a(view, i);
            if (textView != null) {
                i = R.id.tv_time;
                TextView textView2 = (TextView) rl2.a(view, i);
                if (textView2 != null) {
                    i = R.id.tv_unread_msg_count;
                    TextView textView3 = (TextView) rl2.a(view, i);
                    if (textView3 != null) {
                        i = R.id.tv_username;
                        TextView textView4 = (TextView) rl2.a(view, i);
                        if (textView4 != null) {
                            return new ItemMessageListBinding((ConstraintLayout) view, imageView, textView, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("7BTMDQsQPdLTGM4LCww/loEL1hsVXi2b1RWfNyZEeg==\n", "oX2/fmJ+WvI=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ItemMessageListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemMessageListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_message_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
