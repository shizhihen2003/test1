package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class ItemSignDefaultMarkBinding implements ql2 {
    public final ImageView avatarDefault;
    private final ConstraintLayout rootView;

    private ItemSignDefaultMarkBinding(ConstraintLayout constraintLayout, ImageView imageView) {
        this.rootView = constraintLayout;
        this.avatarDefault = imageView;
    }

    public static ItemSignDefaultMarkBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.avatar_default;
        ImageView imageView = (ImageView) rl2.a(view, i);
        if (imageView != null) {
            return new ItemSignDefaultMarkBinding((ConstraintLayout) view, imageView);
        }
        throw new NullPointerException(n72.a("nwELtpqH06mgDQmwmpvR7fIeEaCEycPgpgBYjLfTlA==\n", "0mh4xfPptIk=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ItemSignDefaultMarkBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemSignDefaultMarkBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_sign_default_mark, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
