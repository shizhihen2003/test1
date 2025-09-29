package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.Transformation;
import com.facebook.imageutils.JfifUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class m91 extends Drawable implements Animatable {
    public static final Interpolator n = new LinearInterpolator();
    public static final Interpolator p = new zb0();
    public static final int[] q = {-16777216};
    public final List a = new ArrayList();
    public final c b = new c();
    public float c;
    public View d;
    public Animation e;
    public float f;
    public float g;
    public float i;
    public boolean j;
    public boolean m;

    public class a extends Animation {
        public final /* synthetic */ c a;

        public a(c cVar) {
            this.a = cVar;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            m91 m91Var = m91.this;
            if (m91Var.j) {
                m91Var.a(f, this.a);
                return;
            }
            float fC = m91Var.c(this.a);
            c cVar = this.a;
            float f2 = cVar.l;
            float f3 = cVar.k;
            float f4 = cVar.m;
            m91.this.l(f, cVar);
            if (f <= 0.5f) {
                this.a.d = f3 + ((0.8f - fC) * m91.p.getInterpolation(f / 0.5f));
            }
            if (f > 0.5f) {
                this.a.e = f2 + ((0.8f - fC) * m91.p.getInterpolation((f - 0.5f) / 0.5f));
            }
            m91.this.f(f4 + (0.25f * f));
            m91 m91Var2 = m91.this;
            m91Var2.g((f * 216.0f) + ((m91Var2.f / 5.0f) * 1080.0f));
        }
    }

    public class b implements Animation.AnimationListener {
        public final /* synthetic */ c a;

        public b(c cVar) {
            this.a = cVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            this.a.j();
            this.a.f();
            c cVar = this.a;
            cVar.d = cVar.e;
            m91 m91Var = m91.this;
            if (!m91Var.j) {
                m91Var.f = (m91Var.f + 1.0f) % 5.0f;
                return;
            }
            m91Var.j = false;
            animation.setDuration(1332L);
            m91.this.k(false);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            m91.this.f = 0.0f;
        }
    }

    public class c {
        public final RectF a = new RectF();
        public final Paint b;
        public final Paint c;
        public float d;
        public float e;
        public float f;
        public float g;
        public float h;
        public int[] i;
        public int j;
        public float k;
        public float l;
        public float m;
        public boolean n;
        public Path o;
        public float p;
        public double q;
        public int r;
        public int s;
        public int t;

        public c() {
            Paint paint = new Paint();
            this.b = paint;
            Paint paint2 = new Paint();
            this.c = paint2;
            this.d = 0.0f;
            this.e = 0.0f;
            this.f = 0.0f;
            this.g = 5.0f;
            this.h = 2.5f;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
        }

        public void a(Canvas canvas, Rect rect) {
            RectF rectF = this.a;
            rectF.set(rect);
            float f = this.h;
            rectF.inset(f, f);
            float f2 = this.d;
            float f3 = this.f;
            float f4 = (f2 + f3) * 360.0f;
            float f5 = ((this.e + f3) * 360.0f) - f4;
            if (f5 != 0.0f) {
                this.b.setColor(this.t);
                canvas.drawArc(rectF, f4, f5, false, this.b);
            }
            b(canvas, f4, f5, rect);
        }

        public final void b(Canvas canvas, float f, float f2, Rect rect) {
            if (this.n) {
                Path path = this.o;
                if (path == null) {
                    Path path2 = new Path();
                    this.o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float f3 = (((int) this.h) / 2) * this.p;
                float fCos = (float) ((this.q * Math.cos(0.0d)) + rect.exactCenterX());
                float fSin = (float) ((this.q * Math.sin(0.0d)) + rect.exactCenterY());
                this.o.moveTo(0.0f, 0.0f);
                this.o.lineTo(this.r * this.p, 0.0f);
                Path path3 = this.o;
                float f4 = this.r;
                float f5 = this.p;
                path3.lineTo((f4 * f5) / 2.0f, this.s * f5);
                this.o.offset(fCos - f3, fSin);
                this.o.close();
                this.c.setColor(this.t);
                canvas.rotate((f + f2) - 5.0f, rect.exactCenterX(), rect.exactCenterY());
                canvas.drawPath(this.o, this.c);
            }
        }

        public int c() {
            return this.i[d()];
        }

        public final int d() {
            return (this.j + 1) % this.i.length;
        }

        public int e() {
            return this.i[this.j];
        }

        public void f() {
            h(d());
        }

        public void g() {
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 0.0f;
            this.d = 0.0f;
            this.e = 0.0f;
            this.f = 0.0f;
        }

        public void h(int i) {
            this.j = i;
            this.t = this.i[i];
        }

        public void i(int i, int i2) {
            float fMin = Math.min(i, i2);
            double d = this.q;
            this.h = (float) ((d <= 0.0d || fMin < 0.0f) ? Math.ceil(this.g / 2.0f) : (fMin / 2.0f) - d);
        }

        public void j() {
            this.k = this.d;
            this.l = this.e;
            this.m = this.f;
        }
    }

    public m91(View view) {
        this.d = view;
        e(q);
        m(1);
        j();
    }

    public void a(float f, c cVar) {
        l(f, cVar);
        float fFloor = (float) (Math.floor(cVar.m / 0.8f) + 1.0d);
        float fC = c(cVar);
        float f2 = cVar.k;
        float f3 = cVar.l;
        i(f2 + (((f3 - fC) - f2) * f), f3);
        float f4 = cVar.m;
        f(f4 + ((fFloor - f4) * f));
    }

    public final int b(float f, int i, int i2) {
        return ((((i >> 24) & JfifUtil.MARKER_FIRST_BYTE) + ((int) ((((i2 >> 24) & JfifUtil.MARKER_FIRST_BYTE) - r0) * f))) << 24) | ((((i >> 16) & JfifUtil.MARKER_FIRST_BYTE) + ((int) ((((i2 >> 16) & JfifUtil.MARKER_FIRST_BYTE) - r1) * f))) << 16) | ((((i >> 8) & JfifUtil.MARKER_FIRST_BYTE) + ((int) ((((i2 >> 8) & JfifUtil.MARKER_FIRST_BYTE) - r2) * f))) << 8) | ((i & JfifUtil.MARKER_FIRST_BYTE) + ((int) (f * ((i2 & JfifUtil.MARKER_FIRST_BYTE) - r8))));
    }

    public float c(c cVar) {
        return (float) Math.toRadians(cVar.g / (cVar.q * 6.283185307179586d));
    }

    public void d(float f) {
        c cVar = this.b;
        if (cVar.p != f) {
            cVar.p = f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int iSave = canvas.save();
        canvas.rotate(this.c, bounds.exactCenterX(), bounds.exactCenterY());
        this.b.a(canvas, bounds);
        canvas.restoreToCount(iSave);
    }

    public void e(int... iArr) {
        c cVar = this.b;
        cVar.i = iArr;
        cVar.h(0);
    }

    public void f(float f) {
        this.b.f = f;
        invalidateSelf();
    }

    public void g(float f) {
        this.c = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) this.g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public final void h(int i, int i2, float f, float f2, float f3, float f4) {
        float f5 = Resources.getSystem().getDisplayMetrics().density;
        this.g = i * f5;
        this.i = i2 * f5;
        this.b.h(0);
        float f6 = f2 * f5;
        this.b.b.setStrokeWidth(f6);
        c cVar = this.b;
        cVar.g = f6;
        cVar.q = f * f5;
        cVar.r = (int) (f3 * f5);
        cVar.s = (int) (f4 * f5);
        cVar.i((int) this.g, (int) this.i);
        invalidateSelf();
    }

    public void i(float f, float f2) {
        c cVar = this.b;
        cVar.d = f;
        cVar.e = f2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.m;
    }

    public final void j() {
        c cVar = this.b;
        a aVar = new a(cVar);
        aVar.setRepeatCount(-1);
        aVar.setRepeatMode(1);
        aVar.setInterpolator(n);
        aVar.setAnimationListener(new b(cVar));
        this.e = aVar;
    }

    public void k(boolean z) {
        c cVar = this.b;
        if (cVar.n != z) {
            cVar.n = z;
            invalidateSelf();
        }
    }

    public void l(float f, c cVar) {
        if (f > 0.75f) {
            cVar.t = b((f - 0.75f) / 0.25f, cVar.e(), cVar.c());
        }
    }

    public void m(int i) {
        if (i == 0) {
            h(56, 56, 12.5f, 3.0f, 12.0f, 6.0f);
        } else {
            h(40, 40, 8.75f, 2.5f, 10.0f, 5.0f);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.b.b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.m) {
            return;
        }
        this.e.reset();
        this.b.j();
        c cVar = this.b;
        if (cVar.e != cVar.d) {
            this.j = true;
            this.e.setDuration(666L);
            this.d.startAnimation(this.e);
        } else {
            cVar.h(0);
            this.b.g();
            this.e.setDuration(1332L);
            this.d.startAnimation(this.e);
        }
        this.m = true;
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.m) {
            this.d.clearAnimation();
            this.b.h(0);
            this.b.g();
            k(false);
            g(0.0f);
            this.m = false;
        }
    }
}
