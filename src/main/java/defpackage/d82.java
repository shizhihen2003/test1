package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;

/* loaded from: classes.dex */
public class d82 extends yc {
    public final oc r;
    public final String s;
    public final boolean t;
    public final mc u;
    public mc v;

    public d82(x51 x51Var, oc ocVar, m32 m32Var) {
        super(x51Var, ocVar, m32Var.b().b(), m32Var.e().b(), m32Var.g(), m32Var.i(), m32Var.j(), m32Var.f(), m32Var.d());
        this.r = ocVar;
        this.s = m32Var.h();
        this.t = m32Var.k();
        mc mcVarA = m32Var.c().a();
        this.u = mcVarA;
        mcVarA.a(this);
        ocVar.j(mcVarA);
    }

    @Override // defpackage.yc, defpackage.xz0
    public void g(Object obj, m61 m61Var) {
        super.g(obj, m61Var);
        if (obj == f61.b) {
            this.u.n(m61Var);
            return;
        }
        if (obj == f61.K) {
            mc mcVar = this.v;
            if (mcVar != null) {
                this.r.H(mcVar);
            }
            if (m61Var == null) {
                this.v = null;
                return;
            }
            jk2 jk2Var = new jk2(m61Var);
            this.v = jk2Var;
            jk2Var.a(this);
            this.r.j(this.u);
        }
    }

    @Override // defpackage.fw
    public String getName() {
        return this.s;
    }

    @Override // defpackage.yc, defpackage.w60
    public void i(Canvas canvas, Matrix matrix, int i) {
        if (this.t) {
            return;
        }
        this.i.setColor(((wt) this.u).p());
        mc mcVar = this.v;
        if (mcVar != null) {
            this.i.setColorFilter((ColorFilter) mcVar.h());
        }
        super.i(canvas, matrix, i);
    }
}
