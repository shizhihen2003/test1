package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import com.facebook.imageutils.JfifUtil;
import defpackage.mc;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ek0 implements w60, mc.b, yz0 {
    public final String a;
    public final boolean b;
    public final oc c;
    public final q41 d = new q41();
    public final q41 e = new q41();
    public final Path f;
    public final Paint g;
    public final RectF h;
    public final List i;
    public final jk0 j;
    public final mc k;
    public final mc l;
    public final mc m;
    public final mc n;
    public mc o;
    public jk2 p;
    public final x51 q;
    public final int r;
    public mc s;
    public float t;
    public b70 u;

    public ek0(x51 x51Var, w41 w41Var, oc ocVar, dk0 dk0Var) {
        Path path = new Path();
        this.f = path;
        this.g = new q01(1);
        this.h = new RectF();
        this.i = new ArrayList();
        this.t = 0.0f;
        this.c = ocVar;
        this.a = dk0Var.f();
        this.b = dk0Var.i();
        this.q = x51Var;
        this.j = dk0Var.e();
        path.setFillType(dk0Var.c());
        this.r = (int) (w41Var.d() / 32.0f);
        mc mcVarA = dk0Var.d().a();
        this.k = mcVarA;
        mcVarA.a(this);
        ocVar.j(mcVarA);
        mc mcVarA2 = dk0Var.g().a();
        this.l = mcVarA2;
        mcVarA2.a(this);
        ocVar.j(mcVarA2);
        mc mcVarA3 = dk0Var.h().a();
        this.m = mcVarA3;
        mcVarA3.a(this);
        ocVar.j(mcVarA3);
        mc mcVarA4 = dk0Var.b().a();
        this.n = mcVarA4;
        mcVarA4.a(this);
        ocVar.j(mcVarA4);
        if (ocVar.w() != null) {
            mc mcVarA5 = ocVar.w().a().a();
            this.s = mcVarA5;
            mcVarA5.a(this);
            ocVar.j(this.s);
        }
        if (ocVar.y() != null) {
            this.u = new b70(this, ocVar, ocVar.y());
        }
    }

    private int[] f(int[] iArr) {
        jk2 jk2Var = this.p;
        if (jk2Var != null) {
            Integer[] numArr = (Integer[]) jk2Var.h();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    private int j() {
        int iRound = Math.round(this.m.f() * this.r);
        int iRound2 = Math.round(this.n.f() * this.r);
        int iRound3 = Math.round(this.k.f() * this.r);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    private LinearGradient k() {
        long j = j();
        LinearGradient linearGradient = (LinearGradient) this.d.e(j);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointF = (PointF) this.m.h();
        PointF pointF2 = (PointF) this.n.h();
        zj0 zj0Var = (zj0) this.k.h();
        LinearGradient linearGradient2 = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, f(zj0Var.c()), zj0Var.d(), Shader.TileMode.CLAMP);
        this.d.j(j, linearGradient2);
        return linearGradient2;
    }

    private RadialGradient l() {
        long j = j();
        RadialGradient radialGradient = (RadialGradient) this.e.e(j);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointF = (PointF) this.m.h();
        PointF pointF2 = (PointF) this.n.h();
        zj0 zj0Var = (zj0) this.k.h();
        int[] iArrF = f(zj0Var.c());
        float[] fArrD = zj0Var.d();
        float f = pointF.x;
        float f2 = pointF.y;
        float fHypot = (float) Math.hypot(pointF2.x - f, pointF2.y - f2);
        if (fHypot <= 0.0f) {
            fHypot = 0.001f;
        }
        RadialGradient radialGradient2 = new RadialGradient(f, f2, fHypot, iArrF, fArrD, Shader.TileMode.CLAMP);
        this.e.j(j, radialGradient2);
        return radialGradient2;
    }

    @Override // mc.b
    public void a() {
        this.q.invalidateSelf();
    }

    @Override // defpackage.fw
    public void c(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            fw fwVar = (fw) list2.get(i);
            if (fwVar instanceof bk1) {
                this.i.add((bk1) fwVar);
            }
        }
    }

    @Override // defpackage.w60
    public void e(RectF rectF, Matrix matrix, boolean z) {
        this.f.reset();
        for (int i = 0; i < this.i.size(); i++) {
            this.f.addPath(((bk1) this.i.get(i)).b(), matrix);
        }
        this.f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // defpackage.xz0
    public void g(Object obj, m61 m61Var) {
        b70 b70Var;
        b70 b70Var2;
        b70 b70Var3;
        b70 b70Var4;
        b70 b70Var5;
        if (obj == f61.d) {
            this.l.n(m61Var);
            return;
        }
        if (obj == f61.K) {
            mc mcVar = this.o;
            if (mcVar != null) {
                this.c.H(mcVar);
            }
            if (m61Var == null) {
                this.o = null;
                return;
            }
            jk2 jk2Var = new jk2(m61Var);
            this.o = jk2Var;
            jk2Var.a(this);
            this.c.j(this.o);
            return;
        }
        if (obj == f61.L) {
            jk2 jk2Var2 = this.p;
            if (jk2Var2 != null) {
                this.c.H(jk2Var2);
            }
            if (m61Var == null) {
                this.p = null;
                return;
            }
            this.d.a();
            this.e.a();
            jk2 jk2Var3 = new jk2(m61Var);
            this.p = jk2Var3;
            jk2Var3.a(this);
            this.c.j(this.p);
            return;
        }
        if (obj == f61.j) {
            mc mcVar2 = this.s;
            if (mcVar2 != null) {
                mcVar2.n(m61Var);
                return;
            }
            jk2 jk2Var4 = new jk2(m61Var);
            this.s = jk2Var4;
            jk2Var4.a(this);
            this.c.j(this.s);
            return;
        }
        if (obj == f61.e && (b70Var5 = this.u) != null) {
            b70Var5.c(m61Var);
            return;
        }
        if (obj == f61.G && (b70Var4 = this.u) != null) {
            b70Var4.f(m61Var);
            return;
        }
        if (obj == f61.H && (b70Var3 = this.u) != null) {
            b70Var3.d(m61Var);
            return;
        }
        if (obj == f61.I && (b70Var2 = this.u) != null) {
            b70Var2.e(m61Var);
        } else {
            if (obj != f61.J || (b70Var = this.u) == null) {
                return;
            }
            b70Var.g(m61Var);
        }
    }

    @Override // defpackage.fw
    public String getName() {
        return this.a;
    }

    @Override // defpackage.xz0
    public void h(wz0 wz0Var, int i, List list, wz0 wz0Var2) {
        nb1.k(wz0Var, i, list, wz0Var2, this);
    }

    @Override // defpackage.w60
    public void i(Canvas canvas, Matrix matrix, int i) {
        if (this.b) {
            return;
        }
        p01.b("GradientFillContent#draw");
        this.f.reset();
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            this.f.addPath(((bk1) this.i.get(i2)).b(), matrix);
        }
        this.f.computeBounds(this.h, false);
        Shader shaderK = this.j == jk0.LINEAR ? k() : l();
        shaderK.setLocalMatrix(matrix);
        this.g.setShader(shaderK);
        mc mcVar = this.o;
        if (mcVar != null) {
            this.g.setColorFilter((ColorFilter) mcVar.h());
        }
        mc mcVar2 = this.s;
        if (mcVar2 != null) {
            float fFloatValue = ((Float) mcVar2.h()).floatValue();
            if (fFloatValue == 0.0f) {
                this.g.setMaskFilter(null);
            } else if (fFloatValue != this.t) {
                this.g.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.t = fFloatValue;
        }
        b70 b70Var = this.u;
        if (b70Var != null) {
            b70Var.b(this.g);
        }
        this.g.setAlpha(nb1.c((int) ((((i / 255.0f) * ((Integer) this.l.h()).intValue()) / 100.0f) * 255.0f), 0, JfifUtil.MARKER_FIRST_BYTE));
        canvas.drawPath(this.f, this.g);
        p01.c("GradientFillContent#draw");
    }
}
