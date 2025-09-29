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
public final class ItemHomeworkListBinding implements ql2 {
    public final ImageView ivHomework;
    private final ConstraintLayout rootView;
    public final TextView tvHomeworkStatus;
    public final TextView tvHomeworkTime;
    public final TextView tvHomeworkTitle;

    private ItemHomeworkListBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.ivHomework = imageView;
        this.tvHomeworkStatus = textView;
        this.tvHomeworkTime = textView2;
        this.tvHomeworkTitle = textView3;
    }

    public static ItemHomeworkListBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.iv_homework;
        ImageView imageView = (ImageView) rl2.a(view, i);
        if (imageView != null) {
            i = R.id.tv_homework_status;
            TextView textView = (TextView) rl2.a(view, i);
            if (textView != null) {
                i = R.id.tv_homework_time;
                TextView textView2 = (TextView) rl2.a(view, i);
                if (textView2 != null) {
                    i = R.id.tv_homework_title;
                    TextView textView3 = (TextView) rl2.a(view, i);
                    if (textView3 != null) {
                        return new ItemHomeworkListBinding((ConstraintLayout) view, imageView, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("dzezXwu6dc5IO7FZC6Z3ihooqUkV9GWHTjbgZSbuMg==\n", "Ol7ALGLUEu4=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ItemHomeworkListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemHomeworkListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_homework_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
