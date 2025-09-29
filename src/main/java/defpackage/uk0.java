package defpackage;

import defpackage.aw;
import defpackage.yv;
import java.util.HashMap;

/* loaded from: classes.dex */
public class uk0 extends aw {
    public float V0 = -1.0f;
    public int W0 = -1;
    public int X0 = -1;
    public boolean Y0 = true;
    public yv Z0 = this.R;
    public int a1 = 0;
    public int b1 = 0;
    public boolean c1;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[yv.b.values().length];
            a = iArr;
            try {
                iArr[yv.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[yv.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[yv.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[yv.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[yv.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[yv.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[yv.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[yv.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[yv.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public uk0() {
        this.Z.clear();
        this.Z.add(this.Z0);
        int length = this.Y.length;
        for (int i = 0; i < length; i++) {
            this.Y[i] = this.Z0;
        }
    }

    public void A1(int i) {
        this.Z0.t(i);
        this.c1 = true;
    }

    public void B1(int i) {
        if (i > -1) {
            this.V0 = -1.0f;
            this.W0 = i;
            this.X0 = -1;
        }
    }

    public void C1(int i) {
        if (i > -1) {
            this.V0 = -1.0f;
            this.W0 = -1;
            this.X0 = i;
        }
    }

    public void D1(float f) {
        if (f > -1.0f) {
            this.V0 = f;
            this.W0 = -1;
            this.X0 = -1;
        }
    }

    public void E1(int i) {
        if (this.a1 == i) {
            return;
        }
        this.a1 = i;
        this.Z.clear();
        if (this.a1 == 1) {
            this.Z0 = this.Q;
        } else {
            this.Z0 = this.R;
        }
        this.Z.add(this.Z0);
        int length = this.Y.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.Y[i2] = this.Z0;
        }
    }

    @Override // defpackage.aw
    public void g(z11 z11Var, boolean z) {
        bw bwVar = (bw) M();
        if (bwVar == null) {
            return;
        }
        yv yvVarQ = bwVar.q(yv.b.LEFT);
        yv yvVarQ2 = bwVar.q(yv.b.RIGHT);
        aw awVar = this.c0;
        boolean z2 = awVar != null && awVar.b0[0] == aw.b.WRAP_CONTENT;
        if (this.a1 == 0) {
            yvVarQ = bwVar.q(yv.b.TOP);
            yvVarQ2 = bwVar.q(yv.b.BOTTOM);
            aw awVar2 = this.c0;
            z2 = awVar2 != null && awVar2.b0[1] == aw.b.WRAP_CONTENT;
        }
        if (this.c1 && this.Z0.n()) {
            m52 m52VarQ = z11Var.q(this.Z0);
            z11Var.f(m52VarQ, this.Z0.e());
            if (this.W0 != -1) {
                if (z2) {
                    z11Var.h(z11Var.q(yvVarQ2), m52VarQ, 0, 5);
                }
            } else if (this.X0 != -1 && z2) {
                m52 m52VarQ2 = z11Var.q(yvVarQ2);
                z11Var.h(m52VarQ, z11Var.q(yvVarQ), 0, 5);
                z11Var.h(m52VarQ2, m52VarQ, 0, 5);
            }
            this.c1 = false;
            return;
        }
        if (this.W0 != -1) {
            m52 m52VarQ3 = z11Var.q(this.Z0);
            z11Var.e(m52VarQ3, z11Var.q(yvVarQ), this.W0, 8);
            if (z2) {
                z11Var.h(z11Var.q(yvVarQ2), m52VarQ3, 0, 5);
                return;
            }
            return;
        }
        if (this.X0 == -1) {
            if (this.V0 != -1.0f) {
                z11Var.d(z11.s(z11Var, z11Var.q(this.Z0), z11Var.q(yvVarQ2), this.V0));
                return;
            }
            return;
        }
        m52 m52VarQ4 = z11Var.q(this.Z0);
        m52 m52VarQ5 = z11Var.q(yvVarQ2);
        z11Var.e(m52VarQ4, m52VarQ5, -this.X0, 8);
        if (z2) {
            z11Var.h(m52VarQ4, z11Var.q(yvVarQ), 0, 5);
            z11Var.h(m52VarQ5, m52VarQ4, 0, 5);
        }
    }

    @Override // defpackage.aw
    public boolean h() {
        return true;
    }

    @Override // defpackage.aw
    public void n(aw awVar, HashMap map) {
        super.n(awVar, map);
        uk0 uk0Var = (uk0) awVar;
        this.V0 = uk0Var.V0;
        this.W0 = uk0Var.W0;
        this.X0 = uk0Var.X0;
        this.Y0 = uk0Var.Y0;
        E1(uk0Var.a1);
    }

    @Override // defpackage.aw
    public boolean p0() {
        return this.c1;
    }

    @Override // defpackage.aw
    public yv q(yv.b bVar) {
        int i = a.a[bVar.ordinal()];
        if (i == 1 || i == 2) {
            if (this.a1 == 1) {
                return this.Z0;
            }
            return null;
        }
        if ((i == 3 || i == 4) && this.a1 == 0) {
            return this.Z0;
        }
        return null;
    }

    @Override // defpackage.aw
    public boolean q0() {
        return this.c1;
    }

    @Override // defpackage.aw
    public void u1(z11 z11Var, boolean z) {
        if (M() == null) {
            return;
        }
        int iY = z11Var.y(this.Z0);
        if (this.a1 == 1) {
            q1(iY);
            r1(0);
            P0(M().z());
            o1(0);
            return;
        }
        q1(0);
        r1(iY);
        o1(M().Y());
        P0(0);
    }

    public yv v1() {
        return this.Z0;
    }

    public int w1() {
        return this.a1;
    }

    public int x1() {
        return this.W0;
    }

    public int y1() {
        return this.X0;
    }

    public float z1() {
        return this.V0;
    }
}
