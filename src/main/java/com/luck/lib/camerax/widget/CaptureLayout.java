package com.luck.lib.camerax.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.luck.lib.camerax.R$string;
import defpackage.fp;
import defpackage.i20;
import defpackage.me;
import defpackage.ms;
import defpackage.ne;
import defpackage.zg2;

/* loaded from: classes2.dex */
public class CaptureLayout extends FrameLayout {
    public fp a;
    public zg2 b;
    public ms c;
    public ms d;
    public ProgressBar e;
    public CaptureButton f;
    public TypeButton g;
    public TypeButton i;
    public ReturnButton j;
    public ImageView m;
    public ImageView n;
    public TextView p;
    public final int q;
    public final int r;
    public final int s;
    public int t;
    public int u;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CaptureLayout.this.i.setClickable(true);
            CaptureLayout.this.g.setClickable(true);
        }
    }

    public class b implements fp {
        public b() {
        }

        @Override // defpackage.fp
        public void a(long j) {
            if (CaptureLayout.this.a != null) {
                CaptureLayout.this.a.a(j);
            }
        }

        @Override // defpackage.fp
        public void b(float f) {
            if (CaptureLayout.this.a != null) {
                CaptureLayout.this.a.b(f);
            }
        }

        @Override // defpackage.fp
        public void c(long j) {
            if (CaptureLayout.this.a != null) {
                CaptureLayout.this.a.c(j);
            }
        }

        @Override // defpackage.fp
        public void d() {
            if (CaptureLayout.this.a != null) {
                CaptureLayout.this.a.d();
            }
            CaptureLayout.this.l();
        }

        @Override // defpackage.fp
        public void e(long j) {
            if (CaptureLayout.this.a != null) {
                CaptureLayout.this.a.e(j);
            }
            CaptureLayout.this.m();
        }

        @Override // defpackage.fp
        public void f() {
            if (CaptureLayout.this.a != null) {
                CaptureLayout.this.a.f();
            }
            CaptureLayout.this.l();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CaptureLayout.this.b != null) {
                CaptureLayout.this.b.cancel();
            }
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CaptureLayout.this.b != null) {
                CaptureLayout.this.b.a();
            }
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CaptureLayout.this.c != null) {
                CaptureLayout.this.c.onClick();
            }
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CaptureLayout.this.c != null) {
                CaptureLayout.this.c.onClick();
            }
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CaptureLayout.this.d != null) {
                CaptureLayout.this.d.onClick();
            }
        }
    }

    public class h extends AnimatorListenerAdapter {
        public h() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CaptureLayout.this.p.setText(CaptureLayout.this.getCaptureTip());
            CaptureLayout.this.p.setAlpha(1.0f);
        }
    }

    public CaptureLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getCaptureTip() {
        int buttonFeatures = this.f.getButtonFeatures();
        return buttonFeatures != 1 ? buttonFeatures != 2 ? getContext().getString(R$string.picture_photo_camera) : getContext().getString(R$string.picture_photo_recording) : getContext().getString(R$string.picture_photo_pictures);
    }

    public void i() {
        this.n.setVisibility(8);
        this.i.setVisibility(8);
        this.g.setVisibility(8);
    }

    public final void j() {
        setWillNotDraw(false);
        this.e = new ProgressBar(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.e.setLayoutParams(layoutParams);
        this.e.setVisibility(8);
        this.f = new CaptureButton(getContext(), this.s);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        this.f.setLayoutParams(layoutParams2);
        this.f.setCaptureListener(new b());
        this.i = new TypeButton(getContext(), 1, this.s);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams3.gravity = 16;
        layoutParams3.setMargins((this.q / 4) - (this.s / 2), 0, 0, 0);
        this.i.setLayoutParams(layoutParams3);
        this.i.setOnClickListener(new c());
        this.g = new TypeButton(getContext(), 2, this.s);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams4.gravity = 21;
        layoutParams4.setMargins(0, 0, (this.q / 4) - (this.s / 2), 0);
        this.g.setLayoutParams(layoutParams4);
        this.g.setOnClickListener(new d());
        this.j = new ReturnButton(getContext(), (int) (this.s / 2.5f));
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams5.gravity = 16;
        layoutParams5.setMargins(this.q / 6, 0, 0, 0);
        this.j.setLayoutParams(layoutParams5);
        this.j.setOnClickListener(new e());
        this.m = new ImageView(getContext());
        int i = this.s;
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams((int) (i / 2.5f), (int) (i / 2.5f));
        layoutParams6.gravity = 16;
        layoutParams6.setMargins(this.q / 6, 0, 0, 0);
        this.m.setLayoutParams(layoutParams6);
        this.m.setOnClickListener(new f());
        this.n = new ImageView(getContext());
        int i2 = this.s;
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams((int) (i2 / 2.5f), (int) (i2 / 2.5f));
        layoutParams7.gravity = 21;
        layoutParams7.setMargins(0, 0, this.q / 6, 0);
        this.n.setLayoutParams(layoutParams7);
        this.n.setOnClickListener(new g());
        this.p = new TextView(getContext());
        FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams8.gravity = 1;
        layoutParams8.setMargins(0, 0, 0, 0);
        this.p.setText(getCaptureTip());
        this.p.setTextColor(-1);
        this.p.setGravity(17);
        this.p.setLayoutParams(layoutParams8);
        addView(this.f);
        addView(this.e);
        addView(this.i);
        addView(this.g);
        addView(this.j);
        addView(this.m);
        addView(this.n);
        addView(this.p);
    }

    public void k() {
        this.f.z();
        this.i.setVisibility(8);
        this.g.setVisibility(8);
        this.f.setVisibility(0);
        this.p.setText(getCaptureTip());
        this.p.setVisibility(0);
        if (this.t != 0) {
            this.m.setVisibility(0);
        } else {
            this.j.setVisibility(0);
        }
        if (this.u != 0) {
            this.n.setVisibility(0);
        }
    }

    public void l() {
        this.p.setVisibility(4);
    }

    public void m() {
        if (this.t != 0) {
            this.m.setVisibility(8);
        } else {
            this.j.setVisibility(8);
        }
        if (this.u != 0) {
            this.n.setVisibility(8);
        }
        this.f.setVisibility(8);
        this.i.setVisibility(0);
        this.g.setVisibility(0);
        this.i.setClickable(false);
        this.g.setClickable(false);
        this.m.setVisibility(8);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.i, "translationX", this.q / 4, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.g, "translationX", (-this.q) / 4, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.addListener(new a());
        animatorSet.setDuration(500L);
        animatorSet.start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(this.q, this.r);
    }

    public void setButtonCaptureEnabled(boolean z) {
        this.e.setVisibility(z ? 8 : 0);
        this.f.setButtonCaptureEnabled(z);
    }

    public void setButtonFeatures(int i) {
        this.f.setButtonFeatures(i);
        this.p.setText(getCaptureTip());
    }

    public void setCaptureListener(fp fpVar) {
        this.a = fpVar;
    }

    public void setCaptureLoadingColor(int i) {
        this.e.getIndeterminateDrawable().setColorFilter(me.a(i, ne.SRC_IN));
    }

    public void setDuration(int i) {
        this.f.setMaxDuration(i);
    }

    public void setLeftClickListener(ms msVar) {
        this.c = msVar;
    }

    public void setMinDuration(int i) {
        this.f.setMinDuration(i);
    }

    public void setProgressColor(int i) {
        this.f.setProgressColor(i);
    }

    public void setRightClickListener(ms msVar) {
        this.d = msVar;
    }

    public void setTextWithAnimation(String str) {
        this.p.setText(str);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.p, "alpha", 0.0f, 1.0f, 1.0f, 0.0f);
        objectAnimatorOfFloat.addListener(new h());
        objectAnimatorOfFloat.setDuration(2500L);
        objectAnimatorOfFloat.start();
    }

    public void setTip(String str) {
        this.p.setText(str);
    }

    public void setTypeListener(zg2 zg2Var) {
        this.b = zg2Var;
    }

    public CaptureLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CaptureLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.t = 0;
        this.u = 0;
        int iB = i20.b(getContext());
        if (getResources().getConfiguration().orientation == 1) {
            this.q = iB;
        } else {
            this.q = iB / 2;
        }
        int i2 = (int) (this.q / 4.5f);
        this.s = i2;
        this.r = i2 + ((i2 / 5) * 2) + 100;
        j();
        i();
    }
}
