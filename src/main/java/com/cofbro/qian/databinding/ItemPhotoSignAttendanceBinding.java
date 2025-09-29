package com.cofbro.qian.databinding;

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
public final class ItemPhotoSignAttendanceBinding implements ql2 {
    public final ImageView ivAttendanceAvatar;
    public final ImageView ivUploadImg;
    private final ConstraintLayout rootView;
    public final TextView tvAttendanceSubmitTime;
    public final TextView tvAttendanceUsername;
    public final View view6;

    private ItemPhotoSignAttendanceBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, View view) {
        this.rootView = constraintLayout;
        this.ivAttendanceAvatar = imageView;
        this.ivUploadImg = imageView2;
        this.tvAttendanceSubmitTime = textView;
        this.tvAttendanceUsername = textView2;
        this.view6 = view;
    }

    public static ItemPhotoSignAttendanceBinding bind(View view) {
        View viewA;
        int i = R.id.iv_attendance_avatar;
        ImageView imageView = (ImageView) rl2.a(view, i);
        if (imageView != null) {
            i = R.id.iv_upload_img;
            ImageView imageView2 = (ImageView) rl2.a(view, i);
            if (imageView2 != null) {
                i = R.id.tv_attendance_submit_time;
                TextView textView = (TextView) rl2.a(view, i);
                if (textView != null) {
                    i = R.id.tv_attendance_username;
                    TextView textView2 = (TextView) rl2.a(view, i);
                    if (textView2 != null && (viewA = rl2.a(view, (i = R.id.view6))) != null) {
                        return new ItemPhotoSignAttendanceBinding((ConstraintLayout) view, imageView, imageView2, textView, textView2, viewA);
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("rgnuQDs3mayRBexGOyub6MMW9FYleYnllwi9ehZj3g==\n", "42CdM1JZ/ow=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ItemPhotoSignAttendanceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemPhotoSignAttendanceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_photo_sign_attendance, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
