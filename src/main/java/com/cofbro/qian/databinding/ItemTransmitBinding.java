package com.cofbro.qian.databinding;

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
public final class ItemTransmitBinding implements ql2 {
    public final ImageView ivTransmitItemAvatar;
    private final ConstraintLayout rootView;
    public final TextView tvTransmitItemName;
    public final View view6;

    private ItemTransmitBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, View view) {
        this.rootView = constraintLayout;
        this.ivTransmitItemAvatar = imageView;
        this.tvTransmitItemName = textView;
        this.view6 = view;
    }

    public static ItemTransmitBinding bind(View view) {
        View viewA;
        int i = R.id.iv_transmit_item_avatar;
        ImageView imageView = (ImageView) rl2.a(view, i);
        if (imageView != null) {
            i = R.id.tv_transmit_item_name;
            TextView textView = (TextView) rl2.a(view, i);
            if (textView != null && (viewA = rl2.a(view, (i = R.id.view6))) != null) {
                return new ItemTransmitBinding((ConstraintLayout) view, imageView, textView, viewA);
            }
        }
        throw new NullPointerException(n72.a("Bqiv8lRuH6E5pK30VHId5Wu3teRKIA/oP6n8yHk6WA==\n", "S8HcgT0AeIE=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ItemTransmitBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemTransmitBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_transmit, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
