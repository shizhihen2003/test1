package defpackage;

import android.graphics.Color;
import android.graphics.Paint;
import defpackage.mc;

/* loaded from: classes.dex */
public class b70 implements mc.b {
    public final mc.b a;
    public final mc b;
    public final mc c;
    public final mc d;
    public final mc e;
    public final mc f;
    public boolean g = true;

    public class a extends m61 {
        public final /* synthetic */ m61 d;

        public a(m61 m61Var) {
            this.d = m61Var;
        }

        @Override // defpackage.m61
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Float a(z51 z51Var) {
            Float f = (Float) this.d.a(z51Var);
            if (f == null) {
                return null;
            }
            return Float.valueOf(f.floatValue() * 2.55f);
        }
    }

    public b70(mc.b bVar, oc ocVar, z60 z60Var) {
        this.a = bVar;
        mc mcVarA = z60Var.a().a();
        this.b = mcVarA;
        mcVarA.a(this);
        ocVar.j(mcVarA);
        mc mcVarA2 = z60Var.d().a();
        this.c = mcVarA2;
        mcVarA2.a(this);
        ocVar.j(mcVarA2);
        mc mcVarA3 = z60Var.b().a();
        this.d = mcVarA3;
        mcVarA3.a(this);
        ocVar.j(mcVarA3);
        mc mcVarA4 = z60Var.c().a();
        this.e = mcVarA4;
        mcVarA4.a(this);
        ocVar.j(mcVarA4);
        mc mcVarA5 = z60Var.e().a();
        this.f = mcVarA5;
        mcVarA5.a(this);
        ocVar.j(mcVarA5);
    }

    @Override // mc.b
    public void a() {
        this.g = true;
        this.a.a();
    }

    public void b(Paint paint) {
        if (this.g) {
            this.g = false;
            double dFloatValue = ((Float) this.d.h()).floatValue() * 0.017453292519943295d;
            float fFloatValue = ((Float) this.e.h()).floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = ((Integer) this.b.h()).intValue();
            paint.setShadowLayer(((Float) this.f.h()).floatValue(), fSin, fCos, Color.argb(Math.round(((Float) this.c.h()).floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }

    public void c(m61 m61Var) {
        this.b.n(m61Var);
    }

    public void d(m61 m61Var) {
        this.d.n(m61Var);
    }

    public void e(m61 m61Var) {
        this.e.n(m61Var);
    }

    public void f(m61 m61Var) {
        if (m61Var == null) {
            this.c.n(null);
        } else {
            this.c.n(new a(m61Var));
        }
    }

    public void g(m61 m61Var) {
        this.f.n(m61Var);
    }
}
