package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class FeedbackImagePickItemBinding implements ql2 {
    public final FrameLayout deleteButton;
    public final ImageView image;
    private final FrameLayout rootView;

    private FeedbackImagePickItemBinding(FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView) {
        this.rootView = frameLayout;
        this.deleteButton = frameLayout2;
        this.image = imageView;
    }

    public static FeedbackImagePickItemBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.delete_button;
        FrameLayout frameLayout = (FrameLayout) rl2.a(view, i);
        if (frameLayout != null) {
            i = R.id.image;
            ImageView imageView = (ImageView) rl2.a(view, i);
            if (imageView != null) {
                return new FeedbackImagePickItemBinding((FrameLayout) view, frameLayout, imageView);
            }
        }
        throw new NullPointerException(n72.a("tpffLcC5RiKJm90rwKVEZtuIxTve91Zrj5aMF+3tAQ==\n", "+/6sXqnXIQI=\n").concat(view.getResources().getResourceName(i)));
    }

    public static FeedbackImagePickItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static FeedbackImagePickItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.feedback_image_pick_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
