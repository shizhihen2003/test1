package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.jc;

/* loaded from: classes2.dex */
public class fj1 extends jc {
    public final float u = 2.0f;

    @Override // defpackage.jc
    public void b0(RecyclerView.d0 d0Var) {
        rt0.f(d0Var, "holder");
        ViewPropertyAnimator viewPropertyAnimatorAnimate = d0Var.itemView.animate();
        viewPropertyAnimatorAnimate.translationX(0.0f);
        viewPropertyAnimatorAnimate.setDuration(l());
        viewPropertyAnimatorAnimate.setListener(new jc.d(this, d0Var));
        viewPropertyAnimatorAnimate.setInterpolator(new OvershootInterpolator(this.u));
        viewPropertyAnimatorAnimate.setStartDelay(n0(d0Var));
        viewPropertyAnimatorAnimate.start();
    }

    @Override // defpackage.jc
    public void e0(RecyclerView.d0 d0Var) {
        rt0.f(d0Var, "holder");
        ViewPropertyAnimator viewPropertyAnimatorAnimate = d0Var.itemView.animate();
        View view = d0Var.itemView;
        rt0.e(view, "holder.itemView");
        rt0.e(view.getRootView(), "holder.itemView.rootView");
        viewPropertyAnimatorAnimate.translationX(-r1.getWidth());
        viewPropertyAnimatorAnimate.setDuration(o());
        viewPropertyAnimatorAnimate.setListener(new jc.e(this, d0Var));
        viewPropertyAnimatorAnimate.setStartDelay(p0(d0Var));
        viewPropertyAnimatorAnimate.start();
    }

    @Override // defpackage.jc
    public void r0(RecyclerView.d0 d0Var) {
        rt0.f(d0Var, "holder");
        View view = d0Var.itemView;
        rt0.e(view, "holder.itemView");
        View view2 = d0Var.itemView;
        rt0.e(view2, "holder.itemView");
        rt0.e(view2.getRootView(), "holder.itemView.rootView");
        view.setTranslationX(-r3.getWidth());
    }
}
