package defpackage;

import android.graphics.Matrix;
import android.graphics.PointF;
import defpackage.mc;
import java.util.Collections;

/* loaded from: classes.dex */
public class yf2 {
    public final Matrix a = new Matrix();
    public final Matrix b;
    public final Matrix c;
    public final Matrix d;
    public final float[] e;
    public mc f;
    public mc g;
    public mc h;
    public mc i;
    public mc j;
    public ue0 k;
    public ue0 l;
    public mc m;
    public mc n;

    public yf2(f5 f5Var) {
        this.f = f5Var.c() == null ? null : f5Var.c().a();
        this.g = f5Var.f() == null ? null : f5Var.f().a();
        this.h = f5Var.h() == null ? null : f5Var.h().a();
        this.i = f5Var.g() == null ? null : f5Var.g().a();
        ue0 ue0Var = f5Var.i() == null ? null : (ue0) f5Var.i().a();
        this.k = ue0Var;
        if (ue0Var != null) {
            this.b = new Matrix();
            this.c = new Matrix();
            this.d = new Matrix();
            this.e = new float[9];
        } else {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
        }
        this.l = f5Var.j() == null ? null : (ue0) f5Var.j().a();
        if (f5Var.e() != null) {
            this.j = f5Var.e().a();
        }
        if (f5Var.k() != null) {
            this.m = f5Var.k().a();
        } else {
            this.m = null;
        }
        if (f5Var.d() != null) {
            this.n = f5Var.d().a();
        } else {
            this.n = null;
        }
    }

    public void a(oc ocVar) {
        ocVar.j(this.j);
        ocVar.j(this.m);
        ocVar.j(this.n);
        ocVar.j(this.f);
        ocVar.j(this.g);
        ocVar.j(this.h);
        ocVar.j(this.i);
        ocVar.j(this.k);
        ocVar.j(this.l);
    }

    public void b(mc.b bVar) {
        mc mcVar = this.j;
        if (mcVar != null) {
            mcVar.a(bVar);
        }
        mc mcVar2 = this.m;
        if (mcVar2 != null) {
            mcVar2.a(bVar);
        }
        mc mcVar3 = this.n;
        if (mcVar3 != null) {
            mcVar3.a(bVar);
        }
        mc mcVar4 = this.f;
        if (mcVar4 != null) {
            mcVar4.a(bVar);
        }
        mc mcVar5 = this.g;
        if (mcVar5 != null) {
            mcVar5.a(bVar);
        }
        mc mcVar6 = this.h;
        if (mcVar6 != null) {
            mcVar6.a(bVar);
        }
        mc mcVar7 = this.i;
        if (mcVar7 != null) {
            mcVar7.a(bVar);
        }
        ue0 ue0Var = this.k;
        if (ue0Var != null) {
            ue0Var.a(bVar);
        }
        ue0 ue0Var2 = this.l;
        if (ue0Var2 != null) {
            ue0Var2.a(bVar);
        }
    }

    public boolean c(Object obj, m61 m61Var) {
        if (obj == f61.f) {
            mc mcVar = this.f;
            if (mcVar == null) {
                this.f = new jk2(m61Var, new PointF());
                return true;
            }
            mcVar.n(m61Var);
            return true;
        }
        if (obj == f61.g) {
            mc mcVar2 = this.g;
            if (mcVar2 == null) {
                this.g = new jk2(m61Var, new PointF());
                return true;
            }
            mcVar2.n(m61Var);
            return true;
        }
        if (obj == f61.h) {
            mc mcVar3 = this.g;
            if (mcVar3 instanceof b62) {
                ((b62) mcVar3).r(m61Var);
                return true;
            }
        }
        if (obj == f61.i) {
            mc mcVar4 = this.g;
            if (mcVar4 instanceof b62) {
                ((b62) mcVar4).s(m61Var);
                return true;
            }
        }
        if (obj == f61.o) {
            mc mcVar5 = this.h;
            if (mcVar5 == null) {
                this.h = new jk2(m61Var, new yz1());
                return true;
            }
            mcVar5.n(m61Var);
            return true;
        }
        if (obj == f61.p) {
            mc mcVar6 = this.i;
            if (mcVar6 == null) {
                this.i = new jk2(m61Var, Float.valueOf(0.0f));
                return true;
            }
            mcVar6.n(m61Var);
            return true;
        }
        if (obj == f61.c) {
            mc mcVar7 = this.j;
            if (mcVar7 == null) {
                this.j = new jk2(m61Var, 100);
                return true;
            }
            mcVar7.n(m61Var);
            return true;
        }
        if (obj == f61.C) {
            mc mcVar8 = this.m;
            if (mcVar8 == null) {
                this.m = new jk2(m61Var, Float.valueOf(100.0f));
                return true;
            }
            mcVar8.n(m61Var);
            return true;
        }
        if (obj == f61.D) {
            mc mcVar9 = this.n;
            if (mcVar9 == null) {
                this.n = new jk2(m61Var, Float.valueOf(100.0f));
                return true;
            }
            mcVar9.n(m61Var);
            return true;
        }
        if (obj == f61.q) {
            if (this.k == null) {
                this.k = new ue0(Collections.singletonList(new h01(Float.valueOf(0.0f))));
            }
            this.k.n(m61Var);
            return true;
        }
        if (obj != f61.r) {
            return false;
        }
        if (this.l == null) {
            this.l = new ue0(Collections.singletonList(new h01(Float.valueOf(0.0f))));
        }
        this.l.n(m61Var);
        return true;
    }

    public final void d() {
        for (int i = 0; i < 9; i++) {
            this.e[i] = 0.0f;
        }
    }

    public mc e() {
        return this.n;
    }

    public Matrix f() {
        PointF pointF;
        PointF pointF2;
        this.a.reset();
        mc mcVar = this.g;
        if (mcVar != null && (pointF2 = (PointF) mcVar.h()) != null) {
            float f = pointF2.x;
            if (f != 0.0f || pointF2.y != 0.0f) {
                this.a.preTranslate(f, pointF2.y);
            }
        }
        mc mcVar2 = this.i;
        if (mcVar2 != null) {
            float fFloatValue = mcVar2 instanceof jk2 ? ((Float) mcVar2.h()).floatValue() : ((ue0) mcVar2).p();
            if (fFloatValue != 0.0f) {
                this.a.preRotate(fFloatValue);
            }
        }
        if (this.k != null) {
            float fCos = this.l == null ? 0.0f : (float) Math.cos(Math.toRadians((-r3.p()) + 90.0f));
            float fSin = this.l == null ? 1.0f : (float) Math.sin(Math.toRadians((-r5.p()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(r0.p()));
            d();
            float[] fArr = this.e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f2 = -fSin;
            fArr[3] = f2;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.b.setValues(fArr);
            d();
            float[] fArr2 = this.e;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.c.setValues(fArr2);
            d();
            float[] fArr3 = this.e;
            fArr3[0] = fCos;
            fArr3[1] = f2;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.d.setValues(fArr3);
            this.c.preConcat(this.b);
            this.d.preConcat(this.c);
            this.a.preConcat(this.d);
        }
        mc mcVar3 = this.h;
        if (mcVar3 != null) {
            yz1 yz1Var = (yz1) mcVar3.h();
            if (yz1Var.b() != 1.0f || yz1Var.c() != 1.0f) {
                this.a.preScale(yz1Var.b(), yz1Var.c());
            }
        }
        mc mcVar4 = this.f;
        if (mcVar4 != null && (((pointF = (PointF) mcVar4.h()) != null && pointF.x != 0.0f) || pointF.y != 0.0f)) {
            this.a.preTranslate(-pointF.x, -pointF.y);
        }
        return this.a;
    }

    public Matrix g(float f) {
        mc mcVar = this.g;
        PointF pointF = mcVar == null ? null : (PointF) mcVar.h();
        mc mcVar2 = this.h;
        yz1 yz1Var = mcVar2 == null ? null : (yz1) mcVar2.h();
        this.a.reset();
        if (pointF != null) {
            this.a.preTranslate(pointF.x * f, pointF.y * f);
        }
        if (yz1Var != null) {
            double d = f;
            this.a.preScale((float) Math.pow(yz1Var.b(), d), (float) Math.pow(yz1Var.c(), d));
        }
        mc mcVar3 = this.i;
        if (mcVar3 != null) {
            float fFloatValue = ((Float) mcVar3.h()).floatValue();
            mc mcVar4 = this.f;
            PointF pointF2 = mcVar4 != null ? (PointF) mcVar4.h() : null;
            this.a.preRotate(fFloatValue * f, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
        }
        return this.a;
    }

    public mc h() {
        return this.j;
    }

    public mc i() {
        return this.m;
    }

    public void j(float f) {
        mc mcVar = this.j;
        if (mcVar != null) {
            mcVar.m(f);
        }
        mc mcVar2 = this.m;
        if (mcVar2 != null) {
            mcVar2.m(f);
        }
        mc mcVar3 = this.n;
        if (mcVar3 != null) {
            mcVar3.m(f);
        }
        mc mcVar4 = this.f;
        if (mcVar4 != null) {
            mcVar4.m(f);
        }
        mc mcVar5 = this.g;
        if (mcVar5 != null) {
            mcVar5.m(f);
        }
        mc mcVar6 = this.h;
        if (mcVar6 != null) {
            mcVar6.m(f);
        }
        mc mcVar7 = this.i;
        if (mcVar7 != null) {
            mcVar7.m(f);
        }
        ue0 ue0Var = this.k;
        if (ue0Var != null) {
            ue0Var.m(f);
        }
        ue0 ue0Var2 = this.l;
        if (ue0Var2 != null) {
            ue0Var2.m(f);
        }
    }
}
