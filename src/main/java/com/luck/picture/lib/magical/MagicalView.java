package com.luck.picture.lib.magical;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.transition.ChangeBounds;
import android.transition.ChangeImageTransform;
import android.transition.ChangeTransform;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import defpackage.g20;
import defpackage.h12;
import defpackage.i12;
import defpackage.x61;
import defpackage.xg1;

/* loaded from: classes2.dex */
public class MagicalView extends FrameLayout {
    public int A;
    public xg1 B;
    public float a;
    public final long b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int i;
    public final int j;
    public int m;
    public int n;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean t;
    public final FrameLayout u;
    public final View v;
    public final x61 w;
    public final boolean x;
    public final h12 y;
    public int z;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            MagicalView.this.H(fFloatValue, r0.d, MagicalView.this.m, MagicalView.this.c, MagicalView.this.q, MagicalView.this.f, MagicalView.this.n, MagicalView.this.e, MagicalView.this.p);
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            MagicalView.this.E();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TransitionManager.beginDelayedTransition((ViewGroup) MagicalView.this.u.getParent(), new TransitionSet().setDuration(250L).addTransition(new ChangeBounds()).addTransition(new ChangeTransform()).addTransition(new ChangeImageTransform()));
            MagicalView.this.w(true);
            MagicalView.this.u.setTranslationX(0.0f);
            MagicalView.this.u.setTranslationY(0.0f);
            MagicalView.this.w.d(MagicalView.this.f);
            MagicalView.this.w.a(MagicalView.this.e);
            MagicalView.this.w.c(MagicalView.this.d);
            MagicalView.this.w.b(MagicalView.this.c);
            MagicalView.this.y(true);
        }
    }

    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (MagicalView.this.B != null) {
                MagicalView.this.B.e();
            }
        }
    }

    public class e implements ValueAnimator.AnimatorUpdateListener {
        public e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            MagicalView.this.t = true;
            MagicalView.this.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            MagicalView.this.v.setAlpha(MagicalView.this.a);
            if (MagicalView.this.B != null) {
                MagicalView.this.B.b(MagicalView.this.a);
            }
        }
    }

    public class f extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean a;

        public f(boolean z) {
            this.a = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            MagicalView.this.t = false;
            if (!this.a || MagicalView.this.B == null) {
                return;
            }
            MagicalView.this.B.e();
        }
    }

    public MagicalView(Context context) {
        this(context, null);
    }

    private void getScreenSize() {
        this.g = g20.e(getContext());
        if (this.x) {
            this.i = g20.d(getContext());
        } else {
            this.i = g20.g(getContext());
        }
    }

    public void A(int i, int i2, boolean z) {
        int i3;
        int i4;
        if (this.x || (i3 = this.g) > (i4 = this.i)) {
            return;
        }
        if (((int) (i3 / (i / i2))) > i4) {
            this.i = this.j;
            if (z) {
                this.w.d(i3);
                this.w.a(this.i);
            }
        }
    }

    public void B() {
        getScreenSize();
        J(true);
    }

    public void C(int i, int i2, boolean z) {
        getScreenSize();
        K(i, i2, z);
    }

    public final void D() {
        this.u.getLocationOnScreen(new int[2]);
        this.q = 0;
        int i = this.g;
        int i2 = this.i;
        float f2 = i / i2;
        int i3 = this.r;
        int i4 = this.s;
        if (f2 < i3 / i4) {
            this.n = i;
            int i5 = (int) (i * (i4 / i3));
            this.p = i5;
            this.m = (i2 - i5) / 2;
        } else {
            this.p = i2;
            int i6 = (int) (i2 * (i3 / i4));
            this.n = i6;
            this.m = 0;
            this.q = (i - i6) / 2;
        }
        this.w.d(this.f);
        this.w.a(this.e);
        this.w.b(this.c);
        this.w.c(this.d);
    }

    public final void E() {
        this.t = false;
        z();
        xg1 xg1Var = this.B;
        if (xg1Var != null) {
            xg1Var.d(this, false);
        }
    }

    public void F(int i, int i2, int i3, int i4, int i5, int i6) {
        this.r = i5;
        this.s = i6;
        this.c = i;
        this.d = i2;
        this.f = i3;
        this.e = i4;
    }

    public final void G(float f2, float f3, float f4, float f5) {
        I(true, 0.0f, 0.0f, f2, 0.0f, f3, 0.0f, f4, 0.0f, f5);
    }

    public final void H(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        I(false, f2, f3, f4, f5, f6, f7, f8, f9, f10);
    }

    public final void I(boolean z, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        if (z) {
            this.w.d(f8);
            this.w.a(f10);
            this.w.b((int) f6);
            this.w.c((int) f4);
            return;
        }
        float f11 = (f6 - f5) * f2;
        float f12 = (f8 - f7) * f2;
        float f13 = (f10 - f9) * f2;
        this.w.d(f7 + f12);
        this.w.a(f9 + f13);
        this.w.b((int) (f5 + f11));
        this.w.c((int) (f3 + (f2 * (f4 - f3))));
    }

    public void J(boolean z) {
        float f2;
        if (z) {
            f2 = 1.0f;
            this.a = 1.0f;
        } else {
            f2 = 0.0f;
        }
        this.a = f2;
        this.v.setAlpha(f2);
        setVisibility(0);
        D();
        x(z);
    }

    public void K(int i, int i2, boolean z) {
        this.r = i;
        this.s = i2;
        this.c = 0;
        this.d = 0;
        this.f = 0;
        this.e = 0;
        setVisibility(0);
        D();
        G(this.m, this.q, this.n, this.p);
        if (z) {
            this.a = 1.0f;
            this.v.setAlpha(1.0f);
        } else {
            this.a = 0.0f;
            this.v.setAlpha(0.0f);
            this.u.setAlpha(0.0f);
            this.u.animate().alpha(1.0f).setDuration(250L).start();
            this.v.animate().alpha(1.0f).setDuration(250L).start();
        }
        E();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            android.widget.FrameLayout r0 = r5.u
            r1 = 0
            android.view.View r0 = r0.getChildAt(r1)
            boolean r1 = r0 instanceof androidx.viewpager2.widget.ViewPager2
            if (r1 == 0) goto Le
            androidx.viewpager2.widget.ViewPager2 r0 = (androidx.viewpager2.widget.ViewPager2) r0
            goto Lf
        Le:
            r0 = 0
        Lf:
            int r1 = r6.getAction()
            r2 = 1
            if (r1 == 0) goto L53
            if (r1 == r2) goto L4d
            r3 = 2
            if (r1 == r3) goto L1f
            r3 = 3
            if (r1 == r3) goto L4d
            goto L66
        L1f:
            float r1 = r6.getX()
            int r1 = (int) r1
            float r3 = r6.getY()
            int r3 = (int) r3
            int r4 = r5.z
            int r1 = r1 - r4
            int r1 = java.lang.Math.abs(r1)
            int r4 = r5.A
            int r4 = r3 - r4
            int r4 = java.lang.Math.abs(r4)
            if (r1 <= r4) goto L40
            if (r0 == 0) goto L66
            r0.setUserInputEnabled(r2)
            goto L66
        L40:
            if (r0 == 0) goto L66
            int r1 = r5.A
            int r1 = r1 - r3
            boolean r1 = r5.canScrollVertically(r1)
            r0.setUserInputEnabled(r1)
            goto L66
        L4d:
            if (r0 == 0) goto L66
            r0.setUserInputEnabled(r2)
            goto L66
        L53:
            float r1 = r6.getX()
            int r1 = (int) r1
            r5.z = r1
            float r1 = r6.getY()
            int r1 = (int) r1
            r5.A = r1
            if (r0 == 0) goto L66
            r0.setUserInputEnabled(r2)
        L66:
            boolean r6 = super.dispatchTouchEvent(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.magical.MagicalView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setBackgroundAlpha(float f2) {
        this.a = f2;
        this.v.setAlpha(f2);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.v.setBackgroundColor(i);
    }

    public void setMagicalContent(View view) {
        this.u.addView(view);
    }

    public void setOnMojitoViewCallback(xg1 xg1Var) {
        this.B = xg1Var;
    }

    public void t() {
        if (this.t) {
            return;
        }
        if (this.f == 0 || this.e == 0) {
            v();
            return;
        }
        xg1 xg1Var = this.B;
        if (xg1Var != null) {
            xg1Var.c();
        }
        w(false);
        u();
    }

    public final void u() {
        this.u.post(new c());
    }

    public final void v() {
        this.u.animate().alpha(0.0f).setDuration(250L).setListener(new d()).start();
        this.v.animate().alpha(0.0f).setDuration(250L).start();
    }

    public final void w(boolean z) {
        if (z) {
            this.B.a(true);
        }
    }

    public final void x(boolean z) {
        if (z) {
            this.a = 1.0f;
            this.v.setAlpha(1.0f);
            G(this.m, this.q, this.n, this.p);
            E();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new a());
        valueAnimatorOfFloat.addListener(new b());
        this.y.getClass();
        valueAnimatorOfFloat.setDuration(250L).start();
        y(false);
    }

    public final void y(boolean z) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.a, z ? 0.0f : 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new e());
        valueAnimatorOfFloat.addListener(new f(z));
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.start();
    }

    public final void z() {
        int i = this.i;
        this.p = i;
        this.n = this.g;
        this.m = 0;
        this.w.a(i);
        this.w.d(this.g);
        this.w.c(0);
        this.w.b(0);
    }

    public MagicalView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MagicalView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 0.0f;
        this.b = 250L;
        this.t = false;
        h12 h12VarD = i12.c().d();
        this.y = h12VarD;
        this.x = h12VarD.K;
        this.j = g20.d(getContext());
        getScreenSize();
        View view = new View(context);
        this.v = view;
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        view.setAlpha(this.a);
        addView(view);
        FrameLayout frameLayout = new FrameLayout(context);
        this.u = frameLayout;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(frameLayout);
        this.w = new x61(frameLayout);
    }
}
