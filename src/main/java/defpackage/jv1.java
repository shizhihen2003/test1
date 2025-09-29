package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import defpackage.mc;
import java.util.List;

/* loaded from: classes.dex */
public class jv1 implements mc.b, yz0, bk1 {
    public final String c;
    public final boolean d;
    public final x51 e;
    public final mc f;
    public final mc g;
    public final mc h;
    public boolean k;
    public final Path a = new Path();
    public final RectF b = new RectF();
    public final gv i = new gv();
    public mc j = null;

    public jv1(x51 x51Var, oc ocVar, kv1 kv1Var) {
        this.c = kv1Var.c();
        this.d = kv1Var.f();
        this.e = x51Var;
        mc mcVarA = kv1Var.d().a();
        this.f = mcVarA;
        mc mcVarA2 = kv1Var.e().a();
        this.g = mcVarA2;
        mc mcVarA3 = kv1Var.b().a();
        this.h = mcVarA3;
        ocVar.j(mcVarA);
        ocVar.j(mcVarA2);
        ocVar.j(mcVarA3);
        mcVarA.a(this);
        mcVarA2.a(this);
        mcVarA3.a(this);
    }

    private void f() {
        this.k = false;
        this.e.invalidateSelf();
    }

    @Override // mc.b
    public void a() {
        f();
    }

    @Override // defpackage.bk1
    public Path b() {
        mc mcVar;
        if (this.k) {
            return this.a;
        }
        this.a.reset();
        if (this.d) {
            this.k = true;
            return this.a;
        }
        PointF pointF = (PointF) this.g.h();
        float f = pointF.x / 2.0f;
        float f2 = pointF.y / 2.0f;
        mc mcVar2 = this.h;
        float fP = mcVar2 == null ? 0.0f : ((ue0) mcVar2).p();
        if (fP == 0.0f && (mcVar = this.j) != null) {
            fP = Math.min(((Float) mcVar.h()).floatValue(), Math.min(f, f2));
        }
        float fMin = Math.min(f, f2);
        if (fP > fMin) {
            fP = fMin;
        }
        PointF pointF2 = (PointF) this.f.h();
        this.a.moveTo(pointF2.x + f, (pointF2.y - f2) + fP);
        this.a.lineTo(pointF2.x + f, (pointF2.y + f2) - fP);
        if (fP > 0.0f) {
            RectF rectF = this.b;
            float f3 = pointF2.x;
            float f4 = fP * 2.0f;
            float f5 = pointF2.y;
            rectF.set((f3 + f) - f4, (f5 + f2) - f4, f3 + f, f5 + f2);
            this.a.arcTo(this.b, 0.0f, 90.0f, false);
        }
        this.a.lineTo((pointF2.x - f) + fP, pointF2.y + f2);
        if (fP > 0.0f) {
            RectF rectF2 = this.b;
            float f6 = pointF2.x;
            float f7 = pointF2.y;
            float f8 = fP * 2.0f;
            rectF2.set(f6 - f, (f7 + f2) - f8, (f6 - f) + f8, f7 + f2);
            this.a.arcTo(this.b, 90.0f, 90.0f, false);
        }
        this.a.lineTo(pointF2.x - f, (pointF2.y - f2) + fP);
        if (fP > 0.0f) {
            RectF rectF3 = this.b;
            float f9 = pointF2.x;
            float f10 = pointF2.y;
            float f11 = fP * 2.0f;
            rectF3.set(f9 - f, f10 - f2, (f9 - f) + f11, (f10 - f2) + f11);
            this.a.arcTo(this.b, 180.0f, 90.0f, false);
        }
        this.a.lineTo((pointF2.x + f) - fP, pointF2.y - f2);
        if (fP > 0.0f) {
            RectF rectF4 = this.b;
            float f12 = pointF2.x;
            float f13 = fP * 2.0f;
            float f14 = pointF2.y;
            rectF4.set((f12 + f) - f13, f14 - f2, f12 + f, (f14 - f2) + f13);
            this.a.arcTo(this.b, 270.0f, 90.0f, false);
        }
        this.a.close();
        this.i.b(this.a);
        this.k = true;
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    @Override // defpackage.fw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(java.util.List r5, java.util.List r6) {
        /*
            r4 = this;
            r6 = 0
        L1:
            int r0 = r5.size()
            if (r6 >= r0) goto L34
            java.lang.Object r0 = r5.get(r6)
            fw r0 = (defpackage.fw) r0
            boolean r1 = r0 instanceof defpackage.sg2
            if (r1 == 0) goto L25
            r1 = r0
            sg2 r1 = (defpackage.sg2) r1
            o32$a r2 = r1.k()
            o32$a r3 = o32.a.SIMULTANEOUSLY
            if (r2 != r3) goto L25
            gv r0 = r4.i
            r0.a(r1)
            r1.f(r4)
            goto L31
        L25:
            boolean r1 = r0 instanceof defpackage.az1
            if (r1 == 0) goto L31
            az1 r0 = (defpackage.az1) r0
            mc r0 = r0.h()
            r4.j = r0
        L31:
            int r6 = r6 + 1
            goto L1
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv1.c(java.util.List, java.util.List):void");
    }

    @Override // defpackage.xz0
    public void g(Object obj, m61 m61Var) {
        if (obj == f61.l) {
            this.g.n(m61Var);
        } else if (obj == f61.n) {
            this.f.n(m61Var);
        } else if (obj == f61.m) {
            this.h.n(m61Var);
        }
    }

    @Override // defpackage.fw
    public String getName() {
        return this.c;
    }

    @Override // defpackage.xz0
    public void h(wz0 wz0Var, int i, List list, wz0 wz0Var2) {
        nb1.k(wz0Var, i, list, wz0Var2, this);
    }
}
