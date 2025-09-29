package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.constraintlayout.motion.widget.a;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.R$styleable;
import defpackage.ac1;
import defpackage.aw;
import defpackage.bw;
import defpackage.c72;
import defpackage.cc1;
import defpackage.cm1;
import defpackage.kd1;
import defpackage.m20;
import defpackage.ol0;
import defpackage.ql0;
import defpackage.rb;
import defpackage.rz0;
import defpackage.sz;
import defpackage.uk0;
import defpackage.un2;
import defpackage.v62;
import defpackage.ye0;
import defpackage.zv;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements kd1 {
    public static boolean I0;
    public float A;
    public boolean A0;
    public int B;
    public l B0;
    public f C;
    public g C0;
    public boolean D;
    public boolean D0;
    public c72 E;
    public RectF E0;
    public e F;
    public View F0;
    public m20 G;
    public Matrix G0;
    public boolean H;
    public ArrayList H0;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public float N;
    public float O;
    public long P;
    public float Q;
    public boolean R;
    public ArrayList S;
    public ArrayList T;
    public ArrayList U;
    public CopyOnWriteArrayList V;
    public int W;
    public androidx.constraintlayout.motion.widget.a a;
    public long a0;
    public Interpolator b;
    public float b0;
    public Interpolator c;
    public int c0;
    public float d;
    public float d0;
    public int e;
    public boolean e0;
    public int f;
    public boolean f0;
    public int g;
    public int g0;
    public int h0;
    public int i;
    public int i0;
    public int j;
    public int j0;
    public int k0;
    public int l0;
    public boolean m;
    public float m0;
    public HashMap n;
    public rz0 n0;
    public boolean o0;
    public long p;
    public j p0;
    public float q;
    public Runnable q0;
    public float r;
    public int[] r0;
    public float s;
    public int s0;
    public long t;
    public boolean t0;
    public float u;
    public int u0;
    public boolean v;
    public HashMap v0;
    public boolean w;
    public int w0;
    public boolean x;
    public int x0;
    public k y;
    public int y0;
    public float z;
    public Rect z0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.p0.a();
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ View a;

        public b(MotionLayout motionLayout, View view) {
            this.a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.setNestedScrollingEnabled(true);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.p0.a();
        }
    }

    public static /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[l.values().length];
            a = iArr;
            try {
                iArr[l.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[l.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[l.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[l.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public class e extends cc1 {
        public float a = 0.0f;
        public float b = 0.0f;
        public float c;

        public e() {
        }

        @Override // defpackage.cc1
        public float a() {
            return MotionLayout.this.d;
        }

        public void b(float f, float f2, float f3) {
            this.a = f;
            this.b = f2;
            this.c = f3;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2;
            float f3;
            float f4 = this.a;
            if (f4 > 0.0f) {
                float f5 = this.c;
                if (f4 / f5 < f) {
                    f = f4 / f5;
                }
                MotionLayout.this.d = f4 - (f5 * f);
                f2 = (f4 * f) - (((f5 * f) * f) / 2.0f);
                f3 = this.b;
            } else {
                float f6 = this.c;
                if ((-f4) / f6 < f) {
                    f = (-f4) / f6;
                }
                MotionLayout.this.d = (f6 * f) + f4;
                f2 = (f4 * f) + (((f6 * f) * f) / 2.0f);
                f3 = this.b;
            }
            return f2 + f3;
        }
    }

    public class f {
        public float[] a;
        public int[] b;
        public float[] c;
        public Path d;
        public Paint e;
        public Paint f;
        public Paint g;
        public Paint h;
        public Paint i;
        public float[] j;
        public DashPathEffect p;
        public int q;
        public int t;
        public final int k = -21965;
        public final int l = -2067046;
        public final int m = -13391360;
        public final int n = 1996488704;
        public final int o = 10;
        public Rect r = new Rect();
        public boolean s = false;

        public f() {
            this.t = 1;
            Paint paint = new Paint();
            this.e = paint;
            paint.setAntiAlias(true);
            this.e.setColor(-21965);
            this.e.setStrokeWidth(2.0f);
            Paint paint2 = this.e;
            Paint.Style style = Paint.Style.STROKE;
            paint2.setStyle(style);
            Paint paint3 = new Paint();
            this.f = paint3;
            paint3.setAntiAlias(true);
            this.f.setColor(-2067046);
            this.f.setStrokeWidth(2.0f);
            this.f.setStyle(style);
            Paint paint4 = new Paint();
            this.g = paint4;
            paint4.setAntiAlias(true);
            this.g.setColor(-13391360);
            this.g.setStrokeWidth(2.0f);
            this.g.setStyle(style);
            Paint paint5 = new Paint();
            this.h = paint5;
            paint5.setAntiAlias(true);
            this.h.setColor(-13391360);
            this.h.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.j = new float[8];
            Paint paint6 = new Paint();
            this.i = paint6;
            paint6.setAntiAlias(true);
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.p = dashPathEffect;
            this.g.setPathEffect(dashPathEffect);
            this.c = new float[100];
            this.b = new int[50];
            if (this.s) {
                this.e.setStrokeWidth(8.0f);
                this.i.setStrokeWidth(8.0f);
                this.f.setStrokeWidth(8.0f);
                this.t = 4;
            }
        }

        public void a(Canvas canvas, HashMap map, int i, int i2) {
            if (map == null || map.size() == 0) {
                return;
            }
            canvas.save();
            if (!MotionLayout.this.isInEditMode() && (i2 & 1) == 2) {
                String str = MotionLayout.this.getContext().getResources().getResourceName(MotionLayout.this.g) + ":" + MotionLayout.this.getProgress();
                canvas.drawText(str, 10.0f, MotionLayout.this.getHeight() - 30, this.h);
                canvas.drawText(str, 11.0f, MotionLayout.this.getHeight() - 29, this.e);
            }
            for (ac1 ac1Var : map.values()) {
                int iM = ac1Var.m();
                if (i2 > 0 && iM == 0) {
                    iM = 1;
                }
                if (iM != 0) {
                    this.q = ac1Var.c(this.c, this.b);
                    if (iM >= 1) {
                        int i3 = i / 16;
                        float[] fArr = this.a;
                        if (fArr == null || fArr.length != i3 * 2) {
                            this.a = new float[i3 * 2];
                            this.d = new Path();
                        }
                        int i4 = this.t;
                        canvas.translate(i4, i4);
                        this.e.setColor(1996488704);
                        this.i.setColor(1996488704);
                        this.f.setColor(1996488704);
                        this.g.setColor(1996488704);
                        ac1Var.d(this.a, i3);
                        b(canvas, iM, this.q, ac1Var);
                        this.e.setColor(-21965);
                        this.f.setColor(-2067046);
                        this.i.setColor(-2067046);
                        this.g.setColor(-13391360);
                        int i5 = this.t;
                        canvas.translate(-i5, -i5);
                        b(canvas, iM, this.q, ac1Var);
                        if (iM == 5) {
                            j(canvas, ac1Var);
                        }
                    }
                }
            }
            canvas.restore();
        }

        public void b(Canvas canvas, int i, int i2, ac1 ac1Var) {
            if (i == 4) {
                d(canvas);
            }
            if (i == 2) {
                g(canvas);
            }
            if (i == 3) {
                e(canvas);
            }
            c(canvas);
            k(canvas, i, i2, ac1Var);
        }

        public final void c(Canvas canvas) {
            canvas.drawLines(this.a, this.e);
        }

        public final void d(Canvas canvas) {
            boolean z = false;
            boolean z2 = false;
            for (int i = 0; i < this.q; i++) {
                int i2 = this.b[i];
                if (i2 == 1) {
                    z = true;
                }
                if (i2 == 0) {
                    z2 = true;
                }
            }
            if (z) {
                g(canvas);
            }
            if (z2) {
                e(canvas);
            }
        }

        public final void e(Canvas canvas) {
            float[] fArr = this.a;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[fArr.length - 2];
            float f4 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f, f3), Math.max(f2, f4), Math.max(f, f3), Math.max(f2, f4), this.g);
            canvas.drawLine(Math.min(f, f3), Math.min(f2, f4), Math.min(f, f3), Math.max(f2, f4), this.g);
        }

        public final void f(Canvas canvas, float f, float f2) {
            float[] fArr = this.a;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float fMin = Math.min(f3, f5);
            float fMax = Math.max(f4, f6);
            float fMin2 = f - Math.min(f3, f5);
            float fMax2 = Math.max(f4, f6) - f2;
            String str = "" + (((int) (((fMin2 * 100.0f) / Math.abs(f5 - f3)) + 0.5d)) / 100.0f);
            l(str, this.h);
            canvas.drawText(str, ((fMin2 / 2.0f) - (this.r.width() / 2)) + fMin, f2 - 20.0f, this.h);
            canvas.drawLine(f, f2, Math.min(f3, f5), f2, this.g);
            String str2 = "" + (((int) (((fMax2 * 100.0f) / Math.abs(f6 - f4)) + 0.5d)) / 100.0f);
            l(str2, this.h);
            canvas.drawText(str2, f + 5.0f, fMax - ((fMax2 / 2.0f) - (this.r.height() / 2)), this.h);
            canvas.drawLine(f, f2, f, Math.max(f4, f6), this.g);
        }

        public final void g(Canvas canvas) {
            float[] fArr = this.a;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.g);
        }

        public final void h(Canvas canvas, float f, float f2) {
            float[] fArr = this.a;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float fHypot = (float) Math.hypot(f3 - f5, f4 - f6);
            float f7 = f5 - f3;
            float f8 = f6 - f4;
            float f9 = (((f - f3) * f7) + ((f2 - f4) * f8)) / (fHypot * fHypot);
            float f10 = f3 + (f7 * f9);
            float f11 = f4 + (f9 * f8);
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f10, f11);
            float fHypot2 = (float) Math.hypot(f10 - f, f11 - f2);
            String str = "" + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
            l(str, this.h);
            canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (this.r.width() / 2), -20.0f, this.h);
            canvas.drawLine(f, f2, f10, f11, this.g);
        }

        public final void i(Canvas canvas, float f, float f2, int i, int i2) {
            String str = "" + (((int) ((((f - (i / 2)) * 100.0f) / (MotionLayout.this.getWidth() - i)) + 0.5d)) / 100.0f);
            l(str, this.h);
            canvas.drawText(str, ((f / 2.0f) - (this.r.width() / 2)) + 0.0f, f2 - 20.0f, this.h);
            canvas.drawLine(f, f2, Math.min(0.0f, 1.0f), f2, this.g);
            String str2 = "" + (((int) ((((f2 - (i2 / 2)) * 100.0f) / (MotionLayout.this.getHeight() - i2)) + 0.5d)) / 100.0f);
            l(str2, this.h);
            canvas.drawText(str2, f + 5.0f, 0.0f - ((f2 / 2.0f) - (this.r.height() / 2)), this.h);
            canvas.drawLine(f, f2, f, Math.max(0.0f, 1.0f), this.g);
        }

        public final void j(Canvas canvas, ac1 ac1Var) {
            this.d.reset();
            for (int i = 0; i <= 50; i++) {
                ac1Var.e(i / 50, this.j, 0);
                Path path = this.d;
                float[] fArr = this.j;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.d;
                float[] fArr2 = this.j;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.d;
                float[] fArr3 = this.j;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.d;
                float[] fArr4 = this.j;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.d.close();
            }
            this.e.setColor(1140850688);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.d, this.e);
            canvas.translate(-2.0f, -2.0f);
            this.e.setColor(-65536);
            canvas.drawPath(this.d, this.e);
        }

        public final void k(Canvas canvas, int i, int i2, ac1 ac1Var) {
            int width;
            int height;
            float f;
            float f2;
            View view = ac1Var.b;
            if (view != null) {
                width = view.getWidth();
                height = ac1Var.b.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            for (int i3 = 1; i3 < i2 - 1; i3++) {
                if (i != 4 || this.b[i3 - 1] != 0) {
                    float[] fArr = this.c;
                    int i4 = i3 * 2;
                    float f3 = fArr[i4];
                    float f4 = fArr[i4 + 1];
                    this.d.reset();
                    this.d.moveTo(f3, f4 + 10.0f);
                    this.d.lineTo(f3 + 10.0f, f4);
                    this.d.lineTo(f3, f4 - 10.0f);
                    this.d.lineTo(f3 - 10.0f, f4);
                    this.d.close();
                    int i5 = i3 - 1;
                    ac1Var.q(i5);
                    if (i == 4) {
                        int i6 = this.b[i5];
                        if (i6 == 1) {
                            h(canvas, f3 - 0.0f, f4 - 0.0f);
                        } else if (i6 == 0) {
                            f(canvas, f3 - 0.0f, f4 - 0.0f);
                        } else {
                            if (i6 == 2) {
                                f = f4;
                                f2 = f3;
                                i(canvas, f3 - 0.0f, f4 - 0.0f, width, height);
                            }
                            canvas.drawPath(this.d, this.i);
                        }
                        f = f4;
                        f2 = f3;
                        canvas.drawPath(this.d, this.i);
                    } else {
                        f = f4;
                        f2 = f3;
                    }
                    if (i == 2) {
                        h(canvas, f2 - 0.0f, f - 0.0f);
                    }
                    if (i == 3) {
                        f(canvas, f2 - 0.0f, f - 0.0f);
                    }
                    if (i == 6) {
                        i(canvas, f2 - 0.0f, f - 0.0f, width, height);
                    }
                    canvas.drawPath(this.d, this.i);
                }
            }
            float[] fArr2 = this.a;
            if (fArr2.length > 1) {
                canvas.drawCircle(fArr2[0], fArr2[1], 8.0f, this.f);
                float[] fArr3 = this.a;
                canvas.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.f);
            }
        }

        public void l(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.r);
        }
    }

    public class g {
        public bw a = new bw();
        public bw b = new bw();
        public androidx.constraintlayout.widget.b c = null;
        public androidx.constraintlayout.widget.b d = null;
        public int e;
        public int f;

        public g() {
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x00d6  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0123 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a() {
            /*
                Method dump skipped, instructions count: 326
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.g.a():void");
        }

        public final void b(int i, int i2) {
            int optimizationLevel = MotionLayout.this.getOptimizationLevel();
            MotionLayout motionLayout = MotionLayout.this;
            if (motionLayout.f == motionLayout.getStartState()) {
                MotionLayout motionLayout2 = MotionLayout.this;
                bw bwVar = this.b;
                androidx.constraintlayout.widget.b bVar = this.d;
                motionLayout2.resolveSystem(bwVar, optimizationLevel, (bVar == null || bVar.d == 0) ? i : i2, (bVar == null || bVar.d == 0) ? i2 : i);
                androidx.constraintlayout.widget.b bVar2 = this.c;
                if (bVar2 != null) {
                    MotionLayout motionLayout3 = MotionLayout.this;
                    bw bwVar2 = this.a;
                    int i3 = bVar2.d;
                    int i4 = i3 == 0 ? i : i2;
                    if (i3 == 0) {
                        i = i2;
                    }
                    motionLayout3.resolveSystem(bwVar2, optimizationLevel, i4, i);
                    return;
                }
                return;
            }
            androidx.constraintlayout.widget.b bVar3 = this.c;
            if (bVar3 != null) {
                MotionLayout motionLayout4 = MotionLayout.this;
                bw bwVar3 = this.a;
                int i5 = bVar3.d;
                motionLayout4.resolveSystem(bwVar3, optimizationLevel, i5 == 0 ? i : i2, i5 == 0 ? i2 : i);
            }
            MotionLayout motionLayout5 = MotionLayout.this;
            bw bwVar4 = this.b;
            androidx.constraintlayout.widget.b bVar4 = this.d;
            int i6 = (bVar4 == null || bVar4.d == 0) ? i : i2;
            if (bVar4 == null || bVar4.d == 0) {
                i = i2;
            }
            motionLayout5.resolveSystem(bwVar4, optimizationLevel, i6, i);
        }

        public void c(bw bwVar, bw bwVar2) {
            ArrayList arrayListV1 = bwVar.v1();
            HashMap map = new HashMap();
            map.put(bwVar, bwVar2);
            bwVar2.v1().clear();
            bwVar2.n(bwVar, map);
            Iterator it = arrayListV1.iterator();
            while (it.hasNext()) {
                aw awVar = (aw) it.next();
                aw rbVar = awVar instanceof rb ? new rb() : awVar instanceof uk0 ? new uk0() : awVar instanceof ye0 ? new ye0() : awVar instanceof cm1 ? new cm1() : awVar instanceof ol0 ? new ql0() : new aw();
                bwVar2.a(rbVar);
                map.put(awVar, rbVar);
            }
            Iterator it2 = arrayListV1.iterator();
            while (it2.hasNext()) {
                aw awVar2 = (aw) it2.next();
                ((aw) map.get(awVar2)).n(awVar2, map);
            }
        }

        public aw d(bw bwVar, View view) {
            if (bwVar.u() == view) {
                return bwVar;
            }
            ArrayList arrayListV1 = bwVar.v1();
            int size = arrayListV1.size();
            for (int i = 0; i < size; i++) {
                aw awVar = (aw) arrayListV1.get(i);
                if (awVar.u() == view) {
                    return awVar;
                }
            }
            return null;
        }

        public void e(bw bwVar, androidx.constraintlayout.widget.b bVar, androidx.constraintlayout.widget.b bVar2) {
            this.c = bVar;
            this.d = bVar2;
            this.a = new bw();
            this.b = new bw();
            this.a.a2(((ConstraintLayout) MotionLayout.this).mLayoutWidget.N1());
            this.b.a2(((ConstraintLayout) MotionLayout.this).mLayoutWidget.N1());
            this.a.y1();
            this.b.y1();
            c(((ConstraintLayout) MotionLayout.this).mLayoutWidget, this.a);
            c(((ConstraintLayout) MotionLayout.this).mLayoutWidget, this.b);
            if (MotionLayout.this.s > 0.5d) {
                if (bVar != null) {
                    j(this.a, bVar);
                }
                j(this.b, bVar2);
            } else {
                j(this.b, bVar2);
                if (bVar != null) {
                    j(this.a, bVar);
                }
            }
            this.a.d2(MotionLayout.this.isRtl());
            this.a.f2();
            this.b.d2(MotionLayout.this.isRtl());
            this.b.f2();
            ViewGroup.LayoutParams layoutParams = MotionLayout.this.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    bw bwVar2 = this.a;
                    aw.b bVar3 = aw.b.WRAP_CONTENT;
                    bwVar2.T0(bVar3);
                    this.b.T0(bVar3);
                }
                if (layoutParams.height == -2) {
                    bw bwVar3 = this.a;
                    aw.b bVar4 = aw.b.WRAP_CONTENT;
                    bwVar3.k1(bVar4);
                    this.b.k1(bVar4);
                }
            }
        }

        public boolean f(int i, int i2) {
            return (i == this.e && i2 == this.f) ? false : true;
        }

        public void g(int i, int i2) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            MotionLayout motionLayout = MotionLayout.this;
            motionLayout.k0 = mode;
            motionLayout.l0 = mode2;
            motionLayout.getOptimizationLevel();
            b(i, i2);
            if (!(MotionLayout.this.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
                b(i, i2);
                MotionLayout.this.g0 = this.a.Y();
                MotionLayout.this.h0 = this.a.z();
                MotionLayout.this.i0 = this.b.Y();
                MotionLayout.this.j0 = this.b.z();
                MotionLayout motionLayout2 = MotionLayout.this;
                motionLayout2.f0 = (motionLayout2.g0 == motionLayout2.i0 && motionLayout2.h0 == motionLayout2.j0) ? false : true;
            }
            MotionLayout motionLayout3 = MotionLayout.this;
            int i3 = motionLayout3.g0;
            int i4 = motionLayout3.h0;
            int i5 = motionLayout3.k0;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                i3 = (int) (i3 + (motionLayout3.m0 * (motionLayout3.i0 - i3)));
            }
            int i6 = i3;
            int i7 = motionLayout3.l0;
            if (i7 == Integer.MIN_VALUE || i7 == 0) {
                i4 = (int) (i4 + (motionLayout3.m0 * (motionLayout3.j0 - i4)));
            }
            MotionLayout.this.resolveMeasuredDimension(i, i2, i6, i4, this.a.V1() || this.b.V1(), this.a.T1() || this.b.T1());
        }

        public void h() {
            g(MotionLayout.this.i, MotionLayout.this.j);
            MotionLayout.this.d0();
        }

        public void i(int i, int i2) {
            this.e = i;
            this.f = i2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void j(bw bwVar, androidx.constraintlayout.widget.b bVar) {
            SparseArray sparseArray = new SparseArray();
            Constraints.a aVar = new Constraints.a(-2, -2);
            sparseArray.clear();
            sparseArray.put(0, bwVar);
            sparseArray.put(MotionLayout.this.getId(), bwVar);
            if (bVar != null && bVar.d != 0) {
                MotionLayout motionLayout = MotionLayout.this;
                motionLayout.resolveSystem(this.b, motionLayout.getOptimizationLevel(), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getHeight(), 1073741824), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getWidth(), 1073741824));
            }
            Iterator it = bwVar.v1().iterator();
            while (it.hasNext()) {
                aw awVar = (aw) it.next();
                awVar.D0(true);
                sparseArray.put(((View) awVar.u()).getId(), awVar);
            }
            Iterator it2 = bwVar.v1().iterator();
            while (it2.hasNext()) {
                aw awVar2 = (aw) it2.next();
                View view = (View) awVar2.u();
                bVar.l(view.getId(), aVar);
                awVar2.o1(bVar.C(view.getId()));
                awVar2.P0(bVar.x(view.getId()));
                if (view instanceof ConstraintHelper) {
                    bVar.j((ConstraintHelper) view, awVar2, aVar, sparseArray);
                    if (view instanceof Barrier) {
                        ((Barrier) view).v();
                    }
                }
                aVar.resolveLayoutDirection(MotionLayout.this.getLayoutDirection());
                MotionLayout.this.applyConstraintsFromLayoutParams(false, view, awVar2, aVar, sparseArray);
                if (bVar.B(view.getId()) == 1) {
                    awVar2.n1(view.getVisibility());
                } else {
                    awVar2.n1(bVar.A(view.getId()));
                }
            }
            Iterator it3 = bwVar.v1().iterator();
            while (it3.hasNext()) {
                aw awVar3 = (aw) it3.next();
                if (awVar3 instanceof un2) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) awVar3.u();
                    ol0 ol0Var = (ol0) awVar3;
                    constraintHelper.t(bwVar, ol0Var, sparseArray);
                    ((un2) ol0Var).y1();
                }
            }
        }
    }

    public interface h {
        void a(MotionEvent motionEvent);

        float b();

        float c();

        void d(int i);

        void recycle();
    }

    public static class i implements h {
        public static i b = new i();
        public VelocityTracker a;

        public static i e() {
            b.a = VelocityTracker.obtain();
            return b;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
        public void a(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
        public float b() {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                return velocityTracker.getYVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
        public float c() {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
        public void d(int i) {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
        public void recycle() {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.a = null;
            }
        }
    }

    public class j {
        public float a = Float.NaN;
        public float b = Float.NaN;
        public int c = -1;
        public int d = -1;
        public final String e = "motion.progress";
        public final String f = "motion.velocity";
        public final String g = "motion.StartState";
        public final String h = "motion.EndState";

        public j() {
        }

        public void a() {
            int i = this.c;
            if (i != -1 || this.d != -1) {
                if (i == -1) {
                    MotionLayout.this.j0(this.d);
                } else {
                    int i2 = this.d;
                    if (i2 == -1) {
                        MotionLayout.this.setState(i, -1, -1);
                    } else {
                        MotionLayout.this.c0(i, i2);
                    }
                }
                MotionLayout.this.setState(l.SETUP);
            }
            if (Float.isNaN(this.b)) {
                if (Float.isNaN(this.a)) {
                    return;
                }
                MotionLayout.this.setProgress(this.a);
            } else {
                MotionLayout.this.b0(this.a, this.b);
                this.a = Float.NaN;
                this.b = Float.NaN;
                this.c = -1;
                this.d = -1;
            }
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.a);
            bundle.putFloat("motion.velocity", this.b);
            bundle.putInt("motion.StartState", this.c);
            bundle.putInt("motion.EndState", this.d);
            return bundle;
        }

        public void c() {
            this.d = MotionLayout.this.g;
            this.c = MotionLayout.this.e;
            this.b = MotionLayout.this.getVelocity();
            this.a = MotionLayout.this.getProgress();
        }

        public void d(int i) {
            this.d = i;
        }

        public void e(float f) {
            this.a = f;
        }

        public void f(int i) {
            this.c = i;
        }

        public void g(Bundle bundle) {
            this.a = bundle.getFloat("motion.progress");
            this.b = bundle.getFloat("motion.velocity");
            this.c = bundle.getInt("motion.StartState");
            this.d = bundle.getInt("motion.EndState");
        }

        public void h(float f) {
            this.b = f;
        }
    }

    public interface k {
        void a(MotionLayout motionLayout, int i, int i2, float f);

        void b(MotionLayout motionLayout, int i, int i2);

        void c(MotionLayout motionLayout, int i);
    }

    public enum l {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    public MotionLayout(Context context) {
        super(context);
        this.c = null;
        this.d = 0.0f;
        this.e = -1;
        this.f = -1;
        this.g = -1;
        this.i = 0;
        this.j = 0;
        this.m = true;
        this.n = new HashMap();
        this.p = 0L;
        this.q = 1.0f;
        this.r = 0.0f;
        this.s = 0.0f;
        this.u = 0.0f;
        this.w = false;
        this.x = false;
        this.B = 0;
        this.D = false;
        this.E = new c72();
        this.F = new e();
        this.H = true;
        this.M = false;
        this.R = false;
        this.S = null;
        this.T = null;
        this.U = null;
        this.V = null;
        this.W = 0;
        this.a0 = -1L;
        this.b0 = 0.0f;
        this.c0 = 0;
        this.d0 = 0.0f;
        this.e0 = false;
        this.f0 = false;
        this.n0 = new rz0();
        this.o0 = false;
        this.q0 = null;
        this.r0 = null;
        this.s0 = 0;
        this.t0 = false;
        this.u0 = 0;
        this.v0 = new HashMap();
        this.z0 = new Rect();
        this.A0 = false;
        this.B0 = l.UNDEFINED;
        this.C0 = new g();
        this.D0 = false;
        this.E0 = new RectF();
        this.F0 = null;
        this.G0 = null;
        this.H0 = new ArrayList();
        V(null);
    }

    public static boolean o0(float f2, float f3, float f4) {
        if (f2 > 0.0f) {
            float f5 = f2 / f4;
            return f3 + ((f2 * f5) - (((f4 * f5) * f5) / 2.0f)) > 1.0f;
        }
        float f6 = (-f2) / f4;
        return f3 + ((f2 * f6) + (((f4 * f6) * f6) / 2.0f)) < 0.0f;
    }

    public void D(float f2) {
        if (this.a == null) {
            return;
        }
        float f3 = this.s;
        float f4 = this.r;
        if (f3 != f4 && this.v) {
            this.s = f4;
        }
        float f5 = this.s;
        if (f5 == f2) {
            return;
        }
        this.D = false;
        this.u = f2;
        this.q = r0.p() / 1000.0f;
        setProgress(this.u);
        this.b = null;
        this.c = this.a.s();
        this.v = false;
        this.p = getNanoTime();
        this.w = true;
        this.r = f5;
        this.s = f5;
        invalidate();
    }

    public boolean E(int i2, ac1 ac1Var) {
        androidx.constraintlayout.motion.widget.a aVar = this.a;
        if (aVar != null) {
            return aVar.g(i2, ac1Var);
        }
        return false;
    }

    public final boolean F(View view, MotionEvent motionEvent, float f2, float f3) {
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            motionEvent.offsetLocation(f2, f3);
            boolean zOnTouchEvent = view.onTouchEvent(motionEvent);
            motionEvent.offsetLocation(-f2, -f3);
            return zOnTouchEvent;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(f2, f3);
        if (this.G0 == null) {
            this.G0 = new Matrix();
        }
        matrix.invert(this.G0);
        motionEventObtain.transform(this.G0);
        boolean zOnTouchEvent2 = view.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        return zOnTouchEvent2;
    }

    public final void G() {
        androidx.constraintlayout.motion.widget.a aVar = this.a;
        if (aVar == null) {
            return;
        }
        int iF = aVar.F();
        androidx.constraintlayout.motion.widget.a aVar2 = this.a;
        H(iF, aVar2.l(aVar2.F()));
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        Iterator it = this.a.o().iterator();
        while (it.hasNext()) {
            a.b bVar = (a.b) it.next();
            a.b bVar2 = this.a.c;
            I(bVar);
            int iA = bVar.A();
            int iY = bVar.y();
            String strC = sz.c(getContext(), iA);
            String strC2 = sz.c(getContext(), iY);
            if (sparseIntArray.get(iA) == iY) {
                StringBuilder sb = new StringBuilder();
                sb.append("CHECK: two transitions with the same start and end ");
                sb.append(strC);
                sb.append("->");
                sb.append(strC2);
            }
            if (sparseIntArray2.get(iY) == iA) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("CHECK: you can't have reverse transitions");
                sb2.append(strC);
                sb2.append("->");
                sb2.append(strC2);
            }
            sparseIntArray.put(iA, iY);
            sparseIntArray2.put(iY, iA);
            if (this.a.l(iA) == null) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(" no such constraintSetStart ");
                sb3.append(strC);
            }
            if (this.a.l(iY) == null) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(" no such constraintSetEnd ");
                sb4.append(strC);
            }
        }
    }

    public final void H(int i2, androidx.constraintlayout.widget.b bVar) {
        String strC = sz.c(getContext(), i2);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int id = childAt.getId();
            if (id == -1) {
                StringBuilder sb = new StringBuilder();
                sb.append("CHECK: ");
                sb.append(strC);
                sb.append(" ALL VIEWS SHOULD HAVE ID's ");
                sb.append(childAt.getClass().getName());
                sb.append(" does not!");
            }
            if (bVar.w(id) == null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("CHECK: ");
                sb2.append(strC);
                sb2.append(" NO CONSTRAINTS for ");
                sb2.append(sz.d(childAt));
            }
        }
        int[] iArrY = bVar.y();
        for (int i4 = 0; i4 < iArrY.length; i4++) {
            int i5 = iArrY[i4];
            String strC2 = sz.c(getContext(), i5);
            if (findViewById(iArrY[i4]) == null) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("CHECK: ");
                sb3.append(strC);
                sb3.append(" NO View matches id ");
                sb3.append(strC2);
            }
            if (bVar.x(i5) == -1) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append("CHECK: ");
                sb4.append(strC);
                sb4.append("(");
                sb4.append(strC2);
                sb4.append(") no LAYOUT_HEIGHT");
            }
            if (bVar.C(i5) == -1) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append("CHECK: ");
                sb5.append(strC);
                sb5.append("(");
                sb5.append(strC2);
                sb5.append(") no LAYOUT_HEIGHT");
            }
        }
    }

    public final void I(a.b bVar) {
        bVar.A();
        bVar.y();
    }

    public final void J() {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            ac1 ac1Var = (ac1) this.n.get(childAt);
            if (ac1Var != null) {
                ac1Var.E(childAt);
            }
        }
    }

    public void K(boolean z) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ac1 ac1Var = (ac1) this.n.get(getChildAt(i2));
            if (ac1Var != null) {
                ac1Var.f(z);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e2 A[PHI: r3
      0x00e2: PHI (r3v50 float) = (r3v49 float), (r3v51 float), (r3v51 float) binds: [B:47:0x00ab, B:58:0x00d6, B:60:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0170  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void L(boolean r23) {
        /*
            Method dump skipped, instructions count: 630
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.L(boolean):void");
    }

    public final void M() {
        boolean z;
        float fSignum = Math.signum(this.u - this.s);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.b;
        float interpolation = this.s + (!(interpolator instanceof c72) ? (((nanoTime - this.t) * fSignum) * 1.0E-9f) / this.q : 0.0f);
        if (this.v) {
            interpolation = this.u;
        }
        if ((fSignum <= 0.0f || interpolation < this.u) && (fSignum > 0.0f || interpolation > this.u)) {
            z = false;
        } else {
            interpolation = this.u;
            z = true;
        }
        if (interpolator != null && !z) {
            interpolation = this.D ? interpolator.getInterpolation((nanoTime - this.p) * 1.0E-9f) : interpolator.getInterpolation(interpolation);
        }
        if ((fSignum > 0.0f && interpolation >= this.u) || (fSignum <= 0.0f && interpolation <= this.u)) {
            interpolation = this.u;
        }
        this.m0 = interpolation;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator2 = this.c;
        if (interpolator2 != null) {
            interpolation = interpolator2.getInterpolation(interpolation);
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            ac1 ac1Var = (ac1) this.n.get(childAt);
            if (ac1Var != null) {
                ac1Var.x(childAt, interpolation, nanoTime2, this.n0);
            }
        }
        if (this.f0) {
            requestLayout();
        }
    }

    public final void N() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if ((this.y == null && ((copyOnWriteArrayList = this.V) == null || copyOnWriteArrayList.isEmpty())) || this.d0 == this.r) {
            return;
        }
        if (this.c0 != -1) {
            k kVar = this.y;
            if (kVar != null) {
                kVar.b(this, this.e, this.g);
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.V;
            if (copyOnWriteArrayList2 != null) {
                Iterator it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    ((k) it.next()).b(this, this.e, this.g);
                }
            }
            this.e0 = true;
        }
        this.c0 = -1;
        float f2 = this.r;
        this.d0 = f2;
        k kVar2 = this.y;
        if (kVar2 != null) {
            kVar2.a(this, this.e, this.g, f2);
        }
        CopyOnWriteArrayList copyOnWriteArrayList3 = this.V;
        if (copyOnWriteArrayList3 != null) {
            Iterator it2 = copyOnWriteArrayList3.iterator();
            while (it2.hasNext()) {
                ((k) it2.next()).a(this, this.e, this.g, this.r);
            }
        }
        this.e0 = true;
    }

    public void O() {
        int iIntValue;
        CopyOnWriteArrayList copyOnWriteArrayList;
        if ((this.y != null || ((copyOnWriteArrayList = this.V) != null && !copyOnWriteArrayList.isEmpty())) && this.c0 == -1) {
            this.c0 = this.f;
            if (this.H0.isEmpty()) {
                iIntValue = -1;
            } else {
                ArrayList arrayList = this.H0;
                iIntValue = ((Integer) arrayList.get(arrayList.size() - 1)).intValue();
            }
            int i2 = this.f;
            if (iIntValue != i2 && i2 != -1) {
                this.H0.add(Integer.valueOf(i2));
            }
        }
        Z();
        Runnable runnable = this.q0;
        if (runnable != null) {
            runnable.run();
        }
        int[] iArr = this.r0;
        if (iArr == null || this.s0 <= 0) {
            return;
        }
        j0(iArr[0]);
        int[] iArr2 = this.r0;
        System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
        this.s0--;
    }

    public void P(int i2, float f2, float f3, float f4, float[] fArr) throws Resources.NotFoundException {
        String resourceName;
        HashMap map = this.n;
        View viewById = getViewById(i2);
        ac1 ac1Var = (ac1) map.get(viewById);
        if (ac1Var != null) {
            ac1Var.l(f2, f3, f4, fArr);
            float y = viewById.getY();
            this.z = f2;
            this.A = y;
            return;
        }
        if (viewById == null) {
            resourceName = "" + i2;
        } else {
            resourceName = viewById.getContext().getResources().getResourceName(i2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("WARNING could not find view id ");
        sb.append(resourceName);
    }

    public androidx.constraintlayout.widget.b Q(int i2) {
        androidx.constraintlayout.motion.widget.a aVar = this.a;
        if (aVar == null) {
            return null;
        }
        return aVar.l(i2);
    }

    public ac1 R(int i2) {
        return (ac1) this.n.get(findViewById(i2));
    }

    public a.b S(int i2) {
        return this.a.G(i2);
    }

    public void T(View view, float f2, float f3, float[] fArr, int i2) {
        float interpolation;
        float fA = this.d;
        float f4 = this.s;
        if (this.b != null) {
            float fSignum = Math.signum(this.u - f4);
            float interpolation2 = this.b.getInterpolation(this.s + 1.0E-5f);
            interpolation = this.b.getInterpolation(this.s);
            fA = (fSignum * ((interpolation2 - interpolation) / 1.0E-5f)) / this.q;
        } else {
            interpolation = f4;
        }
        Interpolator interpolator = this.b;
        if (interpolator instanceof cc1) {
            fA = ((cc1) interpolator).a();
        }
        ac1 ac1Var = (ac1) this.n.get(view);
        if ((i2 & 1) == 0) {
            ac1Var.r(interpolation, view.getWidth(), view.getHeight(), f2, f3, fArr);
        } else {
            ac1Var.l(interpolation, f2, f3, fArr);
        }
        if (i2 < 2) {
            fArr[0] = fArr[0] * fA;
            fArr[1] = fArr[1] * fA;
        }
    }

    public final boolean U(float f2, float f3, View view, MotionEvent motionEvent) {
        boolean z;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                if (U((r3.getLeft() + f2) - view.getScrollX(), (r3.getTop() + f3) - view.getScrollY(), viewGroup.getChildAt(childCount), motionEvent)) {
                    z = true;
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        if (!z) {
            this.E0.set(f2, f3, (view.getRight() + f2) - view.getLeft(), (view.getBottom() + f3) - view.getTop());
            if ((motionEvent.getAction() != 0 || this.E0.contains(motionEvent.getX(), motionEvent.getY())) && F(view, motionEvent, -f2, -f3)) {
                return true;
            }
        }
        return z;
    }

    public final void V(AttributeSet attributeSet) {
        androidx.constraintlayout.motion.widget.a aVar;
        I0 = isInEditMode();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.MotionLayout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z = true;
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == R$styleable.MotionLayout_layoutDescription) {
                    this.a = new androidx.constraintlayout.motion.widget.a(getContext(), this, typedArrayObtainStyledAttributes.getResourceId(index, -1));
                } else if (index == R$styleable.MotionLayout_currentState) {
                    this.f = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                } else if (index == R$styleable.MotionLayout_motionProgress) {
                    this.u = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                    this.w = true;
                } else if (index == R$styleable.MotionLayout_applyMotionScene) {
                    z = typedArrayObtainStyledAttributes.getBoolean(index, z);
                } else if (index == R$styleable.MotionLayout_showPaths) {
                    if (this.B == 0) {
                        this.B = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == R$styleable.MotionLayout_motionDebug) {
                    this.B = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (!z) {
                this.a = null;
            }
        }
        if (this.B != 0) {
            G();
        }
        if (this.f != -1 || (aVar = this.a) == null) {
            return;
        }
        this.f = aVar.F();
        this.e = this.a.F();
        this.g = this.a.q();
    }

    public boolean W() {
        return this.m;
    }

    public h X() {
        return i.e();
    }

    public void Y() {
        androidx.constraintlayout.motion.widget.a aVar = this.a;
        if (aVar == null) {
            return;
        }
        if (aVar.h(this, this.f)) {
            requestLayout();
            return;
        }
        int i2 = this.f;
        if (i2 != -1) {
            this.a.f(this, i2);
        }
        if (this.a.b0()) {
            this.a.Z();
        }
    }

    public final void Z() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (this.y == null && ((copyOnWriteArrayList = this.V) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        this.e0 = false;
        Iterator it = this.H0.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            k kVar = this.y;
            if (kVar != null) {
                kVar.c(this, num.intValue());
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.V;
            if (copyOnWriteArrayList2 != null) {
                Iterator it2 = copyOnWriteArrayList2.iterator();
                while (it2.hasNext()) {
                    ((k) it2.next()).c(this, num.intValue());
                }
            }
        }
        this.H0.clear();
    }

    public void a0() {
        this.C0.h();
        invalidate();
    }

    public void b0(float f2, float f3) {
        if (!isAttachedToWindow()) {
            if (this.p0 == null) {
                this.p0 = new j();
            }
            this.p0.e(f2);
            this.p0.h(f3);
            return;
        }
        setProgress(f2);
        setState(l.MOVING);
        this.d = f3;
        if (f3 != 0.0f) {
            D(f3 > 0.0f ? 1.0f : 0.0f);
        } else {
            if (f2 == 0.0f || f2 == 1.0f) {
                return;
            }
            D(f2 > 0.5f ? 1.0f : 0.0f);
        }
    }

    public void c0(int i2, int i3) {
        if (!isAttachedToWindow()) {
            if (this.p0 == null) {
                this.p0 = new j();
            }
            this.p0.f(i2);
            this.p0.d(i3);
            return;
        }
        androidx.constraintlayout.motion.widget.a aVar = this.a;
        if (aVar != null) {
            this.e = i2;
            this.g = i3;
            aVar.X(i2, i3);
            this.C0.e(this.mLayoutWidget, this.a.l(i2), this.a.l(i3));
            a0();
            this.s = 0.0f;
            i0();
        }
    }

    public final void d0() {
        int childCount = getChildCount();
        this.C0.a();
        this.w = true;
        SparseArray sparseArray = new SparseArray();
        int i2 = 0;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            sparseArray.put(childAt.getId(), (ac1) this.n.get(childAt));
        }
        int width = getWidth();
        int height = getHeight();
        int iJ = this.a.j();
        if (iJ != -1) {
            for (int i4 = 0; i4 < childCount; i4++) {
                ac1 ac1Var = (ac1) this.n.get(getChildAt(i4));
                if (ac1Var != null) {
                    ac1Var.D(iJ);
                }
            }
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = new int[this.n.size()];
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            ac1 ac1Var2 = (ac1) this.n.get(getChildAt(i6));
            if (ac1Var2.h() != -1) {
                sparseBooleanArray.put(ac1Var2.h(), true);
                iArr[i5] = ac1Var2.h();
                i5++;
            }
        }
        if (this.U != null) {
            for (int i7 = 0; i7 < i5; i7++) {
                ac1 ac1Var3 = (ac1) this.n.get(findViewById(iArr[i7]));
                if (ac1Var3 != null) {
                    this.a.t(ac1Var3);
                }
            }
            Iterator it = this.U.iterator();
            while (it.hasNext()) {
                ((MotionHelper) it.next()).C(this, this.n);
            }
            for (int i8 = 0; i8 < i5; i8++) {
                ac1 ac1Var4 = (ac1) this.n.get(findViewById(iArr[i8]));
                if (ac1Var4 != null) {
                    ac1Var4.I(width, height, this.q, getNanoTime());
                }
            }
        } else {
            for (int i9 = 0; i9 < i5; i9++) {
                ac1 ac1Var5 = (ac1) this.n.get(findViewById(iArr[i9]));
                if (ac1Var5 != null) {
                    this.a.t(ac1Var5);
                    ac1Var5.I(width, height, this.q, getNanoTime());
                }
            }
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt2 = getChildAt(i10);
            ac1 ac1Var6 = (ac1) this.n.get(childAt2);
            if (!sparseBooleanArray.get(childAt2.getId()) && ac1Var6 != null) {
                this.a.t(ac1Var6);
                ac1Var6.I(width, height, this.q, getNanoTime());
            }
        }
        float fE = this.a.E();
        if (fE != 0.0f) {
            boolean z = ((double) fE) < 0.0d;
            float fAbs = Math.abs(fE);
            float fMax = -3.4028235E38f;
            float fMin = Float.MAX_VALUE;
            float fMax2 = -3.4028235E38f;
            float fMin2 = Float.MAX_VALUE;
            for (int i11 = 0; i11 < childCount; i11++) {
                ac1 ac1Var7 = (ac1) this.n.get(getChildAt(i11));
                if (!Float.isNaN(ac1Var7.m)) {
                    for (int i12 = 0; i12 < childCount; i12++) {
                        ac1 ac1Var8 = (ac1) this.n.get(getChildAt(i12));
                        if (!Float.isNaN(ac1Var8.m)) {
                            fMin = Math.min(fMin, ac1Var8.m);
                            fMax = Math.max(fMax, ac1Var8.m);
                        }
                    }
                    while (i2 < childCount) {
                        ac1 ac1Var9 = (ac1) this.n.get(getChildAt(i2));
                        if (!Float.isNaN(ac1Var9.m)) {
                            ac1Var9.o = 1.0f / (1.0f - fAbs);
                            if (z) {
                                ac1Var9.n = fAbs - (((fMax - ac1Var9.m) / (fMax - fMin)) * fAbs);
                            } else {
                                ac1Var9.n = fAbs - (((ac1Var9.m - fMin) * fAbs) / (fMax - fMin));
                            }
                        }
                        i2++;
                    }
                    return;
                }
                float fN = ac1Var7.n();
                float fO = ac1Var7.o();
                float f2 = z ? fO - fN : fO + fN;
                fMin2 = Math.min(fMin2, f2);
                fMax2 = Math.max(fMax2, f2);
            }
            while (i2 < childCount) {
                ac1 ac1Var10 = (ac1) this.n.get(getChildAt(i2));
                float fN2 = ac1Var10.n();
                float fO2 = ac1Var10.o();
                float f3 = z ? fO2 - fN2 : fO2 + fN2;
                ac1Var10.o = 1.0f / (1.0f - fAbs);
                ac1Var10.n = fAbs - (((f3 - fMin2) * fAbs) / (fMax2 - fMin2));
                i2++;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        androidx.constraintlayout.motion.widget.d dVar;
        ArrayList arrayList = this.U;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((MotionHelper) it.next()).B(canvas);
            }
        }
        L(false);
        androidx.constraintlayout.motion.widget.a aVar = this.a;
        if (aVar != null && (dVar = aVar.s) != null) {
            dVar.c();
        }
        super.dispatchDraw(canvas);
        if (this.a == null) {
            return;
        }
        if ((this.B & 1) == 1 && !isInEditMode()) {
            this.W++;
            long nanoTime = getNanoTime();
            long j2 = this.a0;
            if (j2 != -1) {
                if (nanoTime - j2 > 200000000) {
                    this.b0 = ((int) ((this.W / (r5 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.W = 0;
                    this.a0 = nanoTime;
                }
            } else {
                this.a0 = nanoTime;
            }
            Paint paint = new Paint();
            paint.setTextSize(42.0f);
            String str = this.b0 + " fps " + sz.e(this, this.e) + " -> ";
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(sz.e(this, this.g));
            sb.append(" (progress: ");
            sb.append(((int) (getProgress() * 1000.0f)) / 10.0f);
            sb.append(" ) state=");
            int i2 = this.f;
            sb.append(i2 == -1 ? "undefined" : sz.e(this, i2));
            String string = sb.toString();
            paint.setColor(-16777216);
            canvas.drawText(string, 11.0f, getHeight() - 29, paint);
            paint.setColor(-7864184);
            canvas.drawText(string, 10.0f, getHeight() - 30, paint);
        }
        if (this.B > 1) {
            if (this.C == null) {
                this.C = new f();
            }
            this.C.a(canvas, this.n, this.a.p(), this.B);
        }
        ArrayList arrayList2 = this.U;
        if (arrayList2 != null) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ((MotionHelper) it2.next()).A(canvas);
            }
        }
    }

    public final Rect e0(aw awVar) {
        this.z0.top = awVar.a0();
        this.z0.left = awVar.Z();
        Rect rect = this.z0;
        int iY = awVar.Y();
        Rect rect2 = this.z0;
        rect.right = iY + rect2.left;
        int iZ = awVar.z();
        Rect rect3 = this.z0;
        rect2.bottom = iZ + rect3.top;
        return rect3;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f0(int r10, float r11, float r12) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.f0(int, float, float):void");
    }

    public void g0() {
        D(1.0f);
        this.q0 = null;
    }

    public int[] getConstraintSetIds() {
        androidx.constraintlayout.motion.widget.a aVar = this.a;
        if (aVar == null) {
            return null;
        }
        return aVar.n();
    }

    public int getCurrentState() {
        return this.f;
    }

    public ArrayList<a.b> getDefinedTransitions() {
        androidx.constraintlayout.motion.widget.a aVar = this.a;
        if (aVar == null) {
            return null;
        }
        return aVar.o();
    }

    public m20 getDesignTool() {
        if (this.G == null) {
            this.G = new m20(this);
        }
        return this.G;
    }

    public int getEndState() {
        return this.g;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.s;
    }

    public androidx.constraintlayout.motion.widget.a getScene() {
        return this.a;
    }

    public int getStartState() {
        return this.e;
    }

    public float getTargetPosition() {
        return this.u;
    }

    public Bundle getTransitionState() {
        if (this.p0 == null) {
            this.p0 = new j();
        }
        this.p0.c();
        return this.p0.b();
    }

    public long getTransitionTimeMs() {
        if (this.a != null) {
            this.q = r0.p() / 1000.0f;
        }
        return (long) (this.q * 1000.0f);
    }

    public float getVelocity() {
        return this.d;
    }

    public void h0(Runnable runnable) {
        D(1.0f);
        this.q0 = runnable;
    }

    public void i0() {
        D(0.0f);
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    public void j0(int i2) {
        if (isAttachedToWindow()) {
            k0(i2, -1, -1);
            return;
        }
        if (this.p0 == null) {
            this.p0 = new j();
        }
        this.p0.d(i2);
    }

    public void k0(int i2, int i3, int i4) {
        l0(i2, i3, i4, -1);
    }

    public void l0(int i2, int i3, int i4, int i5) {
        v62 v62Var;
        int iA;
        androidx.constraintlayout.motion.widget.a aVar = this.a;
        if (aVar != null && (v62Var = aVar.b) != null && (iA = v62Var.a(this.f, i2, i3, i4)) != -1) {
            i2 = iA;
        }
        int i6 = this.f;
        if (i6 == i2) {
            return;
        }
        if (this.e == i2) {
            D(0.0f);
            if (i5 > 0) {
                this.q = i5 / 1000.0f;
                return;
            }
            return;
        }
        if (this.g == i2) {
            D(1.0f);
            if (i5 > 0) {
                this.q = i5 / 1000.0f;
                return;
            }
            return;
        }
        this.g = i2;
        if (i6 != -1) {
            c0(i6, i2);
            D(1.0f);
            this.s = 0.0f;
            g0();
            if (i5 > 0) {
                this.q = i5 / 1000.0f;
                return;
            }
            return;
        }
        this.D = false;
        this.u = 1.0f;
        this.r = 0.0f;
        this.s = 0.0f;
        this.t = getNanoTime();
        this.p = getNanoTime();
        this.v = false;
        this.b = null;
        if (i5 == -1) {
            this.q = this.a.p() / 1000.0f;
        }
        this.e = -1;
        this.a.X(-1, this.g);
        SparseArray sparseArray = new SparseArray();
        if (i5 == 0) {
            this.q = this.a.p() / 1000.0f;
        } else if (i5 > 0) {
            this.q = i5 / 1000.0f;
        }
        int childCount = getChildCount();
        this.n.clear();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            this.n.put(childAt, new ac1(childAt));
            sparseArray.put(childAt.getId(), (ac1) this.n.get(childAt));
        }
        this.w = true;
        this.C0.e(this.mLayoutWidget, null, this.a.l(i2));
        a0();
        this.C0.a();
        J();
        int width = getWidth();
        int height = getHeight();
        if (this.U != null) {
            for (int i8 = 0; i8 < childCount; i8++) {
                ac1 ac1Var = (ac1) this.n.get(getChildAt(i8));
                if (ac1Var != null) {
                    this.a.t(ac1Var);
                }
            }
            Iterator it = this.U.iterator();
            while (it.hasNext()) {
                ((MotionHelper) it.next()).C(this, this.n);
            }
            for (int i9 = 0; i9 < childCount; i9++) {
                ac1 ac1Var2 = (ac1) this.n.get(getChildAt(i9));
                if (ac1Var2 != null) {
                    ac1Var2.I(width, height, this.q, getNanoTime());
                }
            }
        } else {
            for (int i10 = 0; i10 < childCount; i10++) {
                ac1 ac1Var3 = (ac1) this.n.get(getChildAt(i10));
                if (ac1Var3 != null) {
                    this.a.t(ac1Var3);
                    ac1Var3.I(width, height, this.q, getNanoTime());
                }
            }
        }
        float fE = this.a.E();
        if (fE != 0.0f) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i11 = 0; i11 < childCount; i11++) {
                ac1 ac1Var4 = (ac1) this.n.get(getChildAt(i11));
                float fO = ac1Var4.o() + ac1Var4.n();
                fMin = Math.min(fMin, fO);
                fMax = Math.max(fMax, fO);
            }
            for (int i12 = 0; i12 < childCount; i12++) {
                ac1 ac1Var5 = (ac1) this.n.get(getChildAt(i12));
                float fN = ac1Var5.n();
                float fO2 = ac1Var5.o();
                ac1Var5.o = 1.0f / (1.0f - fE);
                ac1Var5.n = fE - ((((fN + fO2) - fMin) * fE) / (fMax - fMin));
            }
        }
        this.r = 0.0f;
        this.s = 0.0f;
        this.w = true;
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void loadLayoutDescription(int i2) {
        a.b bVar;
        if (i2 == 0) {
            this.a = null;
            return;
        }
        try {
            androidx.constraintlayout.motion.widget.a aVar = new androidx.constraintlayout.motion.widget.a(getContext(), this, i2);
            this.a = aVar;
            if (this.f == -1) {
                this.f = aVar.F();
                this.e = this.a.F();
                this.g = this.a.q();
            }
            if (!isAttachedToWindow()) {
                this.a = null;
                return;
            }
            try {
                Display display = getDisplay();
                this.y0 = display == null ? 0 : display.getRotation();
                androidx.constraintlayout.motion.widget.a aVar2 = this.a;
                if (aVar2 != null) {
                    androidx.constraintlayout.widget.b bVarL = aVar2.l(this.f);
                    this.a.T(this);
                    ArrayList arrayList = this.U;
                    if (arrayList != null) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((MotionHelper) it.next()).z(this);
                        }
                    }
                    if (bVarL != null) {
                        bVarL.i(this);
                    }
                    this.e = this.f;
                }
                Y();
                j jVar = this.p0;
                if (jVar != null) {
                    if (this.A0) {
                        post(new a());
                        return;
                    } else {
                        jVar.a();
                        return;
                    }
                }
                androidx.constraintlayout.motion.widget.a aVar3 = this.a;
                if (aVar3 == null || (bVar = aVar3.c) == null || bVar.x() != 4) {
                    return;
                }
                g0();
                setState(l.SETUP);
                setState(l.MOVING);
            } catch (Exception e2) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e2);
            }
        } catch (Exception e3) {
            throw new IllegalArgumentException("unable to parse MotionScene file", e3);
        }
    }

    public void m0() {
        this.C0.e(this.mLayoutWidget, this.a.l(this.e), this.a.l(this.g));
        a0();
    }

    public void n0(int i2, androidx.constraintlayout.widget.b bVar) {
        androidx.constraintlayout.motion.widget.a aVar = this.a;
        if (aVar != null) {
            aVar.U(i2, bVar);
        }
        m0();
        if (this.f == i2) {
            bVar.i(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        a.b bVar;
        int i2;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.y0 = display.getRotation();
        }
        androidx.constraintlayout.motion.widget.a aVar = this.a;
        if (aVar != null && (i2 = this.f) != -1) {
            androidx.constraintlayout.widget.b bVarL = aVar.l(i2);
            this.a.T(this);
            ArrayList arrayList = this.U;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((MotionHelper) it.next()).z(this);
                }
            }
            if (bVarL != null) {
                bVarL.i(this);
            }
            this.e = this.f;
        }
        Y();
        j jVar = this.p0;
        if (jVar != null) {
            if (this.A0) {
                post(new c());
                return;
            } else {
                jVar.a();
                return;
            }
        }
        androidx.constraintlayout.motion.widget.a aVar2 = this.a;
        if (aVar2 == null || (bVar = aVar2.c) == null || bVar.x() != 4) {
            return;
        }
        g0();
        setState(l.SETUP);
        setState(l.MOVING);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        androidx.constraintlayout.motion.widget.b bVarB;
        int iQ;
        RectF rectFP;
        androidx.constraintlayout.motion.widget.a aVar = this.a;
        if (aVar != null && this.m) {
            androidx.constraintlayout.motion.widget.d dVar = aVar.s;
            if (dVar != null) {
                dVar.h(motionEvent);
            }
            a.b bVar = this.a.c;
            if (bVar != null && bVar.C() && (bVarB = bVar.B()) != null && ((motionEvent.getAction() != 0 || (rectFP = bVarB.p(this, new RectF())) == null || rectFP.contains(motionEvent.getX(), motionEvent.getY())) && (iQ = bVarB.q()) != -1)) {
                View view = this.F0;
                if (view == null || view.getId() != iQ) {
                    this.F0 = findViewById(iQ);
                }
                if (this.F0 != null) {
                    this.E0.set(r0.getLeft(), this.F0.getTop(), this.F0.getRight(), this.F0.getBottom());
                    if (this.E0.contains(motionEvent.getX(), motionEvent.getY()) && !U(this.F0.getLeft(), this.F0.getTop(), this.F0, motionEvent)) {
                        return onTouchEvent(motionEvent);
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        this.o0 = true;
        try {
            if (this.a == null) {
                super.onLayout(z, i2, i3, i4, i5);
                return;
            }
            int i6 = i4 - i2;
            int i7 = i5 - i3;
            if (this.K != i6 || this.L != i7) {
                a0();
                L(true);
            }
            this.K = i6;
            this.L = i7;
            this.I = i6;
            this.J = i7;
        } finally {
            this.o0 = false;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        if (this.a == null) {
            super.onMeasure(i2, i3);
            return;
        }
        boolean z = false;
        boolean z2 = (this.i == i2 && this.j == i3) ? false : true;
        if (this.D0) {
            this.D0 = false;
            Y();
            Z();
            z2 = true;
        }
        if (this.mDirtyHierarchy) {
            z2 = true;
        }
        this.i = i2;
        this.j = i3;
        int iF = this.a.F();
        int iQ = this.a.q();
        if ((z2 || this.C0.f(iF, iQ)) && this.e != -1) {
            super.onMeasure(i2, i3);
            this.C0.e(this.mLayoutWidget, this.a.l(iF), this.a.l(iQ));
            this.C0.h();
            this.C0.i(iF, iQ);
        } else {
            if (z2) {
                super.onMeasure(i2, i3);
            }
            z = true;
        }
        if (this.f0 || z) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int iY = this.mLayoutWidget.Y() + getPaddingLeft() + getPaddingRight();
            int iZ = this.mLayoutWidget.z() + paddingTop;
            int i4 = this.k0;
            if (i4 == Integer.MIN_VALUE || i4 == 0) {
                iY = (int) (this.g0 + (this.m0 * (this.i0 - r8)));
                requestLayout();
            }
            int i5 = this.l0;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                iZ = (int) (this.h0 + (this.m0 * (this.j0 - r8)));
                requestLayout();
            }
            setMeasuredDimension(iY, iZ);
        }
        M();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f2, float f3, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f2, float f3) {
        return false;
    }

    @Override // defpackage.jd1
    public void onNestedPreScroll(View view, int i2, int i3, int[] iArr, int i4) {
        a.b bVar;
        androidx.constraintlayout.motion.widget.b bVarB;
        int iQ;
        androidx.constraintlayout.motion.widget.a aVar = this.a;
        if (aVar == null || (bVar = aVar.c) == null || !bVar.C()) {
            return;
        }
        int i5 = -1;
        if (!bVar.C() || (bVarB = bVar.B()) == null || (iQ = bVarB.q()) == -1 || view.getId() == iQ) {
            if (aVar.w()) {
                androidx.constraintlayout.motion.widget.b bVarB2 = bVar.B();
                if (bVarB2 != null && (bVarB2.e() & 4) != 0) {
                    i5 = i3;
                }
                float f2 = this.r;
                if ((f2 == 1.0f || f2 == 0.0f) && view.canScrollVertically(i5)) {
                    return;
                }
            }
            if (bVar.B() != null && (bVar.B().e() & 1) != 0) {
                float fX = aVar.x(i2, i3);
                float f3 = this.s;
                if ((f3 <= 0.0f && fX < 0.0f) || (f3 >= 1.0f && fX > 0.0f)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new b(this, view));
                    return;
                }
            }
            float f4 = this.r;
            long nanoTime = getNanoTime();
            float f5 = i2;
            this.N = f5;
            float f6 = i3;
            this.O = f6;
            this.Q = (float) ((nanoTime - this.P) * 1.0E-9d);
            this.P = nanoTime;
            aVar.P(f5, f6);
            if (f4 != this.r) {
                iArr[0] = i2;
                iArr[1] = i3;
            }
            L(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.M = true;
        }
    }

    @Override // defpackage.jd1
    public void onNestedScroll(View view, int i2, int i3, int i4, int i5, int i6) {
    }

    @Override // defpackage.jd1
    public void onNestedScrollAccepted(View view, View view2, int i2, int i3) {
        this.P = getNanoTime();
        this.Q = 0.0f;
        this.N = 0.0f;
        this.O = 0.0f;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i2) {
        androidx.constraintlayout.motion.widget.a aVar = this.a;
        if (aVar != null) {
            aVar.W(isRtl());
        }
    }

    @Override // defpackage.jd1
    public boolean onStartNestedScroll(View view, View view2, int i2, int i3) {
        a.b bVar;
        androidx.constraintlayout.motion.widget.a aVar = this.a;
        return (aVar == null || (bVar = aVar.c) == null || bVar.B() == null || (this.a.c.B().e() & 2) != 0) ? false : true;
    }

    @Override // defpackage.jd1
    public void onStopNestedScroll(View view, int i2) {
        androidx.constraintlayout.motion.widget.a aVar = this.a;
        if (aVar != null) {
            float f2 = this.Q;
            if (f2 == 0.0f) {
                return;
            }
            aVar.Q(this.N / f2, this.O / f2);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        androidx.constraintlayout.motion.widget.a aVar = this.a;
        if (aVar == null || !this.m || !aVar.b0()) {
            return super.onTouchEvent(motionEvent);
        }
        a.b bVar = this.a.c;
        if (bVar != null && !bVar.C()) {
            return super.onTouchEvent(motionEvent);
        }
        this.a.R(motionEvent, getCurrentState(), this);
        if (this.a.c.D(4)) {
            return this.a.c.B().r();
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.V == null) {
                this.V = new CopyOnWriteArrayList();
            }
            this.V.add(motionHelper);
            if (motionHelper.y()) {
                if (this.S == null) {
                    this.S = new ArrayList();
                }
                this.S.add(motionHelper);
            }
            if (motionHelper.x()) {
                if (this.T == null) {
                    this.T = new ArrayList();
                }
                this.T.add(motionHelper);
            }
            if (motionHelper.w()) {
                if (this.U == null) {
                    this.U = new ArrayList();
                }
                this.U.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList arrayList = this.S;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList arrayList2 = this.T;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void parseLayoutDescription(int i2) {
        this.mConstraintLayoutSpec = null;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        androidx.constraintlayout.motion.widget.a aVar;
        a.b bVar;
        if (!this.f0 && this.f == -1 && (aVar = this.a) != null && (bVar = aVar.c) != null) {
            int iZ = bVar.z();
            if (iZ == 0) {
                return;
            }
            if (iZ == 2) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    ((ac1) this.n.get(getChildAt(i2))).z();
                }
                return;
            }
        }
        super.requestLayout();
    }

    public void setDebugMode(int i2) {
        this.B = i2;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z) {
        this.A0 = z;
    }

    public void setInteractionEnabled(boolean z) {
        this.m = z;
    }

    public void setInterpolatedProgress(float f2) {
        if (this.a != null) {
            setState(l.MOVING);
            Interpolator interpolatorS = this.a.s();
            if (interpolatorS != null) {
                setProgress(interpolatorS.getInterpolation(f2));
                return;
            }
        }
        setProgress(f2);
    }

    public void setOnHide(float f2) {
        ArrayList arrayList = this.T;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((MotionHelper) this.T.get(i2)).setProgress(f2);
            }
        }
    }

    public void setOnShow(float f2) {
        ArrayList arrayList = this.S;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((MotionHelper) this.S.get(i2)).setProgress(f2);
            }
        }
    }

    public void setProgress(float f2) {
        if (f2 >= 0.0f) {
            int i2 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
        }
        if (!isAttachedToWindow()) {
            if (this.p0 == null) {
                this.p0 = new j();
            }
            this.p0.e(f2);
            return;
        }
        if (f2 <= 0.0f) {
            if (this.s == 1.0f && this.f == this.g) {
                setState(l.MOVING);
            }
            this.f = this.e;
            if (this.s == 0.0f) {
                setState(l.FINISHED);
            }
        } else if (f2 >= 1.0f) {
            if (this.s == 0.0f && this.f == this.e) {
                setState(l.MOVING);
            }
            this.f = this.g;
            if (this.s == 1.0f) {
                setState(l.FINISHED);
            }
        } else {
            this.f = -1;
            setState(l.MOVING);
        }
        if (this.a == null) {
            return;
        }
        this.v = true;
        this.u = f2;
        this.r = f2;
        this.t = -1L;
        this.p = -1L;
        this.b = null;
        this.w = true;
        invalidate();
    }

    public void setScene(androidx.constraintlayout.motion.widget.a aVar) {
        this.a = aVar;
        aVar.W(isRtl());
        a0();
    }

    public void setStartState(int i2) {
        if (isAttachedToWindow()) {
            this.f = i2;
            return;
        }
        if (this.p0 == null) {
            this.p0 = new j();
        }
        this.p0.f(i2);
        this.p0.d(i2);
    }

    public void setState(l lVar) {
        l lVar2 = l.FINISHED;
        if (lVar == lVar2 && this.f == -1) {
            return;
        }
        l lVar3 = this.B0;
        this.B0 = lVar;
        l lVar4 = l.MOVING;
        if (lVar3 == lVar4 && lVar == lVar4) {
            N();
        }
        int i2 = d.a[lVar3.ordinal()];
        if (i2 != 1 && i2 != 2) {
            if (i2 == 3 && lVar == lVar2) {
                O();
                return;
            }
            return;
        }
        if (lVar == lVar4) {
            N();
        }
        if (lVar == lVar2) {
            O();
        }
    }

    public void setTransition(int i2) {
        if (this.a != null) {
            a.b bVarS = S(i2);
            this.e = bVarS.A();
            this.g = bVarS.y();
            if (!isAttachedToWindow()) {
                if (this.p0 == null) {
                    this.p0 = new j();
                }
                this.p0.f(this.e);
                this.p0.d(this.g);
                return;
            }
            int i3 = this.f;
            float f2 = i3 == this.e ? 0.0f : i3 == this.g ? 1.0f : Float.NaN;
            this.a.Y(bVarS);
            this.C0.e(this.mLayoutWidget, this.a.l(this.e), this.a.l(this.g));
            a0();
            if (this.s != f2) {
                if (f2 == 0.0f) {
                    K(true);
                    this.a.l(this.e).i(this);
                } else if (f2 == 1.0f) {
                    K(false);
                    this.a.l(this.g).i(this);
                }
            }
            this.s = Float.isNaN(f2) ? 0.0f : f2;
            if (!Float.isNaN(f2)) {
                setProgress(f2);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(sz.b());
            sb.append(" transitionToStart ");
            i0();
        }
    }

    public void setTransitionDuration(int i2) {
        androidx.constraintlayout.motion.widget.a aVar = this.a;
        if (aVar == null) {
            return;
        }
        aVar.V(i2);
    }

    public void setTransitionListener(k kVar) {
        this.y = kVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.p0 == null) {
            this.p0 = new j();
        }
        this.p0.g(bundle);
        if (isAttachedToWindow()) {
            this.p0.a();
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return sz.c(context, this.e) + "->" + sz.c(context, this.g) + " (pos:" + this.s + " Dpos/Dt:" + this.d;
    }

    @Override // defpackage.kd1
    public void onNestedScroll(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        if (this.M || i2 != 0 || i3 != 0) {
            iArr[0] = iArr[0] + i4;
            iArr[1] = iArr[1] + i5;
        }
        this.M = false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void setState(int i2, int i3, int i4) {
        setState(l.SETUP);
        this.f = i2;
        this.e = -1;
        this.g = -1;
        zv zvVar = this.mConstraintLayoutSpec;
        if (zvVar != null) {
            zvVar.d(i2, i3, i4);
            return;
        }
        androidx.constraintlayout.motion.widget.a aVar = this.a;
        if (aVar != null) {
            aVar.l(i2).i(this);
        }
    }

    public MotionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = null;
        this.d = 0.0f;
        this.e = -1;
        this.f = -1;
        this.g = -1;
        this.i = 0;
        this.j = 0;
        this.m = true;
        this.n = new HashMap();
        this.p = 0L;
        this.q = 1.0f;
        this.r = 0.0f;
        this.s = 0.0f;
        this.u = 0.0f;
        this.w = false;
        this.x = false;
        this.B = 0;
        this.D = false;
        this.E = new c72();
        this.F = new e();
        this.H = true;
        this.M = false;
        this.R = false;
        this.S = null;
        this.T = null;
        this.U = null;
        this.V = null;
        this.W = 0;
        this.a0 = -1L;
        this.b0 = 0.0f;
        this.c0 = 0;
        this.d0 = 0.0f;
        this.e0 = false;
        this.f0 = false;
        this.n0 = new rz0();
        this.o0 = false;
        this.q0 = null;
        this.r0 = null;
        this.s0 = 0;
        this.t0 = false;
        this.u0 = 0;
        this.v0 = new HashMap();
        this.z0 = new Rect();
        this.A0 = false;
        this.B0 = l.UNDEFINED;
        this.C0 = new g();
        this.D0 = false;
        this.E0 = new RectF();
        this.F0 = null;
        this.G0 = null;
        this.H0 = new ArrayList();
        V(attributeSet);
    }

    public void setTransition(a.b bVar) {
        this.a.Y(bVar);
        setState(l.SETUP);
        if (this.f == this.a.q()) {
            this.s = 1.0f;
            this.r = 1.0f;
            this.u = 1.0f;
        } else {
            this.s = 0.0f;
            this.r = 0.0f;
            this.u = 0.0f;
        }
        this.t = bVar.D(1) ? -1L : getNanoTime();
        int iF = this.a.F();
        int iQ = this.a.q();
        if (iF == this.e && iQ == this.g) {
            return;
        }
        this.e = iF;
        this.g = iQ;
        this.a.X(iF, iQ);
        this.C0.e(this.mLayoutWidget, this.a.l(this.e), this.a.l(this.g));
        this.C0.i(this.e, this.g);
        this.C0.h();
        a0();
    }

    public MotionLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.c = null;
        this.d = 0.0f;
        this.e = -1;
        this.f = -1;
        this.g = -1;
        this.i = 0;
        this.j = 0;
        this.m = true;
        this.n = new HashMap();
        this.p = 0L;
        this.q = 1.0f;
        this.r = 0.0f;
        this.s = 0.0f;
        this.u = 0.0f;
        this.w = false;
        this.x = false;
        this.B = 0;
        this.D = false;
        this.E = new c72();
        this.F = new e();
        this.H = true;
        this.M = false;
        this.R = false;
        this.S = null;
        this.T = null;
        this.U = null;
        this.V = null;
        this.W = 0;
        this.a0 = -1L;
        this.b0 = 0.0f;
        this.c0 = 0;
        this.d0 = 0.0f;
        this.e0 = false;
        this.f0 = false;
        this.n0 = new rz0();
        this.o0 = false;
        this.q0 = null;
        this.r0 = null;
        this.s0 = 0;
        this.t0 = false;
        this.u0 = 0;
        this.v0 = new HashMap();
        this.z0 = new Rect();
        this.A0 = false;
        this.B0 = l.UNDEFINED;
        this.C0 = new g();
        this.D0 = false;
        this.E0 = new RectF();
        this.F0 = null;
        this.G0 = null;
        this.H0 = new ArrayList();
        V(attributeSet);
    }
}
