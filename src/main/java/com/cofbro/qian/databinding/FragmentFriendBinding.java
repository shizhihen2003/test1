package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.cofbro.qian.R;
import com.cofbro.qian.view.HandledScrollView;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class FragmentFriendBinding implements ql2 {
    public final ConstraintLayout constraintLayout9;
    public final TextView editText;
    public final HandledScrollView handledScrollView;
    public final ImageView ivMore;
    public final ImageView ivSelfAvatar;
    public final ImageView ivUserSearch;
    private final ConstraintLayout rootView;
    public final RecyclerView rvMessageList;
    public final RecyclerView rvUserList;
    public final ConstraintLayout toolBar;
    public final ConstraintLayout topAppBar;
    public final ImageView tvMock;
    public final TextView tvSelfUsername;
    public final TextView tvTitle;

    private FragmentFriendBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, HandledScrollView handledScrollView, ImageView imageView, ImageView imageView2, ImageView imageView3, RecyclerView recyclerView, RecyclerView recyclerView2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ImageView imageView4, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.constraintLayout9 = constraintLayout2;
        this.editText = textView;
        this.handledScrollView = handledScrollView;
        this.ivMore = imageView;
        this.ivSelfAvatar = imageView2;
        this.ivUserSearch = imageView3;
        this.rvMessageList = recyclerView;
        this.rvUserList = recyclerView2;
        this.toolBar = constraintLayout3;
        this.topAppBar = constraintLayout4;
        this.tvMock = imageView4;
        this.tvSelfUsername = textView2;
        this.tvTitle = textView3;
    }

    public static FragmentFriendBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.constraintLayout9;
        ConstraintLayout constraintLayout = (ConstraintLayout) rl2.a(view, i);
        if (constraintLayout != null) {
            i = R.id.editText;
            TextView textView = (TextView) rl2.a(view, i);
            if (textView != null) {
                i = R.id.handledScrollView;
                HandledScrollView handledScrollView = (HandledScrollView) rl2.a(view, i);
                if (handledScrollView != null) {
                    i = R.id.iv_more;
                    ImageView imageView = (ImageView) rl2.a(view, i);
                    if (imageView != null) {
                        i = R.id.iv_self_avatar;
                        ImageView imageView2 = (ImageView) rl2.a(view, i);
                        if (imageView2 != null) {
                            i = R.id.iv_user_search;
                            ImageView imageView3 = (ImageView) rl2.a(view, i);
                            if (imageView3 != null) {
                                i = R.id.rv_message_list;
                                RecyclerView recyclerView = (RecyclerView) rl2.a(view, i);
                                if (recyclerView != null) {
                                    i = R.id.rv_user_list;
                                    RecyclerView recyclerView2 = (RecyclerView) rl2.a(view, i);
                                    if (recyclerView2 != null) {
                                        i = R.id.tool_bar;
                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) rl2.a(view, i);
                                        if (constraintLayout2 != null) {
                                            i = R.id.top_app_bar;
                                            ConstraintLayout constraintLayout3 = (ConstraintLayout) rl2.a(view, i);
                                            if (constraintLayout3 != null) {
                                                i = R.id.tv_mock;
                                                ImageView imageView4 = (ImageView) rl2.a(view, i);
                                                if (imageView4 != null) {
                                                    i = R.id.tv_self_username;
                                                    TextView textView2 = (TextView) rl2.a(view, i);
                                                    if (textView2 != null) {
                                                        i = R.id.tv_title;
                                                        TextView textView3 = (TextView) rl2.a(view, i);
                                                        if (textView3 != null) {
                                                            return new FragmentFriendBinding((ConstraintLayout) view, constraintLayout, textView, handledScrollView, imageView, imageView2, imageView3, recyclerView, recyclerView2, constraintLayout2, constraintLayout3, imageView4, textView2, textView3);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("hI6kc+apxx+7gqZ15rXFW+mRvmX459dWvY/3Scv9gA==\n", "yefXAI/HoD8=\n").concat(view.getResources().getResourceName(i)));
    }

    public static FragmentFriendBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentFriendBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_friend, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
