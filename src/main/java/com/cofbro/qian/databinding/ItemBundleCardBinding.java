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
public final class ItemBundleCardBinding implements ql2 {
    public final ConstraintLayout bundleContainer;
    public final ImageView imageBundle;
    private final ConstraintLayout rootView;
    public final TextView textBundle;

    private ItemBundleCardBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, TextView textView) {
        this.rootView = constraintLayout;
        this.bundleContainer = constraintLayout2;
        this.imageBundle = imageView;
        this.textBundle = textView;
    }

    public static ItemBundleCardBinding bind(View view) throws Resources.NotFoundException {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.image_bundle;
        ImageView imageView = (ImageView) rl2.a(view, i);
        if (imageView != null) {
            i = R.id.text_bundle;
            TextView textView = (TextView) rl2.a(view, i);
            if (textView != null) {
                return new ItemBundleCardBinding(constraintLayout, constraintLayout, imageView, textView);
            }
        }
        throw new NullPointerException(n72.a("56ZM3IaCGf3Yqk7ahp4buYq5VsqYzAm03qcf5qvWXg==\n", "qs8/r+/sft0=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ItemBundleCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemBundleCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_bundle_card, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
