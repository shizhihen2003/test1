package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import com.king.view.viewfinderview.ViewfinderView;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class ActivityScanBinding implements ql2 {
    public final ImageView ivFlashlight;
    public final ImageView ivScanBack;
    public final ImageView ivToPhoto;
    public final PreviewView previewView;
    private final ConstraintLayout rootView;
    public final ViewfinderView viewfinderView;

    private ActivityScanBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, PreviewView previewView, ViewfinderView viewfinderView) {
        this.rootView = constraintLayout;
        this.ivFlashlight = imageView;
        this.ivScanBack = imageView2;
        this.ivToPhoto = imageView3;
        this.previewView = previewView;
        this.viewfinderView = viewfinderView;
    }

    public static ActivityScanBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.ivFlashlight;
        ImageView imageView = (ImageView) rl2.a(view, i);
        if (imageView != null) {
            i = R.id.iv_scan_back;
            ImageView imageView2 = (ImageView) rl2.a(view, i);
            if (imageView2 != null) {
                i = R.id.iv_to_photo;
                ImageView imageView3 = (ImageView) rl2.a(view, i);
                if (imageView3 != null) {
                    i = R.id.previewView;
                    PreviewView previewView = (PreviewView) rl2.a(view, i);
                    if (previewView != null) {
                        i = R.id.viewfinderView;
                        ViewfinderView viewfinderView = (ViewfinderView) rl2.a(view, i);
                        if (viewfinderView != null) {
                            return new ActivityScanBinding((ConstraintLayout) view, imageView, imageView2, imageView3, previewView, viewfinderView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("oszXBvNJvT2dwNUA81W/ec/TzRDtB610m82EPN4d+g==\n", "76WkdZon2h0=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ActivityScanBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityScanBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_scan, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
