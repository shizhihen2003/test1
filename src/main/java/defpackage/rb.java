package defpackage;

import defpackage.aw;
import defpackage.yv;
import java.util.HashMap;

/* loaded from: classes.dex */
public class rb extends ql0 {
    public int X0 = 0;
    public boolean Y0 = true;
    public int Z0 = 0;
    public boolean a1 = false;

    public int A1() {
        return this.Z0;
    }

    public int B1() {
        int i = this.X0;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    public void C1() {
        for (int i = 0; i < this.W0; i++) {
            aw awVar = this.V0[i];
            if (this.Y0 || awVar.h()) {
                int i2 = this.X0;
                if (i2 == 0 || i2 == 1) {
                    awVar.W0(0, true);
                } else if (i2 == 2 || i2 == 3) {
                    awVar.W0(1, true);
                }
            }
        }
    }

    public void D1(boolean z) {
        this.Y0 = z;
    }

    public void E1(int i) {
        this.X0 = i;
    }

    public void F1(int i) {
        this.Z0 = i;
    }

    @Override // defpackage.aw
    public void g(z11 z11Var, boolean z) {
        yv[] yvVarArr;
        boolean z2;
        int i;
        int i2;
        int i3;
        yv[] yvVarArr2 = this.Y;
        yvVarArr2[0] = this.Q;
        yvVarArr2[2] = this.R;
        yvVarArr2[1] = this.S;
        yvVarArr2[3] = this.T;
        int i4 = 0;
        while (true) {
            yvVarArr = this.Y;
            if (i4 >= yvVarArr.length) {
                break;
            }
            yv yvVar = yvVarArr[i4];
            yvVar.i = z11Var.q(yvVar);
            i4++;
        }
        int i5 = this.X0;
        if (i5 < 0 || i5 >= 4) {
            return;
        }
        yv yvVar2 = yvVarArr[i5];
        if (!this.a1) {
            x1();
        }
        if (this.a1) {
            this.a1 = false;
            int i6 = this.X0;
            if (i6 == 0 || i6 == 1) {
                z11Var.f(this.Q.i, this.h0);
                z11Var.f(this.S.i, this.h0);
                return;
            } else {
                if (i6 == 2 || i6 == 3) {
                    z11Var.f(this.R.i, this.i0);
                    z11Var.f(this.T.i, this.i0);
                    return;
                }
                return;
            }
        }
        for (int i7 = 0; i7 < this.W0; i7++) {
            aw awVar = this.V0[i7];
            if ((this.Y0 || awVar.h()) && ((((i2 = this.X0) == 0 || i2 == 1) && awVar.C() == aw.b.MATCH_CONSTRAINT && awVar.Q.f != null && awVar.S.f != null) || (((i3 = this.X0) == 2 || i3 == 3) && awVar.V() == aw.b.MATCH_CONSTRAINT && awVar.R.f != null && awVar.T.f != null))) {
                z2 = true;
                break;
            }
        }
        z2 = false;
        boolean z3 = this.Q.l() || this.S.l();
        boolean z4 = this.R.l() || this.T.l();
        int i8 = !(!z2 && (((i = this.X0) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))))) ? 4 : 5;
        for (int i9 = 0; i9 < this.W0; i9++) {
            aw awVar2 = this.V0[i9];
            if (this.Y0 || awVar2.h()) {
                m52 m52VarQ = z11Var.q(awVar2.Y[this.X0]);
                yv[] yvVarArr3 = awVar2.Y;
                int i10 = this.X0;
                yv yvVar3 = yvVarArr3[i10];
                yvVar3.i = m52VarQ;
                yv yvVar4 = yvVar3.f;
                int i11 = (yvVar4 == null || yvVar4.d != this) ? 0 : yvVar3.g;
                if (i10 == 0 || i10 == 2) {
                    z11Var.i(yvVar2.i, m52VarQ, this.Z0 - i11, z2);
                } else {
                    z11Var.g(yvVar2.i, m52VarQ, this.Z0 + i11, z2);
                }
                z11Var.e(yvVar2.i, m52VarQ, this.Z0 + i11, i8);
            }
        }
        int i12 = this.X0;
        if (i12 == 0) {
            z11Var.e(this.S.i, this.Q.i, 0, 8);
            z11Var.e(this.Q.i, this.c0.S.i, 0, 4);
            z11Var.e(this.Q.i, this.c0.Q.i, 0, 0);
            return;
        }
        if (i12 == 1) {
            z11Var.e(this.Q.i, this.S.i, 0, 8);
            z11Var.e(this.Q.i, this.c0.Q.i, 0, 4);
            z11Var.e(this.Q.i, this.c0.S.i, 0, 0);
        } else if (i12 == 2) {
            z11Var.e(this.T.i, this.R.i, 0, 8);
            z11Var.e(this.R.i, this.c0.T.i, 0, 4);
            z11Var.e(this.R.i, this.c0.R.i, 0, 0);
        } else if (i12 == 3) {
            z11Var.e(this.R.i, this.T.i, 0, 8);
            z11Var.e(this.R.i, this.c0.R.i, 0, 4);
            z11Var.e(this.R.i, this.c0.T.i, 0, 0);
        }
    }

    @Override // defpackage.aw
    public boolean h() {
        return true;
    }

    @Override // defpackage.ql0, defpackage.aw
    public void n(aw awVar, HashMap map) {
        super.n(awVar, map);
        rb rbVar = (rb) awVar;
        this.X0 = rbVar.X0;
        this.Y0 = rbVar.Y0;
        this.Z0 = rbVar.Z0;
    }

    @Override // defpackage.aw
    public boolean p0() {
        return this.a1;
    }

    @Override // defpackage.aw
    public boolean q0() {
        return this.a1;
    }

    @Override // defpackage.aw
    public String toString() {
        String str = "[Barrier] " + v() + " {";
        for (int i = 0; i < this.W0; i++) {
            aw awVar = this.V0[i];
            if (i > 0) {
                str = str + ", ";
            }
            str = str + awVar.v();
        }
        return str + "}";
    }

    public boolean x1() {
        int i;
        int i2;
        int i3;
        boolean z = true;
        int i4 = 0;
        while (true) {
            i = this.W0;
            if (i4 >= i) {
                break;
            }
            aw awVar = this.V0[i4];
            if ((this.Y0 || awVar.h()) && ((((i2 = this.X0) == 0 || i2 == 1) && !awVar.p0()) || (((i3 = this.X0) == 2 || i3 == 3) && !awVar.q0()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z2 = false;
        for (int i5 = 0; i5 < this.W0; i5++) {
            aw awVar2 = this.V0[i5];
            if (this.Y0 || awVar2.h()) {
                if (!z2) {
                    int i6 = this.X0;
                    if (i6 == 0) {
                        iMax = awVar2.q(yv.b.LEFT).e();
                    } else if (i6 == 1) {
                        iMax = awVar2.q(yv.b.RIGHT).e();
                    } else if (i6 == 2) {
                        iMax = awVar2.q(yv.b.TOP).e();
                    } else if (i6 == 3) {
                        iMax = awVar2.q(yv.b.BOTTOM).e();
                    }
                    z2 = true;
                }
                int i7 = this.X0;
                if (i7 == 0) {
                    iMax = Math.min(iMax, awVar2.q(yv.b.LEFT).e());
                } else if (i7 == 1) {
                    iMax = Math.max(iMax, awVar2.q(yv.b.RIGHT).e());
                } else if (i7 == 2) {
                    iMax = Math.min(iMax, awVar2.q(yv.b.TOP).e());
                } else if (i7 == 3) {
                    iMax = Math.max(iMax, awVar2.q(yv.b.BOTTOM).e());
                }
            }
        }
        int i8 = iMax + this.Z0;
        int i9 = this.X0;
        if (i9 == 0 || i9 == 1) {
            J0(i8, i8);
        } else {
            M0(i8, i8);
        }
        this.a1 = true;
        return true;
    }

    public boolean y1() {
        return this.Y0;
    }

    public int z1() {
        return this.X0;
    }
}
