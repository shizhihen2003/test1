package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import defpackage.dg2;
import defpackage.ng2;
import java.util.Map;

/* loaded from: classes2.dex */
public class TextScale extends dg2 {
    private static final String PROPNAME_SCALE = "android:textscale:scale";

    private void captureValues(ng2 ng2Var) {
        View view = ng2Var.b;
        if (view instanceof TextView) {
            ng2Var.a.put(PROPNAME_SCALE, Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // defpackage.dg2
    public void captureEndValues(ng2 ng2Var) {
        captureValues(ng2Var);
    }

    @Override // defpackage.dg2
    public void captureStartValues(ng2 ng2Var) {
        captureValues(ng2Var);
    }

    @Override // defpackage.dg2
    public Animator createAnimator(ViewGroup viewGroup, ng2 ng2Var, ng2 ng2Var2) {
        if (ng2Var == null || ng2Var2 == null || !(ng2Var.b instanceof TextView)) {
            return null;
        }
        View view = ng2Var2.b;
        if (!(view instanceof TextView)) {
            return null;
        }
        final TextView textView = (TextView) view;
        Map map = ng2Var.a;
        Map map2 = ng2Var2.a;
        float fFloatValue = map.get(PROPNAME_SCALE) != null ? ((Float) map.get(PROPNAME_SCALE)).floatValue() : 1.0f;
        float fFloatValue2 = map2.get(PROPNAME_SCALE) != null ? ((Float) map2.get(PROPNAME_SCALE)).floatValue() : 1.0f;
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.internal.TextScale.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                textView.setScaleX(fFloatValue3);
                textView.setScaleY(fFloatValue3);
            }
        });
        return valueAnimatorOfFloat;
    }
}
