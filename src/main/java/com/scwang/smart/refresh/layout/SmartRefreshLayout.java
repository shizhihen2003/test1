package com.scwang.smart.refresh.layout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import android.widget.TextView;
import android.widget.Toast;
import com.scwang.smart.refresh.layout.kernel.R$id;
import com.scwang.smart.refresh.layout.kernel.R$string;
import com.scwang.smart.refresh.layout.kernel.R$styleable;
import defpackage.aw1;
import defpackage.bw1;
import defpackage.cw1;
import defpackage.dw1;
import defpackage.ew1;
import defpackage.h52;
import defpackage.i02;
import defpackage.id1;
import defpackage.k10;
import defpackage.l10;
import defpackage.ld1;
import defpackage.m10;
import defpackage.md1;
import defpackage.oh1;
import defpackage.tl2;
import defpackage.x30;
import defpackage.xv1;
import defpackage.yv1;
import defpackage.z52;
import defpackage.zv1;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes2.dex */
public class SmartRefreshLayout extends ViewGroup implements dw1, ld1 {
    public static ViewGroup.MarginLayoutParams Q0 = new ViewGroup.MarginLayoutParams(-1, -1);
    public int A;
    public Paint A0;
    public Scroller B;
    public Handler B0;
    public VelocityTracker C;
    public cw1 C0;
    public Interpolator D;
    public ew1 D0;
    public int[] E;
    public ew1 E0;
    public boolean F;
    public long F0;
    public boolean G;
    public int G0;
    public boolean H;
    public int H0;
    public boolean I;
    public boolean I0;
    public boolean J;
    public boolean J0;
    public boolean K;
    public boolean K0;
    public boolean L;
    public boolean L0;
    public boolean M;
    public boolean M0;
    public boolean N;
    public MotionEvent N0;
    public boolean O;
    public Runnable O0;
    public boolean P;
    public ValueAnimator P0;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public int a;
    public boolean a0;
    public int b;
    public boolean b0;
    public int c;
    public boolean c0;
    public int d;
    public boolean d0;
    public int e;
    public boolean e0;
    public int f;
    public oh1 f0;
    public int g;
    public i02 g0;
    public int h0;
    public float i;
    public boolean i0;
    public float j;
    public int[] j0;
    public id1 k0;
    public md1 l0;
    public float m;
    public int m0;
    public float n;
    public x30 n0;
    public int o0;
    public float p;
    public x30 p0;
    public char q;
    public int q0;
    public boolean r;
    public int r0;
    public boolean s;
    public float s0;
    public boolean t;
    public float t0;
    public int u;
    public float u0;
    public int v;
    public float v0;
    public int w;
    public float w0;
    public int x;
    public xv1 x0;
    public int y;
    public xv1 y0;
    public int z;
    public yv1 z0;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ew1.values().length];
            a = iArr;
            try {
                iArr[ew1.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ew1.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ew1.PullUpToLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ew1.PullDownCanceled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ew1.PullUpCanceled.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ew1.ReleaseToRefresh.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ew1.ReleaseToLoad.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[ew1.ReleaseToTwoLevel.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[ew1.RefreshReleased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[ew1.LoadReleased.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[ew1.Refreshing.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[ew1.Loading.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public class b extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean a;

        public b(boolean z) {
            this.a = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.setStateDirectLoading(this.a);
            }
        }
    }

    public class c extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean a;

        public c(boolean z) {
            this.a = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.F0 = System.currentTimeMillis();
                SmartRefreshLayout.this.x(ew1.Refreshing);
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                oh1 oh1Var = smartRefreshLayout.f0;
                if (oh1Var == null) {
                    smartRefreshLayout.getClass();
                    SmartRefreshLayout.this.p(3000);
                } else if (this.a) {
                    oh1Var.a(smartRefreshLayout);
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                xv1 xv1Var = smartRefreshLayout2.x0;
                if (xv1Var != null) {
                    float f = smartRefreshLayout2.s0;
                    if (f < 10.0f) {
                        f *= smartRefreshLayout2.m0;
                    }
                    xv1Var.h(smartRefreshLayout2, smartRefreshLayout2.m0, (int) f);
                }
                SmartRefreshLayout.this.getClass();
            }
        }
    }

    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ew1 ew1Var;
            ew1 ew1Var2;
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.P0 = null;
                if (smartRefreshLayout.b == 0 && (ew1Var = smartRefreshLayout.D0) != (ew1Var2 = ew1.None) && !ew1Var.e && !ew1Var.d) {
                    smartRefreshLayout.x(ew1Var2);
                    return;
                }
                ew1 ew1Var3 = smartRefreshLayout.D0;
                if (ew1Var3 != smartRefreshLayout.E0) {
                    smartRefreshLayout.setViceState(ew1Var3);
                }
            }
        }
    }

    public class e implements ValueAnimator.AnimatorUpdateListener {
        public e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SmartRefreshLayout.this.C0.g(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout.this.getClass();
            SmartRefreshLayout.this.getClass();
            SmartRefreshLayout.this.l(2000);
            SmartRefreshLayout.this.getClass();
        }
    }

    public class g implements Runnable {
        public int a = 0;
        public final /* synthetic */ int b;
        public final /* synthetic */ Boolean c;
        public final /* synthetic */ boolean d;

        public g(int i, Boolean bool, boolean z) {
            this.b = i;
            this.c = bool;
            this.d = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = this.a;
            if (i == 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                ew1 ew1Var = smartRefreshLayout.D0;
                ew1 ew1Var2 = ew1.None;
                if (ew1Var == ew1Var2 && smartRefreshLayout.E0 == ew1.Refreshing) {
                    smartRefreshLayout.E0 = ew1Var2;
                } else {
                    ValueAnimator valueAnimator = smartRefreshLayout.P0;
                    if (valueAnimator != null && ew1Var.a && (ew1Var.d || ew1Var == ew1.RefreshReleased)) {
                        valueAnimator.setDuration(0L);
                        SmartRefreshLayout.this.P0.cancel();
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        smartRefreshLayout2.P0 = null;
                        if (smartRefreshLayout2.C0.c(0) == null) {
                            SmartRefreshLayout.this.x(ew1Var2);
                        } else {
                            SmartRefreshLayout.this.x(ew1.PullDownCanceled);
                        }
                    } else if (ew1Var == ew1.Refreshing && smartRefreshLayout.x0 != null && smartRefreshLayout.z0 != null) {
                        this.a = i + 1;
                        smartRefreshLayout.B0.postDelayed(this, this.b);
                        SmartRefreshLayout.this.x(ew1.RefreshFinish);
                        if (this.c == Boolean.FALSE) {
                            SmartRefreshLayout.this.z(false);
                        }
                    }
                }
                if (this.c == Boolean.TRUE) {
                    SmartRefreshLayout.this.z(true);
                    return;
                }
                return;
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            int iE = smartRefreshLayout3.x0.e(smartRefreshLayout3, this.d);
            SmartRefreshLayout.this.getClass();
            if (iE < Integer.MAX_VALUE) {
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                if (smartRefreshLayout4.r || smartRefreshLayout4.i0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (smartRefreshLayout5.r) {
                        float f = smartRefreshLayout5.n;
                        smartRefreshLayout5.j = f;
                        smartRefreshLayout5.d = 0;
                        smartRefreshLayout5.r = false;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 0, smartRefreshLayout5.m, (f + smartRefreshLayout5.b) - (smartRefreshLayout5.a * 2), 0));
                        SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 2, smartRefreshLayout6.m, smartRefreshLayout6.n + smartRefreshLayout6.b, 0));
                    }
                    SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                    if (smartRefreshLayout7.i0) {
                        smartRefreshLayout7.h0 = 0;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 1, smartRefreshLayout7.m, smartRefreshLayout7.n, 0));
                        SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                        smartRefreshLayout8.i0 = false;
                        smartRefreshLayout8.d = 0;
                    }
                }
                SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                int i2 = smartRefreshLayout9.b;
                if (i2 <= 0) {
                    if (i2 < 0) {
                        smartRefreshLayout9.h(0, iE, smartRefreshLayout9.D, smartRefreshLayout9.f);
                        return;
                    } else {
                        smartRefreshLayout9.C0.g(0, false);
                        SmartRefreshLayout.this.C0.a(ew1.None);
                        return;
                    }
                }
                ValueAnimator valueAnimatorH = smartRefreshLayout9.h(0, iE, smartRefreshLayout9.D, smartRefreshLayout9.f);
                SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListenerF = smartRefreshLayout10.S ? smartRefreshLayout10.z0.f(smartRefreshLayout10.b) : null;
                if (valueAnimatorH == null || animatorUpdateListenerF == null) {
                    return;
                }
                valueAnimatorH.addUpdateListener(animatorUpdateListenerF);
            }
        }
    }

    public class h implements Runnable {
        public int a = 0;
        public final /* synthetic */ int b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ boolean d;

        public class a implements Runnable {
            public final /* synthetic */ int a;

            /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$h$a$a, reason: collision with other inner class name */
            public class C0087a extends AnimatorListenerAdapter {
                public C0087a() {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (animator == null || animator.getDuration() != 0) {
                        h hVar = h.this;
                        SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                        smartRefreshLayout.L0 = false;
                        if (hVar.c) {
                            smartRefreshLayout.z(true);
                        }
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        if (smartRefreshLayout2.D0 == ew1.LoadFinish) {
                            smartRefreshLayout2.x(ew1.None);
                        }
                    }
                }
            }

            public a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                ValueAnimator.AnimatorUpdateListener animatorUpdateListenerF;
                ValueAnimator valueAnimatorC;
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (!smartRefreshLayout.R || this.a >= 0) {
                    animatorUpdateListenerF = null;
                } else {
                    animatorUpdateListenerF = smartRefreshLayout.z0.f(smartRefreshLayout.b);
                    if (animatorUpdateListenerF != null) {
                        animatorUpdateListenerF.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                    }
                }
                C0087a c0087a = new C0087a();
                h hVar = h.this;
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                int i = smartRefreshLayout2.b;
                if (i > 0) {
                    valueAnimatorC = smartRefreshLayout2.C0.c(0);
                } else {
                    if (animatorUpdateListenerF != null || i == 0) {
                        ValueAnimator valueAnimator = smartRefreshLayout2.P0;
                        if (valueAnimator != null) {
                            valueAnimator.setDuration(0L);
                            SmartRefreshLayout.this.P0.cancel();
                            SmartRefreshLayout.this.P0 = null;
                        }
                        SmartRefreshLayout.this.C0.g(0, false);
                        SmartRefreshLayout.this.C0.a(ew1.None);
                    } else if (hVar.c && smartRefreshLayout2.L) {
                        int i2 = smartRefreshLayout2.o0;
                        if (i >= (-i2)) {
                            smartRefreshLayout2.x(ew1.None);
                        } else {
                            valueAnimatorC = smartRefreshLayout2.C0.c(-i2);
                        }
                    } else {
                        valueAnimatorC = smartRefreshLayout2.C0.c(0);
                    }
                    valueAnimatorC = null;
                }
                if (valueAnimatorC != null) {
                    valueAnimatorC.addListener(c0087a);
                } else {
                    c0087a.onAnimationEnd(null);
                }
            }
        }

        public h(int i, boolean z, boolean z2) {
            this.b = i;
            this.c = z;
            this.d = z2;
        }

        /* JADX WARN: Removed duplicated region for block: B:43:0x00a5  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 315
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.h.run():void");
        }
    }

    public class i implements Runnable {
        public final /* synthetic */ float a;
        public final /* synthetic */ int b;
        public final /* synthetic */ boolean c;

        public class a implements ValueAnimator.AnimatorUpdateListener {
            public a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.P0 == null || smartRefreshLayout.x0 == null) {
                    return;
                }
                smartRefreshLayout.C0.g(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
            }
        }

        public class b extends AnimatorListenerAdapter {
            public b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.P0 = null;
                    if (smartRefreshLayout.x0 == null) {
                        smartRefreshLayout.C0.a(ew1.None);
                        return;
                    }
                    ew1 ew1Var = smartRefreshLayout.D0;
                    ew1 ew1Var2 = ew1.ReleaseToRefresh;
                    if (ew1Var != ew1Var2) {
                        smartRefreshLayout.C0.a(ew1Var2);
                    }
                    SmartRefreshLayout.this.setStateRefreshing(!r5.c);
                }
            }
        }

        public i(float f, int i, boolean z) {
            this.a = f;
            this.b = i;
            this.c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.E0 != ew1.Refreshing) {
                return;
            }
            ValueAnimator valueAnimator = smartRefreshLayout.P0;
            if (valueAnimator != null) {
                valueAnimator.setDuration(0L);
                SmartRefreshLayout.this.P0.cancel();
                SmartRefreshLayout.this.P0 = null;
            }
            SmartRefreshLayout.this.m = r0.getMeasuredWidth() / 2.0f;
            SmartRefreshLayout.this.C0.a(ew1.PullDownToRefresh);
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            int i = smartRefreshLayout2.m0;
            float f = i == 0 ? smartRefreshLayout2.u0 : i;
            float f2 = this.a;
            if (f2 < 10.0f) {
                f2 *= f;
            }
            smartRefreshLayout2.P0 = ValueAnimator.ofInt(smartRefreshLayout2.b, (int) f2);
            SmartRefreshLayout.this.P0.setDuration(this.b);
            SmartRefreshLayout.this.P0.setInterpolator(new h52(h52.b));
            SmartRefreshLayout.this.P0.addUpdateListener(new a());
            SmartRefreshLayout.this.P0.addListener(new b());
            SmartRefreshLayout.this.P0.start();
        }
    }

    public class j implements Runnable {
        public int c;
        public float f;
        public int a = 0;
        public int b = 10;
        public float e = 0.0f;
        public long d = AnimationUtils.currentAnimationTimeMillis();

        public j(float f, int i) {
            this.f = f;
            this.c = i;
            SmartRefreshLayout.this.B0.postDelayed(this, this.b);
            if (f > 0.0f) {
                SmartRefreshLayout.this.C0.a(ew1.PullDownToRefresh);
            } else {
                SmartRefreshLayout.this.C0.a(ew1.PullUpToLoad);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.O0 != this || smartRefreshLayout.D0.f) {
                return;
            }
            if (Math.abs(smartRefreshLayout.b) < Math.abs(this.c)) {
                double d = this.f;
                this.a = this.a + 1;
                this.f = (float) (d * Math.pow(0.949999988079071d, r2 * 2));
            } else if (this.c != 0) {
                double d2 = this.f;
                this.a = this.a + 1;
                this.f = (float) (d2 * Math.pow(0.44999998807907104d, r2 * 2));
            } else {
                double d3 = this.f;
                this.a = this.a + 1;
                this.f = (float) (d3 * Math.pow(0.8500000238418579d, r2 * 2));
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float f = this.f * (((jCurrentAnimationTimeMillis - this.d) * 1.0f) / 1000.0f);
            if (Math.abs(f) >= 1.0f) {
                this.d = jCurrentAnimationTimeMillis;
                float f2 = this.e + f;
                this.e = f2;
                SmartRefreshLayout.this.w(f2);
                SmartRefreshLayout.this.B0.postDelayed(this, this.b);
                return;
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            ew1 ew1Var = smartRefreshLayout2.E0;
            boolean z = ew1Var.d;
            if (z && ew1Var.a) {
                smartRefreshLayout2.C0.a(ew1.PullDownCanceled);
            } else if (z && ew1Var.b) {
                smartRefreshLayout2.C0.a(ew1.PullUpCanceled);
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            smartRefreshLayout3.O0 = null;
            if (Math.abs(smartRefreshLayout3.b) >= Math.abs(this.c)) {
                int iMin = Math.min(Math.max((int) h52.i(Math.abs(SmartRefreshLayout.this.b - this.c)), 30), 100) * 10;
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                smartRefreshLayout4.h(this.c, 0, smartRefreshLayout4.D, iMin);
            }
        }
    }

    public class k implements Runnable {
        public int a;
        public float d;
        public int b = 0;
        public int c = 10;
        public float e = 0.98f;
        public long f = 0;
        public long g = AnimationUtils.currentAnimationTimeMillis();

        public k(float f) {
            this.d = f;
            this.a = SmartRefreshLayout.this.b;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0059  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Runnable a() {
            /*
                r11 = this;
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                ew1 r1 = r0.D0
                boolean r2 = r1.f
                r3 = 0
                if (r2 == 0) goto La
                return r3
            La:
                int r2 = r0.b
                if (r2 == 0) goto La7
                boolean r1 = r1.e
                if (r1 != 0) goto L26
                boolean r1 = r0.a0
                if (r1 == 0) goto L59
                boolean r1 = r0.L
                if (r1 == 0) goto L59
                boolean r1 = r0.b0
                if (r1 == 0) goto L59
                boolean r1 = r0.G
                boolean r0 = r0.u(r1)
                if (r0 == 0) goto L59
            L26:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                ew1 r1 = r0.D0
                ew1 r2 = defpackage.ew1.Loading
                if (r1 == r2) goto L42
                boolean r1 = r0.a0
                if (r1 == 0) goto L4b
                boolean r1 = r0.L
                if (r1 == 0) goto L4b
                boolean r1 = r0.b0
                if (r1 == 0) goto L4b
                boolean r1 = r0.G
                boolean r0 = r0.u(r1)
                if (r0 == 0) goto L4b
            L42:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r1 = r0.b
                int r0 = r0.o0
                int r0 = -r0
                if (r1 < r0) goto L59
            L4b:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                ew1 r1 = r0.D0
                ew1 r2 = defpackage.ew1.Refreshing
                if (r1 != r2) goto La7
                int r1 = r0.b
                int r0 = r0.m0
                if (r1 <= r0) goto La7
            L59:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r0 = r0.b
                float r1 = r11.d
                r2 = 0
                r4 = r0
            L61:
                int r5 = r0 * r4
                if (r5 <= 0) goto La7
                double r5 = (double) r1
                float r1 = r11.e
                double r7 = (double) r1
                int r2 = r2 + 1
                int r1 = r11.c
                int r1 = r1 * r2
                float r1 = (float) r1
                r9 = 1092616192(0x41200000, float:10.0)
                float r1 = r1 / r9
                double r9 = (double) r1
                double r7 = java.lang.Math.pow(r7, r9)
                double r5 = r5 * r7
                float r1 = (float) r5
                int r5 = r11.c
                float r5 = (float) r5
                r6 = 1065353216(0x3f800000, float:1.0)
                float r5 = r5 * r6
                r7 = 1148846080(0x447a0000, float:1000.0)
                float r5 = r5 / r7
                float r5 = r5 * r1
                float r7 = java.lang.Math.abs(r5)
                int r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
                if (r6 >= 0) goto La3
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                ew1 r1 = r0.D0
                boolean r2 = r1.e
                if (r2 == 0) goto La2
                ew1 r2 = defpackage.ew1.Refreshing
                if (r1 != r2) goto L9b
                int r5 = r0.m0
                if (r4 > r5) goto La2
            L9b:
                if (r1 == r2) goto La7
                int r0 = r0.o0
                int r0 = -r0
                if (r4 >= r0) goto La7
            La2:
                return r3
            La3:
                float r4 = (float) r4
                float r4 = r4 + r5
                int r4 = (int) r4
                goto L61
            La7:
                long r0 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
                r11.f = r0
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                android.os.Handler r0 = r0.B0
                int r1 = r11.c
                long r1 = (long) r1
                r0.postDelayed(r11, r1)
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.k.a():java.lang.Runnable");
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.O0 != this || smartRefreshLayout.D0.f) {
                return;
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            long j = jCurrentAnimationTimeMillis - this.g;
            float fPow = (float) (this.d * Math.pow(this.e, (jCurrentAnimationTimeMillis - this.f) / (1000.0f / this.c)));
            this.d = fPow;
            float f = fPow * ((j * 1.0f) / 1000.0f);
            if (Math.abs(f) <= 1.0f) {
                SmartRefreshLayout.this.O0 = null;
                return;
            }
            this.g = jCurrentAnimationTimeMillis;
            int i = (int) (this.a + f);
            this.a = i;
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            if (smartRefreshLayout2.b * i > 0) {
                smartRefreshLayout2.C0.g(i, true);
                SmartRefreshLayout.this.B0.postDelayed(this, this.c);
                return;
            }
            smartRefreshLayout2.O0 = null;
            smartRefreshLayout2.C0.g(0, true);
            h52.d(SmartRefreshLayout.this.z0.j(), (int) (-this.d));
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            if (!smartRefreshLayout3.L0 || f <= 0.0f) {
                return;
            }
            smartRefreshLayout3.L0 = false;
        }
    }

    public class m implements cw1 {
        public m() {
        }

        @Override // defpackage.cw1
        public cw1 a(ew1 ew1Var) {
            switch (a.a[ew1Var.ordinal()]) {
                case 1:
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    ew1 ew1Var2 = smartRefreshLayout.D0;
                    ew1 ew1Var3 = ew1.None;
                    if (ew1Var2 != ew1Var3 && smartRefreshLayout.b == 0) {
                        smartRefreshLayout.x(ew1Var3);
                        break;
                    } else if (smartRefreshLayout.b != 0) {
                        c(0);
                        break;
                    }
                    break;
                case 2:
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout2.D0.e && smartRefreshLayout2.u(smartRefreshLayout2.F)) {
                        SmartRefreshLayout.this.x(ew1.PullDownToRefresh);
                        break;
                    } else {
                        SmartRefreshLayout.this.setViceState(ew1.PullDownToRefresh);
                        break;
                    }
                case 3:
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.u(smartRefreshLayout3.G)) {
                        SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                        ew1 ew1Var4 = smartRefreshLayout4.D0;
                        if (!ew1Var4.e && !ew1Var4.f && (!smartRefreshLayout4.a0 || !smartRefreshLayout4.L || !smartRefreshLayout4.b0)) {
                            smartRefreshLayout4.x(ew1.PullUpToLoad);
                            break;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(ew1.PullUpToLoad);
                    break;
                case 4:
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout5.D0.e && smartRefreshLayout5.u(smartRefreshLayout5.F)) {
                        SmartRefreshLayout.this.x(ew1.PullDownCanceled);
                        a(ew1.None);
                        break;
                    } else {
                        SmartRefreshLayout.this.setViceState(ew1.PullDownCanceled);
                        break;
                    }
                    break;
                case 5:
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (smartRefreshLayout6.u(smartRefreshLayout6.G)) {
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        if (!smartRefreshLayout7.D0.e && (!smartRefreshLayout7.a0 || !smartRefreshLayout7.L || !smartRefreshLayout7.b0)) {
                            smartRefreshLayout7.x(ew1.PullUpCanceled);
                            a(ew1.None);
                            break;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(ew1.PullUpCanceled);
                    break;
                case 6:
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout8.D0.e && smartRefreshLayout8.u(smartRefreshLayout8.F)) {
                        SmartRefreshLayout.this.x(ew1.ReleaseToRefresh);
                        break;
                    } else {
                        SmartRefreshLayout.this.setViceState(ew1.ReleaseToRefresh);
                        break;
                    }
                    break;
                case 7:
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    if (smartRefreshLayout9.u(smartRefreshLayout9.G)) {
                        SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                        ew1 ew1Var5 = smartRefreshLayout10.D0;
                        if (!ew1Var5.e && !ew1Var5.f && (!smartRefreshLayout10.a0 || !smartRefreshLayout10.L || !smartRefreshLayout10.b0)) {
                            smartRefreshLayout10.x(ew1.ReleaseToLoad);
                            break;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(ew1.ReleaseToLoad);
                    break;
                case 8:
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout11.D0.e && smartRefreshLayout11.u(smartRefreshLayout11.F)) {
                        SmartRefreshLayout.this.x(ew1.ReleaseToTwoLevel);
                        break;
                    } else {
                        SmartRefreshLayout.this.setViceState(ew1.ReleaseToTwoLevel);
                        break;
                    }
                    break;
                case 9:
                    SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout12.D0.e && smartRefreshLayout12.u(smartRefreshLayout12.F)) {
                        SmartRefreshLayout.this.x(ew1.RefreshReleased);
                        break;
                    } else {
                        SmartRefreshLayout.this.setViceState(ew1.RefreshReleased);
                        break;
                    }
                case 10:
                    SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout13.D0.e && smartRefreshLayout13.u(smartRefreshLayout13.G)) {
                        SmartRefreshLayout.this.x(ew1.LoadReleased);
                        break;
                    } else {
                        SmartRefreshLayout.this.setViceState(ew1.LoadReleased);
                        break;
                    }
                    break;
                case 11:
                    SmartRefreshLayout.this.setStateRefreshing(true);
                    break;
                case 12:
                    SmartRefreshLayout.this.setStateLoading(true);
                    break;
                default:
                    SmartRefreshLayout.this.x(ew1Var);
                    break;
            }
            return null;
        }

        @Override // defpackage.cw1
        public cw1 b() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.D0 == ew1.TwoLevel) {
                smartRefreshLayout.C0.a(ew1.TwoLevelFinish);
                if (SmartRefreshLayout.this.b == 0) {
                    g(0, false);
                    SmartRefreshLayout.this.x(ew1.None);
                } else {
                    c(0).setDuration(SmartRefreshLayout.this.e);
                }
            }
            return this;
        }

        @Override // defpackage.cw1
        public ValueAnimator c(int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            return smartRefreshLayout.h(i, 0, smartRefreshLayout.D, smartRefreshLayout.f);
        }

        @Override // defpackage.cw1
        public dw1 d() {
            return SmartRefreshLayout.this;
        }

        @Override // defpackage.cw1
        public cw1 e(xv1 xv1Var, int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.A0 == null && i != 0) {
                smartRefreshLayout.A0 = new Paint();
            }
            if (xv1Var.equals(SmartRefreshLayout.this.x0)) {
                SmartRefreshLayout.this.G0 = i;
            } else if (xv1Var.equals(SmartRefreshLayout.this.y0)) {
                SmartRefreshLayout.this.H0 = i;
            }
            return this;
        }

        @Override // defpackage.cw1
        public cw1 f(xv1 xv1Var, boolean z) {
            if (xv1Var.equals(SmartRefreshLayout.this.x0)) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (!smartRefreshLayout.d0) {
                    smartRefreshLayout.d0 = true;
                    smartRefreshLayout.J = z;
                }
            } else if (xv1Var.equals(SmartRefreshLayout.this.y0)) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                if (!smartRefreshLayout2.e0) {
                    smartRefreshLayout2.e0 = true;
                    smartRefreshLayout2.K = z;
                }
            }
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:52:0x00a3  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x00b8  */
        @Override // defpackage.cw1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public defpackage.cw1 g(int r17, boolean r18) {
            /*
                Method dump skipped, instructions count: 839
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.m.g(int, boolean):cw1");
        }
    }

    public SmartRefreshLayout(Context context) {
        this(context, null);
    }

    public static void setDefaultRefreshFooterCreator(k10 k10Var) {
    }

    public static void setDefaultRefreshHeaderCreator(l10 l10Var) {
    }

    public static void setDefaultRefreshInitializer(m10 m10Var) {
    }

    public dw1 A(oh1 oh1Var) {
        this.f0 = oh1Var;
        return this;
    }

    public boolean B(float f2) {
        if (f2 == 0.0f) {
            f2 = this.A;
        }
        if (Math.abs(f2) > this.y) {
            int i2 = this.b;
            if (i2 * f2 < 0.0f) {
                ew1 ew1Var = this.D0;
                if (ew1Var == ew1.Refreshing || ew1Var == ew1.Loading || (i2 < 0 && this.a0)) {
                    this.O0 = new k(f2).a();
                    return true;
                }
                if (ew1Var.g) {
                    return true;
                }
            }
            if ((f2 < 0.0f && ((this.N && (this.G || this.O)) || ((this.D0 == ew1.Loading && i2 >= 0) || (this.P && u(this.G))))) || (f2 > 0.0f && ((this.N && this.F) || this.O || (this.D0 == ew1.Refreshing && this.b <= 0)))) {
                this.M0 = false;
                this.B.fling(0, 0, 0, (int) (-f2), 0, 0, -2147483647, Integer.MAX_VALUE);
                this.B.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    @Override // defpackage.dw1
    public dw1 a(boolean z) {
        setNestedScrollingEnabled(z);
        return this;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.B.getCurrY();
        if (this.B.computeScrollOffset()) {
            int finalY = this.B.getFinalY();
            if ((finalY >= 0 || !((this.F || this.O) && this.z0.a())) && (finalY <= 0 || !((this.G || this.O) && this.z0.g()))) {
                this.M0 = true;
                invalidate();
            } else {
                if (this.M0) {
                    i(finalY > 0 ? -this.B.getCurrVelocity() : this.B.getCurrVelocity());
                }
                this.B.forceFinished(true);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x00dc, code lost:
    
        if (r2.b == false) goto L78;
     */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cc  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r24) {
        /*
            Method dump skipped, instructions count: 867
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j2) {
        Paint paint;
        Paint paint2;
        yv1 yv1Var = this.z0;
        View view2 = yv1Var != null ? yv1Var.getView() : null;
        xv1 xv1Var = this.x0;
        if (xv1Var != null && xv1Var.getView() == view) {
            if (!u(this.F) || (!this.M && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int iMax = Math.max(view2.getTop() + view2.getPaddingTop() + this.b, view.getTop());
                int i2 = this.G0;
                if (i2 != 0 && (paint2 = this.A0) != null) {
                    paint2.setColor(i2);
                    if (this.x0.getSpinnerStyle().c) {
                        iMax = view.getBottom();
                    } else if (this.x0.getSpinnerStyle() == z52.d) {
                        iMax = view.getBottom() + this.b;
                    }
                    canvas.drawRect(0.0f, view.getTop(), getWidth(), iMax, this.A0);
                }
                if ((this.H && this.x0.getSpinnerStyle() == z52.f) || this.x0.getSpinnerStyle().c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), iMax);
                    boolean zDrawChild = super.drawChild(canvas, view, j2);
                    canvas.restore();
                    return zDrawChild;
                }
            }
        }
        xv1 xv1Var2 = this.y0;
        if (xv1Var2 != null && xv1Var2.getView() == view) {
            if (!u(this.G) || (!this.M && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int iMin = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.b, view.getBottom());
                int i3 = this.H0;
                if (i3 != 0 && (paint = this.A0) != null) {
                    paint.setColor(i3);
                    if (this.y0.getSpinnerStyle().c) {
                        iMin = view.getTop();
                    } else if (this.y0.getSpinnerStyle() == z52.d) {
                        iMin = view.getTop() + this.b;
                    }
                    canvas.drawRect(0.0f, iMin, getWidth(), view.getBottom(), this.A0);
                }
                if ((this.I && this.y0.getSpinnerStyle() == z52.f) || this.y0.getSpinnerStyle().c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), iMin, view.getRight(), view.getBottom());
                    boolean zDrawChild2 = super.drawChild(canvas, view, j2);
                    canvas.restore();
                    return zDrawChild2;
                }
            }
        }
        return super.drawChild(canvas, view, j2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new l(getContext(), attributeSet);
    }

    @Override // defpackage.dw1
    public ViewGroup getLayout() {
        return this;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.l0.a();
    }

    public aw1 getRefreshFooter() {
        xv1 xv1Var = this.y0;
        if (xv1Var instanceof aw1) {
            return (aw1) xv1Var;
        }
        return null;
    }

    public bw1 getRefreshHeader() {
        xv1 xv1Var = this.x0;
        if (xv1Var instanceof bw1) {
            return (bw1) xv1Var;
        }
        return null;
    }

    public ew1 getState() {
        return this.D0;
    }

    public ValueAnimator h(int i2, int i3, Interpolator interpolator, int i4) {
        if (this.b == i2) {
            return null;
        }
        ValueAnimator valueAnimator = this.P0;
        if (valueAnimator != null) {
            valueAnimator.setDuration(0L);
            this.P0.cancel();
            this.P0 = null;
        }
        this.O0 = null;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.b, i2);
        this.P0 = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(i4);
        this.P0.setInterpolator(interpolator);
        this.P0.addListener(new d());
        this.P0.addUpdateListener(new e());
        this.P0.setStartDelay(i3);
        this.P0.start();
        return this.P0;
    }

    public void i(float f2) {
        ew1 ew1Var;
        if (this.P0 == null) {
            if (f2 > 0.0f && ((ew1Var = this.D0) == ew1.Refreshing || ew1Var == ew1.TwoLevel)) {
                this.O0 = new j(f2, this.m0);
                return;
            }
            if (f2 < 0.0f && (this.D0 == ew1.Loading || ((this.L && this.a0 && this.b0 && u(this.G)) || (this.P && !this.a0 && u(this.G) && this.D0 != ew1.Refreshing)))) {
                this.O0 = new j(f2, -this.o0);
            } else if (this.b == 0 && this.N) {
                this.O0 = new j(f2, 0);
            }
        }
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.U && (this.O || this.F || this.G);
    }

    public boolean j() {
        return k(this.K0 ? 0 : 400, this.f, (this.s0 + this.u0) / 2.0f, false);
    }

    public boolean k(int i2, int i3, float f2, boolean z) {
        if (this.D0 != ew1.None || !u(this.F)) {
            return false;
        }
        i iVar = new i(f2, i3, z);
        setViceState(ew1.Refreshing);
        if (i2 > 0) {
            this.B0.postDelayed(iVar, i2);
            return true;
        }
        iVar.run();
        return true;
    }

    public dw1 l(int i2) {
        return m(i2, true, false);
    }

    public dw1 m(int i2, boolean z, boolean z2) {
        int i3 = i2 >> 16;
        int i4 = (i2 << 16) >> 16;
        h hVar = new h(i3, z2, z);
        if (i4 > 0) {
            this.B0.postDelayed(hVar, i4);
        } else {
            hVar.run();
        }
        return this;
    }

    public dw1 n() {
        return m(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.F0))), 300) << 16, true, true);
    }

    public dw1 o() {
        return r(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        xv1 xv1Var;
        super.onAttachedToWindow();
        boolean z = true;
        this.K0 = true;
        if (!isInEditMode()) {
            if (this.y0 != null) {
                if (!this.G && this.c0) {
                    z = false;
                }
                this.G = z;
            }
            if (this.z0 == null) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    xv1 xv1Var2 = this.x0;
                    if ((xv1Var2 == null || childAt != xv1Var2.getView()) && ((xv1Var = this.y0) == null || childAt != xv1Var.getView())) {
                        this.z0 = new zv1(childAt);
                    }
                }
            }
            if (this.z0 == null) {
                int iC = h52.c(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(R$string.srl_content_empty);
                super.addView(textView, 0, new l(-1, -1));
                zv1 zv1Var = new zv1(textView);
                this.z0 = zv1Var;
                zv1Var.getView().setPadding(iC, iC, iC, iC);
            }
            View viewFindViewById = findViewById(this.u);
            View viewFindViewById2 = findViewById(this.v);
            this.z0.c(this.g0);
            this.z0.e(this.T);
            this.z0.i(this.C0, viewFindViewById, viewFindViewById2);
            if (this.b != 0) {
                x(ew1.None);
                yv1 yv1Var = this.z0;
                this.b = 0;
                yv1Var.d(0, this.w, this.x);
            }
        }
        int[] iArr = this.E;
        if (iArr != null) {
            xv1 xv1Var3 = this.x0;
            if (xv1Var3 != null) {
                xv1Var3.setPrimaryColors(iArr);
            }
            xv1 xv1Var4 = this.y0;
            if (xv1Var4 != null) {
                xv1Var4.setPrimaryColors(this.E);
            }
        }
        yv1 yv1Var2 = this.z0;
        if (yv1Var2 != null) {
            super.bringChildToFront(yv1Var2.getView());
        }
        xv1 xv1Var5 = this.x0;
        if (xv1Var5 != null && xv1Var5.getSpinnerStyle().b) {
            super.bringChildToFront(this.x0.getView());
        }
        xv1 xv1Var6 = this.y0;
        if (xv1Var6 == null || !xv1Var6.getSpinnerStyle().b) {
            return;
        }
        super.bringChildToFront(this.y0.getView());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K0 = false;
        this.c0 = true;
        this.O0 = null;
        ValueAnimator valueAnimator = this.P0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.P0.removeAllUpdateListeners();
            this.P0.setDuration(0L);
            this.P0.cancel();
            this.P0 = null;
        }
        xv1 xv1Var = this.x0;
        if (xv1Var != null && this.D0 == ew1.Refreshing) {
            xv1Var.e(this, false);
        }
        xv1 xv1Var2 = this.y0;
        if (xv1Var2 != null && this.D0 == ew1.Loading) {
            xv1Var2.e(this, false);
        }
        if (this.b != 0) {
            this.C0.g(0, true);
        }
        ew1 ew1Var = this.D0;
        ew1 ew1Var2 = ew1.None;
        if (ew1Var != ew1Var2) {
            x(ew1Var2);
        }
        Handler handler = this.B0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.L0 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onFinishInflate() {
        /*
            r11 = this;
            super.onFinishInflate()
            int r0 = super.getChildCount()
            r1 = 3
            if (r0 > r1) goto L9e
            r2 = -1
            r3 = 0
            r5 = r2
            r4 = r3
            r6 = r4
        Lf:
            r7 = 2
            r8 = 1
            if (r4 >= r0) goto L33
            android.view.View r9 = super.getChildAt(r4)
            boolean r10 = defpackage.h52.e(r9)
            if (r10 == 0) goto L24
            if (r6 < r7) goto L21
            if (r4 != r8) goto L24
        L21:
            r5 = r4
            r6 = r7
            goto L30
        L24:
            boolean r7 = r9 instanceof defpackage.xv1
            if (r7 != 0) goto L30
            if (r6 >= r8) goto L30
            if (r4 <= 0) goto L2e
            r6 = r8
            goto L2f
        L2e:
            r6 = r3
        L2f:
            r5 = r4
        L30:
            int r4 = r4 + 1
            goto Lf
        L33:
            if (r5 < 0) goto L4d
            zv1 r4 = new zv1
            android.view.View r6 = super.getChildAt(r5)
            r4.<init>(r6)
            r11.z0 = r4
            if (r5 != r8) goto L48
            if (r0 != r1) goto L46
        L44:
            r1 = r3
            goto L4f
        L46:
            r7 = r2
            goto L44
        L48:
            if (r0 != r7) goto L4d
            r1 = r2
            r7 = r8
            goto L4f
        L4d:
            r1 = r2
            r7 = r1
        L4f:
            r4 = r3
        L50:
            if (r4 >= r0) goto L9d
            android.view.View r5 = super.getChildAt(r4)
            if (r4 == r1) goto L8b
            if (r4 == r7) goto L65
            if (r1 != r2) goto L65
            xv1 r6 = r11.x0
            if (r6 != 0) goto L65
            boolean r6 = r5 instanceof defpackage.bw1
            if (r6 == 0) goto L65
            goto L8b
        L65:
            if (r4 == r7) goto L6d
            if (r7 != r2) goto L9a
            boolean r6 = r5 instanceof defpackage.aw1
            if (r6 == 0) goto L9a
        L6d:
            boolean r6 = r11.G
            if (r6 != 0) goto L78
            boolean r6 = r11.c0
            if (r6 != 0) goto L76
            goto L78
        L76:
            r6 = r3
            goto L79
        L78:
            r6 = r8
        L79:
            r11.G = r6
            boolean r6 = r5 instanceof defpackage.aw1
            if (r6 == 0) goto L82
            aw1 r5 = (defpackage.aw1) r5
            goto L88
        L82:
            com.scwang.smart.refresh.layout.wrapper.RefreshFooterWrapper r6 = new com.scwang.smart.refresh.layout.wrapper.RefreshFooterWrapper
            r6.<init>(r5)
            r5 = r6
        L88:
            r11.y0 = r5
            goto L9a
        L8b:
            boolean r6 = r5 instanceof defpackage.bw1
            if (r6 == 0) goto L92
            bw1 r5 = (defpackage.bw1) r5
            goto L98
        L92:
            com.scwang.smart.refresh.layout.wrapper.RefreshHeaderWrapper r6 = new com.scwang.smart.refresh.layout.wrapper.RefreshHeaderWrapper
            r6.<init>(r5)
            r5 = r6
        L98:
            r11.x0 = r5
        L9a:
            int r4 = r4 + 1
            goto L50
        L9d:
            return
        L9e:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "最多只支持3个子View，Most only support three sub view"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.onFinishInflate():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int iMax;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = super.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = super.getChildAt(i6);
            if (childAt.getVisibility() != 8 && !"GONE".equals(childAt.getTag(R$id.srl_tag))) {
                yv1 yv1Var = this.z0;
                if (yv1Var != null && yv1Var.getView() == childAt) {
                    boolean z2 = isInEditMode() && this.M && u(this.F) && this.x0 != null;
                    View view = this.z0.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : Q0;
                    int i7 = marginLayoutParams.leftMargin + paddingLeft;
                    int i8 = marginLayoutParams.topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i7;
                    int measuredHeight = view.getMeasuredHeight() + i8;
                    if (z2 && v(this.J, this.x0)) {
                        int i9 = this.m0;
                        i8 += i9;
                        measuredHeight += i9;
                    }
                    view.layout(i7, i8, measuredWidth, measuredHeight);
                }
                xv1 xv1Var = this.x0;
                if (xv1Var != null && xv1Var.getView() == childAt) {
                    boolean z3 = isInEditMode() && this.M && u(this.F);
                    View view2 = this.x0.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : Q0;
                    int i10 = marginLayoutParams2.leftMargin;
                    int i11 = marginLayoutParams2.topMargin + this.q0;
                    int measuredWidth2 = view2.getMeasuredWidth() + i10;
                    int measuredHeight2 = view2.getMeasuredHeight() + i11;
                    if (!z3 && this.x0.getSpinnerStyle() == z52.d) {
                        int i12 = this.m0;
                        i11 -= i12;
                        measuredHeight2 -= i12;
                    }
                    view2.layout(i10, i11, measuredWidth2, measuredHeight2);
                }
                xv1 xv1Var2 = this.y0;
                if (xv1Var2 != null && xv1Var2.getView() == childAt) {
                    boolean z4 = isInEditMode() && this.M && u(this.G);
                    View view3 = this.y0.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : Q0;
                    z52 spinnerStyle = this.y0.getSpinnerStyle();
                    int i13 = marginLayoutParams3.leftMargin;
                    int measuredHeight3 = (marginLayoutParams3.topMargin + getMeasuredHeight()) - this.r0;
                    if (this.a0 && this.b0 && this.L && this.z0 != null && this.y0.getSpinnerStyle() == z52.d && u(this.G)) {
                        View view4 = this.z0.getView();
                        ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                        measuredHeight3 = view4.getMeasuredHeight() + paddingTop + paddingTop + (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin : 0);
                    }
                    if (spinnerStyle == z52.h) {
                        measuredHeight3 = marginLayoutParams3.topMargin - this.r0;
                    } else {
                        if (z4 || spinnerStyle == z52.g || spinnerStyle == z52.f) {
                            iMax = this.o0;
                        } else if (spinnerStyle.c && this.b < 0) {
                            iMax = Math.max(u(this.G) ? -this.b : 0, 0);
                        }
                        measuredHeight3 -= iMax;
                    }
                    view3.layout(i13, measuredHeight3, view3.getMeasuredWidth() + i13, view3.getMeasuredHeight() + measuredHeight3);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0262  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r18, int r19) {
        /*
            Method dump skipped, instructions count: 859
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f2, float f3, boolean z) {
        return this.k0.a(f2, f3, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f2, float f3) {
        return (this.L0 && f3 > 0.0f) || B(-f3) || this.k0.b(f2, f3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
        int i4 = this.h0;
        int i5 = 0;
        if (i3 * i4 > 0) {
            if (Math.abs(i3) > Math.abs(this.h0)) {
                int i6 = this.h0;
                this.h0 = 0;
                i5 = i6;
            } else {
                this.h0 -= i3;
                i5 = i3;
            }
            w(this.h0);
        } else if (i3 > 0 && this.L0) {
            int i7 = i4 - i3;
            this.h0 = i7;
            w(i7);
            i5 = i3;
        }
        this.k0.c(i2, i3 - i5, iArr, null);
        iArr[1] = iArr[1] + i5;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        i02 i02Var;
        ViewParent parent;
        i02 i02Var2;
        boolean zF = this.k0.f(i2, i3, i4, i5, this.j0);
        int i6 = i5 + this.j0[1];
        if ((i6 < 0 && ((this.F || this.O) && (this.h0 != 0 || (i02Var2 = this.g0) == null || i02Var2.a(this.z0.getView())))) || (i6 > 0 && ((this.G || this.O) && (this.h0 != 0 || (i02Var = this.g0) == null || i02Var.b(this.z0.getView()))))) {
            ew1 ew1Var = this.E0;
            if (ew1Var == ew1.None || ew1Var.e) {
                this.C0.a(i6 > 0 ? ew1.PullUpToLoad : ew1.PullDownToRefresh);
                if (!zF && (parent = getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
            int i7 = this.h0 - i6;
            this.h0 = i7;
            w(i7);
        }
        if (!this.L0 || i3 >= 0) {
            return;
        }
        this.L0 = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i2) {
        this.l0.b(view, view2, i2);
        this.k0.p(i2 & 2);
        this.h0 = this.b;
        this.i0 = true;
        t(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i2) {
        return isEnabled() && isNestedScrollingEnabled() && (i2 & 2) != 0 && (this.O || this.F || this.G);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.l0.d(view);
        this.i0 = false;
        this.h0 = 0;
        y();
        this.k0.r();
    }

    public dw1 p(int i2) {
        return q(i2, true, Boolean.FALSE);
    }

    public dw1 q(int i2, boolean z, Boolean bool) {
        int i3 = i2 >> 16;
        int i4 = (i2 << 16) >> 16;
        g gVar = new g(i3, bool, z);
        if (i4 > 0) {
            this.B0.postDelayed(gVar, i4);
        } else {
            gVar.run();
        }
        return this;
    }

    public dw1 r(boolean z) {
        return z ? q(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.F0))), 300) << 16, true, Boolean.FALSE) : q(0, false, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (tl2.W(this.z0.j())) {
            this.t = z;
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    public dw1 s() {
        return q(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.F0))), 300) << 16, true, Boolean.TRUE);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.U = z;
        this.k0.n(z);
    }

    public void setStateDirectLoading(boolean z) {
        ew1 ew1Var = this.D0;
        ew1 ew1Var2 = ew1.Loading;
        if (ew1Var != ew1Var2) {
            this.F0 = System.currentTimeMillis();
            this.L0 = true;
            x(ew1Var2);
            l(2000);
            xv1 xv1Var = this.y0;
            if (xv1Var != null) {
                float f2 = this.t0;
                if (f2 < 10.0f) {
                    f2 *= this.o0;
                }
                xv1Var.h(this, this.o0, (int) f2);
            }
        }
    }

    public void setStateLoading(boolean z) {
        b bVar = new b(z);
        x(ew1.LoadReleased);
        ValueAnimator valueAnimatorC = this.C0.c(-this.o0);
        if (valueAnimatorC != null) {
            valueAnimatorC.addListener(bVar);
        }
        xv1 xv1Var = this.y0;
        if (xv1Var != null) {
            float f2 = this.t0;
            if (f2 < 10.0f) {
                f2 *= this.o0;
            }
            xv1Var.f(this, this.o0, (int) f2);
        }
        if (valueAnimatorC == null) {
            bVar.onAnimationEnd(null);
        }
    }

    public void setStateRefreshing(boolean z) {
        c cVar = new c(z);
        x(ew1.RefreshReleased);
        ValueAnimator valueAnimatorC = this.C0.c(this.m0);
        if (valueAnimatorC != null) {
            valueAnimatorC.addListener(cVar);
        }
        xv1 xv1Var = this.x0;
        if (xv1Var != null) {
            float f2 = this.s0;
            if (f2 < 10.0f) {
                f2 *= this.m0;
            }
            xv1Var.f(this, this.m0, (int) f2);
        }
        if (valueAnimatorC == null) {
            cVar.onAnimationEnd(null);
        }
    }

    public void setViceState(ew1 ew1Var) {
        ew1 ew1Var2 = this.D0;
        if (ew1Var2.d && ew1Var2.a != ew1Var.a) {
            x(ew1.None);
        }
        if (this.E0 != ew1Var) {
            this.E0 = ew1Var;
        }
    }

    public boolean t(int i2) {
        if (i2 == 0) {
            if (this.P0 != null) {
                ew1 ew1Var = this.D0;
                if (ew1Var.f || ew1Var == ew1.TwoLevelReleased || ew1Var == ew1.RefreshReleased || ew1Var == ew1.LoadReleased) {
                    return true;
                }
                if (ew1Var == ew1.PullDownCanceled) {
                    this.C0.a(ew1.PullDownToRefresh);
                } else if (ew1Var == ew1.PullUpCanceled) {
                    this.C0.a(ew1.PullUpToLoad);
                }
                this.P0.setDuration(0L);
                this.P0.cancel();
                this.P0 = null;
            }
            this.O0 = null;
        }
        return this.P0 != null;
    }

    public boolean u(boolean z) {
        return z && !this.Q;
    }

    public boolean v(boolean z, xv1 xv1Var) {
        return z || this.Q || xv1Var == null || xv1Var.getSpinnerStyle() == z52.f;
    }

    public void w(float f2) {
        ew1 ew1Var;
        float f3 = (!this.i0 || this.T || f2 >= 0.0f || this.z0.g()) ? f2 : 0.0f;
        if (f3 > this.g * 5 && getTag() == null && getTag(R$id.srl_tag) == null) {
            float f4 = this.n;
            int i2 = this.g;
            if (f4 < i2 / 6.0f && this.m < i2 / 16.0f) {
                Toast.makeText(getContext(), "你这么死拉，臣妾做不到啊！", 0).show();
                setTag(R$id.srl_tag, "你这么死拉，臣妾做不到啊！");
            }
        }
        ew1 ew1Var2 = this.D0;
        if (ew1Var2 == ew1.TwoLevel && f3 > 0.0f) {
            this.C0.g(Math.min((int) f3, getMeasuredHeight()), true);
        } else if (ew1Var2 == ew1.Refreshing && f3 >= 0.0f) {
            int i3 = this.m0;
            if (f3 < i3) {
                this.C0.g((int) f3, true);
            } else {
                float f5 = this.s0;
                if (f5 < 10.0f) {
                    f5 *= i3;
                }
                double d2 = f5 - i3;
                int iMax = Math.max((this.g * 4) / 3, getHeight());
                int i4 = this.m0;
                double d3 = iMax - i4;
                double dMax = Math.max(0.0f, (f3 - i4) * this.p);
                double d4 = -dMax;
                if (d3 == 0.0d) {
                    d3 = 1.0d;
                }
                this.C0.g(((int) Math.min(d2 * (1.0d - Math.pow(100.0d, d4 / d3)), dMax)) + this.m0, true);
            }
        } else if (f3 < 0.0f && (ew1Var2 == ew1.Loading || ((this.L && this.a0 && this.b0 && u(this.G)) || (this.P && !this.a0 && u(this.G))))) {
            int i5 = this.o0;
            if (f3 > (-i5)) {
                this.C0.g((int) f3, true);
            } else {
                float f6 = this.t0;
                if (f6 < 10.0f) {
                    f6 *= i5;
                }
                double d5 = f6 - i5;
                int iMax2 = Math.max((this.g * 4) / 3, getHeight());
                int i6 = this.o0;
                double d6 = iMax2 - i6;
                double d7 = -Math.min(0.0f, (i6 + f3) * this.p);
                double d8 = -d7;
                if (d6 == 0.0d) {
                    d6 = 1.0d;
                }
                this.C0.g(((int) (-Math.min(d5 * (1.0d - Math.pow(100.0d, d8 / d6)), d7))) - this.o0, true);
            }
        } else if (f3 >= 0.0f) {
            float f7 = this.s0;
            double d9 = f7 < 10.0f ? this.m0 * f7 : f7;
            double dMax2 = Math.max(this.g / 2, getHeight());
            double dMax3 = Math.max(0.0f, this.p * f3);
            double d10 = -dMax3;
            if (dMax2 == 0.0d) {
                dMax2 = 1.0d;
            }
            this.C0.g((int) Math.min(d9 * (1.0d - Math.pow(100.0d, d10 / dMax2)), dMax3), true);
        } else {
            float f8 = this.t0;
            double d11 = f8 < 10.0f ? this.o0 * f8 : f8;
            double dMax4 = Math.max(this.g / 2, getHeight());
            double d12 = -Math.min(0.0f, this.p * f3);
            this.C0.g((int) (-Math.min(d11 * (1.0d - Math.pow(100.0d, (-d12) / (dMax4 == 0.0d ? 1.0d : dMax4))), d12)), true);
        }
        if (!this.P || this.a0 || !u(this.G) || f3 >= 0.0f || (ew1Var = this.D0) == ew1.Refreshing || ew1Var == ew1.Loading || ew1Var == ew1.LoadFinish) {
            return;
        }
        if (this.W) {
            this.O0 = null;
            this.C0.c(-this.o0);
        }
        setStateDirectLoading(false);
        this.B0.postDelayed(new f(), this.f);
    }

    public void x(ew1 ew1Var) {
        ew1 ew1Var2 = this.D0;
        if (ew1Var2 == ew1Var) {
            if (this.E0 != ew1Var2) {
                this.E0 = ew1Var2;
                return;
            }
            return;
        }
        this.D0 = ew1Var;
        this.E0 = ew1Var;
        xv1 xv1Var = this.x0;
        xv1 xv1Var2 = this.y0;
        if (xv1Var != null) {
            xv1Var.i(this, ew1Var2, ew1Var);
        }
        if (xv1Var2 != null) {
            xv1Var2.i(this, ew1Var2, ew1Var);
        }
        if (ew1Var == ew1.LoadFinish) {
            this.L0 = false;
        }
    }

    public void y() {
        ew1 ew1Var = this.D0;
        if (ew1Var == ew1.TwoLevel) {
            if (this.A <= -1000 || this.b <= getHeight() / 2) {
                if (this.r) {
                    this.C0.b();
                    return;
                }
                return;
            } else {
                ValueAnimator valueAnimatorC = this.C0.c(getHeight());
                if (valueAnimatorC != null) {
                    valueAnimatorC.setDuration(this.e);
                    return;
                }
                return;
            }
        }
        ew1 ew1Var2 = ew1.Loading;
        if (ew1Var == ew1Var2 || (this.L && this.a0 && this.b0 && this.b < 0 && u(this.G))) {
            int i2 = this.b;
            int i3 = this.o0;
            if (i2 < (-i3)) {
                this.C0.c(-i3);
                return;
            } else {
                if (i2 > 0) {
                    this.C0.c(0);
                    return;
                }
                return;
            }
        }
        ew1 ew1Var3 = this.D0;
        ew1 ew1Var4 = ew1.Refreshing;
        if (ew1Var3 == ew1Var4) {
            int i4 = this.b;
            int i5 = this.m0;
            if (i4 > i5) {
                this.C0.c(i5);
                return;
            } else {
                if (i4 < 0) {
                    this.C0.c(0);
                    return;
                }
                return;
            }
        }
        if (ew1Var3 == ew1.PullDownToRefresh) {
            this.C0.a(ew1.PullDownCanceled);
            return;
        }
        if (ew1Var3 == ew1.PullUpToLoad) {
            this.C0.a(ew1.PullUpCanceled);
            return;
        }
        if (ew1Var3 == ew1.ReleaseToRefresh) {
            this.C0.a(ew1Var4);
            return;
        }
        if (ew1Var3 == ew1.ReleaseToLoad) {
            this.C0.a(ew1Var2);
            return;
        }
        if (ew1Var3 == ew1.ReleaseToTwoLevel) {
            this.C0.a(ew1.TwoLevelReleased);
            return;
        }
        if (ew1Var3 == ew1.RefreshReleased) {
            if (this.P0 == null) {
                this.C0.c(this.m0);
            }
        } else if (ew1Var3 == ew1.LoadReleased) {
            if (this.P0 == null) {
                this.C0.c(-this.o0);
            }
        } else {
            if (ew1Var3 == ew1.LoadFinish || this.b == 0) {
                return;
            }
            this.C0.c(0);
        }
    }

    public dw1 z(boolean z) {
        ew1 ew1Var = this.D0;
        if (ew1Var == ew1.Refreshing && z) {
            s();
        } else if (ew1Var == ew1.Loading && z) {
            n();
        } else if (this.a0 != z) {
            this.a0 = z;
            xv1 xv1Var = this.y0;
            if (xv1Var instanceof aw1) {
                if (((aw1) xv1Var).a(z)) {
                    this.b0 = true;
                    if (this.a0 && this.L && this.b > 0 && this.y0.getSpinnerStyle() == z52.d && u(this.G) && v(this.F, this.x0)) {
                        this.y0.getView().setTranslationY(this.b);
                    }
                } else {
                    this.b0 = false;
                    new RuntimeException("Footer:" + this.y0 + " NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])").printStackTrace();
                }
            }
        }
        return this;
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = 300;
        this.f = 300;
        this.p = 0.5f;
        this.q = 'n';
        this.u = -1;
        this.v = -1;
        this.w = -1;
        this.x = -1;
        this.F = true;
        this.G = false;
        this.H = true;
        this.I = true;
        this.J = true;
        this.K = true;
        this.L = false;
        this.M = true;
        this.N = true;
        this.O = false;
        this.P = true;
        this.Q = false;
        this.R = true;
        this.S = true;
        this.T = true;
        this.U = true;
        this.V = false;
        this.W = false;
        this.a0 = false;
        this.b0 = false;
        this.c0 = false;
        this.d0 = false;
        this.e0 = false;
        this.j0 = new int[2];
        this.k0 = new id1(this);
        this.l0 = new md1(this);
        x30 x30Var = x30.c;
        this.n0 = x30Var;
        this.p0 = x30Var;
        this.s0 = 2.5f;
        this.t0 = 2.5f;
        this.u0 = 1.0f;
        this.v0 = 1.0f;
        this.w0 = 0.16666667f;
        this.C0 = new m();
        ew1 ew1Var = ew1.None;
        this.D0 = ew1Var;
        this.E0 = ew1Var;
        this.F0 = 0L;
        this.G0 = 0;
        this.H0 = 0;
        this.L0 = false;
        this.M0 = false;
        this.N0 = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.B0 = new Handler(Looper.getMainLooper());
        this.B = new Scroller(context);
        this.C = VelocityTracker.obtain();
        this.g = context.getResources().getDisplayMetrics().heightPixels;
        this.D = new h52(h52.b);
        this.a = viewConfiguration.getScaledTouchSlop();
        this.y = viewConfiguration.getScaledMinimumFlingVelocity();
        this.z = viewConfiguration.getScaledMaximumFlingVelocity();
        this.o0 = h52.c(60.0f);
        this.m0 = h52.c(100.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SmartRefreshLayout);
        if (!typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_android_clipToPadding)) {
            super.setClipToPadding(false);
        }
        if (!typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_android_clipChildren)) {
            super.setClipChildren(false);
        }
        this.p = typedArrayObtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlDragRate, this.p);
        this.s0 = typedArrayObtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlHeaderMaxDragRate, this.s0);
        this.t0 = typedArrayObtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlFooterMaxDragRate, this.t0);
        this.u0 = typedArrayObtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlHeaderTriggerRate, this.u0);
        this.v0 = typedArrayObtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlFooterTriggerRate, this.v0);
        this.F = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableRefresh, this.F);
        this.f = typedArrayObtainStyledAttributes.getInt(R$styleable.SmartRefreshLayout_srlReboundDuration, this.f);
        this.G = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableLoadMore, this.G);
        this.m0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlHeaderHeight, this.m0);
        this.o0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlFooterHeight, this.o0);
        this.q0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlHeaderInsetStart, this.q0);
        this.r0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlFooterInsetStart, this.r0);
        this.V = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlDisableContentWhenRefresh, this.V);
        this.W = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlDisableContentWhenLoading, this.W);
        this.J = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent, this.J);
        this.K = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableFooterTranslationContent, this.K);
        this.M = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnablePreviewInEditMode, this.M);
        this.P = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableAutoLoadMore, this.P);
        this.N = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableOverScrollBounce, this.N);
        this.Q = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnablePureScrollMode, this.Q);
        this.R = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableScrollContentWhenLoaded, this.R);
        this.S = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableScrollContentWhenRefreshed, this.S);
        this.T = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableLoadMoreWhenContentNotFull, this.T);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableFooterFollowWhenLoadFinished, this.L);
        this.L = z;
        this.L = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableFooterFollowWhenNoMoreData, z);
        this.H = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableClipHeaderWhenFixedBehind, this.H);
        this.I = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableClipFooterWhenFixedBehind, this.I);
        this.O = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableOverScrollDrag, this.O);
        this.u = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlFixedHeaderViewId, this.u);
        this.v = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlFixedFooterViewId, this.v);
        this.w = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlHeaderTranslationViewId, this.w);
        this.x = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlFooterTranslationViewId, this.x);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableNestedScrolling, this.U);
        this.U = z2;
        this.k0.n(z2);
        this.c0 = this.c0 || typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlEnableLoadMore);
        this.d0 = this.d0 || typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent);
        this.e0 = this.e0 || typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlEnableFooterTranslationContent);
        this.n0 = typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlHeaderHeight) ? x30.i : this.n0;
        this.p0 = typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlFooterHeight) ? x30.i : this.p0;
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.SmartRefreshLayout_srlAccentColor, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(R$styleable.SmartRefreshLayout_srlPrimaryColor, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.E = new int[]{color2, color};
            } else {
                this.E = new int[]{color2};
            }
        } else if (color != 0) {
            this.E = new int[]{0, color};
        }
        if (this.Q && !this.c0 && !this.G) {
            this.G = true;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static class l extends ViewGroup.MarginLayoutParams {
        public int a;
        public z52 b;

        public l(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = 0;
            this.b = null;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SmartRefreshLayout_Layout);
            this.a = typedArrayObtainStyledAttributes.getColor(R$styleable.SmartRefreshLayout_Layout_layout_srlBackgroundColor, this.a);
            if (typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle)) {
                this.b = z52.i[typedArrayObtainStyledAttributes.getInt(R$styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle, z52.d.a)];
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public l(int i, int i2) {
            super(i, i2);
            this.a = 0;
            this.b = null;
        }
    }
}
