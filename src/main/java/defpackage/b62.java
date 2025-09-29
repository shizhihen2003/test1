package defpackage;

import android.graphics.PointF;
import defpackage.mc;
import java.util.Collections;

/* loaded from: classes.dex */
public class b62 extends mc {
    public final PointF i;
    public final PointF j;
    public final mc k;
    public final mc l;
    public m61 m;
    public m61 n;

    public b62(mc mcVar, mc mcVar2) {
        super(Collections.emptyList());
        this.i = new PointF();
        this.j = new PointF();
        this.k = mcVar;
        this.l = mcVar2;
        m(f());
    }

    @Override // defpackage.mc
    public void m(float f) {
        this.k.m(f);
        this.l.m(f);
        this.i.set(((Float) this.k.h()).floatValue(), ((Float) this.l.h()).floatValue());
        for (int i = 0; i < this.a.size(); i++) {
            ((mc.b) this.a.get(i)).a();
        }
    }

    @Override // defpackage.mc
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF h() {
        return i(null, 0.0f);
    }

    @Override // defpackage.mc
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public PointF i(h01 h01Var, float f) {
        Float f2;
        h01 h01VarB;
        h01 h01VarB2;
        Float f3 = null;
        if (this.m == null || (h01VarB2 = this.k.b()) == null) {
            f2 = null;
        } else {
            float fD = this.k.d();
            Float f4 = h01VarB2.h;
            m61 m61Var = this.m;
            float f5 = h01VarB2.g;
            f2 = (Float) m61Var.b(f5, f4 == null ? f5 : f4.floatValue(), (Float) h01VarB2.b, (Float) h01VarB2.c, f, f, fD);
        }
        if (this.n != null && (h01VarB = this.l.b()) != null) {
            float fD2 = this.l.d();
            Float f6 = h01VarB.h;
            m61 m61Var2 = this.n;
            float f7 = h01VarB.g;
            f3 = (Float) m61Var2.b(f7, f6 == null ? f7 : f6.floatValue(), (Float) h01VarB.b, (Float) h01VarB.c, f, f, fD2);
        }
        if (f2 == null) {
            this.j.set(this.i.x, 0.0f);
        } else {
            this.j.set(f2.floatValue(), 0.0f);
        }
        if (f3 == null) {
            PointF pointF = this.j;
            pointF.set(pointF.x, this.i.y);
        } else {
            PointF pointF2 = this.j;
            pointF2.set(pointF2.x, f3.floatValue());
        }
        return this.j;
    }

    public void r(m61 m61Var) {
        m61 m61Var2 = this.m;
        if (m61Var2 != null) {
            m61Var2.c(null);
        }
        this.m = m61Var;
        if (m61Var != null) {
            m61Var.c(this);
        }
    }

    public void s(m61 m61Var) {
        m61 m61Var2 = this.n;
        if (m61Var2 != null) {
            m61Var2.c(null);
        }
        this.n = m61Var;
        if (m61Var != null) {
            m61Var.c(this);
        }
    }
}
