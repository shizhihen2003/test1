package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import defpackage.mc;
import defpackage.o32;
import java.util.List;

/* loaded from: classes.dex */
public class x70 implements bk1, mc.b, yz0 {
    public final String b;
    public final x51 c;
    public final mc d;
    public final mc e;
    public final fs f;
    public boolean h;
    public final Path a = new Path();
    public final gv g = new gv();

    public x70(x51 x51Var, oc ocVar, fs fsVar) {
        this.b = fsVar.b();
        this.c = x51Var;
        mc mcVarA = fsVar.d().a();
        this.d = mcVarA;
        mc mcVarA2 = fsVar.c().a();
        this.e = mcVarA2;
        this.f = fsVar;
        ocVar.j(mcVarA);
        ocVar.j(mcVarA2);
        mcVarA.a(this);
        mcVarA2.a(this);
    }

    @Override // mc.b
    public void a() {
        f();
    }

    @Override // defpackage.bk1
    public Path b() {
        if (this.h) {
            return this.a;
        }
        this.a.reset();
        if (this.f.e()) {
            this.h = true;
            return this.a;
        }
        PointF pointF = (PointF) this.d.h();
        float f = pointF.x / 2.0f;
        float f2 = pointF.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = 0.55228f * f2;
        this.a.reset();
        if (this.f.f()) {
            float f5 = -f2;
            this.a.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.a.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            this.a.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            this.a.cubicTo(f10, f2, f, f9, f, 0.0f);
            this.a.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            this.a.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            this.a.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            this.a.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            this.a.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            this.a.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF pointF2 = (PointF) this.e.h();
        this.a.offset(pointF2.x, pointF2.y);
        this.a.close();
        this.g.b(this.a);
        this.h = true;
        return this.a;
    }

    @Override // defpackage.fw
    public void c(List list, List list2) {
        for (int i = 0; i < list.size(); i++) {
            fw fwVar = (fw) list.get(i);
            if (fwVar instanceof sg2) {
                sg2 sg2Var = (sg2) fwVar;
                if (sg2Var.k() == o32.a.SIMULTANEOUSLY) {
                    this.g.a(sg2Var);
                    sg2Var.f(this);
                }
            }
        }
    }

    public final void f() {
        this.h = false;
        this.c.invalidateSelf();
    }

    @Override // defpackage.xz0
    public void g(Object obj, m61 m61Var) {
        if (obj == f61.k) {
            this.d.n(m61Var);
        } else if (obj == f61.n) {
            this.e.n(m61Var);
        }
    }

    @Override // defpackage.fw
    public String getName() {
        return this.b;
    }

    @Override // defpackage.xz0
    public void h(wz0 wz0Var, int i, List list, wz0 wz0Var2) {
        nb1.k(wz0Var, i, list, wz0Var2, this);
    }
}
