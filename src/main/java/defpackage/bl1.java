package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.OverScroller;

/* loaded from: classes2.dex */
public class bl1 implements View.OnTouchListener, View.OnLayoutChangeListener {
    public final ug1 C;
    public final ImageView i;
    public GestureDetector j;
    public zy m;
    public xh1 t;
    public View.OnClickListener u;
    public View.OnLongClickListener v;
    public f w;
    public float z;
    public Interpolator a = new AccelerateDecelerateInterpolator();
    public int b = 200;
    public float c = 1.0f;
    public float d = 1.75f;
    public float e = 3.0f;
    public boolean f = true;
    public boolean g = false;
    public final Matrix n = new Matrix();
    public final Matrix p = new Matrix();
    public final Matrix q = new Matrix();
    public final RectF r = new RectF();
    public final float[] s = new float[9];
    public int x = 2;
    public int y = 2;
    public boolean A = true;
    public ImageView.ScaleType B = ImageView.ScaleType.FIT_CENTER;

    public class a implements ug1 {
        public a() {
        }

        @Override // defpackage.ug1
        public void a(float f, float f2, float f3, float f4, float f5) {
            if (bl1.this.K() < bl1.this.e || f < 1.0f) {
                bl1.f(bl1.this);
                bl1.this.q.postScale(f, f, f2, f3);
                bl1.this.q.postTranslate(f4, f5);
                bl1.this.z();
            }
        }

        @Override // defpackage.ug1
        public void b(float f, float f2, float f3) {
            a(f, f2, f3, 0.0f, 0.0f);
        }

        @Override // defpackage.ug1
        public void c(float f, float f2, float f3, float f4) {
            bl1 bl1Var = bl1.this;
            bl1Var.w = bl1Var.new f(bl1Var.i.getContext());
            f fVar = bl1.this.w;
            bl1 bl1Var2 = bl1.this;
            int iG = bl1Var2.G(bl1Var2.i);
            bl1 bl1Var3 = bl1.this;
            fVar.b(iG, bl1Var3.F(bl1Var3.i), (int) f3, (int) f4);
            bl1.this.i.post(bl1.this.w);
        }

        @Override // defpackage.ug1
        public void d(float f, float f2) {
            if (bl1.this.m.e()) {
                return;
            }
            bl1.b(bl1.this);
            bl1.this.q.postTranslate(f, f2);
            bl1.this.z();
            ViewParent parent = bl1.this.i.getParent();
            if (!bl1.this.f || bl1.this.m.e() || bl1.this.g) {
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            } else if ((bl1.this.x == 2 || ((bl1.this.x == 0 && f >= 1.0f) || ((bl1.this.x == 1 && f <= -1.0f) || ((bl1.this.y == 0 && f2 >= 1.0f) || (bl1.this.y == 1 && f2 <= -1.0f))))) && parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        }
    }

    public class b extends GestureDetector.SimpleOnGestureListener {
        public b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            bl1.h(bl1.this);
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (bl1.this.v != null) {
                bl1.this.v.onLongClick(bl1.this.i);
            }
        }
    }

    public class c implements GestureDetector.OnDoubleTapListener {
        public c() {
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            try {
                float fK = bl1.this.K();
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (fK < bl1.this.I()) {
                    bl1 bl1Var = bl1.this;
                    bl1Var.W(bl1Var.I(), x, y, true);
                } else if (fK < bl1.this.I() || fK >= bl1.this.H()) {
                    bl1 bl1Var2 = bl1.this;
                    bl1Var2.W(bl1Var2.J(), x, y, true);
                } else {
                    bl1 bl1Var3 = bl1.this;
                    bl1Var3.W(bl1Var3.H(), x, y, true);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (bl1.this.u != null) {
                bl1.this.u.onClick(bl1.this.i);
            }
            RectF rectFB = bl1.this.B();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (bl1.this.t != null) {
                bl1.this.t.a(bl1.this.i, x, y);
            }
            if (rectFB == null) {
                return false;
            }
            if (!rectFB.contains(x, y)) {
                bl1.l(bl1.this);
                return false;
            }
            rectFB.width();
            rectFB.height();
            bl1.k(bl1.this);
            return true;
        }
    }

    public static /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            a = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public class e implements Runnable {
        public final float a;
        public final float b;
        public final long c = System.currentTimeMillis();
        public final float d;
        public final float e;

        public e(float f, float f2, float f3, float f4) {
            this.a = f3;
            this.b = f4;
            this.d = f;
            this.e = f2;
        }

        public final float a() {
            return bl1.this.a.getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.c) * 1.0f) / bl1.this.b));
        }

        @Override // java.lang.Runnable
        public void run() {
            float fA = a();
            float f = this.d;
            bl1.this.C.b((f + ((this.e - f) * fA)) / bl1.this.K(), this.a, this.b);
            if (fA < 1.0f) {
                mu.a(bl1.this.i, this);
            }
        }
    }

    public class f implements Runnable {
        public final OverScroller a;
        public int b;
        public int c;

        public f(Context context) {
            this.a = new OverScroller(context);
        }

        public void a() {
            this.a.forceFinished(true);
        }

        public void b(int i, int i2, int i3, int i4) {
            int i5;
            int iRound;
            int i6;
            int iRound2;
            RectF rectFB = bl1.this.B();
            if (rectFB == null) {
                return;
            }
            int iRound3 = Math.round(-rectFB.left);
            float f = i;
            if (f < rectFB.width()) {
                iRound = Math.round(rectFB.width() - f);
                i5 = 0;
            } else {
                i5 = iRound3;
                iRound = i5;
            }
            int iRound4 = Math.round(-rectFB.top);
            float f2 = i2;
            if (f2 < rectFB.height()) {
                iRound2 = Math.round(rectFB.height() - f2);
                i6 = 0;
            } else {
                i6 = iRound4;
                iRound2 = i6;
            }
            this.b = iRound3;
            this.c = iRound4;
            if (iRound3 == iRound && iRound4 == iRound2) {
                return;
            }
            this.a.fling(iRound3, iRound4, i3, i4, i5, iRound, i6, iRound2, 0, 0);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.a.isFinished() && this.a.computeScrollOffset()) {
                int currX = this.a.getCurrX();
                int currY = this.a.getCurrY();
                bl1.this.q.postTranslate(this.b - currX, this.c - currY);
                bl1.this.z();
                this.b = currX;
                this.c = currY;
                mu.a(bl1.this.i, this);
            }
        }
    }

    public bl1(ImageView imageView) {
        a aVar = new a();
        this.C = aVar;
        this.i = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (imageView.isInEditMode()) {
            return;
        }
        this.z = 0.0f;
        this.m = new zy(imageView.getContext(), aVar);
        GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new b());
        this.j = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new c());
    }

    public static /* synthetic */ wh1 b(bl1 bl1Var) {
        bl1Var.getClass();
        return null;
    }

    public static /* synthetic */ rh1 f(bl1 bl1Var) {
        bl1Var.getClass();
        return null;
    }

    public static /* synthetic */ sh1 h(bl1 bl1Var) {
        bl1Var.getClass();
        return null;
    }

    public static /* synthetic */ ch1 k(bl1 bl1Var) {
        bl1Var.getClass();
        return null;
    }

    public static /* synthetic */ bh1 l(bl1 bl1Var) {
        bl1Var.getClass();
        return null;
    }

    public final boolean A() {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        RectF rectFC = C(D());
        if (rectFC == null) {
            return false;
        }
        float fHeight = rectFC.height();
        float fWidth = rectFC.width();
        float F = F(this.i);
        float f7 = 0.0f;
        if (fHeight <= F) {
            int i = d.a[this.B.ordinal()];
            if (i != 2) {
                if (i != 3) {
                    f5 = (F - fHeight) / 2.0f;
                    f6 = rectFC.top;
                } else {
                    f5 = F - fHeight;
                    f6 = rectFC.top;
                }
                f2 = f5 - f6;
            } else {
                f2 = -rectFC.top;
            }
            this.y = 2;
        } else {
            float f8 = rectFC.top;
            if (f8 > 0.0f) {
                this.y = 0;
                f2 = -f8;
            } else {
                float f9 = rectFC.bottom;
                if (f9 < F) {
                    this.y = 1;
                    f2 = F - f9;
                } else {
                    this.y = -1;
                    f2 = 0.0f;
                }
            }
        }
        float fG = G(this.i);
        if (fWidth <= fG) {
            int i2 = d.a[this.B.ordinal()];
            if (i2 != 2) {
                if (i2 != 3) {
                    f3 = (fG - fWidth) / 2.0f;
                    f4 = rectFC.left;
                } else {
                    f3 = fG - fWidth;
                    f4 = rectFC.left;
                }
                f7 = f3 - f4;
            } else {
                f7 = -rectFC.left;
            }
            this.x = 2;
        } else {
            float f10 = rectFC.left;
            if (f10 > 0.0f) {
                this.x = 0;
                f7 = -f10;
            } else {
                float f11 = rectFC.right;
                if (f11 < fG) {
                    f7 = fG - f11;
                    this.x = 1;
                } else {
                    this.x = -1;
                }
            }
        }
        this.q.postTranslate(f7, f2);
        return true;
    }

    public RectF B() {
        A();
        return C(D());
    }

    public final RectF C(Matrix matrix) {
        if (this.i.getDrawable() == null) {
            return null;
        }
        this.r.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        matrix.mapRect(this.r);
        return this.r;
    }

    public final Matrix D() {
        this.p.set(this.n);
        this.p.postConcat(this.q);
        return this.p;
    }

    public Matrix E() {
        return this.p;
    }

    public final int F(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    public final int G(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    public float H() {
        return this.e;
    }

    public float I() {
        return this.d;
    }

    public float J() {
        return this.c;
    }

    public float K() {
        return (float) Math.sqrt(((float) Math.pow(M(this.q, 0), 2.0d)) + ((float) Math.pow(M(this.q, 3), 2.0d)));
    }

    public ImageView.ScaleType L() {
        return this.B;
    }

    public final float M(Matrix matrix, int i) {
        matrix.getValues(this.s);
        return this.s[i];
    }

    public final void N() {
        this.q.reset();
        T(this.z);
        P(D());
        A();
    }

    public void O(boolean z) {
        this.f = z;
    }

    public final void P(Matrix matrix) {
        this.i.setImageMatrix(matrix);
    }

    public void Q(float f2) {
        dk2.a(this.c, this.d, f2);
        this.e = f2;
    }

    public void R(float f2) {
        dk2.a(this.c, f2, this.e);
        this.d = f2;
    }

    public void S(float f2) {
        dk2.a(f2, this.d, this.e);
        this.c = f2;
    }

    public void T(float f2) {
        this.q.postRotate(f2 % 360.0f);
        z();
    }

    public void U(float f2) {
        this.q.setRotate(f2 % 360.0f);
        z();
    }

    public void V(float f2) {
        X(f2, false);
    }

    public void W(float f2, float f3, float f4, boolean z) {
        if (f2 < this.c || f2 > this.e) {
            throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
        }
        if (z) {
            this.i.post(new e(K(), f2, f3, f4));
        } else {
            this.q.setScale(f2, f2, f3, f4);
            z();
        }
    }

    public void X(float f2, boolean z) {
        W(f2, this.i.getRight() / 2, this.i.getBottom() / 2, z);
    }

    public void Y(ImageView.ScaleType scaleType) {
        if (!dk2.d(scaleType) || scaleType == this.B) {
            return;
        }
        this.B = scaleType;
        b0();
    }

    public void Z(int i) {
        this.b = i;
    }

    public void a0(boolean z) {
        this.A = z;
        b0();
    }

    public void b0() {
        if (this.A) {
            c0(this.i.getDrawable());
        } else {
            N();
        }
    }

    public final void c0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        float fG = G(this.i);
        float F = F(this.i);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.n.reset();
        float f2 = intrinsicWidth;
        float f3 = fG / f2;
        float f4 = intrinsicHeight;
        float f5 = F / f4;
        ImageView.ScaleType scaleType = this.B;
        if (scaleType == ImageView.ScaleType.CENTER) {
            this.n.postTranslate((fG - f2) / 2.0f, (F - f4) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            float fMax = Math.max(f3, f5);
            this.n.postScale(fMax, fMax);
            this.n.postTranslate((fG - (f2 * fMax)) / 2.0f, (F - (f4 * fMax)) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            float fMin = Math.min(1.0f, Math.min(f3, f5));
            this.n.postScale(fMin, fMin);
            this.n.postTranslate((fG - (f2 * fMin)) / 2.0f, (F - (f4 * fMin)) / 2.0f);
        } else {
            RectF rectF = new RectF(0.0f, 0.0f, f2, f4);
            RectF rectF2 = new RectF(0.0f, 0.0f, fG, F);
            if (((int) this.z) % 180 != 0) {
                rectF = new RectF(0.0f, 0.0f, f4, f2);
            }
            int i = d.a[this.B.ordinal()];
            if (i == 1) {
                this.n.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            } else if (i == 2) {
                this.n.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
            } else if (i == 3) {
                this.n.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
            } else if (i == 4) {
                this.n.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            }
        }
        N();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
            return;
        }
        c0(this.i.getDrawable());
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b2  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r11, android.view.MotionEvent r12) {
        /*
            r10 = this;
            boolean r0 = r10.A
            r1 = 0
            if (r0 == 0) goto Lbe
            r0 = r11
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            boolean r0 = defpackage.dk2.c(r0)
            if (r0 == 0) goto Lbe
            int r0 = r12.getAction()
            r2 = 1
            if (r0 == 0) goto L6e
            if (r0 == r2) goto L1b
            r3 = 3
            if (r0 == r3) goto L1b
            goto L7a
        L1b:
            float r0 = r10.K()
            float r3 = r10.c
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L44
            android.graphics.RectF r0 = r10.B()
            if (r0 == 0) goto L7a
            bl1$e r9 = new bl1$e
            float r5 = r10.K()
            float r6 = r10.c
            float r7 = r0.centerX()
            float r8 = r0.centerY()
            r3 = r9
            r4 = r10
            r3.<init>(r5, r6, r7, r8)
            r11.post(r9)
            goto L6c
        L44:
            float r0 = r10.K()
            float r3 = r10.e
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L7a
            android.graphics.RectF r0 = r10.B()
            if (r0 == 0) goto L7a
            bl1$e r9 = new bl1$e
            float r5 = r10.K()
            float r6 = r10.e
            float r7 = r0.centerX()
            float r8 = r0.centerY()
            r3 = r9
            r4 = r10
            r3.<init>(r5, r6, r7, r8)
            r11.post(r9)
        L6c:
            r11 = r2
            goto L7b
        L6e:
            android.view.ViewParent r11 = r11.getParent()
            if (r11 == 0) goto L77
            r11.requestDisallowInterceptTouchEvent(r2)
        L77:
            r10.y()
        L7a:
            r11 = r1
        L7b:
            zy r0 = r10.m
            if (r0 == 0) goto Lb2
            boolean r11 = r0.e()
            zy r0 = r10.m
            boolean r0 = r0.d()
            zy r3 = r10.m
            boolean r3 = r3.f(r12)
            if (r11 != 0) goto L9b
            zy r11 = r10.m
            boolean r11 = r11.e()
            if (r11 != 0) goto L9b
            r11 = r2
            goto L9c
        L9b:
            r11 = r1
        L9c:
            if (r0 != 0) goto La8
            zy r0 = r10.m
            boolean r0 = r0.d()
            if (r0 != 0) goto La8
            r0 = r2
            goto La9
        La8:
            r0 = r1
        La9:
            if (r11 == 0) goto Lae
            if (r0 == 0) goto Lae
            r1 = r2
        Lae:
            r10.g = r1
            r1 = r3
            goto Lb3
        Lb2:
            r1 = r11
        Lb3:
            android.view.GestureDetector r11 = r10.j
            if (r11 == 0) goto Lbe
            boolean r11 = r11.onTouchEvent(r12)
            if (r11 == 0) goto Lbe
            r1 = r2
        Lbe:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl1.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.u = onClickListener;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.j.setOnDoubleTapListener(onDoubleTapListener);
    }

    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.v = onLongClickListener;
    }

    public void setOnMatrixChangeListener(yg1 yg1Var) {
    }

    public void setOnOutsidePhotoTapListener(bh1 bh1Var) {
    }

    public void setOnPhotoTapListener(ch1 ch1Var) {
    }

    public void setOnScaleChangeListener(rh1 rh1Var) {
    }

    public void setOnSingleFlingListener(sh1 sh1Var) {
    }

    public void setOnViewDragListener(wh1 wh1Var) {
    }

    public void setOnViewTapListener(xh1 xh1Var) {
        this.t = xh1Var;
    }

    public final void y() {
        f fVar = this.w;
        if (fVar != null) {
            fVar.a();
            this.w = null;
        }
    }

    public final void z() {
        if (A()) {
            P(D());
        }
    }
}
