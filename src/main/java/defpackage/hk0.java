package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* loaded from: classes.dex */
public class hk0 extends yc {
    public final mc A;
    public jk2 B;
    public final String r;
    public final boolean s;
    public final q41 t;
    public final q41 u;
    public final RectF v;
    public final jk0 w;
    public final int x;
    public final mc y;
    public final mc z;

    public hk0(x51 x51Var, oc ocVar, gk0 gk0Var) {
        super(x51Var, ocVar, gk0Var.b().b(), gk0Var.g().b(), gk0Var.i(), gk0Var.k(), gk0Var.m(), gk0Var.h(), gk0Var.c());
        this.t = new q41();
        this.u = new q41();
        this.v = new RectF();
        this.r = gk0Var.j();
        this.w = gk0Var.f();
        this.s = gk0Var.n();
        this.x = (int) (x51Var.G().d() / 32.0f);
        mc mcVarA = gk0Var.e().a();
        this.y = mcVarA;
        mcVarA.a(this);
        ocVar.j(mcVarA);
        mc mcVarA2 = gk0Var.l().a();
        this.z = mcVarA2;
        mcVarA2.a(this);
        ocVar.j(mcVarA2);
        mc mcVarA3 = gk0Var.d().a();
        this.A = mcVarA3;
        mcVarA3.a(this);
        ocVar.j(mcVarA3);
    }

    @Override // defpackage.yc, defpackage.xz0
    public void g(Object obj, m61 m61Var) {
        super.g(obj, m61Var);
        if (obj == f61.L) {
            jk2 jk2Var = this.B;
            if (jk2Var != null) {
                this.f.H(jk2Var);
            }
            if (m61Var == null) {
                this.B = null;
                return;
            }
            jk2 jk2Var2 = new jk2(m61Var);
            this.B = jk2Var2;
            jk2Var2.a(this);
            this.f.j(this.B);
        }
    }

    @Override // defpackage.fw
    public String getName() {
        return this.r;
    }

    @Override // defpackage.yc, defpackage.w60
    public void i(Canvas canvas, Matrix matrix, int i) {
        if (this.s) {
            return;
        }
        e(this.v, matrix, false);
        Shader shaderM = this.w == jk0.LINEAR ? m() : n();
        shaderM.setLocalMatrix(matrix);
        this.i.setShader(shaderM);
        super.i(canvas, matrix, i);
    }

    public final int[] k(int[] iArr) {
        jk2 jk2Var = this.B;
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

    public final int l() {
        int iRound = Math.round(this.z.f() * this.x);
        int iRound2 = Math.round(this.A.f() * this.x);
        int iRound3 = Math.round(this.y.f() * this.x);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    public final LinearGradient m() {
        long jL = l();
        LinearGradient linearGradient = (LinearGradient) this.t.e(jL);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointF = (PointF) this.z.h();
        PointF pointF2 = (PointF) this.A.h();
        zj0 zj0Var = (zj0) this.y.h();
        LinearGradient linearGradient2 = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, k(zj0Var.c()), zj0Var.d(), Shader.TileMode.CLAMP);
        this.t.j(jL, linearGradient2);
        return linearGradient2;
    }

    public final RadialGradient n() {
        long jL = l();
        RadialGradient radialGradient = (RadialGradient) this.u.e(jL);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointF = (PointF) this.z.h();
        PointF pointF2 = (PointF) this.A.h();
        zj0 zj0Var = (zj0) this.y.h();
        int[] iArrK = k(zj0Var.c());
        float[] fArrD = zj0Var.d();
        RadialGradient radialGradient2 = new RadialGradient(pointF.x, pointF.y, (float) Math.hypot(pointF2.x - r7, pointF2.y - r8), iArrK, fArrD, Shader.TileMode.CLAMP);
        this.u.j(jL, radialGradient2);
        return radialGradient2;
    }
}
