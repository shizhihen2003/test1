package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import defpackage.mc;
import defpackage.o32;
import defpackage.tm1;
import java.util.List;

/* loaded from: classes.dex */
public class sm1 implements bk1, mc.b, yz0 {
    public final String b;
    public final x51 c;
    public final tm1.a d;
    public final boolean e;
    public final boolean f;
    public final mc g;
    public final mc h;
    public final mc i;
    public final mc j;
    public final mc k;
    public final mc l;
    public final mc m;
    public boolean o;
    public final Path a = new Path();
    public final gv n = new gv();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[tm1.a.values().length];
            a = iArr;
            try {
                iArr[tm1.a.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[tm1.a.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public sm1(x51 x51Var, oc ocVar, tm1 tm1Var) {
        this.c = x51Var;
        this.b = tm1Var.d();
        tm1.a aVarJ = tm1Var.j();
        this.d = aVarJ;
        this.e = tm1Var.k();
        this.f = tm1Var.l();
        mc mcVarA = tm1Var.g().a();
        this.g = mcVarA;
        mc mcVarA2 = tm1Var.h().a();
        this.h = mcVarA2;
        mc mcVarA3 = tm1Var.i().a();
        this.i = mcVarA3;
        mc mcVarA4 = tm1Var.e().a();
        this.k = mcVarA4;
        mc mcVarA5 = tm1Var.f().a();
        this.m = mcVarA5;
        tm1.a aVar = tm1.a.STAR;
        if (aVarJ == aVar) {
            this.j = tm1Var.b().a();
            this.l = tm1Var.c().a();
        } else {
            this.j = null;
            this.l = null;
        }
        ocVar.j(mcVarA);
        ocVar.j(mcVarA2);
        ocVar.j(mcVarA3);
        ocVar.j(mcVarA4);
        ocVar.j(mcVarA5);
        if (aVarJ == aVar) {
            ocVar.j(this.j);
            ocVar.j(this.l);
        }
        mcVarA.a(this);
        mcVarA2.a(this);
        mcVarA3.a(this);
        mcVarA4.a(this);
        mcVarA5.a(this);
        if (aVarJ == aVar) {
            this.j.a(this);
            this.l.a(this);
        }
    }

    private void k() {
        this.o = false;
        this.c.invalidateSelf();
    }

    @Override // mc.b
    public void a() {
        k();
    }

    @Override // defpackage.bk1
    public Path b() {
        if (this.o) {
            return this.a;
        }
        this.a.reset();
        if (this.e) {
            this.o = true;
            return this.a;
        }
        int i = a.a[this.d.ordinal()];
        if (i == 1) {
            j();
        } else if (i == 2) {
            f();
        }
        this.a.close();
        this.n.b(this.a);
        this.o = true;
        return this.a;
    }

    @Override // defpackage.fw
    public void c(List list, List list2) {
        for (int i = 0; i < list.size(); i++) {
            fw fwVar = (fw) list.get(i);
            if (fwVar instanceof sg2) {
                sg2 sg2Var = (sg2) fwVar;
                if (sg2Var.k() == o32.a.SIMULTANEOUSLY) {
                    this.n.a(sg2Var);
                    sg2Var.f(this);
                }
            }
        }
    }

    public final void f() {
        int i;
        double d;
        double d2;
        double d3;
        int iFloor = (int) Math.floor(((Float) this.g.h()).floatValue());
        double radians = Math.toRadians((this.i == null ? 0.0d : ((Float) r2.h()).floatValue()) - 90.0d);
        double d4 = iFloor;
        float fFloatValue = ((Float) this.m.h()).floatValue() / 100.0f;
        float fFloatValue2 = ((Float) this.k.h()).floatValue();
        double d5 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d5);
        float fSin = (float) (Math.sin(radians) * d5);
        this.a.moveTo(fCos, fSin);
        double d6 = (float) (6.283185307179586d / d4);
        double d7 = radians + d6;
        double dCeil = Math.ceil(d4);
        int i2 = 0;
        while (i2 < dCeil) {
            float fCos2 = (float) (Math.cos(d7) * d5);
            double d8 = dCeil;
            float fSin2 = (float) (d5 * Math.sin(d7));
            if (fFloatValue != 0.0f) {
                d2 = d5;
                i = i2;
                d = d7;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                d3 = d6;
                double dAtan22 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f = fFloatValue2 * fFloatValue * 0.25f;
                this.a.cubicTo(fCos - (fCos3 * f), fSin - (fSin3 * f), fCos2 + (((float) Math.cos(dAtan22)) * f), fSin2 + (f * ((float) Math.sin(dAtan22))), fCos2, fSin2);
            } else {
                i = i2;
                d = d7;
                d2 = d5;
                d3 = d6;
                this.a.lineTo(fCos2, fSin2);
            }
            d7 = d + d3;
            i2 = i + 1;
            fSin = fSin2;
            fCos = fCos2;
            dCeil = d8;
            d5 = d2;
            d6 = d3;
        }
        PointF pointF = (PointF) this.h.h();
        this.a.offset(pointF.x, pointF.y);
        this.a.close();
    }

    @Override // defpackage.xz0
    public void g(Object obj, m61 m61Var) {
        mc mcVar;
        mc mcVar2;
        if (obj == f61.w) {
            this.g.n(m61Var);
            return;
        }
        if (obj == f61.x) {
            this.i.n(m61Var);
            return;
        }
        if (obj == f61.n) {
            this.h.n(m61Var);
            return;
        }
        if (obj == f61.y && (mcVar2 = this.j) != null) {
            mcVar2.n(m61Var);
            return;
        }
        if (obj == f61.z) {
            this.k.n(m61Var);
            return;
        }
        if (obj == f61.A && (mcVar = this.l) != null) {
            mcVar.n(m61Var);
        } else if (obj == f61.B) {
            this.m.n(m61Var);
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

    public final void j() {
        int i;
        float f;
        float f2;
        double d;
        float fSin;
        float f3;
        float f4;
        float f5;
        double d2;
        float f6;
        float f7;
        float f8;
        double d3;
        float fFloatValue = ((Float) this.g.h()).floatValue();
        double radians = Math.toRadians((this.i == null ? 0.0d : ((Float) r2.h()).floatValue()) - 90.0d);
        double d4 = fFloatValue;
        float f9 = (float) (6.283185307179586d / d4);
        if (this.f) {
            f9 *= -1.0f;
        }
        float f10 = f9 / 2.0f;
        float f11 = fFloatValue - ((int) fFloatValue);
        int i2 = (f11 > 0.0f ? 1 : (f11 == 0.0f ? 0 : -1));
        if (i2 != 0) {
            radians += (1.0f - f11) * f10;
        }
        float fFloatValue2 = ((Float) this.k.h()).floatValue();
        float fFloatValue3 = ((Float) this.j.h()).floatValue();
        mc mcVar = this.l;
        float fFloatValue4 = mcVar != null ? ((Float) mcVar.h()).floatValue() / 100.0f : 0.0f;
        mc mcVar2 = this.m;
        float fFloatValue5 = mcVar2 != null ? ((Float) mcVar2.h()).floatValue() / 100.0f : 0.0f;
        if (i2 != 0) {
            f3 = ((fFloatValue2 - fFloatValue3) * f11) + fFloatValue3;
            i = i2;
            double d5 = f3;
            float fCos = (float) (d5 * Math.cos(radians));
            fSin = (float) (d5 * Math.sin(radians));
            this.a.moveTo(fCos, fSin);
            d = radians + ((f9 * f11) / 2.0f);
            f = fCos;
            f2 = f10;
        } else {
            i = i2;
            double d6 = fFloatValue2;
            float fCos2 = (float) (Math.cos(radians) * d6);
            float fSin2 = (float) (d6 * Math.sin(radians));
            this.a.moveTo(fCos2, fSin2);
            f = fCos2;
            f2 = f10;
            d = radians + f2;
            fSin = fSin2;
            f3 = 0.0f;
        }
        double dCeil = Math.ceil(d4) * 2.0d;
        int i3 = 0;
        float f12 = f2;
        float f13 = f;
        boolean z = false;
        while (true) {
            double d7 = i3;
            if (d7 >= dCeil) {
                PointF pointF = (PointF) this.h.h();
                this.a.offset(pointF.x, pointF.y);
                this.a.close();
                return;
            }
            float f14 = z ? fFloatValue2 : fFloatValue3;
            if (f3 == 0.0f || d7 != dCeil - 2.0d) {
                f4 = f9;
                f5 = f12;
            } else {
                f4 = f9;
                f5 = (f9 * f11) / 2.0f;
            }
            if (f3 == 0.0f || d7 != dCeil - 1.0d) {
                d2 = d7;
                f6 = f3;
                f3 = f14;
            } else {
                d2 = d7;
                f6 = f3;
            }
            double d8 = f3;
            double d9 = dCeil;
            float fCos3 = (float) (d8 * Math.cos(d));
            float fSin3 = (float) (d8 * Math.sin(d));
            if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                this.a.lineTo(fCos3, fSin3);
                d3 = d;
                f7 = fFloatValue4;
                f8 = fFloatValue5;
            } else {
                f7 = fFloatValue4;
                double dAtan2 = (float) (Math.atan2(fSin, f13) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin4 = (float) Math.sin(dAtan2);
                f8 = fFloatValue5;
                d3 = d;
                double dAtan22 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan22);
                float fSin5 = (float) Math.sin(dAtan22);
                float f15 = z ? f7 : f8;
                float f16 = z ? f8 : f7;
                float f17 = (z ? fFloatValue3 : fFloatValue2) * f15 * 0.47829f;
                float f18 = fCos4 * f17;
                float f19 = f17 * fSin4;
                float f20 = (z ? fFloatValue2 : fFloatValue3) * f16 * 0.47829f;
                float f21 = fCos5 * f20;
                float f22 = f20 * fSin5;
                if (i != 0) {
                    if (i3 == 0) {
                        f18 *= f11;
                        f19 *= f11;
                    } else if (d2 == d9 - 1.0d) {
                        f21 *= f11;
                        f22 *= f11;
                    }
                }
                this.a.cubicTo(f13 - f18, fSin - f19, fCos3 + f21, fSin3 + f22, fCos3, fSin3);
            }
            d = d3 + f5;
            z = !z;
            i3++;
            f13 = fCos3;
            fSin = fSin3;
            fFloatValue5 = f8;
            fFloatValue4 = f7;
            f3 = f6;
            f9 = f4;
            dCeil = d9;
        }
    }
}
