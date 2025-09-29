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
public final class FragmentFriendRequestBinding implements ql2 {
    private final ConstraintLayout rootView;
    public final RecyclerView rvContent;

    private FragmentFriendRequestBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.rvContent = recyclerView;
    }

    public static FragmentFriendRequestBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.rv_content;
        RecyclerView recyclerView = (RecyclerView) rl2.a(view, i);
        if (recyclerView != null) {
            return new FragmentFriendRequestBinding((ConstraintLayout) view, recyclerView);
        }
        throw new NullPointerException(n72.a("YVoDfM9pBu9eVgF6z3UEqwxFGWrRJxamWFtQRuI9QQ==\n", "LDNwD6YHYc8=\n").concat(view.getResources().getResourceName(i)));
    }

    public static FragmentFriendRequestBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentFriendRequestBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_friend_request, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
