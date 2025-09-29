package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.alibaba.idst.nui.FileUtil;
import com.facebook.imageutils.JfifUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class x51 extends Drawable implements Drawable.Callback, Animatable {
    public static final Executor S = new ThreadPoolExecutor(0, 2, 35, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new j61());
    public final Matrix A;
    public Bitmap B;
    public Canvas C;
    public Rect D;
    public RectF E;
    public Paint F;
    public Rect G;
    public Rect H;
    public RectF I;
    public RectF J;
    public Matrix K;
    public Matrix L;
    public w9 M;
    public final ValueAnimator.AnimatorUpdateListener N;
    public final Semaphore O;
    public final Runnable P;
    public float Q;
    public boolean R;
    public w41 a;
    public final l61 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public b f;
    public final ArrayList g;
    public ro0 i;
    public String j;
    public wf0 m;
    public Map n;
    public String p;
    public boolean q;
    public boolean r;
    public boolean s;
    public ev t;
    public int u;
    public boolean v;
    public boolean w;
    public boolean x;
    public mw1 y;
    public boolean z;

    public interface a {
        void a(w41 w41Var);
    }

    public enum b {
        NONE,
        PLAY,
        RESUME
    }

    public x51() {
        l61 l61Var = new l61();
        this.b = l61Var;
        this.c = true;
        this.d = false;
        this.e = false;
        this.f = b.NONE;
        this.g = new ArrayList();
        this.r = false;
        this.s = true;
        this.u = JfifUtil.MARKER_FIRST_BYTE;
        this.y = mw1.AUTOMATIC;
        this.z = false;
        this.A = new Matrix();
        this.M = w9.AUTOMATIC;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: i51
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.a.d0(valueAnimator);
            }
        };
        this.N = animatorUpdateListener;
        this.O = new Semaphore(1);
        this.P = new Runnable() { // from class: o51
            @Override // java.lang.Runnable
            public final void run() {
                this.a.e0();
            }
        };
        this.Q = -3.4028235E38f;
        this.R = false;
        l61Var.addUpdateListener(animatorUpdateListener);
    }

    public final void A(int i, int i2) {
        Bitmap bitmap = this.B;
        if (bitmap == null || bitmap.getWidth() < i || this.B.getHeight() < i2) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            this.B = bitmapCreateBitmap;
            this.C.setBitmap(bitmapCreateBitmap);
            this.R = true;
            return;
        }
        if (this.B.getWidth() > i || this.B.getHeight() > i2) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.B, 0, 0, i, i2);
            this.B = bitmapCreateBitmap2;
            this.C.setBitmap(bitmapCreateBitmap2);
            this.R = true;
        }
    }

    public boolean A0(w41 w41Var) {
        if (this.a == w41Var) {
            return false;
        }
        this.R = true;
        s();
        this.a = w41Var;
        r();
        this.b.x(w41Var);
        T0(this.b.getAnimatedFraction());
        Iterator it = new ArrayList(this.g).iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                aVar.a(w41Var);
            }
            it.remove();
        }
        this.g.clear();
        w41Var.v(this.v);
        t();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public final void B() {
        if (this.C != null) {
            return;
        }
        this.C = new Canvas();
        this.J = new RectF();
        this.K = new Matrix();
        this.L = new Matrix();
        this.D = new Rect();
        this.E = new RectF();
        this.F = new q01();
        this.G = new Rect();
        this.H = new Rect();
        this.I = new RectF();
    }

    public void B0(String str) {
        this.p = str;
        wf0 wf0VarI = I();
        if (wf0VarI != null) {
            wf0VarI.c(str);
        }
    }

    public w9 C() {
        return this.M;
    }

    public void C0(vf0 vf0Var) {
        wf0 wf0Var = this.m;
        if (wf0Var != null) {
            wf0Var.d(vf0Var);
        }
    }

    public boolean D() {
        return this.M == w9.ENABLED;
    }

    public void D0(Map map) {
        if (map == this.n) {
            return;
        }
        this.n = map;
        invalidateSelf();
    }

    public Bitmap E(String str) {
        ro0 ro0VarK = K();
        if (ro0VarK != null) {
            return ro0VarK.a(str);
        }
        return null;
    }

    public void E0(final int i) {
        if (this.a == null) {
            this.g.add(new a() { // from class: l51
                @Override // x51.a
                public final void a(w41 w41Var) {
                    this.a.h0(i, w41Var);
                }
            });
        } else {
            this.b.y(i);
        }
    }

    public boolean F() {
        return this.s;
    }

    public void F0(boolean z) {
        this.d = z;
    }

    public w41 G() {
        return this.a;
    }

    public void G0(qo0 qo0Var) {
        ro0 ro0Var = this.i;
        if (ro0Var != null) {
            ro0Var.d(qo0Var);
        }
    }

    public final Context H() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    public void H0(String str) {
        this.j = str;
    }

    public final wf0 I() {
        if (getCallback() == null) {
            return null;
        }
        if (this.m == null) {
            wf0 wf0Var = new wf0(getCallback(), null);
            this.m = wf0Var;
            String str = this.p;
            if (str != null) {
                wf0Var.c(str);
            }
        }
        return this.m;
    }

    public void I0(boolean z) {
        this.r = z;
    }

    public int J() {
        return (int) this.b.k();
    }

    public void J0(final int i) {
        if (this.a == null) {
            this.g.add(new a() { // from class: s51
                @Override // x51.a
                public final void a(w41 w41Var) {
                    this.a.i0(i, w41Var);
                }
            });
        } else {
            this.b.z(i + 0.99f);
        }
    }

    public final ro0 K() {
        ro0 ro0Var = this.i;
        if (ro0Var != null && !ro0Var.b(H())) {
            this.i = null;
        }
        if (this.i == null) {
            this.i = new ro0(getCallback(), this.j, null, this.a.j());
        }
        return this.i;
    }

    public void K0(final String str) {
        w41 w41Var = this.a;
        if (w41Var == null) {
            this.g.add(new a() { // from class: u51
                @Override // x51.a
                public final void a(w41 w41Var2) {
                    this.a.j0(str, w41Var2);
                }
            });
            return;
        }
        s81 s81VarL = w41Var.l(str);
        if (s81VarL != null) {
            J0((int) (s81VarL.b + s81VarL.c));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + FileUtil.FILE_EXTENSION_SEPARATOR);
    }

    public String L() {
        return this.j;
    }

    public void L0(final float f) {
        w41 w41Var = this.a;
        if (w41Var == null) {
            this.g.add(new a() { // from class: j51
                @Override // x51.a
                public final void a(w41 w41Var2) {
                    this.a.k0(f, w41Var2);
                }
            });
        } else {
            this.b.z(nb1.i(w41Var.p(), this.a.f(), f));
        }
    }

    public a61 M(String str) {
        w41 w41Var = this.a;
        if (w41Var == null) {
            return null;
        }
        return (a61) w41Var.j().get(str);
    }

    public void M0(final int i, final int i2) {
        if (this.a == null) {
            this.g.add(new a() { // from class: n51
                @Override // x51.a
                public final void a(w41 w41Var) {
                    this.a.m0(i, i2, w41Var);
                }
            });
        } else {
            this.b.A(i, i2 + 0.99f);
        }
    }

    public boolean N() {
        return this.r;
    }

    public void N0(final String str) {
        w41 w41Var = this.a;
        if (w41Var == null) {
            this.g.add(new a() { // from class: m51
                @Override // x51.a
                public final void a(w41 w41Var2) {
                    this.a.l0(str, w41Var2);
                }
            });
            return;
        }
        s81 s81VarL = w41Var.l(str);
        if (s81VarL != null) {
            int i = (int) s81VarL.b;
            M0(i, ((int) s81VarL.c) + i);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + FileUtil.FILE_EXTENSION_SEPARATOR);
        }
    }

    public float O() {
        return this.b.m();
    }

    public void O0(final int i) {
        if (this.a == null) {
            this.g.add(new a() { // from class: q51
                @Override // x51.a
                public final void a(w41 w41Var) {
                    this.a.n0(i, w41Var);
                }
            });
        } else {
            this.b.B(i);
        }
    }

    public float P() {
        return this.b.n();
    }

    public void P0(final String str) {
        w41 w41Var = this.a;
        if (w41Var == null) {
            this.g.add(new a() { // from class: v51
                @Override // x51.a
                public final void a(w41 w41Var2) {
                    this.a.o0(str, w41Var2);
                }
            });
            return;
        }
        s81 s81VarL = w41Var.l(str);
        if (s81VarL != null) {
            O0((int) s81VarL.b);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + FileUtil.FILE_EXTENSION_SEPARATOR);
    }

    public kk1 Q() {
        w41 w41Var = this.a;
        if (w41Var != null) {
            return w41Var.n();
        }
        return null;
    }

    public void Q0(final float f) {
        w41 w41Var = this.a;
        if (w41Var == null) {
            this.g.add(new a() { // from class: r51
                @Override // x51.a
                public final void a(w41 w41Var2) {
                    this.a.p0(f, w41Var2);
                }
            });
        } else {
            O0((int) nb1.i(w41Var.p(), this.a.f(), f));
        }
    }

    public float R() {
        return this.b.j();
    }

    public void R0(boolean z) {
        if (this.w == z) {
            return;
        }
        this.w = z;
        ev evVar = this.t;
        if (evVar != null) {
            evVar.K(z);
        }
    }

    public mw1 S() {
        return this.z ? mw1.SOFTWARE : mw1.HARDWARE;
    }

    public void S0(boolean z) {
        this.v = z;
        w41 w41Var = this.a;
        if (w41Var != null) {
            w41Var.v(z);
        }
    }

    public int T() {
        return this.b.getRepeatCount();
    }

    public void T0(final float f) {
        if (this.a == null) {
            this.g.add(new a() { // from class: p51
                @Override // x51.a
                public final void a(w41 w41Var) {
                    this.a.q0(f, w41Var);
                }
            });
            return;
        }
        p01.b("Drawable#setProgress");
        this.b.y(this.a.h(f));
        p01.c("Drawable#setProgress");
    }

    public int U() {
        return this.b.getRepeatMode();
    }

    public void U0(mw1 mw1Var) {
        this.y = mw1Var;
        t();
    }

    public float V() {
        return this.b.o();
    }

    public void V0(int i) {
        this.b.setRepeatCount(i);
    }

    public oc2 W() {
        return null;
    }

    public void W0(int i) {
        this.b.setRepeatMode(i);
    }

    public Typeface X(uf0 uf0Var) {
        Map map = this.n;
        if (map != null) {
            String strA = uf0Var.a();
            if (map.containsKey(strA)) {
                return (Typeface) map.get(strA);
            }
            String strB = uf0Var.b();
            if (map.containsKey(strB)) {
                return (Typeface) map.get(strB);
            }
            String str = uf0Var.a() + "-" + uf0Var.c();
            if (map.containsKey(str)) {
                return (Typeface) map.get(str);
            }
        }
        wf0 wf0VarI = I();
        if (wf0VarI != null) {
            return wf0VarI.b(uf0Var);
        }
        return null;
    }

    public void X0(boolean z) {
        this.e = z;
    }

    public final boolean Y() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        if (((View) callback).getParent() instanceof ViewGroup) {
            return !((ViewGroup) r0).getClipChildren();
        }
        return false;
    }

    public void Y0(float f) {
        this.b.C(f);
    }

    public boolean Z() {
        l61 l61Var = this.b;
        if (l61Var == null) {
            return false;
        }
        return l61Var.isRunning();
    }

    public void Z0(Boolean bool) {
        this.c = bool.booleanValue();
    }

    public boolean a0() {
        if (isVisible()) {
            return this.b.isRunning();
        }
        b bVar = this.f;
        return bVar == b.PLAY || bVar == b.RESUME;
    }

    public void a1(oc2 oc2Var) {
    }

    public boolean b0() {
        return this.x;
    }

    public void b1(boolean z) {
        this.b.D(z);
    }

    public final /* synthetic */ void c0(wz0 wz0Var, Object obj, m61 m61Var, w41 w41Var) {
        p(wz0Var, obj, m61Var);
    }

    public final boolean c1() {
        w41 w41Var = this.a;
        if (w41Var == null) {
            return false;
        }
        float f = this.Q;
        float fJ = this.b.j();
        this.Q = fJ;
        return Math.abs(fJ - f) * w41Var.d() >= 50.0f;
    }

    public final /* synthetic */ void d0(ValueAnimator valueAnimator) {
        if (D()) {
            invalidateSelf();
            return;
        }
        ev evVar = this.t;
        if (evVar != null) {
            evVar.M(this.b.j());
        }
    }

    public boolean d1() {
        return this.n == null && this.a.c().l() > 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        ev evVar = this.t;
        if (evVar == null) {
            return;
        }
        boolean zD = D();
        if (zD) {
            try {
                this.O.acquire();
            } catch (InterruptedException unused) {
                p01.c("Drawable#draw");
                if (!zD) {
                    return;
                }
                this.O.release();
                if (evVar.P() == this.b.j()) {
                    return;
                }
            } catch (Throwable th) {
                p01.c("Drawable#draw");
                if (zD) {
                    this.O.release();
                    if (evVar.P() != this.b.j()) {
                        S.execute(this.P);
                    }
                }
                throw th;
            }
        }
        p01.b("Drawable#draw");
        if (zD && c1()) {
            T0(this.b.j());
        }
        if (this.e) {
            try {
                if (this.z) {
                    t0(canvas, evVar);
                } else {
                    w(canvas);
                }
            } catch (Throwable th2) {
                z31.b("Lottie crashed in draw!", th2);
            }
        } else if (this.z) {
            t0(canvas, evVar);
        } else {
            w(canvas);
        }
        this.R = false;
        p01.c("Drawable#draw");
        if (zD) {
            this.O.release();
            if (evVar.P() == this.b.j()) {
                return;
            }
            S.execute(this.P);
        }
    }

    public final /* synthetic */ void e0() {
        ev evVar = this.t;
        if (evVar == null) {
            return;
        }
        try {
            this.O.acquire();
            evVar.M(this.b.j());
        } catch (InterruptedException unused) {
        } catch (Throwable th) {
            this.O.release();
            throw th;
        }
        this.O.release();
    }

    public final /* synthetic */ void f0(w41 w41Var) {
        s0();
    }

    public final /* synthetic */ void g0(w41 w41Var) {
        v0();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.u;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        w41 w41Var = this.a;
        if (w41Var == null) {
            return -1;
        }
        return w41Var.b().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        w41 w41Var = this.a;
        if (w41Var == null) {
            return -1;
        }
        return w41Var.b().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public final /* synthetic */ void h0(int i, w41 w41Var) {
        E0(i);
    }

    public final /* synthetic */ void i0(int i, w41 w41Var) {
        J0(i);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.R) {
            return;
        }
        this.R = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return Z();
    }

    public final /* synthetic */ void j0(String str, w41 w41Var) {
        K0(str);
    }

    public final /* synthetic */ void k0(float f, w41 w41Var) {
        L0(f);
    }

    public final /* synthetic */ void l0(String str, w41 w41Var) {
        N0(str);
    }

    public final /* synthetic */ void m0(int i, int i2, w41 w41Var) {
        M0(i, i2);
    }

    public final /* synthetic */ void n0(int i, w41 w41Var) {
        O0(i);
    }

    public final /* synthetic */ void o0(String str, w41 w41Var) {
        P0(str);
    }

    public void p(final wz0 wz0Var, final Object obj, final m61 m61Var) {
        ev evVar = this.t;
        if (evVar == null) {
            this.g.add(new a() { // from class: w51
                @Override // x51.a
                public final void a(w41 w41Var) {
                    this.a.c0(wz0Var, obj, m61Var, w41Var);
                }
            });
            return;
        }
        if (wz0Var == wz0.c) {
            evVar.g(obj, m61Var);
        } else if (wz0Var.d() != null) {
            wz0Var.d().g(obj, m61Var);
        } else {
            List listU0 = u0(wz0Var);
            for (int i = 0; i < listU0.size(); i++) {
                ((wz0) listU0.get(i)).d().g(obj, m61Var);
            }
            if (!(!listU0.isEmpty())) {
                return;
            }
        }
        invalidateSelf();
        if (obj == f61.E) {
            T0(R());
        }
    }

    public final /* synthetic */ void p0(float f, w41 w41Var) {
        Q0(f);
    }

    public final boolean q() {
        return this.c || this.d;
    }

    public final /* synthetic */ void q0(float f, w41 w41Var) {
        T0(f);
    }

    public final void r() {
        w41 w41Var = this.a;
        if (w41Var == null) {
            return;
        }
        ev evVar = new ev(this, w01.b(w41Var), w41Var.k(), w41Var);
        this.t = evVar;
        if (this.w) {
            evVar.K(true);
        }
        this.t.Q(this.s);
    }

    public void r0() {
        this.g.clear();
        this.b.q();
        if (isVisible()) {
            return;
        }
        this.f = b.NONE;
    }

    public void s() {
        if (this.b.isRunning()) {
            this.b.cancel();
            if (!isVisible()) {
                this.f = b.NONE;
            }
        }
        this.a = null;
        this.t = null;
        this.i = null;
        this.Q = -3.4028235E38f;
        this.b.h();
        invalidateSelf();
    }

    public void s0() {
        if (this.t == null) {
            this.g.add(new a() { // from class: k51
                @Override // x51.a
                public final void a(w41 w41Var) {
                    this.a.f0(w41Var);
                }
            });
            return;
        }
        t();
        if (q() || T() == 0) {
            if (isVisible()) {
                this.b.r();
                this.f = b.NONE;
            } else {
                this.f = b.PLAY;
            }
        }
        if (q()) {
            return;
        }
        E0((int) (V() < 0.0f ? P() : O()));
        this.b.i();
        if (isVisible()) {
            return;
        }
        this.f = b.NONE;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.u = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        z31.c("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean z3 = !isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            b bVar = this.f;
            if (bVar == b.PLAY) {
                s0();
            } else if (bVar == b.RESUME) {
                v0();
            }
        } else if (this.b.isRunning()) {
            r0();
            this.f = b.RESUME;
        } else if (!z3) {
            this.f = b.NONE;
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        s0();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        z();
    }

    public final void t() {
        w41 w41Var = this.a;
        if (w41Var == null) {
            return;
        }
        this.z = this.y.b(Build.VERSION.SDK_INT, w41Var.q(), w41Var.m());
    }

    public final void t0(Canvas canvas, ev evVar) {
        if (this.a == null || evVar == null) {
            return;
        }
        B();
        canvas.getMatrix(this.K);
        canvas.getClipBounds(this.D);
        u(this.D, this.E);
        this.K.mapRect(this.E);
        v(this.E, this.D);
        if (this.s) {
            this.J.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            evVar.e(this.J, null, false);
        }
        this.K.mapRect(this.J);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        w0(this.J, fWidth, fHeight);
        if (!Y()) {
            RectF rectF = this.J;
            Rect rect = this.D;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.J.width());
        int iCeil2 = (int) Math.ceil(this.J.height());
        if (iCeil == 0 || iCeil2 == 0) {
            return;
        }
        A(iCeil, iCeil2);
        if (this.R) {
            this.A.set(this.K);
            this.A.preScale(fWidth, fHeight);
            Matrix matrix = this.A;
            RectF rectF2 = this.J;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.B.eraseColor(0);
            evVar.i(this.C, this.A, this.u);
            this.K.invert(this.L);
            this.L.mapRect(this.I, this.J);
            v(this.I, this.H);
        }
        this.G.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.B, this.G, this.H, this.F);
    }

    public final void u(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    public List u0(wz0 wz0Var) {
        if (this.t == null) {
            z31.c("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        this.t.h(wz0Var, 0, arrayList, new wz0(new String[0]));
        return arrayList;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public final void v(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public void v0() {
        if (this.t == null) {
            this.g.add(new a() { // from class: t51
                @Override // x51.a
                public final void a(w41 w41Var) {
                    this.a.g0(w41Var);
                }
            });
            return;
        }
        t();
        if (q() || T() == 0) {
            if (isVisible()) {
                this.b.v();
                this.f = b.NONE;
            } else {
                this.f = b.RESUME;
            }
        }
        if (q()) {
            return;
        }
        E0((int) (V() < 0.0f ? P() : O()));
        this.b.i();
        if (isVisible()) {
            return;
        }
        this.f = b.NONE;
    }

    public final void w(Canvas canvas) {
        ev evVar = this.t;
        w41 w41Var = this.a;
        if (evVar == null || w41Var == null) {
            return;
        }
        this.A.reset();
        if (!getBounds().isEmpty()) {
            this.A.preScale(r2.width() / w41Var.b().width(), r2.height() / w41Var.b().height());
            this.A.preTranslate(r2.left, r2.top);
        }
        evVar.i(canvas, this.A, this.u);
    }

    public final void w0(RectF rectF, float f, float f2) {
        rectF.set(rectF.left * f, rectF.top * f2, rectF.right * f, rectF.bottom * f2);
    }

    public void x(boolean z) {
        if (this.q == z) {
            return;
        }
        this.q = z;
        if (this.a != null) {
            r();
        }
    }

    public void x0(boolean z) {
        this.x = z;
    }

    public boolean y() {
        return this.q;
    }

    public void y0(w9 w9Var) {
        this.M = w9Var;
    }

    public void z() {
        this.g.clear();
        this.b.i();
        if (isVisible()) {
            return;
        }
        this.f = b.NONE;
    }

    public void z0(boolean z) {
        if (z != this.s) {
            this.s = z;
            ev evVar = this.t;
            if (evVar != null) {
                evVar.Q(z);
            }
            invalidateSelf();
        }
    }
}
