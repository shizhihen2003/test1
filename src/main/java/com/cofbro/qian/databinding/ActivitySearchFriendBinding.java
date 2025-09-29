package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class ActivitySearchFriendBinding implements ql2 {
    private final ConstraintLayout rootView;
    public final RecyclerView rvFriendSearch;
    public final EditText searchFriends;
    public final ImageView tvBack;
    public final TextView tvDelete;
    public final ConstraintLayout userSearchBar;

    private ActivitySearchFriendBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView, EditText editText, ImageView imageView, TextView textView, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.rvFriendSearch = recyclerView;
        this.searchFriends = editText;
        this.tvBack = imageView;
        this.tvDelete = textView;
        this.userSearchBar = constraintLayout2;
    }

    public static ActivitySearchFriendBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.rv_friend_search;
        RecyclerView recyclerView = (RecyclerView) rl2.a(view, i);
        if (recyclerView != null) {
            i = R.id.searchFriends;
            EditText editText = (EditText) rl2.a(view, i);
            if (editText != null) {
                i = R.id.tv_back;
                ImageView imageView = (ImageView) rl2.a(view, i);
                if (imageView != null) {
                    i = R.id.tv_delete;
                    TextView textView = (TextView) rl2.a(view, i);
                    if (textView != null) {
                        i = R.id.user_search_bar;
                        ConstraintLayout constraintLayout = (ConstraintLayout) rl2.a(view, i);
                        if (constraintLayout != null) {
                            return new ActivitySearchFriendBinding((ConstraintLayout) view, recyclerView, editText, imageView, textView, constraintLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("7o7nMHL6n4TRguU2cuadwIOR/SZstI/N14+0Cl+u2A==\n", "o+eUQxuU+KQ=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ActivitySearchFriendBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivitySearchFriendBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_search_friend, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
