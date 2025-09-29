package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.facebook.imageutils.JfifUtil;
import defpackage.mc;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class yc implements mc.b, yz0, w60 {
    public final x51 e;
    public final oc f;
    public final float[] h;
    public final Paint i;
    public final mc j;
    public final mc k;
    public final List l;
    public final mc m;
    public mc n;
    public mc o;
    public float p;
    public b70 q;
    public final PathMeasure a = new PathMeasure();
    public final Path b = new Path();
    public final Path c = new Path();
    public final RectF d = new RectF();
    public final List g = new ArrayList();

    public static final class b {
        public final List a;
        public final sg2 b;

        public b(sg2 sg2Var) {
            this.a = new ArrayList();
            this.b = sg2Var;
        }
    }

    public yc(x51 x51Var, oc ocVar, Paint.Cap cap, Paint.Join join, float f, v4 v4Var, t4 t4Var, List list, t4 t4Var2) {
        q01 q01Var = new q01(1);
        this.i = q01Var;
        this.p = 0.0f;
        this.e = x51Var;
        this.f = ocVar;
        q01Var.setStyle(Paint.Style.STROKE);
        q01Var.setStrokeCap(cap);
        q01Var.setStrokeJoin(join);
        q01Var.setStrokeMiter(f);
        this.k = v4Var.a();
        this.j = t4Var.a();
        if (t4Var2 == null) {
            this.m = null;
        } else {
            this.m = t4Var2.a();
        }
        this.l = new ArrayList(list.size());
        this.h = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.l.add(((t4) list.get(i)).a());
        }
        ocVar.j(this.k);
        ocVar.j(this.j);
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            ocVar.j((mc) this.l.get(i2));
        }
        mc mcVar = this.m;
        if (mcVar != null) {
            ocVar.j(mcVar);
        }
        this.k.a(this);
        this.j.a(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            ((mc) this.l.get(i3)).a(this);
        }
        mc mcVar2 = this.m;
        if (mcVar2 != null) {
            mcVar2.a(this);
        }
        if (ocVar.w() != null) {
            mc mcVarA = ocVar.w().a().a();
            this.o = mcVarA;
            mcVarA.a(this);
            ocVar.j(this.o);
        }
        if (ocVar.y() != null) {
            this.q = new b70(this, ocVar, ocVar.y());
        }
    }

    @Override // mc.b
    public void a() {
        this.e.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    @Override // defpackage.fw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(java.util.List r8, java.util.List r9) {
        /*
            r7 = this;
            int r0 = r8.size()
            int r0 = r0 + (-1)
            r1 = 0
            r2 = r1
        L8:
            if (r0 < 0) goto L22
            java.lang.Object r3 = r8.get(r0)
            fw r3 = (defpackage.fw) r3
            boolean r4 = r3 instanceof defpackage.sg2
            if (r4 == 0) goto L1f
            sg2 r3 = (defpackage.sg2) r3
            o32$a r4 = r3.k()
            o32$a r5 = o32.a.INDIVIDUALLY
            if (r4 != r5) goto L1f
            r2 = r3
        L1f:
            int r0 = r0 + (-1)
            goto L8
        L22:
            if (r2 == 0) goto L27
            r2.f(r7)
        L27:
            int r8 = r9.size()
            int r8 = r8 + (-1)
            r0 = r1
        L2e:
            if (r8 < 0) goto L6c
            java.lang.Object r3 = r9.get(r8)
            fw r3 = (defpackage.fw) r3
            boolean r4 = r3 instanceof defpackage.sg2
            if (r4 == 0) goto L55
            r4 = r3
            sg2 r4 = (defpackage.sg2) r4
            o32$a r5 = r4.k()
            o32$a r6 = o32.a.INDIVIDUALLY
            if (r5 != r6) goto L55
            if (r0 == 0) goto L4c
            java.util.List r3 = r7.g
            r3.add(r0)
        L4c:
            yc$b r0 = new yc$b
            r0.<init>(r4)
            r4.f(r7)
            goto L69
        L55:
            boolean r4 = r3 instanceof defpackage.bk1
            if (r4 == 0) goto L69
            if (r0 != 0) goto L60
            yc$b r0 = new yc$b
            r0.<init>(r2)
        L60:
            java.util.List r4 = yc.b.a(r0)
            bk1 r3 = (defpackage.bk1) r3
            r4.add(r3)
        L69:
            int r8 = r8 + (-1)
            goto L2e
        L6c:
            if (r0 == 0) goto L73
            java.util.List r8 = r7.g
            r8.add(r0)
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc.c(java.util.List, java.util.List):void");
    }

    @Override // defpackage.w60
    public void e(RectF rectF, Matrix matrix, boolean z) {
        p01.b("StrokeContent#getBounds");
        this.b.reset();
        for (int i = 0; i < this.g.size(); i++) {
            b bVar = (b) this.g.get(i);
            for (int i2 = 0; i2 < bVar.a.size(); i2++) {
                this.b.addPath(((bk1) bVar.a.get(i2)).b(), matrix);
            }
        }
        this.b.computeBounds(this.d, false);
        float fP = ((ue0) this.j).p();
        RectF rectF2 = this.d;
        float f = fP / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        p01.c("StrokeContent#getBounds");
    }

    public final void f(Matrix matrix) {
        p01.b("StrokeContent#applyDashPattern");
        if (this.l.isEmpty()) {
            p01.c("StrokeContent#applyDashPattern");
            return;
        }
        float fG = gk2.g(matrix);
        for (int i = 0; i < this.l.size(); i++) {
            this.h[i] = ((Float) ((mc) this.l.get(i)).h()).floatValue();
            if (i % 2 == 0) {
                float[] fArr = this.h;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                float[] fArr2 = this.h;
                if (fArr2[i] < 0.1f) {
                    fArr2[i] = 0.1f;
                }
            }
            float[] fArr3 = this.h;
            fArr3[i] = fArr3[i] * fG;
        }
        mc mcVar = this.m;
        this.i.setPathEffect(new DashPathEffect(this.h, mcVar == null ? 0.0f : fG * ((Float) mcVar.h()).floatValue()));
        p01.c("StrokeContent#applyDashPattern");
    }

    public void g(Object obj, m61 m61Var) {
        b70 b70Var;
        b70 b70Var2;
        b70 b70Var3;
        b70 b70Var4;
        b70 b70Var5;
        if (obj == f61.d) {
            this.k.n(m61Var);
            return;
        }
        if (obj == f61.s) {
            this.j.n(m61Var);
            return;
        }
        if (obj == f61.K) {
            mc mcVar = this.n;
            if (mcVar != null) {
                this.f.H(mcVar);
            }
            if (m61Var == null) {
                this.n = null;
                return;
            }
            jk2 jk2Var = new jk2(m61Var);
            this.n = jk2Var;
            jk2Var.a(this);
            this.f.j(this.n);
            return;
        }
        if (obj == f61.j) {
            mc mcVar2 = this.o;
            if (mcVar2 != null) {
                mcVar2.n(m61Var);
                return;
            }
            jk2 jk2Var2 = new jk2(m61Var);
            this.o = jk2Var2;
            jk2Var2.a(this);
            this.f.j(this.o);
            return;
        }
        if (obj == f61.e && (b70Var5 = this.q) != null) {
            b70Var5.c(m61Var);
            return;
        }
        if (obj == f61.G && (b70Var4 = this.q) != null) {
            b70Var4.f(m61Var);
            return;
        }
        if (obj == f61.H && (b70Var3 = this.q) != null) {
            b70Var3.d(m61Var);
            return;
        }
        if (obj == f61.I && (b70Var2 = this.q) != null) {
            b70Var2.e(m61Var);
        } else {
            if (obj != f61.J || (b70Var = this.q) == null) {
                return;
            }
            b70Var.g(m61Var);
        }
    }

    @Override // defpackage.xz0
    public void h(wz0 wz0Var, int i, List list, wz0 wz0Var2) {
        nb1.k(wz0Var, i, list, wz0Var2, this);
    }

    public void i(Canvas canvas, Matrix matrix, int i) {
        p01.b("StrokeContent#draw");
        if (gk2.h(matrix)) {
            p01.c("StrokeContent#draw");
            return;
        }
        this.i.setAlpha(nb1.c((int) ((((i / 255.0f) * ((nt0) this.k).p()) / 100.0f) * 255.0f), 0, JfifUtil.MARKER_FIRST_BYTE));
        this.i.setStrokeWidth(((ue0) this.j).p() * gk2.g(matrix));
        if (this.i.getStrokeWidth() <= 0.0f) {
            p01.c("StrokeContent#draw");
            return;
        }
        f(matrix);
        mc mcVar = this.n;
        if (mcVar != null) {
            this.i.setColorFilter((ColorFilter) mcVar.h());
        }
        mc mcVar2 = this.o;
        if (mcVar2 != null) {
            float fFloatValue = ((Float) mcVar2.h()).floatValue();
            if (fFloatValue == 0.0f) {
                this.i.setMaskFilter(null);
            } else if (fFloatValue != this.p) {
                this.i.setMaskFilter(this.f.x(fFloatValue));
            }
            this.p = fFloatValue;
        }
        b70 b70Var = this.q;
        if (b70Var != null) {
            b70Var.b(this.i);
        }
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            b bVar = (b) this.g.get(i2);
            if (bVar.b != null) {
                j(canvas, bVar, matrix);
            } else {
                p01.b("StrokeContent#buildPath");
                this.b.reset();
                for (int size = bVar.a.size() - 1; size >= 0; size--) {
                    this.b.addPath(((bk1) bVar.a.get(size)).b(), matrix);
                }
                p01.c("StrokeContent#buildPath");
                p01.b("StrokeContent#drawPath");
                canvas.drawPath(this.b, this.i);
                p01.c("StrokeContent#drawPath");
            }
        }
        p01.c("StrokeContent#draw");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(android.graphics.Canvas r17, yc.b r18, android.graphics.Matrix r19) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc.j(android.graphics.Canvas, yc$b, android.graphics.Matrix):void");
    }
}
