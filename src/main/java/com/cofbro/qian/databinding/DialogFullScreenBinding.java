package com.cofbro.qian.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;

/* loaded from: classes.dex */
public final class DialogFullScreenBinding implements ql2 {
    private final ConstraintLayout rootView;

    private DialogFullScreenBinding(ConstraintLayout constraintLayout) {
        this.rootView = constraintLayout;
    }

    public static DialogFullScreenBinding bind(View view) {
        if (view != null) {
            return new DialogFullScreenBinding((ConstraintLayout) view);
        }
        throw new NullPointerException(n72.a("r6m0BjlZtzc=\n", "3cbbcm8w0kA=\n"));
    }

    public static DialogFullScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static DialogFullScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_full_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
