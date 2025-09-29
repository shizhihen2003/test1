package com.cofbro.qian.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.material.internal.ViewUtils;
import defpackage.k90;
import defpackage.l90;
import defpackage.n72;
import defpackage.pi2;
import defpackage.rt0;
import defpackage.xr1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes.dex */
public final class GestureInputView extends View {
    public boolean a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public boolean g;
    public final ArrayList i;
    public final ArrayList j;
    public a m;
    public Path n;
    public Float p;
    public Float q;
    public Float r;
    public Float s;
    public Function1 t;
    public final Paint u;
    public final Paint v;

    public static final class a {
        public final int a;
        public final float b;
        public final float c;
        public final float d;
        public b e;

        public a(int i, float f, float f2, float f3, b bVar) {
            rt0.f(bVar, n72.a("a/erVHk=\n", "GIPKIByn2+k=\n"));
            this.a = i;
            this.b = f;
            this.c = f2;
            this.d = f3;
            this.e = bVar;
        }

        public final float a() {
            return this.b;
        }

        public final float b() {
            return this.c;
        }

        public final int c() {
            return this.a;
        }

        public final float d() {
            return this.d;
        }

        public final b e() {
            return this.e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.c, aVar.c) == 0 && Float.compare(this.d, aVar.d) == 0 && this.e == aVar.e;
        }

        public final boolean f(float f, float f2) {
            float f3 = this.b;
            float f4 = this.d;
            float f5 = 2;
            float f6 = 3;
            if (f3 - ((f4 * f5) / f6) >= f || f >= f3 + ((f4 * f5) / f6)) {
                return false;
            }
            float f7 = this.c;
            return f7 - ((f4 * f5) / f6) < f2 && f2 < f7 + ((f4 * f5) / f6);
        }

        public final void g(b bVar) {
            rt0.f(bVar, n72.a("LmI5jjRFYA==\n", "EhFc+hl6XlY=\n"));
            this.e = bVar;
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.a) * 31) + Float.hashCode(this.b)) * 31) + Float.hashCode(this.c)) * 31) + Float.hashCode(this.d)) * 31) + this.e.hashCode();
        }

        public String toString() {
            return n72.a("yUzWbSJ96+3/Hg==\n", "jSOiRU0Pj4g=\n") + this.a + n72.a("njFu9eQ=\n", "shENjdnqvxg=\n") + this.b + n72.a("8rwNdl0=\n", "3pxuD2AWy/0=\n") + this.c + n72.a("tWkL/zRZD2Ok\n", "mUl5nlAwehA=\n") + this.d + n72.a("64tIVUE19+E=\n", "x6s7ISBBktw=\n") + this.e + ')';
        }

        public /* synthetic */ a(int i, float f, float f2, float f3, b bVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, f, f2, f3, (i2 & 16) != 0 ? b.a : bVar);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {
        public static final b a = new b(n72.a("wuLralq+\n", "jI2ZBzvSQRY=\n"), 0);
        public static final b b = new b(n72.a("4IcQx8RZARk=\n", "s+J8oqctZH0=\n"), 1);
        public static final b c = new b(n72.a("n5i2pAU=\n", "zfHRzHG47oU=\n"), 2);
        public static final b d = new b(n72.a("cQL7230=\n", "JnCUtRrxzoE=\n"), 3);
        public static final /* synthetic */ b[] e;
        public static final /* synthetic */ k90 f;

        static {
            b[] bVarArrA = a();
            e = bVarArrA;
            f = l90.a(bVarArrA);
        }

        public b(String str, int i) {
        }

        public static final /* synthetic */ b[] a() {
            return new b[]{a, b, c, d};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) e.clone();
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        rt0.f(context, n72.a("quqOFxTflw==\n", "yYXgY3Gn41E=\n"));
        rt0.f(attributeSet, n72.a("9oIB/1k=\n", "l/Z1jSpMdqs=\n"));
        this.a = true;
        float fDpToPx = ViewUtils.dpToPx(context, 30);
        this.b = fDpToPx;
        this.c = fDpToPx;
        this.g = true;
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.n = new Path();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(Color.parseColor(n72.a("LLz5ZoeqYtdt\n", "D4TBBOXIALU=\n")));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.u = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(Color.parseColor(n72.a("5tYr9Std6ij1\n", "xeAdxRtt2hg=\n")));
        paint2.setStrokeWidth(this.b / 5);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        this.v = paint2;
    }

    private final void setMRadius(float f) {
        this.b = f;
        this.c = f;
    }

    public final void a(float f, float f2) {
        if (this.a) {
            this.r = Float.valueOf(f);
            this.s = Float.valueOf(f2);
            invalidate();
            a aVarK = k(f, f2);
            if (aVarK == null || rt0.a(aVarK, this.m)) {
                return;
            }
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                if (((Number) it.next()).intValue() == aVarK.c()) {
                    return;
                }
            }
            j();
            this.p = Float.valueOf(aVarK.a());
            this.q = Float.valueOf(aVarK.b());
            if (this.m == null) {
                this.n.moveTo(aVarK.a(), aVarK.b());
            } else {
                this.n.lineTo(aVarK.a(), aVarK.b());
            }
            this.m = aVarK;
            this.j.add(Integer.valueOf(aVarK.c()));
            aVarK.g(b.b);
            invalidate();
        }
    }

    public final void b() {
        this.a = false;
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = null;
        Function1 function1 = this.t;
        if (function1 != null) {
            function1.invoke(this.j);
        }
    }

    public final void c(Canvas canvas) {
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (canvas != null) {
                canvas.drawCircle(aVar.a(), aVar.b(), aVar.d(), this.u);
            }
        }
    }

    public final void d(Canvas canvas) {
        Float f = this.p;
        if (f == null || this.q == null || this.r == null || this.s == null || canvas == null) {
            return;
        }
        rt0.c(f);
        float fFloatValue = f.floatValue();
        Float f2 = this.q;
        rt0.c(f2);
        float fFloatValue2 = f2.floatValue();
        Float f3 = this.r;
        rt0.c(f3);
        float fFloatValue3 = f3.floatValue();
        Float f4 = this.s;
        rt0.c(f4);
        canvas.drawLine(fFloatValue, fFloatValue2, fFloatValue3, f4.floatValue(), this.v);
    }

    public final void e(Canvas canvas) {
        if (canvas != null) {
            canvas.drawPath(this.n, this.v);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f() {
        /*
            r14 = this;
            java.util.ArrayList r0 = r14.i
            r0.clear()
            r0 = 0
        L6:
            r1 = 9
            if (r0 >= r1) goto L6b
            int r1 = r0 % 3
            r2 = 4
            r3 = 0
            r4 = 1
            r5 = 2
            if (r1 == 0) goto L2f
            if (r1 == r4) goto L26
            if (r1 == r5) goto L18
            r8 = r3
            goto L32
        L18:
            float r1 = r14.e
            float r6 = (float) r5
            float r7 = r14.c
            float r6 = r6 * r7
            float r1 = r1 + r6
            float r6 = (float) r2
            float r7 = r14.b
        L22:
            float r6 = r6 * r7
            float r1 = r1 + r6
        L24:
            r8 = r1
            goto L32
        L26:
            float r1 = r14.e
            float r6 = r14.c
            float r1 = r1 + r6
            float r6 = (float) r5
            float r7 = r14.b
            goto L22
        L2f:
            float r1 = r14.e
            goto L24
        L32:
            int r1 = r0 / 3
            if (r1 == 0) goto L53
            if (r1 == r4) goto L4a
            if (r1 == r5) goto L3c
        L3a:
            r9 = r3
            goto L56
        L3c:
            float r1 = r14.f
            float r3 = (float) r5
            float r4 = r14.c
            float r3 = r3 * r4
            float r1 = r1 + r3
            float r2 = (float) r2
            float r3 = r14.b
        L46:
            float r2 = r2 * r3
            float r3 = r1 + r2
            goto L3a
        L4a:
            float r1 = r14.f
            float r2 = r14.c
            float r1 = r1 + r2
            float r2 = (float) r5
            float r3 = r14.b
            goto L46
        L53:
            float r3 = r14.f
            goto L3a
        L56:
            java.util.ArrayList r1 = r14.i
            com.cofbro.qian.view.GestureInputView$a r2 = new com.cofbro.qian.view.GestureInputView$a
            int r0 = r0 + 1
            float r10 = r14.b
            r11 = 0
            r12 = 16
            r13 = 0
            r6 = r2
            r7 = r0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            r1.add(r2)
            goto L6
        L6b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cofbro.qian.view.GestureInputView.f():void");
    }

    public final void g() {
        this.v.setColor(Color.parseColor(n72.a("c/buJ1wjfK5g\n", "UMDYF2wTTJ4=\n")));
        this.g = true;
        this.m = null;
        this.a = true;
        this.j.clear();
        this.n.reset();
        invalidate();
    }

    public final ArrayList<Integer> getPwd() {
        return this.j;
    }

    public final float h() {
        return xr1.e(getWidth(), getHeight());
    }

    public final void i(Canvas canvas) {
        for (int i = 0; i < 9; i++) {
            int i2 = c.a[((a) this.i.get(i)).e().ordinal()];
            int color = i2 != 1 ? i2 != 2 ? i2 != 3 ? Color.parseColor(n72.a("XCE8ssurgJ0Z\n", "fxEM1K3N5vs=\n")) : Color.parseColor(n72.a("PzGwnsQVoKIs\n", "HAeG+KIlkJI=\n")) : Color.parseColor(n72.a("O692nyl1bB8o\n", "GJlArxkTCi8=\n")) : Color.parseColor(n72.a("jHKWPPSM0mSf\n", "r0SgDMS84lQ=\n"));
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setColor(color);
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
            if (canvas != null) {
                canvas.drawCircle(((a) this.i.get(i)).a(), ((a) this.i.get(i)).b(), ((a) this.i.get(i)).d() / 3, paint);
            }
        }
    }

    public final void j() {
        Object systemService = getContext().getSystemService(n72.a("ZOmGyYi0bx8=\n", "EoDku+nAAG0=\n"));
        rt0.d(systemService, n72.a("TnIZ8GceD/JOaAG8JRhO/0F0AbwzEk7yT2lY8jIRArxUfgX5ZxwA+FJoHPhpEh2ydm4X7iYJAe4=\n", "IAd1nEd9bpw=\n"));
        Vibrator vibrator = (Vibrator) systemService;
        if (Build.VERSION.SDK_INT >= 26) {
            vibrator.vibrate(VibrationEffect.createOneShot(25L, -1));
        } else {
            vibrator.vibrate(25L);
        }
    }

    public final a k(float f, float f2) {
        for (int i = 0; i < 9; i++) {
            if (((a) this.i.get(i)).f(f, f2)) {
                return (a) this.i.get(i);
            }
        }
        return null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.g) {
            f();
            this.g = false;
        }
        c(canvas);
        i(canvas);
        d(canvas);
        e(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = 0;
        int size2 = mode != Integer.MIN_VALUE ? mode != 1073741824 ? 0 : View.MeasureSpec.getSize(i) : (int) ((2 * this.c) + (6 * this.b));
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 == Integer.MIN_VALUE) {
            size = (int) ((2 * this.c) + (6 * this.b));
        } else if (mode2 == 1073741824) {
            size = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(size2, size);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float fH = h();
        this.d = fH;
        setMRadius(fH / 8);
        float f = 2;
        this.e = ((getWidth() - this.d) / f) + this.b;
        this.f = ((getHeight() - this.d) / f) + this.b;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 2) {
            a(motionEvent.getX(), motionEvent.getY());
        } else if (numValueOf != null && numValueOf.intValue() == 1) {
            b();
        }
        return true;
    }

    public final void setInputEndListener(Function1<? super List<Integer>, pi2> function1) {
        rt0.f(function1, n72.a("DfDGu1fNfqwo98W6RuZ1ug==\n", "ZJ62ziOIEMg=\n"));
        this.t = function1;
    }

    public final void setState(b bVar) {
        rt0.f(bVar, n72.a("qPvTN/E=\n", "24+yQ5RJI88=\n"));
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.e() == b.b) {
                aVar.g(bVar);
            }
        }
        if (bVar == b.c) {
            this.v.setColor(Color.parseColor(n72.a("v7nT8IocECOs\n", "nI/lwLp6dhM=\n")));
        } else if (bVar == b.d) {
            this.v.setColor(Color.parseColor(n72.a("yHnVY1urGVDb\n", "60/jBT2bKWA=\n")));
        }
        invalidate();
    }

    public final void setTouchAble(boolean z) {
        this.a = z;
    }
}
