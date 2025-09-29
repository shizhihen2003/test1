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
public final class ItemHomeworkCardUserSendBinding implements ql2 {
    public final ImageView avatar;
    public final ImageView imageView9;
    private final ConstraintLayout rootView;
    public final TextView textView17;
    public final TextView tvCookieCardContent;
    public final ConstraintLayout tvMessage;
    public final TextView tvTime;

    private ItemHomeworkCardUserSendBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, ConstraintLayout constraintLayout2, TextView textView3) {
        this.rootView = constraintLayout;
        this.avatar = imageView;
        this.imageView9 = imageView2;
        this.textView17 = textView;
        this.tvCookieCardContent = textView2;
        this.tvMessage = constraintLayout2;
        this.tvTime = textView3;
    }

    public static ItemHomeworkCardUserSendBinding bind(View view) throws Resources.NotFoundException {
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
                                return new ItemHomeworkCardUserSendBinding((ConstraintLayout) view, imageView, imageView2, textView, textView2, constraintLayout, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("CVvWMZNfS0M2V9Q3k0NJB2REzCeNEVsKMFqFC74LDA==\n", "RDKlQvoxLGM=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ItemHomeworkCardUserSendBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemHomeworkCardUserSendBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_homework_card_user_send, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
