package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import com.cofbro.qian.view.GestureInputView;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class DialogGestureInputBinding implements ql2 {
    public final GestureInputView gestureInputView;
    private final ConstraintLayout rootView;

    private DialogGestureInputBinding(ConstraintLayout constraintLayout, GestureInputView gestureInputView) {
        this.rootView = constraintLayout;
        this.gestureInputView = gestureInputView;
    }

    public static DialogGestureInputBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.gestureInputView;
        GestureInputView gestureInputView = (GestureInputView) rl2.a(view, i);
        if (gestureInputView != null) {
            return new DialogGestureInputBinding((ConstraintLayout) view, gestureInputView);
        }
        throw new NullPointerException(n72.a("ip4Q5ErzUa+1khLiSu9T6+eBCvJUvUHms59D3menFg==\n", "x/djlyOdNo8=\n").concat(view.getResources().getResourceName(i)));
    }

    public static DialogGestureInputBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static DialogGestureInputBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_gesture_input, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
