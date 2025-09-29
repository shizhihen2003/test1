package defpackage;

import android.content.Context;
import android.widget.ImageView;
import com.bumptech.glide.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class ww1 extends xc {
    public static final gx1 S = (gx1) ((gx1) ((gx1) new gx1().f(e40.c)).R(po1.LOW)).Y(true);
    public final Context E;
    public final bx1 F;
    public final Class G;
    public final com.bumptech.glide.a H;
    public final c I;
    public ig2 J;
    public Object K;
    public List L;
    public ww1 M;
    public ww1 N;
    public Float O;
    public boolean P = true;
    public boolean Q;
    public boolean R;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[po1.values().length];
            b = iArr;
            try {
                iArr[po1.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[po1.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[po1.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[po1.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public ww1(com.bumptech.glide.a aVar, bx1 bx1Var, Class cls, Context context) {
        this.H = aVar;
        this.F = bx1Var;
        this.G = cls;
        this.E = context;
        this.J = bx1Var.r(cls);
        this.I = aVar.i();
        m0(bx1Var.p());
        a(bx1Var.q());
    }

    public ww1 f0(ax1 ax1Var) {
        if (A()) {
            return clone().f0(ax1Var);
        }
        if (ax1Var != null) {
            if (this.L == null) {
                this.L = new ArrayList();
            }
            this.L.add(ax1Var);
        }
        return (ww1) U();
    }

    @Override // defpackage.xc
    /* renamed from: g0, reason: merged with bridge method [inline-methods] */
    public ww1 a(xc xcVar) {
        qn1.d(xcVar);
        return (ww1) super.a(xcVar);
    }

    public final vw1 h0(rb2 rb2Var, ax1 ax1Var, xc xcVar, Executor executor) {
        return i0(new Object(), rb2Var, ax1Var, null, this.J, xcVar.s(), xcVar.p(), xcVar.o(), xcVar, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final vw1 i0(Object obj, rb2 rb2Var, ax1 ax1Var, xw1 xw1Var, ig2 ig2Var, po1 po1Var, int i, int i2, xc xcVar, Executor executor) {
        xw1 xw1Var2;
        xw1 q90Var;
        if (this.N != null) {
            q90Var = new q90(obj, xw1Var);
            xw1Var2 = q90Var;
        } else {
            xw1Var2 = null;
            q90Var = xw1Var;
        }
        vw1 vw1VarJ0 = j0(obj, rb2Var, ax1Var, q90Var, ig2Var, po1Var, i, i2, xcVar, executor);
        if (xw1Var2 == null) {
            return vw1VarJ0;
        }
        int iP = this.N.p();
        int iO = this.N.o();
        if (ck2.u(i, i2) && !this.N.J()) {
            iP = xcVar.p();
            iO = xcVar.o();
        }
        ww1 ww1Var = this.N;
        q90 q90Var2 = xw1Var2;
        q90Var2.p(vw1VarJ0, ww1Var.i0(obj, rb2Var, ax1Var, q90Var2, ww1Var.J, ww1Var.s(), iP, iO, this.N, executor));
        return q90Var2;
    }

    public final vw1 j0(Object obj, rb2 rb2Var, ax1 ax1Var, xw1 xw1Var, ig2 ig2Var, po1 po1Var, int i, int i2, xc xcVar, Executor executor) {
        ww1 ww1Var = this.M;
        if (ww1Var == null) {
            if (this.O == null) {
                return w0(obj, rb2Var, ax1Var, xcVar, xw1Var, ig2Var, po1Var, i, i2, executor);
            }
            ee2 ee2Var = new ee2(obj, xw1Var);
            ee2Var.o(w0(obj, rb2Var, ax1Var, xcVar, ee2Var, ig2Var, po1Var, i, i2, executor), w0(obj, rb2Var, ax1Var, xcVar.clone().X(this.O.floatValue()), ee2Var, ig2Var, l0(po1Var), i, i2, executor));
            return ee2Var;
        }
        if (this.R) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        ig2 ig2Var2 = ww1Var.P ? ig2Var : ww1Var.J;
        po1 po1VarS = ww1Var.C() ? this.M.s() : l0(po1Var);
        int iP = this.M.p();
        int iO = this.M.o();
        if (ck2.u(i, i2) && !this.M.J()) {
            iP = xcVar.p();
            iO = xcVar.o();
        }
        ee2 ee2Var2 = new ee2(obj, xw1Var);
        vw1 vw1VarW0 = w0(obj, rb2Var, ax1Var, xcVar, ee2Var2, ig2Var, po1Var, i, i2, executor);
        this.R = true;
        ww1 ww1Var2 = this.M;
        vw1 vw1VarI0 = ww1Var2.i0(obj, rb2Var, ax1Var, ee2Var2, ig2Var2, po1VarS, iP, iO, ww1Var2, executor);
        this.R = false;
        ee2Var2.o(vw1VarW0, vw1VarI0);
        return ee2Var2;
    }

    @Override // defpackage.xc
    /* renamed from: k0, reason: merged with bridge method [inline-methods] */
    public ww1 clone() {
        ww1 ww1Var = (ww1) super.clone();
        ww1Var.J = ww1Var.J.clone();
        if (ww1Var.L != null) {
            ww1Var.L = new ArrayList(ww1Var.L);
        }
        ww1 ww1Var2 = ww1Var.M;
        if (ww1Var2 != null) {
            ww1Var.M = ww1Var2.clone();
        }
        ww1 ww1Var3 = ww1Var.N;
        if (ww1Var3 != null) {
            ww1Var.N = ww1Var3.clone();
        }
        return ww1Var;
    }

    public final po1 l0(po1 po1Var) {
        int i = a.b[po1Var.ordinal()];
        if (i == 1) {
            return po1.NORMAL;
        }
        if (i == 2) {
            return po1.HIGH;
        }
        if (i == 3 || i == 4) {
            return po1.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + s());
    }

    public final void m0(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f0((ax1) it.next());
        }
    }

    public rb2 n0(rb2 rb2Var) {
        return p0(rb2Var, null, ka0.b());
    }

    public final rb2 o0(rb2 rb2Var, ax1 ax1Var, xc xcVar, Executor executor) {
        qn1.d(rb2Var);
        if (!this.Q) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        vw1 vw1VarH0 = h0(rb2Var, ax1Var, xcVar, executor);
        vw1 vw1VarK = rb2Var.k();
        if (vw1VarH0.d(vw1VarK) && !r0(xcVar, vw1VarK)) {
            if (!((vw1) qn1.d(vw1VarK)).isRunning()) {
                vw1VarK.j();
            }
            return rb2Var;
        }
        this.F.n(rb2Var);
        rb2Var.e(vw1VarH0);
        this.F.z(rb2Var, vw1VarH0);
        return rb2Var;
    }

    public rb2 p0(rb2 rb2Var, ax1 ax1Var, Executor executor) {
        return o0(rb2Var, ax1Var, this, executor);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.zm2 q0(android.widget.ImageView r4) {
        /*
            r3 = this;
            defpackage.ck2.b()
            defpackage.qn1.d(r4)
            boolean r0 = r3.I()
            if (r0 != 0) goto L4c
            boolean r0 = r3.G()
            if (r0 == 0) goto L4c
            android.widget.ImageView$ScaleType r0 = r4.getScaleType()
            if (r0 == 0) goto L4c
            int[] r0 = ww1.a.a
            android.widget.ImageView$ScaleType r1 = r4.getScaleType()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L43;
                case 2: goto L3a;
                case 3: goto L31;
                case 4: goto L31;
                case 5: goto L31;
                case 6: goto L28;
                default: goto L27;
            }
        L27:
            goto L4c
        L28:
            xc r0 = r3.clone()
            xc r0 = r0.M()
            goto L4d
        L31:
            xc r0 = r3.clone()
            xc r0 = r0.N()
            goto L4d
        L3a:
            xc r0 = r3.clone()
            xc r0 = r0.M()
            goto L4d
        L43:
            xc r0 = r3.clone()
            xc r0 = r0.L()
            goto L4d
        L4c:
            r0 = r3
        L4d:
            com.bumptech.glide.c r1 = r3.I
            java.lang.Class r2 = r3.G
            zm2 r4 = r1.a(r4, r2)
            r1 = 0
            java.util.concurrent.Executor r2 = defpackage.ka0.b()
            rb2 r4 = r3.o0(r4, r1, r0, r2)
            zm2 r4 = (defpackage.zm2) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ww1.q0(android.widget.ImageView):zm2");
    }

    public final boolean r0(xc xcVar, vw1 vw1Var) {
        return !xcVar.B() && vw1Var.k();
    }

    public ww1 s0(Integer num) {
        return v0(num).a(gx1.h0(o4.c(this.E)));
    }

    public ww1 t0(Object obj) {
        return v0(obj);
    }

    public ww1 u0(String str) {
        return v0(str);
    }

    public final ww1 v0(Object obj) {
        if (A()) {
            return clone().v0(obj);
        }
        this.K = obj;
        this.Q = true;
        return (ww1) U();
    }

    public final vw1 w0(Object obj, rb2 rb2Var, ax1 ax1Var, xc xcVar, xw1 xw1Var, ig2 ig2Var, po1 po1Var, int i, int i2, Executor executor) {
        Context context = this.E;
        c cVar = this.I;
        return s42.z(context, cVar, obj, this.K, this.G, xcVar, i, i2, po1Var, rb2Var, ax1Var, this.L, xw1Var, cVar.f(), ig2Var.b(), executor);
    }

    public pi0 x0(int i, int i2) {
        zw1 zw1Var = new zw1(i, i2);
        return (pi0) p0(zw1Var, zw1Var, ka0.a());
    }
}
