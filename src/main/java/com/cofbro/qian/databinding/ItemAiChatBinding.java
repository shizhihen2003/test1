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
public final class ItemAiChatBinding implements ql2 {
    public final ImageView icon;
    public final TextView message;
    private final ConstraintLayout rootView;
    public final TextView tvAiLoadingMsg;

    private ItemAiChatBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.icon = imageView;
        this.message = textView;
        this.tvAiLoadingMsg = textView2;
    }

    public static ItemAiChatBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.icon;
        ImageView imageView = (ImageView) rl2.a(view, i);
        if (imageView != null) {
            i = R.id.message;
            TextView textView = (TextView) rl2.a(view, i);
            if (textView != null) {
                i = R.id.tv_ai_loading_msg;
                TextView textView2 = (TextView) rl2.a(view, i);
                if (textView2 != null) {
                    return new ItemAiChatBinding((ConstraintLayout) view, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException(n72.a("+Hr6VelVw4XHdvhT6UnBwZVl4EP3G9PMwXupb8QBhA==\n", "tROJJoA7pKU=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ItemAiChatBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemAiChatBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_ai_chat, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
