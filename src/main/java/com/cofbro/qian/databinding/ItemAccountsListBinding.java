package com.cofbro.qian.databinding;

import android.content.res.Resources;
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
public final class ItemAccountsListBinding implements ql2 {
    public final ImageView ivTaskImage;
    private final ConstraintLayout rootView;
    public final TextView tvTimeLine;
    public final TextView tvTitle;

    private ItemAccountsListBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.ivTaskImage = imageView;
        this.tvTimeLine = textView;
        this.tvTitle = textView2;
    }

    public static ItemAccountsListBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.iv_task_image;
        ImageView imageView = (ImageView) rl2.a(view, i);
        if (imageView != null) {
            i = R.id.tv_time_line;
            TextView textView = (TextView) rl2.a(view, i);
            if (textView != null) {
                i = R.id.tv_title;
                TextView textView2 = (TextView) rl2.a(view, i);
                if (textView2 != null) {
                    return new ItemAccountsListBinding((ConstraintLayout) view, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException(n72.a("0BhPMaDPYwnvFE03oNNhTb0HVSe+gXNA6RkcC42bJA==\n", "nXE8QsmhBCk=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ItemAccountsListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemAccountsListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_accounts_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
