package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import com.facebook.imageutils.JfifUtil;
import defpackage.f91;
import defpackage.mc;
import defpackage.v01;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class oc implements w60, mc.b, xz0 {
    public Paint A;
    public float B;
    public BlurMaskFilter C;
    public final Path a = new Path();
    public final Matrix b = new Matrix();
    public final Matrix c = new Matrix();
    public final Paint d = new q01(1);
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final RectF i;
    public final RectF j;
    public final RectF k;
    public final RectF l;
    public final RectF m;
    public final String n;
    public final Matrix o;
    public final x51 p;
    public final v01 q;
    public g91 r;
    public ue0 s;
    public oc t;
    public oc u;
    public List v;
    public final List w;
    public final yf2 x;
    public boolean y;
    public boolean z;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[f91.a.values().length];
            b = iArr;
            try {
                iArr[f91.a.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[f91.a.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[f91.a.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[f91.a.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[v01.a.values().length];
            a = iArr2;
            try {
                iArr2[v01.a.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[v01.a.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[v01.a.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[v01.a.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[v01.a.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[v01.a.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[v01.a.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public oc(x51 x51Var, v01 v01Var) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.e = new q01(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f = new q01(1, mode2);
        q01 q01Var = new q01(1);
        this.g = q01Var;
        this.h = new q01(PorterDuff.Mode.CLEAR);
        this.i = new RectF();
        this.j = new RectF();
        this.k = new RectF();
        this.l = new RectF();
        this.m = new RectF();
        this.o = new Matrix();
        this.w = new ArrayList();
        this.y = true;
        this.B = 0.0f;
        this.p = x51Var;
        this.q = v01Var;
        this.n = v01Var.i() + "#draw";
        if (v01Var.h() == v01.b.INVERT) {
            q01Var.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            q01Var.setXfermode(new PorterDuffXfermode(mode));
        }
        yf2 yf2VarB = v01Var.w().b();
        this.x = yf2VarB;
        yf2VarB.b(this);
        if (v01Var.g() != null && !v01Var.g().isEmpty()) {
            g91 g91Var = new g91(v01Var.g());
            this.r = g91Var;
            Iterator it = g91Var.a().iterator();
            while (it.hasNext()) {
                ((mc) it.next()).a(this);
            }
            for (mc mcVar : this.r.c()) {
                j(mcVar);
                mcVar.a(this);
            }
        }
        O();
    }

    public static oc v(ev evVar, v01 v01Var, x51 x51Var, w41 w41Var) {
        switch (a.a[v01Var.f().ordinal()]) {
            case 1:
                return new i32(x51Var, v01Var, evVar, w41Var);
            case 2:
                return new ev(x51Var, v01Var, w41Var.o(v01Var.m()), w41Var);
            case 3:
                return new l52(x51Var, v01Var);
            case 4:
                return new eq0(x51Var, v01Var);
            case 5:
                return new qf1(x51Var, v01Var);
            case 6:
                return new ad2(x51Var, v01Var);
            default:
                z31.c("Unknown layer type " + v01Var.f());
                return null;
        }
    }

    public boolean A() {
        g91 g91Var = this.r;
        return (g91Var == null || g91Var.a().isEmpty()) ? false : true;
    }

    public boolean B() {
        return this.t != null;
    }

    public final void C(RectF rectF, Matrix matrix) {
        this.k.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (A()) {
            int size = this.r.b().size();
            for (int i = 0; i < size; i++) {
                f91 f91Var = (f91) this.r.b().get(i);
                Path path = (Path) ((mc) this.r.a().get(i)).h();
                if (path != null) {
                    this.a.set(path);
                    this.a.transform(matrix);
                    int i2 = a.b[f91Var.a().ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        return;
                    }
                    if ((i2 == 3 || i2 == 4) && f91Var.d()) {
                        return;
                    }
                    this.a.computeBounds(this.m, false);
                    if (i == 0) {
                        this.k.set(this.m);
                    } else {
                        RectF rectF2 = this.k;
                        rectF2.set(Math.min(rectF2.left, this.m.left), Math.min(this.k.top, this.m.top), Math.max(this.k.right, this.m.right), Math.max(this.k.bottom, this.m.bottom));
                    }
                }
            }
            if (rectF.intersect(this.k)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public final void D(RectF rectF, Matrix matrix) {
        if (B() && this.q.h() != v01.b.INVERT) {
            this.l.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.t.e(this.l, matrix, true);
            if (rectF.intersect(this.l)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public final void E() {
        this.p.invalidateSelf();
    }

    public final /* synthetic */ void F() {
        N(this.s.p() == 1.0f);
    }

    public final void G(float f) {
        this.p.G().n().a(this.q.i(), f);
    }

    public void H(mc mcVar) {
        this.w.remove(mcVar);
    }

    public void I(wz0 wz0Var, int i, List list, wz0 wz0Var2) {
    }

    public void J(oc ocVar) {
        this.t = ocVar;
    }

    public void K(boolean z) {
        if (z && this.A == null) {
            this.A = new q01();
        }
        this.z = z;
    }

    public void L(oc ocVar) {
        this.u = ocVar;
    }

    public void M(float f) {
        p01.b("BaseLayer#setProgress");
        p01.b("BaseLayer#setProgress.transform");
        this.x.j(f);
        p01.c("BaseLayer#setProgress.transform");
        if (this.r != null) {
            p01.b("BaseLayer#setProgress.mask");
            for (int i = 0; i < this.r.a().size(); i++) {
                ((mc) this.r.a().get(i)).m(f);
            }
            p01.c("BaseLayer#setProgress.mask");
        }
        if (this.s != null) {
            p01.b("BaseLayer#setProgress.inout");
            this.s.m(f);
            p01.c("BaseLayer#setProgress.inout");
        }
        if (this.t != null) {
            p01.b("BaseLayer#setProgress.matte");
            this.t.M(f);
            p01.c("BaseLayer#setProgress.matte");
        }
        p01.b("BaseLayer#setProgress.animations." + this.w.size());
        for (int i2 = 0; i2 < this.w.size(); i2++) {
            ((mc) this.w.get(i2)).m(f);
        }
        p01.c("BaseLayer#setProgress.animations." + this.w.size());
        p01.c("BaseLayer#setProgress");
    }

    public final void N(boolean z) {
        if (z != this.y) {
            this.y = z;
            E();
        }
    }

    public final void O() {
        if (this.q.e().isEmpty()) {
            N(true);
            return;
        }
        ue0 ue0Var = new ue0(this.q.e());
        this.s = ue0Var;
        ue0Var.l();
        this.s.a(new mc.b() { // from class: nc
            @Override // mc.b
            public final void a() {
                this.a.F();
            }
        });
        N(((Float) this.s.h()).floatValue() == 1.0f);
        j(this.s);
    }

    @Override // mc.b
    public void a() {
        E();
    }

    @Override // defpackage.fw
    public void c(List list, List list2) {
    }

    @Override // defpackage.w60
    public void e(RectF rectF, Matrix matrix, boolean z) {
        this.i.set(0.0f, 0.0f, 0.0f, 0.0f);
        s();
        this.o.set(matrix);
        if (z) {
            List list = this.v;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.o.preConcat(((oc) this.v.get(size)).x.f());
                }
            } else {
                oc ocVar = this.u;
                if (ocVar != null) {
                    this.o.preConcat(ocVar.x.f());
                }
            }
        }
        this.o.preConcat(this.x.f());
    }

    public void g(Object obj, m61 m61Var) {
        this.x.c(obj, m61Var);
    }

    @Override // defpackage.fw
    public String getName() {
        return this.q.i();
    }

    @Override // defpackage.xz0
    public void h(wz0 wz0Var, int i, List list, wz0 wz0Var2) {
        oc ocVar = this.t;
        if (ocVar != null) {
            wz0 wz0VarA = wz0Var2.a(ocVar.getName());
            if (wz0Var.c(this.t.getName(), i)) {
                list.add(wz0VarA.i(this.t));
            }
            if (wz0Var.h(getName(), i)) {
                this.t.I(wz0Var, wz0Var.e(this.t.getName(), i) + i, list, wz0VarA);
            }
        }
        if (wz0Var.g(getName(), i)) {
            if (!"__container".equals(getName())) {
                wz0Var2 = wz0Var2.a(getName());
                if (wz0Var.c(getName(), i)) {
                    list.add(wz0Var2.i(this));
                }
            }
            if (wz0Var.h(getName(), i)) {
                I(wz0Var, i + wz0Var.e(getName(), i), list, wz0Var2);
            }
        }
    }

    @Override // defpackage.w60
    public void i(Canvas canvas, Matrix matrix, int i) {
        Paint paint;
        Integer num;
        p01.b(this.n);
        if (!this.y || this.q.x()) {
            p01.c(this.n);
            return;
        }
        s();
        p01.b("Layer#parentMatrix");
        this.b.reset();
        this.b.set(matrix);
        for (int size = this.v.size() - 1; size >= 0; size--) {
            this.b.preConcat(((oc) this.v.get(size)).x.f());
        }
        p01.c("Layer#parentMatrix");
        mc mcVarH = this.x.h();
        int iIntValue = (int) ((((i / 255.0f) * ((mcVarH == null || (num = (Integer) mcVarH.h()) == null) ? 100 : num.intValue())) / 100.0f) * 255.0f);
        if (!B() && !A()) {
            this.b.preConcat(this.x.f());
            p01.b("Layer#drawLayer");
            u(canvas, this.b, iIntValue);
            p01.c("Layer#drawLayer");
            G(p01.c(this.n));
            return;
        }
        p01.b("Layer#computeBounds");
        e(this.i, this.b, false);
        D(this.i, matrix);
        this.b.preConcat(this.x.f());
        C(this.i, this.b);
        this.j.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        canvas.getMatrix(this.c);
        if (!this.c.isIdentity()) {
            Matrix matrix2 = this.c;
            matrix2.invert(matrix2);
            this.c.mapRect(this.j);
        }
        if (!this.i.intersect(this.j)) {
            this.i.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        p01.c("Layer#computeBounds");
        if (this.i.width() >= 1.0f && this.i.height() >= 1.0f) {
            p01.b("Layer#saveLayer");
            this.d.setAlpha(JfifUtil.MARKER_FIRST_BYTE);
            gk2.m(canvas, this.i, this.d);
            p01.c("Layer#saveLayer");
            t(canvas);
            p01.b("Layer#drawLayer");
            u(canvas, this.b, iIntValue);
            p01.c("Layer#drawLayer");
            if (A()) {
                p(canvas, this.b);
            }
            if (B()) {
                p01.b("Layer#drawMatte");
                p01.b("Layer#saveLayer");
                gk2.n(canvas, this.i, this.g, 19);
                p01.c("Layer#saveLayer");
                t(canvas);
                this.t.i(canvas, matrix, iIntValue);
                p01.b("Layer#restoreLayer");
                canvas.restore();
                p01.c("Layer#restoreLayer");
                p01.c("Layer#drawMatte");
            }
            p01.b("Layer#restoreLayer");
            canvas.restore();
            p01.c("Layer#restoreLayer");
        }
        if (this.z && (paint = this.A) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.A.setColor(-251901);
            this.A.setStrokeWidth(4.0f);
            canvas.drawRect(this.i, this.A);
            this.A.setStyle(Paint.Style.FILL);
            this.A.setColor(1357638635);
            canvas.drawRect(this.i, this.A);
        }
        G(p01.c(this.n));
    }

    public void j(mc mcVar) {
        if (mcVar == null) {
            return;
        }
        this.w.add(mcVar);
    }

    public final void k(Canvas canvas, Matrix matrix, mc mcVar, mc mcVar2) {
        this.a.set((Path) mcVar.h());
        this.a.transform(matrix);
        this.d.setAlpha((int) (((Integer) mcVar2.h()).intValue() * 2.55f));
        canvas.drawPath(this.a, this.d);
    }

    public final void l(Canvas canvas, Matrix matrix, mc mcVar, mc mcVar2) {
        gk2.m(canvas, this.i, this.e);
        this.a.set((Path) mcVar.h());
        this.a.transform(matrix);
        this.d.setAlpha((int) (((Integer) mcVar2.h()).intValue() * 2.55f));
        canvas.drawPath(this.a, this.d);
        canvas.restore();
    }

    public final void m(Canvas canvas, Matrix matrix, mc mcVar, mc mcVar2) {
        gk2.m(canvas, this.i, this.d);
        canvas.drawRect(this.i, this.d);
        this.a.set((Path) mcVar.h());
        this.a.transform(matrix);
        this.d.setAlpha((int) (((Integer) mcVar2.h()).intValue() * 2.55f));
        canvas.drawPath(this.a, this.f);
        canvas.restore();
    }

    public final void n(Canvas canvas, Matrix matrix, mc mcVar, mc mcVar2) {
        gk2.m(canvas, this.i, this.e);
        canvas.drawRect(this.i, this.d);
        this.f.setAlpha((int) (((Integer) mcVar2.h()).intValue() * 2.55f));
        this.a.set((Path) mcVar.h());
        this.a.transform(matrix);
        canvas.drawPath(this.a, this.f);
        canvas.restore();
    }

    public final void o(Canvas canvas, Matrix matrix, mc mcVar, mc mcVar2) {
        gk2.m(canvas, this.i, this.f);
        canvas.drawRect(this.i, this.d);
        this.f.setAlpha((int) (((Integer) mcVar2.h()).intValue() * 2.55f));
        this.a.set((Path) mcVar.h());
        this.a.transform(matrix);
        canvas.drawPath(this.a, this.f);
        canvas.restore();
    }

    public final void p(Canvas canvas, Matrix matrix) {
        p01.b("Layer#saveLayer");
        gk2.n(canvas, this.i, this.e, 19);
        if (Build.VERSION.SDK_INT < 28) {
            t(canvas);
        }
        p01.c("Layer#saveLayer");
        for (int i = 0; i < this.r.b().size(); i++) {
            f91 f91Var = (f91) this.r.b().get(i);
            mc mcVar = (mc) this.r.a().get(i);
            mc mcVar2 = (mc) this.r.c().get(i);
            int i2 = a.b[f91Var.a().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    if (i == 0) {
                        this.d.setColor(-16777216);
                        this.d.setAlpha(JfifUtil.MARKER_FIRST_BYTE);
                        canvas.drawRect(this.i, this.d);
                    }
                    if (f91Var.d()) {
                        o(canvas, matrix, mcVar, mcVar2);
                    } else {
                        q(canvas, matrix, mcVar);
                    }
                } else if (i2 != 3) {
                    if (i2 == 4) {
                        if (f91Var.d()) {
                            m(canvas, matrix, mcVar, mcVar2);
                        } else {
                            k(canvas, matrix, mcVar, mcVar2);
                        }
                    }
                } else if (f91Var.d()) {
                    n(canvas, matrix, mcVar, mcVar2);
                } else {
                    l(canvas, matrix, mcVar, mcVar2);
                }
            } else if (r()) {
                this.d.setAlpha(JfifUtil.MARKER_FIRST_BYTE);
                canvas.drawRect(this.i, this.d);
            }
        }
        p01.b("Layer#restoreLayer");
        canvas.restore();
        p01.c("Layer#restoreLayer");
    }

    public final void q(Canvas canvas, Matrix matrix, mc mcVar) {
        this.a.set((Path) mcVar.h());
        this.a.transform(matrix);
        canvas.drawPath(this.a, this.f);
    }

    public final boolean r() {
        if (this.r.a().isEmpty()) {
            return false;
        }
        for (int i = 0; i < this.r.b().size(); i++) {
            if (((f91) this.r.b().get(i)).a() != f91.a.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    public final void s() {
        if (this.v != null) {
            return;
        }
        if (this.u == null) {
            this.v = Collections.emptyList();
            return;
        }
        this.v = new ArrayList();
        for (oc ocVar = this.u; ocVar != null; ocVar = ocVar.u) {
            this.v.add(ocVar);
        }
    }

    public final void t(Canvas canvas) {
        p01.b("Layer#clearLayer");
        RectF rectF = this.i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.h);
        p01.c("Layer#clearLayer");
    }

    public abstract void u(Canvas canvas, Matrix matrix, int i);

    public ef w() {
        return this.q.a();
    }

    public BlurMaskFilter x(float f) {
        if (this.B == f) {
            return this.C;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.C = blurMaskFilter;
        this.B = f;
        return blurMaskFilter;
    }

    public z60 y() {
        return this.q.c();
    }

    public v01 z() {
        return this.q;
    }
}
