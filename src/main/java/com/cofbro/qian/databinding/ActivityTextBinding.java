package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class ActivityTextBinding implements ql2 {
    public final Button button;
    public final ConstraintLayout main;
    private final ConstraintLayout rootView;

    private ActivityTextBinding(ConstraintLayout constraintLayout, Button button, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.button = button;
        this.main = constraintLayout2;
    }

    public static ActivityTextBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.button;
        Button button = (Button) rl2.a(view, i);
        if (button != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            return new ActivityTextBinding(constraintLayout, button, constraintLayout);
        }
        throw new NullPointerException(n72.a("VHwSyiN4UfNrcBDMI2RTtzljCNw9NkG6bX1B8A4sFg==\n", "GRVhuUoWNtM=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ActivityTextBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityTextBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_text, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
