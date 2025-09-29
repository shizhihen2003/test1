package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.RecyclerView;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class ActivityInputTipsBinding implements ql2 {
    public final ImageButton back;
    public final RecyclerView inputtipList;
    public final SearchView keyWord;
    private final LinearLayout rootView;

    private ActivityInputTipsBinding(LinearLayout linearLayout, ImageButton imageButton, RecyclerView recyclerView, SearchView searchView) {
        this.rootView = linearLayout;
        this.back = imageButton;
        this.inputtipList = recyclerView;
        this.keyWord = searchView;
    }

    public static ActivityInputTipsBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.back;
        ImageButton imageButton = (ImageButton) rl2.a(view, i);
        if (imageButton != null) {
            i = R.id.inputtip_list;
            RecyclerView recyclerView = (RecyclerView) rl2.a(view, i);
            if (recyclerView != null) {
                i = R.id.keyWord;
                SearchView searchView = (SearchView) rl2.a(view, i);
                if (searchView != null) {
                    return new ActivityInputTipsBinding((LinearLayout) view, imageButton, recyclerView, searchView);
                }
            }
        }
        throw new NullPointerException(n72.a("kdXFtp//E1Gu2cewn+MRFfzK36CBsQMYqNSWjLKrVA==\n", "3Ly2xfaRdHE=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ActivityInputTipsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ActivityInputTipsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_input_tips, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
