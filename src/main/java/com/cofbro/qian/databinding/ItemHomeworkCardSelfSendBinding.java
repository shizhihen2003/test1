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
public final class ItemHomeworkCardSelfSendBinding implements ql2 {
    public final ImageView avatar;
    public final ImageView imageView9;
    private final ConstraintLayout rootView;
    public final TextView textView17;
    public final TextView tvCookieCardContent;
    public final ConstraintLayout tvMessage;
    public final TextView tvTime;

    private ItemHomeworkCardSelfSendBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, ConstraintLayout constraintLayout2, TextView textView3) {
        this.rootView = constraintLayout;
        this.avatar = imageView;
        this.imageView9 = imageView2;
        this.textView17 = textView;
        this.tvCookieCardContent = textView2;
        this.tvMessage = constraintLayout2;
        this.tvTime = textView3;
    }

    public static ItemHomeworkCardSelfSendBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.avatar;
        ImageView imageView = (ImageView) rl2.a(view, i);
        if (imageView != null) {
            i = R.id.imageView9;
            ImageView imageView2 = (ImageView) rl2.a(view, i);
            if (imageView2 != null) {
                i = R.id.textView17;
                TextView textView = (TextView) rl2.a(view, i);
                if (textView != null) {
                    i = R.id.tv_cookie_card_content;
                    TextView textView2 = (TextView) rl2.a(view, i);
                    if (textView2 != null) {
                        i = R.id.tv_message;
                        ConstraintLayout constraintLayout = (ConstraintLayout) rl2.a(view, i);
                        if (constraintLayout != null) {
                            i = R.id.tv_time;
                            TextView textView3 = (TextView) rl2.a(view, i);
                            if (textView3 != null) {
                                return new ItemHomeworkCardSelfSendBinding((ConstraintLayout) view, imageView, imageView2, textView, textView2, constraintLayout, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("wm13ZO810Hn9YXVi7ynSPa9ybXLxe8Aw+2wkXsJhlw==\n", "jwQEF4Zbt1k=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ItemHomeworkCardSelfSendBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemHomeworkCardSelfSendBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_homework_card_self_send, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
