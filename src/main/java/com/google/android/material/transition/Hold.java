package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import defpackage.ng2;
import defpackage.vn2;

/* loaded from: classes2.dex */
public final class Hold extends vn2 {
    @Override // defpackage.vn2
    public Animator onAppear(ViewGroup viewGroup, View view, ng2 ng2Var, ng2 ng2Var2) {
        return ValueAnimator.ofFloat(0.0f);
    }

    @Override // defpackage.vn2
    public Animator onDisappear(ViewGroup viewGroup, View view, ng2 ng2Var, ng2 ng2Var2) {
        return ValueAnimator.ofFloat(0.0f);
    }
}
