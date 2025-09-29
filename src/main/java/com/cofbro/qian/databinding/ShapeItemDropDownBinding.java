package com.cofbro.qian.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;

/* loaded from: classes.dex */
public final class ShapeItemDropDownBinding implements ql2 {
    private final TextView rootView;

    private ShapeItemDropDownBinding(TextView textView) {
        this.rootView = textView;
    }

    public static ShapeItemDropDownBinding bind(View view) {
        if (view != null) {
            return new ShapeItemDropDownBinding((TextView) view);
        }
        throw new NullPointerException(n72.a("ufOKl/HA01U=\n", "y5zl46eptiI=\n"));
    }

    public static ShapeItemDropDownBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public TextView getRoot() {
        return this.rootView;
    }

    public static ShapeItemDropDownBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.shape_item_drop_down, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
