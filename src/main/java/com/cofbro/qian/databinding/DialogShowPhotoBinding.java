package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class DialogShowPhotoBinding implements ql2 {
    public final ImageView ivShowPhoto;
    private final ConstraintLayout rootView;
    public final ConstraintLayout showPhotoContainer;

    private DialogShowPhotoBinding(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.ivShowPhoto = imageView;
        this.showPhotoContainer = constraintLayout2;
    }

    public static DialogShowPhotoBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.iv_show_photo;
        ImageView imageView = (ImageView) rl2.a(view, i);
        if (imageView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            return new DialogShowPhotoBinding(constraintLayout, imageView, constraintLayout);
        }
        throw new NullPointerException(n72.a("LHCWObIVDJsTfJQ/sgkO30FvjC+sWxzSFXHFA59BSw==\n", "YRnlStt7a7s=\n").concat(view.getResources().getResourceName(i)));
    }

    public static DialogShowPhotoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static DialogShowPhotoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_show_photo, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
