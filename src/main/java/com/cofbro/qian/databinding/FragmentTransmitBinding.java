package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class FragmentTransmitBinding implements ql2 {
    private final ConstraintLayout rootView;
    public final RecyclerView rvTransmit;

    private FragmentTransmitBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.rvTransmit = recyclerView;
    }

    public static FragmentTransmitBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.rv_transmit;
        RecyclerView recyclerView = (RecyclerView) rl2.a(view, i);
        if (recyclerView != null) {
            return new FragmentTransmitBinding((ConstraintLayout) view, recyclerView);
        }
        throw new NullPointerException(n72.a("spClF3nQfLuNnKcRecx+/9+PvwFnnmzyi5H2LVSEOw==\n", "//nWZBC+G5s=\n").concat(view.getResources().getResourceName(i)));
    }

    public static FragmentTransmitBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentTransmitBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_transmit, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
