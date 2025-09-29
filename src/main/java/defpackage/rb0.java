package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class rb0 extends vn2 {

    public class a extends gg2 {
        public final /* synthetic */ View a;

        public a(View view) {
            this.a = view;
        }

        @Override // dg2.g
        public void onTransitionEnd(dg2 dg2Var) {
            en2.g(this.a, 1.0f);
            en2.a(this.a);
            dg2Var.removeListener(this);
        }
    }

    public static class b extends AnimatorListenerAdapter {
        public final View a;
        public boolean b = false;

        public b(View view) {
            this.a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            en2.g(this.a, 1.0f);
            if (this.b) {
                this.a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (tl2.R(this.a) && this.a.getLayerType() == 0) {
                this.b = true;
                this.a.setLayerType(2, null);
            }
        }
    }

    public rb0(int i) {
        setMode(i);
    }

    public static float t(ng2 ng2Var, float f) {
        Float f2;
        return (ng2Var == null || (f2 = (Float) ng2Var.a.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    @Override // defpackage.vn2, defpackage.dg2
    public void captureStartValues(ng2 ng2Var) {
        super.captureStartValues(ng2Var);
        ng2Var.a.put("android:fade:transitionAlpha", Float.valueOf(en2.c(ng2Var.b)));
    }

    @Override // defpackage.vn2
    public Animator onAppear(ViewGroup viewGroup, View view, ng2 ng2Var, ng2 ng2Var2) {
        float fT = t(ng2Var, 0.0f);
        return s(view, fT != 1.0f ? fT : 0.0f, 1.0f);
    }

    @Override // defpackage.vn2
    public Animator onDisappear(ViewGroup viewGroup, View view, ng2 ng2Var, ng2 ng2Var2) {
        en2.e(view);
        return s(view, t(ng2Var, 1.0f), 0.0f);
    }

    public final Animator s(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        en2.g(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) en2.b, f2);
        objectAnimatorOfFloat.addListener(new b(view));
        addListener(new a(view));
        return objectAnimatorOfFloat;
    }

    public rb0() {
    }
}
