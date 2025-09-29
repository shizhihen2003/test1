package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class ItemInputtipsListBinding implements ql2 {
    public final LinearLayout adapterS;
    public final TextView adress;
    public final TextView name;
    private final LinearLayout rootView;

    private ItemInputtipsListBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.adapterS = linearLayout2;
        this.adress = textView;
        this.name = textView2;
    }

    public static ItemInputtipsListBinding bind(View view) throws Resources.NotFoundException {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.adress;
        TextView textView = (TextView) rl2.a(view, i);
        if (textView != null) {
            i = R.id.name;
            TextView textView2 = (TextView) rl2.a(view, i);
            if (textView2 != null) {
                return new ItemInputtipsListBinding(linearLayout, linearLayout, textView, textView2);
            }
        }
        throw new NullPointerException(n72.a("a0B5FkGUKc1UTHsQQYgriQZfYwBf2jmEUkEqLGzAbg==\n", "JikKZSj6Tu0=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ItemInputtipsListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ItemInputtipsListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_inputtips_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
