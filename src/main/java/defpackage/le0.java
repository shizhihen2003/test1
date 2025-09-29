package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.facebook.imageutils.JfifUtil;
import defpackage.mc;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class le0 implements w60, mc.b, yz0 {
    public final Path a;
    public final Paint b;
    public final oc c;
    public final String d;
    public final boolean e;
    public final List f;
    public final mc g;
    public final mc h;
    public mc i;
    public final x51 j;
    public mc k;
    public float l;
    public b70 m;

    public le0(x51 x51Var, oc ocVar, d32 d32Var) {
        Path path = new Path();
        this.a = path;
        this.b = new q01(1);
        this.f = new ArrayList();
        this.c = ocVar;
        this.d = d32Var.d();
        this.e = d32Var.f();
        this.j = x51Var;
        if (ocVar.w() != null) {
            mc mcVarA = ocVar.w().a().a();
            this.k = mcVarA;
            mcVarA.a(this);
            ocVar.j(this.k);
        }
        if (ocVar.y() != null) {
            this.m = new b70(this, ocVar, ocVar.y());
        }
        if (d32Var.b() == null || d32Var.e() == null) {
            this.g = null;
            this.h = null;
            return;
        }
        path.setFillType(d32Var.c());
        mc mcVarA2 = d32Var.b().a();
        this.g = mcVarA2;
        mcVarA2.a(this);
        ocVar.j(mcVarA2);
        mc mcVarA3 = d32Var.e().a();
        this.h = mcVarA3;
        mcVarA3.a(this);
        ocVar.j(mcVarA3);
    }

    @Override // mc.b
    public void a() {
        this.j.invalidateSelf();
    }

    @Override // defpackage.fw
    public void c(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            fw fwVar = (fw) list2.get(i);
            if (fwVar instanceof bk1) {
                this.f.add((bk1) fwVar);
            }
        }
    }

    @Override // defpackage.w60
    public void e(RectF rectF, Matrix matrix, boolean z) {
        this.a.reset();
        for (int i = 0; i < this.f.size(); i++) {
            this.a.addPath(((bk1) this.f.get(i)).b(), matrix);
        }
        this.a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // defpackage.xz0
    public void g(Object obj, m61 m61Var) {
        b70 b70Var;
        b70 b70Var2;
        b70 b70Var3;
        b70 b70Var4;
        b70 b70Var5;
        if (obj == f61.a) {
            this.g.n(m61Var);
            return;
        }
        if (obj == f61.d) {
            this.h.n(m61Var);
            return;
        }
        if (obj == f61.K) {
            mc mcVar = this.i;
            if (mcVar != null) {
                this.c.H(mcVar);
            }
            if (m61Var == null) {
                this.i = null;
                return;
            }
            jk2 jk2Var = new jk2(m61Var);
            this.i = jk2Var;
            jk2Var.a(this);
            this.c.j(this.i);
            return;
        }
        if (obj == f61.j) {
            mc mcVar2 = this.k;
            if (mcVar2 != null) {
                mcVar2.n(m61Var);
                return;
            }
            jk2 jk2Var2 = new jk2(m61Var);
            this.k = jk2Var2;
            jk2Var2.a(this);
            this.c.j(this.k);
            return;
        }
        if (obj == f61.e && (b70Var5 = this.m) != null) {
            b70Var5.c(m61Var);
            return;
        }
        if (obj == f61.G && (b70Var4 = this.m) != null) {
            b70Var4.f(m61Var);
            return;
        }
        if (obj == f61.H && (b70Var3 = this.m) != null) {
            b70Var3.d(m61Var);
            return;
        }
        if (obj == f61.I && (b70Var2 = this.m) != null) {
            b70Var2.e(m61Var);
        } else {
            if (obj != f61.J || (b70Var = this.m) == null) {
                return;
            }
            b70Var.g(m61Var);
        }
    }

    @Override // defpackage.fw
    public String getName() {
        return this.d;
    }

    @Override // defpackage.xz0
    public void h(wz0 wz0Var, int i, List list, wz0 wz0Var2) {
        nb1.k(wz0Var, i, list, wz0Var2, this);
    }

    @Override // defpackage.w60
    public void i(Canvas canvas, Matrix matrix, int i) {
        if (this.e) {
            return;
        }
        p01.b("FillContent#draw");
        this.b.setColor((nb1.c((int) ((((i / 255.0f) * ((Integer) this.h.h()).intValue()) / 100.0f) * 255.0f), 0, JfifUtil.MARKER_FIRST_BYTE) << 24) | (((wt) this.g).p() & 16777215));
        mc mcVar = this.i;
        if (mcVar != null) {
            this.b.setColorFilter((ColorFilter) mcVar.h());
        }
        mc mcVar2 = this.k;
        if (mcVar2 != null) {
            float fFloatValue = ((Float) mcVar2.h()).floatValue();
            if (fFloatValue == 0.0f) {
                this.b.setMaskFilter(null);
            } else if (fFloatValue != this.l) {
                this.b.setMaskFilter(this.c.x(fFloatValue));
            }
            this.l = fFloatValue;
        }
        b70 b70Var = this.m;
        if (b70Var != null) {
            b70Var.b(this.b);
        }
        this.a.reset();
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            this.a.addPath(((bk1) this.f.get(i2)).b(), matrix);
        }
        canvas.drawPath(this.a, this.b);
        p01.c("FillContent#draw");
    }
}
