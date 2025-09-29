package defpackage;

import defpackage.aw;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public class ye0 extends un2 {
    public aw[] H1;
    public int k1 = -1;
    public int l1 = -1;
    public int m1 = -1;
    public int n1 = -1;
    public int o1 = -1;
    public int p1 = -1;
    public float q1 = 0.5f;
    public float r1 = 0.5f;
    public float s1 = 0.5f;
    public float t1 = 0.5f;
    public float u1 = 0.5f;
    public float v1 = 0.5f;
    public int w1 = 0;
    public int x1 = 0;
    public int y1 = 2;
    public int z1 = 2;
    public int A1 = 0;
    public int B1 = -1;
    public int C1 = 0;
    public ArrayList D1 = new ArrayList();
    public aw[] E1 = null;
    public aw[] F1 = null;
    public int[] G1 = null;
    public int I1 = 0;

    public class a {
        public int a;
        public yv d;
        public yv e;
        public yv f;
        public yv g;
        public int h;
        public int i;
        public int j;
        public int k;
        public int q;
        public aw b = null;
        public int c = 0;
        public int l = 0;
        public int m = 0;
        public int n = 0;
        public int o = 0;
        public int p = 0;

        public a(int i, yv yvVar, yv yvVar2, yv yvVar3, yv yvVar4, int i2) {
            this.h = 0;
            this.i = 0;
            this.j = 0;
            this.k = 0;
            this.q = 0;
            this.a = i;
            this.d = yvVar;
            this.e = yvVar2;
            this.f = yvVar3;
            this.g = yvVar4;
            this.h = ye0.this.D1();
            this.i = ye0.this.F1();
            this.j = ye0.this.E1();
            this.k = ye0.this.C1();
            this.q = i2;
        }

        public void b(aw awVar) {
            if (this.a == 0) {
                int iP2 = ye0.this.p2(awVar, this.q);
                if (awVar.C() == aw.b.MATCH_CONSTRAINT) {
                    this.p++;
                    iP2 = 0;
                }
                this.l += iP2 + (awVar.X() != 8 ? ye0.this.w1 : 0);
                int iO2 = ye0.this.o2(awVar, this.q);
                if (this.b == null || this.c < iO2) {
                    this.b = awVar;
                    this.c = iO2;
                    this.m = iO2;
                }
            } else {
                int iP22 = ye0.this.p2(awVar, this.q);
                int iO22 = ye0.this.o2(awVar, this.q);
                if (awVar.V() == aw.b.MATCH_CONSTRAINT) {
                    this.p++;
                    iO22 = 0;
                }
                this.m += iO22 + (awVar.X() != 8 ? ye0.this.x1 : 0);
                if (this.b == null || this.c < iP22) {
                    this.b = awVar;
                    this.c = iP22;
                    this.l = iP22;
                }
            }
            this.o++;
        }

        public void c() {
            this.c = 0;
            this.b = null;
            this.l = 0;
            this.m = 0;
            this.n = 0;
            this.o = 0;
            this.p = 0;
        }

        public void d(boolean z, int i, boolean z2) {
            aw awVar;
            char c;
            float f;
            float f2;
            int i2 = this.o;
            for (int i3 = 0; i3 < i2 && this.n + i3 < ye0.this.I1; i3++) {
                aw awVar2 = ye0.this.H1[this.n + i3];
                if (awVar2 != null) {
                    awVar2.x0();
                }
            }
            if (i2 == 0 || this.b == null) {
                return;
            }
            boolean z3 = z2 && i == 0;
            int i4 = -1;
            int i5 = -1;
            for (int i6 = 0; i6 < i2; i6++) {
                int i7 = z ? (i2 - 1) - i6 : i6;
                if (this.n + i7 >= ye0.this.I1) {
                    break;
                }
                aw awVar3 = ye0.this.H1[this.n + i7];
                if (awVar3 != null && awVar3.X() == 0) {
                    if (i4 == -1) {
                        i4 = i6;
                    }
                    i5 = i6;
                }
            }
            aw awVar4 = null;
            if (this.a != 0) {
                aw awVar5 = this.b;
                awVar5.R0(ye0.this.k1);
                int i8 = this.h;
                if (i > 0) {
                    i8 += ye0.this.w1;
                }
                if (z) {
                    awVar5.S.a(this.f, i8);
                    if (z2) {
                        awVar5.Q.a(this.d, this.j);
                    }
                    if (i > 0) {
                        this.f.d.Q.a(awVar5.S, 0);
                    }
                } else {
                    awVar5.Q.a(this.d, i8);
                    if (z2) {
                        awVar5.S.a(this.f, this.j);
                    }
                    if (i > 0) {
                        this.d.d.S.a(awVar5.Q, 0);
                    }
                }
                for (int i9 = 0; i9 < i2 && this.n + i9 < ye0.this.I1; i9++) {
                    aw awVar6 = ye0.this.H1[this.n + i9];
                    if (awVar6 != null) {
                        if (i9 == 0) {
                            awVar6.l(awVar6.R, this.e, this.i);
                            int i10 = ye0.this.l1;
                            float f3 = ye0.this.r1;
                            if (this.n == 0 && ye0.this.n1 != -1) {
                                i10 = ye0.this.n1;
                                f3 = ye0.this.t1;
                            } else if (z2 && ye0.this.p1 != -1) {
                                i10 = ye0.this.p1;
                                f3 = ye0.this.v1;
                            }
                            awVar6.i1(i10);
                            awVar6.h1(f3);
                        }
                        if (i9 == i2 - 1) {
                            awVar6.l(awVar6.T, this.g, this.k);
                        }
                        if (awVar4 != null) {
                            awVar6.R.a(awVar4.T, ye0.this.x1);
                            if (i9 == i4) {
                                awVar6.R.u(this.i);
                            }
                            awVar4.T.a(awVar6.R, 0);
                            if (i9 == i5 + 1) {
                                awVar4.T.u(this.k);
                            }
                        }
                        if (awVar6 == awVar5) {
                            awVar4 = awVar6;
                        } else if (z) {
                            int i11 = ye0.this.y1;
                            if (i11 == 0) {
                                awVar6.S.a(awVar5.S, 0);
                            } else if (i11 == 1) {
                                awVar6.Q.a(awVar5.Q, 0);
                            } else if (i11 == 2) {
                                awVar6.Q.a(awVar5.Q, 0);
                                awVar6.S.a(awVar5.S, 0);
                            }
                            awVar4 = awVar6;
                        } else {
                            int i12 = ye0.this.y1;
                            if (i12 == 0) {
                                awVar6.Q.a(awVar5.Q, 0);
                            } else if (i12 == 1) {
                                awVar6.S.a(awVar5.S, 0);
                            } else if (i12 == 2) {
                                if (z3) {
                                    awVar6.Q.a(this.d, this.h);
                                    awVar6.S.a(this.f, this.j);
                                } else {
                                    awVar6.Q.a(awVar5.Q, 0);
                                    awVar6.S.a(awVar5.S, 0);
                                }
                            }
                            awVar4 = awVar6;
                        }
                    }
                }
                return;
            }
            aw awVar7 = this.b;
            awVar7.i1(ye0.this.l1);
            int i13 = this.i;
            if (i > 0) {
                i13 += ye0.this.x1;
            }
            awVar7.R.a(this.e, i13);
            if (z2) {
                awVar7.T.a(this.g, this.k);
            }
            if (i > 0) {
                this.e.d.T.a(awVar7.R, 0);
            }
            char c2 = 3;
            if (ye0.this.z1 != 3 || awVar7.b0()) {
                awVar = awVar7;
            } else {
                for (int i14 = 0; i14 < i2; i14++) {
                    int i15 = z ? (i2 - 1) - i14 : i14;
                    if (this.n + i15 >= ye0.this.I1) {
                        break;
                    }
                    awVar = ye0.this.H1[this.n + i15];
                    if (awVar.b0()) {
                        break;
                    }
                }
                awVar = awVar7;
            }
            int i16 = 0;
            while (i16 < i2) {
                int i17 = z ? (i2 - 1) - i16 : i16;
                if (this.n + i17 >= ye0.this.I1) {
                    return;
                }
                aw awVar8 = ye0.this.H1[this.n + i17];
                if (awVar8 == null) {
                    awVar8 = awVar4;
                    c = c2;
                } else {
                    if (i16 == 0) {
                        awVar8.l(awVar8.Q, this.d, this.h);
                    }
                    if (i17 == 0) {
                        int i18 = ye0.this.k1;
                        float f4 = ye0.this.q1;
                        if (z) {
                            f4 = 1.0f - f4;
                        }
                        if (this.n != 0 || ye0.this.m1 == -1) {
                            if (z2 && ye0.this.o1 != -1) {
                                i18 = ye0.this.o1;
                                if (z) {
                                    f2 = ye0.this.u1;
                                    f = 1.0f - f2;
                                    f4 = f;
                                } else {
                                    f = ye0.this.u1;
                                    f4 = f;
                                }
                            }
                            awVar8.R0(i18);
                            awVar8.Q0(f4);
                        } else {
                            i18 = ye0.this.m1;
                            if (z) {
                                f2 = ye0.this.s1;
                                f = 1.0f - f2;
                                f4 = f;
                                awVar8.R0(i18);
                                awVar8.Q0(f4);
                            } else {
                                f = ye0.this.s1;
                                f4 = f;
                                awVar8.R0(i18);
                                awVar8.Q0(f4);
                            }
                        }
                    }
                    if (i16 == i2 - 1) {
                        awVar8.l(awVar8.S, this.f, this.j);
                    }
                    if (awVar4 != null) {
                        awVar8.Q.a(awVar4.S, ye0.this.w1);
                        if (i16 == i4) {
                            awVar8.Q.u(this.h);
                        }
                        awVar4.S.a(awVar8.Q, 0);
                        if (i16 == i5 + 1) {
                            awVar4.S.u(this.j);
                        }
                    }
                    if (awVar8 != awVar7) {
                        c = 3;
                        if (ye0.this.z1 == 3 && awVar.b0() && awVar8 != awVar && awVar8.b0()) {
                            awVar8.U.a(awVar.U, 0);
                        } else {
                            int i19 = ye0.this.z1;
                            if (i19 == 0) {
                                awVar8.R.a(awVar7.R, 0);
                            } else if (i19 == 1) {
                                awVar8.T.a(awVar7.T, 0);
                            } else if (z3) {
                                awVar8.R.a(this.e, this.i);
                                awVar8.T.a(this.g, this.k);
                            } else {
                                awVar8.R.a(awVar7.R, 0);
                                awVar8.T.a(awVar7.T, 0);
                            }
                        }
                    } else {
                        c = 3;
                    }
                }
                i16++;
                c2 = c;
                awVar4 = awVar8;
            }
        }

        public int e() {
            return this.a == 1 ? this.m - ye0.this.x1 : this.m;
        }

        public int f() {
            return this.a == 0 ? this.l - ye0.this.w1 : this.l;
        }

        public void g(int i) {
            int i2 = this.p;
            if (i2 == 0) {
                return;
            }
            int i3 = this.o;
            int i4 = i / i2;
            for (int i5 = 0; i5 < i3 && this.n + i5 < ye0.this.I1; i5++) {
                aw awVar = ye0.this.H1[this.n + i5];
                if (this.a == 0) {
                    if (awVar != null && awVar.C() == aw.b.MATCH_CONSTRAINT && awVar.w == 0) {
                        ye0.this.H1(awVar, aw.b.FIXED, i4, awVar.V(), awVar.z());
                    }
                } else if (awVar != null && awVar.V() == aw.b.MATCH_CONSTRAINT && awVar.x == 0) {
                    ye0.this.H1(awVar, awVar.C(), awVar.Y(), aw.b.FIXED, i4);
                }
            }
            h();
        }

        public final void h() {
            this.l = 0;
            this.m = 0;
            this.b = null;
            this.c = 0;
            int i = this.o;
            for (int i2 = 0; i2 < i && this.n + i2 < ye0.this.I1; i2++) {
                aw awVar = ye0.this.H1[this.n + i2];
                if (this.a == 0) {
                    int iY = awVar.Y();
                    int i3 = ye0.this.w1;
                    if (awVar.X() == 8) {
                        i3 = 0;
                    }
                    this.l += iY + i3;
                    int iO2 = ye0.this.o2(awVar, this.q);
                    if (this.b == null || this.c < iO2) {
                        this.b = awVar;
                        this.c = iO2;
                        this.m = iO2;
                    }
                } else {
                    int iP2 = ye0.this.p2(awVar, this.q);
                    int iO22 = ye0.this.o2(awVar, this.q);
                    int i4 = ye0.this.x1;
                    if (awVar.X() == 8) {
                        i4 = 0;
                    }
                    this.m += iO22 + i4;
                    if (this.b == null || this.c < iP2) {
                        this.b = awVar;
                        this.c = iP2;
                        this.l = iP2;
                    }
                }
            }
        }

        public void i(int i) {
            this.n = i;
        }

        public void j(int i, yv yvVar, yv yvVar2, yv yvVar3, yv yvVar4, int i2, int i3, int i4, int i5, int i6) {
            this.a = i;
            this.d = yvVar;
            this.e = yvVar2;
            this.f = yvVar3;
            this.g = yvVar4;
            this.h = i2;
            this.i = i3;
            this.j = i4;
            this.k = i5;
            this.q = i6;
        }
    }

    public void A2(int i) {
        this.w1 = i;
    }

    public void B2(int i) {
        this.k1 = i;
    }

    public void C2(float f) {
        this.u1 = f;
    }

    public void D2(int i) {
        this.o1 = i;
    }

    public void E2(float f) {
        this.v1 = f;
    }

    public void F2(int i) {
        this.p1 = i;
    }

    @Override // defpackage.un2
    public void G1(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int[] iArr;
        boolean z;
        if (this.W0 > 0 && !I1()) {
            L1(0, 0);
            K1(false);
            return;
        }
        int iD1 = D1();
        int iE1 = E1();
        int iF1 = F1();
        int iC1 = C1();
        int[] iArr2 = new int[2];
        int i7 = (i2 - iD1) - iE1;
        int i8 = this.C1;
        if (i8 == 1) {
            i7 = (i4 - iF1) - iC1;
        }
        int i9 = i7;
        if (i8 == 0) {
            if (this.k1 == -1) {
                this.k1 = 0;
            }
            if (this.l1 == -1) {
                this.l1 = 0;
            }
        } else {
            if (this.k1 == -1) {
                this.k1 = 0;
            }
            if (this.l1 == -1) {
                this.l1 = 0;
            }
        }
        aw[] awVarArr = this.V0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            i5 = this.W0;
            if (i10 >= i5) {
                break;
            }
            if (this.V0[i10].X() == 8) {
                i11++;
            }
            i10++;
        }
        if (i11 > 0) {
            awVarArr = new aw[i5 - i11];
            int i12 = 0;
            for (int i13 = 0; i13 < this.W0; i13++) {
                aw awVar = this.V0[i13];
                if (awVar.X() != 8) {
                    awVarArr[i12] = awVar;
                    i12++;
                }
            }
            i6 = i12;
        } else {
            i6 = i5;
        }
        this.H1 = awVarArr;
        this.I1 = i6;
        int i14 = this.A1;
        if (i14 == 0) {
            iArr = iArr2;
            z = true;
            t2(awVarArr, i6, this.C1, i9, iArr2);
        } else if (i14 == 1) {
            z = true;
            iArr = iArr2;
            r2(awVarArr, i6, this.C1, i9, iArr2);
        } else if (i14 == 2) {
            z = true;
            iArr = iArr2;
            q2(awVarArr, i6, this.C1, i9, iArr2);
        } else if (i14 != 3) {
            z = true;
            iArr = iArr2;
        } else {
            z = true;
            iArr = iArr2;
            s2(awVarArr, i6, this.C1, i9, iArr2);
        }
        int iMin = iArr[0] + iD1 + iE1;
        int iMin2 = iArr[z ? 1 : 0] + iF1 + iC1;
        if (i == 1073741824) {
            iMin = i2;
        } else if (i == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, i2);
        } else if (i != 0) {
            iMin = 0;
        }
        if (i3 == 1073741824) {
            iMin2 = i4;
        } else if (i3 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i4);
        } else if (i3 != 0) {
            iMin2 = 0;
        }
        L1(iMin, iMin2);
        o1(iMin);
        P0(iMin2);
        if (this.W0 <= 0) {
            z = false;
        }
        K1(z);
    }

    public void G2(int i) {
        this.B1 = i;
    }

    public void H2(int i) {
        this.C1 = i;
    }

    public void I2(int i) {
        this.z1 = i;
    }

    public void J2(float f) {
        this.r1 = f;
    }

    public void K2(int i) {
        this.x1 = i;
    }

    public void L2(int i) {
        this.l1 = i;
    }

    public void M2(int i) {
        this.A1 = i;
    }

    @Override // defpackage.aw
    public void g(z11 z11Var, boolean z) {
        super.g(z11Var, z);
        boolean z2 = M() != null && ((bw) M()).U1();
        int i = this.A1;
        if (i != 0) {
            if (i == 1) {
                int size = this.D1.size();
                int i2 = 0;
                while (i2 < size) {
                    ((a) this.D1.get(i2)).d(z2, i2, i2 == size + (-1));
                    i2++;
                }
            } else if (i == 2) {
                n2(z2);
            } else if (i == 3) {
                int size2 = this.D1.size();
                int i3 = 0;
                while (i3 < size2) {
                    ((a) this.D1.get(i3)).d(z2, i3, i3 == size2 + (-1));
                    i3++;
                }
            }
        } else if (this.D1.size() > 0) {
            ((a) this.D1.get(0)).d(z2, 0, true);
        }
        K1(false);
    }

    @Override // defpackage.ql0, defpackage.aw
    public void n(aw awVar, HashMap map) {
        super.n(awVar, map);
        ye0 ye0Var = (ye0) awVar;
        this.k1 = ye0Var.k1;
        this.l1 = ye0Var.l1;
        this.m1 = ye0Var.m1;
        this.n1 = ye0Var.n1;
        this.o1 = ye0Var.o1;
        this.p1 = ye0Var.p1;
        this.q1 = ye0Var.q1;
        this.r1 = ye0Var.r1;
        this.s1 = ye0Var.s1;
        this.t1 = ye0Var.t1;
        this.u1 = ye0Var.u1;
        this.v1 = ye0Var.v1;
        this.w1 = ye0Var.w1;
        this.x1 = ye0Var.x1;
        this.y1 = ye0Var.y1;
        this.z1 = ye0Var.z1;
        this.A1 = ye0Var.A1;
        this.B1 = ye0Var.B1;
        this.C1 = ye0Var.C1;
    }

    public final void n2(boolean z) {
        aw awVar;
        float f;
        int i;
        if (this.G1 == null || this.F1 == null || this.E1 == null) {
            return;
        }
        for (int i2 = 0; i2 < this.I1; i2++) {
            this.H1[i2].x0();
        }
        int[] iArr = this.G1;
        int i3 = iArr[0];
        int i4 = iArr[1];
        float f2 = this.q1;
        aw awVar2 = null;
        int i5 = 0;
        while (i5 < i3) {
            if (z) {
                i = (i3 - i5) - 1;
                f = 1.0f - this.q1;
            } else {
                f = f2;
                i = i5;
            }
            aw awVar3 = this.F1[i];
            if (awVar3 != null && awVar3.X() != 8) {
                if (i5 == 0) {
                    awVar3.l(awVar3.Q, this.Q, D1());
                    awVar3.R0(this.k1);
                    awVar3.Q0(f);
                }
                if (i5 == i3 - 1) {
                    awVar3.l(awVar3.S, this.S, E1());
                }
                if (i5 > 0 && awVar2 != null) {
                    awVar3.l(awVar3.Q, awVar2.S, this.w1);
                    awVar2.l(awVar2.S, awVar3.Q, 0);
                }
                awVar2 = awVar3;
            }
            i5++;
            f2 = f;
        }
        for (int i6 = 0; i6 < i4; i6++) {
            aw awVar4 = this.E1[i6];
            if (awVar4 != null && awVar4.X() != 8) {
                if (i6 == 0) {
                    awVar4.l(awVar4.R, this.R, F1());
                    awVar4.i1(this.l1);
                    awVar4.h1(this.r1);
                }
                if (i6 == i4 - 1) {
                    awVar4.l(awVar4.T, this.T, C1());
                }
                if (i6 > 0 && awVar2 != null) {
                    awVar4.l(awVar4.R, awVar2.T, this.x1);
                    awVar2.l(awVar2.T, awVar4.R, 0);
                }
                awVar2 = awVar4;
            }
        }
        for (int i7 = 0; i7 < i3; i7++) {
            for (int i8 = 0; i8 < i4; i8++) {
                int i9 = (i8 * i3) + i7;
                if (this.C1 == 1) {
                    i9 = (i7 * i4) + i8;
                }
                aw[] awVarArr = this.H1;
                if (i9 < awVarArr.length && (awVar = awVarArr[i9]) != null && awVar.X() != 8) {
                    aw awVar5 = this.F1[i7];
                    aw awVar6 = this.E1[i8];
                    if (awVar != awVar5) {
                        awVar.l(awVar.Q, awVar5.Q, 0);
                        awVar.l(awVar.S, awVar5.S, 0);
                    }
                    if (awVar != awVar6) {
                        awVar.l(awVar.R, awVar6.R, 0);
                        awVar.l(awVar.T, awVar6.T, 0);
                    }
                }
            }
        }
    }

    public final int o2(aw awVar, int i) {
        if (awVar == null) {
            return 0;
        }
        if (awVar.V() == aw.b.MATCH_CONSTRAINT) {
            int i2 = awVar.x;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (awVar.E * i);
                if (i3 != awVar.z()) {
                    awVar.c1(true);
                    H1(awVar, awVar.C(), awVar.Y(), aw.b.FIXED, i3);
                }
                return i3;
            }
            if (i2 == 1) {
                return awVar.z();
            }
            if (i2 == 3) {
                return (int) ((awVar.Y() * awVar.f0) + 0.5f);
            }
        }
        return awVar.z();
    }

    public final int p2(aw awVar, int i) {
        if (awVar == null) {
            return 0;
        }
        if (awVar.C() == aw.b.MATCH_CONSTRAINT) {
            int i2 = awVar.w;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (awVar.B * i);
                if (i3 != awVar.Y()) {
                    awVar.c1(true);
                    H1(awVar, aw.b.FIXED, i3, awVar.V(), awVar.z());
                }
                return i3;
            }
            if (i2 == 1) {
                return awVar.Y();
            }
            if (i2 == 3) {
                return (int) ((awVar.z() * awVar.f0) + 0.5f);
            }
        }
        return awVar.Y();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x005e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x010d -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x010f -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0115 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0117 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q2(defpackage.aw[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye0.q2(aw[], int, int, int, int[]):void");
    }

    public final void r2(aw[] awVarArr, int i, int i2, int i3, int[] iArr) {
        int i4;
        int i5;
        int i6;
        yv yvVar;
        int iE1;
        yv yvVar2;
        int iC1;
        int i7;
        if (i == 0) {
            return;
        }
        this.D1.clear();
        a aVar = new a(i2, this.Q, this.R, this.S, this.T, i3);
        this.D1.add(aVar);
        if (i2 == 0) {
            i4 = 0;
            int i8 = 0;
            int i9 = 0;
            while (i9 < i) {
                aw awVar = awVarArr[i9];
                int iP2 = p2(awVar, i3);
                if (awVar.C() == aw.b.MATCH_CONSTRAINT) {
                    i4++;
                }
                int i10 = i4;
                boolean z = (i8 == i3 || (this.w1 + i8) + iP2 > i3) && aVar.b != null;
                if ((z || i9 <= 0 || (i7 = this.B1) <= 0 || i9 % i7 != 0) && !z) {
                    if (i9 > 0) {
                        i8 += this.w1 + iP2;
                    }
                    aVar.b(awVar);
                    i9++;
                    i4 = i10;
                } else {
                    aVar = new a(i2, this.Q, this.R, this.S, this.T, i3);
                    aVar.i(i9);
                    this.D1.add(aVar);
                }
                i8 = iP2;
                aVar.b(awVar);
                i9++;
                i4 = i10;
            }
        } else {
            i4 = 0;
            int i11 = 0;
            int i12 = 0;
            while (i12 < i) {
                aw awVar2 = awVarArr[i12];
                int iO2 = o2(awVar2, i3);
                if (awVar2.V() == aw.b.MATCH_CONSTRAINT) {
                    i4++;
                }
                int i13 = i4;
                boolean z2 = (i11 == i3 || (this.x1 + i11) + iO2 > i3) && aVar.b != null;
                if ((z2 || i12 <= 0 || (i5 = this.B1) <= 0 || i12 % i5 != 0) && !z2) {
                    if (i12 > 0) {
                        i11 += this.x1 + iO2;
                    }
                    aVar.b(awVar2);
                    i12++;
                    i4 = i13;
                } else {
                    aVar = new a(i2, this.Q, this.R, this.S, this.T, i3);
                    aVar.i(i12);
                    this.D1.add(aVar);
                }
                i11 = iO2;
                aVar.b(awVar2);
                i12++;
                i4 = i13;
            }
        }
        int size = this.D1.size();
        yv yvVar3 = this.Q;
        yv yvVar4 = this.R;
        yv yvVar5 = this.S;
        yv yvVar6 = this.T;
        int iD1 = D1();
        int iF1 = F1();
        int iE12 = E1();
        int iC12 = C1();
        aw.b bVarC = C();
        aw.b bVar = aw.b.WRAP_CONTENT;
        boolean z3 = bVarC == bVar || V() == bVar;
        if (i4 > 0 && z3) {
            for (int i14 = 0; i14 < size; i14++) {
                a aVar2 = (a) this.D1.get(i14);
                if (i2 == 0) {
                    aVar2.g(i3 - aVar2.f());
                } else {
                    aVar2.g(i3 - aVar2.e());
                }
            }
        }
        int i15 = iF1;
        int i16 = iE12;
        int iE = 0;
        int iF = 0;
        int i17 = 0;
        int i18 = iD1;
        yv yvVar7 = yvVar4;
        yv yvVar8 = yvVar3;
        int i19 = iC12;
        while (i17 < size) {
            a aVar3 = (a) this.D1.get(i17);
            if (i2 == 0) {
                if (i17 < size - 1) {
                    yvVar2 = ((a) this.D1.get(i17 + 1)).b.R;
                    iC1 = 0;
                } else {
                    yvVar2 = this.T;
                    iC1 = C1();
                }
                yv yvVar9 = aVar3.b.T;
                yv yvVar10 = yvVar8;
                yv yvVar11 = yvVar8;
                int i20 = iE;
                yv yvVar12 = yvVar7;
                int i21 = iF;
                yv yvVar13 = yvVar5;
                yv yvVar14 = yvVar5;
                i6 = i17;
                aVar3.j(i2, yvVar10, yvVar12, yvVar13, yvVar2, i18, i15, i16, iC1, i3);
                int iMax = Math.max(i21, aVar3.f());
                iE = i20 + aVar3.e();
                if (i6 > 0) {
                    iE += this.x1;
                }
                yvVar8 = yvVar11;
                iF = iMax;
                i15 = 0;
                yvVar7 = yvVar9;
                yvVar = yvVar14;
                int i22 = iC1;
                yvVar6 = yvVar2;
                i19 = i22;
            } else {
                yv yvVar15 = yvVar8;
                int i23 = iE;
                int i24 = iF;
                i6 = i17;
                if (i6 < size - 1) {
                    yvVar = ((a) this.D1.get(i6 + 1)).b.Q;
                    iE1 = 0;
                } else {
                    yvVar = this.S;
                    iE1 = E1();
                }
                yv yvVar16 = aVar3.b.S;
                aVar3.j(i2, yvVar15, yvVar7, yvVar, yvVar6, i18, i15, iE1, i19, i3);
                iF = i24 + aVar3.f();
                int iMax2 = Math.max(i23, aVar3.e());
                if (i6 > 0) {
                    iF += this.w1;
                }
                iE = iMax2;
                i18 = 0;
                i16 = iE1;
                yvVar8 = yvVar16;
            }
            i17 = i6 + 1;
            yvVar5 = yvVar;
        }
        iArr[0] = iF;
        iArr[1] = iE;
    }

    public final void s2(aw[] awVarArr, int i, int i2, int i3, int[] iArr) {
        int i4;
        int i5;
        int i6;
        yv yvVar;
        int iE1;
        yv yvVar2;
        int iC1;
        int i7;
        if (i == 0) {
            return;
        }
        this.D1.clear();
        a aVar = new a(i2, this.Q, this.R, this.S, this.T, i3);
        this.D1.add(aVar);
        if (i2 == 0) {
            int i8 = 0;
            i4 = 0;
            int i9 = 0;
            int i10 = 0;
            while (i10 < i) {
                int i11 = i8 + 1;
                aw awVar = awVarArr[i10];
                int iP2 = p2(awVar, i3);
                if (awVar.C() == aw.b.MATCH_CONSTRAINT) {
                    i4++;
                }
                int i12 = i4;
                boolean z = (i9 == i3 || (this.w1 + i9) + iP2 > i3) && aVar.b != null;
                if ((z || i10 <= 0 || (i7 = this.B1) <= 0 || i11 <= i7) && !z) {
                    i9 = i10 > 0 ? i9 + this.w1 + iP2 : iP2;
                    i8 = 0;
                } else {
                    aVar = new a(i2, this.Q, this.R, this.S, this.T, i3);
                    aVar.i(i10);
                    this.D1.add(aVar);
                    i8 = i11;
                    i9 = iP2;
                }
                aVar.b(awVar);
                i10++;
                i4 = i12;
            }
        } else {
            int i13 = 0;
            i4 = 0;
            int i14 = 0;
            while (i14 < i) {
                aw awVar2 = awVarArr[i14];
                int iO2 = o2(awVar2, i3);
                if (awVar2.V() == aw.b.MATCH_CONSTRAINT) {
                    i4++;
                }
                int i15 = i4;
                boolean z2 = (i13 == i3 || (this.x1 + i13) + iO2 > i3) && aVar.b != null;
                if ((z2 || i14 <= 0 || (i5 = this.B1) <= 0 || i5 >= 0) && !z2) {
                    if (i14 > 0) {
                        i13 += this.x1 + iO2;
                    }
                    aVar.b(awVar2);
                    i14++;
                    i4 = i15;
                } else {
                    aVar = new a(i2, this.Q, this.R, this.S, this.T, i3);
                    aVar.i(i14);
                    this.D1.add(aVar);
                }
                i13 = iO2;
                aVar.b(awVar2);
                i14++;
                i4 = i15;
            }
        }
        int size = this.D1.size();
        yv yvVar3 = this.Q;
        yv yvVar4 = this.R;
        yv yvVar5 = this.S;
        yv yvVar6 = this.T;
        int iD1 = D1();
        int iF1 = F1();
        int iE12 = E1();
        int iC12 = C1();
        aw.b bVarC = C();
        aw.b bVar = aw.b.WRAP_CONTENT;
        boolean z3 = bVarC == bVar || V() == bVar;
        if (i4 > 0 && z3) {
            for (int i16 = 0; i16 < size; i16++) {
                a aVar2 = (a) this.D1.get(i16);
                if (i2 == 0) {
                    aVar2.g(i3 - aVar2.f());
                } else {
                    aVar2.g(i3 - aVar2.e());
                }
            }
        }
        int i17 = iF1;
        int i18 = iE12;
        int iE = 0;
        int iF = 0;
        int i19 = 0;
        int i20 = iD1;
        yv yvVar7 = yvVar4;
        yv yvVar8 = yvVar3;
        int i21 = iC12;
        while (i19 < size) {
            a aVar3 = (a) this.D1.get(i19);
            if (i2 == 0) {
                if (i19 < size - 1) {
                    yvVar2 = ((a) this.D1.get(i19 + 1)).b.R;
                    iC1 = 0;
                } else {
                    yvVar2 = this.T;
                    iC1 = C1();
                }
                yv yvVar9 = aVar3.b.T;
                yv yvVar10 = yvVar8;
                yv yvVar11 = yvVar8;
                int i22 = iE;
                yv yvVar12 = yvVar7;
                int i23 = iF;
                yv yvVar13 = yvVar5;
                yv yvVar14 = yvVar5;
                i6 = i19;
                aVar3.j(i2, yvVar10, yvVar12, yvVar13, yvVar2, i20, i17, i18, iC1, i3);
                int iMax = Math.max(i23, aVar3.f());
                iE = i22 + aVar3.e();
                if (i6 > 0) {
                    iE += this.x1;
                }
                yvVar8 = yvVar11;
                iF = iMax;
                i17 = 0;
                yvVar7 = yvVar9;
                yvVar = yvVar14;
                int i24 = iC1;
                yvVar6 = yvVar2;
                i21 = i24;
            } else {
                yv yvVar15 = yvVar8;
                int i25 = iE;
                int i26 = iF;
                i6 = i19;
                if (i6 < size - 1) {
                    yvVar = ((a) this.D1.get(i6 + 1)).b.Q;
                    iE1 = 0;
                } else {
                    yvVar = this.S;
                    iE1 = E1();
                }
                yv yvVar16 = aVar3.b.S;
                aVar3.j(i2, yvVar15, yvVar7, yvVar, yvVar6, i20, i17, iE1, i21, i3);
                iF = i26 + aVar3.f();
                int iMax2 = Math.max(i25, aVar3.e());
                if (i6 > 0) {
                    iF += this.w1;
                }
                iE = iMax2;
                i20 = 0;
                i18 = iE1;
                yvVar8 = yvVar16;
            }
            i19 = i6 + 1;
            yvVar5 = yvVar;
        }
        iArr[0] = iF;
        iArr[1] = iE;
    }

    public final void t2(aw[] awVarArr, int i, int i2, int i3, int[] iArr) {
        a aVar;
        if (i == 0) {
            return;
        }
        if (this.D1.size() == 0) {
            aVar = new a(i2, this.Q, this.R, this.S, this.T, i3);
            this.D1.add(aVar);
        } else {
            a aVar2 = (a) this.D1.get(0);
            aVar2.c();
            aVar = aVar2;
            aVar.j(i2, this.Q, this.R, this.S, this.T, D1(), F1(), E1(), C1(), i3);
        }
        for (int i4 = 0; i4 < i; i4++) {
            aVar.b(awVarArr[i4]);
        }
        iArr[0] = aVar.f();
        iArr[1] = aVar.e();
    }

    public void u2(float f) {
        this.s1 = f;
    }

    public void v2(int i) {
        this.m1 = i;
    }

    public void w2(float f) {
        this.t1 = f;
    }

    public void x2(int i) {
        this.n1 = i;
    }

    public void y2(int i) {
        this.y1 = i;
    }

    public void z2(float f) {
        this.q1 = f;
    }
}
