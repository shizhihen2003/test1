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
public final class ItemMyDefaultMarkBinding implements ql2 {
    public final ImageView defaultMark;
    private final ConstraintLayout rootView;

    private ItemMyDefaultMarkBinding(ConstraintLayout constraintLayout, ImageView imageView) {
        this.rootView = constraintLayout;
        this.defaultMark = imageView;
    }

    public static ItemMyDefaultMarkBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.default_mark;
        ImageView imageView = (ImageView) rl2.a(view, i);
        if (imageView != null) {
            return new ItemMyDefaultMarkBinding((ConstraintLayout) view, imageView);
        }
        throw new NullPointerException(n72.a("9lK1owWiH8XJXrelBb4dgZtNr7Ub7A+Mz1PmmSj2WA==\n", "uzvG0GzMeOU=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ItemMyDefaultMarkBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemMyDefaultMarkBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_my_default_mark, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
