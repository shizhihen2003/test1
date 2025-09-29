package defpackage;

import defpackage.aw;
import defpackage.fd;
import defpackage.yv;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class z30 {
    public static fd.a a = new fd.a();
    public static int b = 0;
    public static int c = 0;

    public static boolean a(int i, aw awVar) {
        aw.b bVar;
        aw.b bVar2;
        aw.b bVarC = awVar.C();
        aw.b bVarV = awVar.V();
        bw bwVar = awVar.M() != null ? (bw) awVar.M() : null;
        if (bwVar != null) {
            bwVar.C();
            aw.b bVar3 = aw.b.FIXED;
        }
        if (bwVar != null) {
            bwVar.V();
            aw.b bVar4 = aw.b.FIXED;
        }
        aw.b bVar5 = aw.b.FIXED;
        boolean z = bVarC == bVar5 || awVar.p0() || bVarC == aw.b.WRAP_CONTENT || (bVarC == (bVar2 = aw.b.MATCH_CONSTRAINT) && awVar.w == 0 && awVar.f0 == 0.0f && awVar.c0(0)) || (bVarC == bVar2 && awVar.w == 1 && awVar.f0(0, awVar.Y()));
        boolean z2 = bVarV == bVar5 || awVar.q0() || bVarV == aw.b.WRAP_CONTENT || (bVarV == (bVar = aw.b.MATCH_CONSTRAINT) && awVar.x == 0 && awVar.f0 == 0.0f && awVar.c0(1)) || (bVarV == bVar && awVar.x == 1 && awVar.f0(1, awVar.z()));
        if (awVar.f0 <= 0.0f || !(z || z2)) {
            return z && z2;
        }
        return true;
    }

    public static void b(int i, aw awVar, fd.b bVar, boolean z) {
        yv yvVar;
        yv yvVar2;
        yv yvVar3;
        yv yvVar4;
        if (awVar.i0()) {
            return;
        }
        boolean z2 = true;
        b++;
        if (!(awVar instanceof bw) && awVar.o0()) {
            int i2 = i + 1;
            if (a(i2, awVar)) {
                bw.X1(i2, awVar, bVar, new fd.a(), fd.a.k);
            }
        }
        yv yvVarQ = awVar.q(yv.b.LEFT);
        yv yvVarQ2 = awVar.q(yv.b.RIGHT);
        int iE = yvVarQ.e();
        int iE2 = yvVarQ2.e();
        if (yvVarQ.d() != null && yvVarQ.n()) {
            Iterator it = yvVarQ.d().iterator();
            while (it.hasNext()) {
                yv yvVar5 = (yv) it.next();
                aw awVar2 = yvVar5.d;
                int i3 = i + 1;
                boolean zA = a(i3, awVar2);
                if (awVar2.o0() && zA) {
                    bw.X1(i3, awVar2, bVar, new fd.a(), fd.a.k);
                }
                boolean z3 = ((yvVar5 == awVar2.Q && (yvVar4 = awVar2.S.f) != null && yvVar4.n()) || (yvVar5 == awVar2.S && (yvVar3 = awVar2.Q.f) != null && yvVar3.n())) ? z2 : false;
                aw.b bVarC = awVar2.C();
                aw.b bVar2 = aw.b.MATCH_CONSTRAINT;
                if (bVarC != bVar2 || zA) {
                    if (!awVar2.o0()) {
                        yv yvVar6 = awVar2.Q;
                        if (yvVar5 == yvVar6 && awVar2.S.f == null) {
                            int iF = yvVar6.f() + iE;
                            awVar2.J0(iF, awVar2.Y() + iF);
                            b(i3, awVar2, bVar, z);
                        } else {
                            yv yvVar7 = awVar2.S;
                            if (yvVar5 == yvVar7 && yvVar6.f == null) {
                                int iF2 = iE - yvVar7.f();
                                awVar2.J0(iF2 - awVar2.Y(), iF2);
                                b(i3, awVar2, bVar, z);
                            } else if (z3 && !awVar2.k0()) {
                                d(i3, bVar, awVar2, z);
                            }
                        }
                    }
                } else if (awVar2.C() == bVar2 && awVar2.A >= 0 && awVar2.z >= 0 && ((awVar2.X() == 8 || (awVar2.w == 0 && awVar2.x() == 0.0f)) && !awVar2.k0() && !awVar2.n0() && z3 && !awVar2.k0())) {
                    e(i3, awVar, bVar, awVar2, z);
                }
                z2 = true;
            }
        }
        if (awVar instanceof uk0) {
            return;
        }
        if (yvVarQ2.d() != null && yvVarQ2.n()) {
            Iterator it2 = yvVarQ2.d().iterator();
            while (it2.hasNext()) {
                yv yvVar8 = (yv) it2.next();
                aw awVar3 = yvVar8.d;
                int i4 = i + 1;
                boolean zA2 = a(i4, awVar3);
                if (awVar3.o0() && zA2) {
                    bw.X1(i4, awVar3, bVar, new fd.a(), fd.a.k);
                }
                boolean z4 = (yvVar8 == awVar3.Q && (yvVar2 = awVar3.S.f) != null && yvVar2.n()) || (yvVar8 == awVar3.S && (yvVar = awVar3.Q.f) != null && yvVar.n());
                aw.b bVarC2 = awVar3.C();
                aw.b bVar3 = aw.b.MATCH_CONSTRAINT;
                if (bVarC2 != bVar3 || zA2) {
                    if (!awVar3.o0()) {
                        yv yvVar9 = awVar3.Q;
                        if (yvVar8 == yvVar9 && awVar3.S.f == null) {
                            int iF3 = yvVar9.f() + iE2;
                            awVar3.J0(iF3, awVar3.Y() + iF3);
                            b(i4, awVar3, bVar, z);
                        } else {
                            yv yvVar10 = awVar3.S;
                            if (yvVar8 == yvVar10 && yvVar9.f == null) {
                                int iF4 = iE2 - yvVar10.f();
                                awVar3.J0(iF4 - awVar3.Y(), iF4);
                                b(i4, awVar3, bVar, z);
                            } else if (z4 && !awVar3.k0()) {
                                d(i4, bVar, awVar3, z);
                            }
                        }
                    }
                } else if (awVar3.C() == bVar3 && awVar3.A >= 0 && awVar3.z >= 0 && (awVar3.X() == 8 || (awVar3.w == 0 && awVar3.x() == 0.0f))) {
                    if (!awVar3.k0() && !awVar3.n0() && z4 && !awVar3.k0()) {
                        e(i4, awVar, bVar, awVar3, z);
                    }
                }
            }
        }
        awVar.s0();
    }

    public static void c(int i, rb rbVar, fd.b bVar, int i2, boolean z) {
        if (rbVar.x1()) {
            if (i2 == 0) {
                b(i + 1, rbVar, bVar, z);
            } else {
                i(i + 1, rbVar, bVar);
            }
        }
    }

    public static void d(int i, fd.b bVar, aw awVar, boolean z) {
        float fA = awVar.A();
        int iE = awVar.Q.f.e();
        int iE2 = awVar.S.f.e();
        int iF = awVar.Q.f() + iE;
        int iF2 = iE2 - awVar.S.f();
        if (iE == iE2) {
            fA = 0.5f;
        } else {
            iE = iF;
            iE2 = iF2;
        }
        int iY = awVar.Y();
        int i2 = (iE2 - iE) - iY;
        if (iE > iE2) {
            i2 = (iE - iE2) - iY;
        }
        int i3 = ((int) (i2 > 0 ? (fA * i2) + 0.5f : fA * i2)) + iE;
        int i4 = i3 + iY;
        if (iE > iE2) {
            i4 = i3 - iY;
        }
        awVar.J0(i3, i4);
        b(i + 1, awVar, bVar, z);
    }

    public static void e(int i, aw awVar, fd.b bVar, aw awVar2, boolean z) {
        float fA = awVar2.A();
        int iE = awVar2.Q.f.e() + awVar2.Q.f();
        int iE2 = awVar2.S.f.e() - awVar2.S.f();
        if (iE2 >= iE) {
            int iY = awVar2.Y();
            if (awVar2.X() != 8) {
                int i2 = awVar2.w;
                if (i2 == 2) {
                    iY = (int) (awVar2.A() * 0.5f * (awVar instanceof bw ? awVar.Y() : awVar.M().Y()));
                } else if (i2 == 0) {
                    iY = iE2 - iE;
                }
                iY = Math.max(awVar2.z, iY);
                int i3 = awVar2.A;
                if (i3 > 0) {
                    iY = Math.min(i3, iY);
                }
            }
            int i4 = iE + ((int) ((fA * ((iE2 - iE) - iY)) + 0.5f));
            awVar2.J0(i4, iY + i4);
            b(i + 1, awVar2, bVar, z);
        }
    }

    public static void f(int i, fd.b bVar, aw awVar) {
        float fT = awVar.T();
        int iE = awVar.R.f.e();
        int iE2 = awVar.T.f.e();
        int iF = awVar.R.f() + iE;
        int iF2 = iE2 - awVar.T.f();
        if (iE == iE2) {
            fT = 0.5f;
        } else {
            iE = iF;
            iE2 = iF2;
        }
        int iZ = awVar.z();
        int i2 = (iE2 - iE) - iZ;
        if (iE > iE2) {
            i2 = (iE - iE2) - iZ;
        }
        int i3 = (int) (i2 > 0 ? (fT * i2) + 0.5f : fT * i2);
        int i4 = iE + i3;
        int i5 = i4 + iZ;
        if (iE > iE2) {
            i4 = iE - i3;
            i5 = i4 - iZ;
        }
        awVar.M0(i4, i5);
        i(i + 1, awVar, bVar);
    }

    public static void g(int i, aw awVar, fd.b bVar, aw awVar2) {
        float fT = awVar2.T();
        int iE = awVar2.R.f.e() + awVar2.R.f();
        int iE2 = awVar2.T.f.e() - awVar2.T.f();
        if (iE2 >= iE) {
            int iZ = awVar2.z();
            if (awVar2.X() != 8) {
                int i2 = awVar2.x;
                if (i2 == 2) {
                    iZ = (int) (fT * 0.5f * (awVar instanceof bw ? awVar.z() : awVar.M().z()));
                } else if (i2 == 0) {
                    iZ = iE2 - iE;
                }
                iZ = Math.max(awVar2.C, iZ);
                int i3 = awVar2.D;
                if (i3 > 0) {
                    iZ = Math.min(i3, iZ);
                }
            }
            int i4 = iE + ((int) ((fT * ((iE2 - iE) - iZ)) + 0.5f));
            awVar2.M0(i4, iZ + i4);
            i(i + 1, awVar2, bVar);
        }
    }

    public static void h(bw bwVar, fd.b bVar) {
        aw.b bVarC = bwVar.C();
        aw.b bVarV = bwVar.V();
        b = 0;
        c = 0;
        bwVar.y0();
        ArrayList arrayListV1 = bwVar.v1();
        int size = arrayListV1.size();
        for (int i = 0; i < size; i++) {
            ((aw) arrayListV1.get(i)).y0();
        }
        boolean zU1 = bwVar.U1();
        if (bVarC == aw.b.FIXED) {
            bwVar.J0(0, bwVar.Y());
        } else {
            bwVar.K0(0);
        }
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            aw awVar = (aw) arrayListV1.get(i2);
            if (awVar instanceof uk0) {
                uk0 uk0Var = (uk0) awVar;
                if (uk0Var.w1() == 1) {
                    if (uk0Var.x1() != -1) {
                        uk0Var.A1(uk0Var.x1());
                    } else if (uk0Var.y1() != -1 && bwVar.p0()) {
                        uk0Var.A1(bwVar.Y() - uk0Var.y1());
                    } else if (bwVar.p0()) {
                        uk0Var.A1((int) ((uk0Var.z1() * bwVar.Y()) + 0.5f));
                    }
                    z = true;
                }
            } else if ((awVar instanceof rb) && ((rb) awVar).B1() == 0) {
                z2 = true;
            }
        }
        if (z) {
            for (int i3 = 0; i3 < size; i3++) {
                aw awVar2 = (aw) arrayListV1.get(i3);
                if (awVar2 instanceof uk0) {
                    uk0 uk0Var2 = (uk0) awVar2;
                    if (uk0Var2.w1() == 1) {
                        b(0, uk0Var2, bVar, zU1);
                    }
                }
            }
        }
        b(0, bwVar, bVar, zU1);
        if (z2) {
            for (int i4 = 0; i4 < size; i4++) {
                aw awVar3 = (aw) arrayListV1.get(i4);
                if (awVar3 instanceof rb) {
                    rb rbVar = (rb) awVar3;
                    if (rbVar.B1() == 0) {
                        c(0, rbVar, bVar, 0, zU1);
                    }
                }
            }
        }
        if (bVarV == aw.b.FIXED) {
            bwVar.M0(0, bwVar.z());
        } else {
            bwVar.L0(0);
        }
        boolean z3 = false;
        boolean z4 = false;
        for (int i5 = 0; i5 < size; i5++) {
            aw awVar4 = (aw) arrayListV1.get(i5);
            if (awVar4 instanceof uk0) {
                uk0 uk0Var3 = (uk0) awVar4;
                if (uk0Var3.w1() == 0) {
                    if (uk0Var3.x1() != -1) {
                        uk0Var3.A1(uk0Var3.x1());
                    } else if (uk0Var3.y1() != -1 && bwVar.q0()) {
                        uk0Var3.A1(bwVar.z() - uk0Var3.y1());
                    } else if (bwVar.q0()) {
                        uk0Var3.A1((int) ((uk0Var3.z1() * bwVar.z()) + 0.5f));
                    }
                    z3 = true;
                }
            } else if ((awVar4 instanceof rb) && ((rb) awVar4).B1() == 1) {
                z4 = true;
            }
        }
        if (z3) {
            for (int i6 = 0; i6 < size; i6++) {
                aw awVar5 = (aw) arrayListV1.get(i6);
                if (awVar5 instanceof uk0) {
                    uk0 uk0Var4 = (uk0) awVar5;
                    if (uk0Var4.w1() == 0) {
                        i(1, uk0Var4, bVar);
                    }
                }
            }
        }
        i(0, bwVar, bVar);
        if (z4) {
            for (int i7 = 0; i7 < size; i7++) {
                aw awVar6 = (aw) arrayListV1.get(i7);
                if (awVar6 instanceof rb) {
                    rb rbVar2 = (rb) awVar6;
                    if (rbVar2.B1() == 1) {
                        c(0, rbVar2, bVar, 1, zU1);
                    }
                }
            }
        }
        for (int i8 = 0; i8 < size; i8++) {
            aw awVar7 = (aw) arrayListV1.get(i8);
            if (awVar7.o0() && a(0, awVar7)) {
                bw.X1(0, awVar7, bVar, a, fd.a.k);
                if (!(awVar7 instanceof uk0)) {
                    b(0, awVar7, bVar, zU1);
                    i(0, awVar7, bVar);
                } else if (((uk0) awVar7).w1() == 0) {
                    i(0, awVar7, bVar);
                } else {
                    b(0, awVar7, bVar, zU1);
                }
            }
        }
    }

    public static void i(int i, aw awVar, fd.b bVar) {
        yv yvVar;
        yv yvVar2;
        yv yvVar3;
        yv yvVar4;
        if (awVar.r0()) {
            return;
        }
        c++;
        if (!(awVar instanceof bw) && awVar.o0()) {
            int i2 = i + 1;
            if (a(i2, awVar)) {
                bw.X1(i2, awVar, bVar, new fd.a(), fd.a.k);
            }
        }
        yv yvVarQ = awVar.q(yv.b.TOP);
        yv yvVarQ2 = awVar.q(yv.b.BOTTOM);
        int iE = yvVarQ.e();
        int iE2 = yvVarQ2.e();
        if (yvVarQ.d() != null && yvVarQ.n()) {
            Iterator it = yvVarQ.d().iterator();
            while (it.hasNext()) {
                yv yvVar5 = (yv) it.next();
                aw awVar2 = yvVar5.d;
                int i3 = i + 1;
                boolean zA = a(i3, awVar2);
                if (awVar2.o0() && zA) {
                    bw.X1(i3, awVar2, bVar, new fd.a(), fd.a.k);
                }
                boolean z = (yvVar5 == awVar2.R && (yvVar4 = awVar2.T.f) != null && yvVar4.n()) || (yvVar5 == awVar2.T && (yvVar3 = awVar2.R.f) != null && yvVar3.n());
                aw.b bVarV = awVar2.V();
                aw.b bVar2 = aw.b.MATCH_CONSTRAINT;
                if (bVarV != bVar2 || zA) {
                    if (!awVar2.o0()) {
                        yv yvVar6 = awVar2.R;
                        if (yvVar5 == yvVar6 && awVar2.T.f == null) {
                            int iF = yvVar6.f() + iE;
                            awVar2.M0(iF, awVar2.z() + iF);
                            i(i3, awVar2, bVar);
                        } else {
                            yv yvVar7 = awVar2.T;
                            if (yvVar5 == yvVar7 && yvVar6.f == null) {
                                int iF2 = iE - yvVar7.f();
                                awVar2.M0(iF2 - awVar2.z(), iF2);
                                i(i3, awVar2, bVar);
                            } else if (z && !awVar2.m0()) {
                                f(i3, bVar, awVar2);
                            }
                        }
                    }
                } else if (awVar2.V() == bVar2 && awVar2.D >= 0 && awVar2.C >= 0 && (awVar2.X() == 8 || (awVar2.x == 0 && awVar2.x() == 0.0f))) {
                    if (!awVar2.m0() && !awVar2.n0() && z && !awVar2.m0()) {
                        g(i3, awVar, bVar, awVar2);
                    }
                }
            }
        }
        if (awVar instanceof uk0) {
            return;
        }
        if (yvVarQ2.d() != null && yvVarQ2.n()) {
            Iterator it2 = yvVarQ2.d().iterator();
            while (it2.hasNext()) {
                yv yvVar8 = (yv) it2.next();
                aw awVar3 = yvVar8.d;
                int i4 = i + 1;
                boolean zA2 = a(i4, awVar3);
                if (awVar3.o0() && zA2) {
                    bw.X1(i4, awVar3, bVar, new fd.a(), fd.a.k);
                }
                boolean z2 = (yvVar8 == awVar3.R && (yvVar2 = awVar3.T.f) != null && yvVar2.n()) || (yvVar8 == awVar3.T && (yvVar = awVar3.R.f) != null && yvVar.n());
                aw.b bVarV2 = awVar3.V();
                aw.b bVar3 = aw.b.MATCH_CONSTRAINT;
                if (bVarV2 != bVar3 || zA2) {
                    if (!awVar3.o0()) {
                        yv yvVar9 = awVar3.R;
                        if (yvVar8 == yvVar9 && awVar3.T.f == null) {
                            int iF3 = yvVar9.f() + iE2;
                            awVar3.M0(iF3, awVar3.z() + iF3);
                            i(i4, awVar3, bVar);
                        } else {
                            yv yvVar10 = awVar3.T;
                            if (yvVar8 == yvVar10 && yvVar9.f == null) {
                                int iF4 = iE2 - yvVar10.f();
                                awVar3.M0(iF4 - awVar3.z(), iF4);
                                i(i4, awVar3, bVar);
                            } else if (z2 && !awVar3.m0()) {
                                f(i4, bVar, awVar3);
                            }
                        }
                    }
                } else if (awVar3.V() == bVar3 && awVar3.D >= 0 && awVar3.C >= 0 && (awVar3.X() == 8 || (awVar3.x == 0 && awVar3.x() == 0.0f))) {
                    if (!awVar3.m0() && !awVar3.n0() && z2 && !awVar3.m0()) {
                        g(i4, awVar, bVar, awVar3);
                    }
                }
            }
        }
        yv yvVarQ3 = awVar.q(yv.b.BASELINE);
        if (yvVarQ3.d() != null && yvVarQ3.n()) {
            int iE3 = yvVarQ3.e();
            Iterator it3 = yvVarQ3.d().iterator();
            while (it3.hasNext()) {
                yv yvVar11 = (yv) it3.next();
                aw awVar4 = yvVar11.d;
                int i5 = i + 1;
                boolean zA3 = a(i5, awVar4);
                if (awVar4.o0() && zA3) {
                    bw.X1(i5, awVar4, bVar, new fd.a(), fd.a.k);
                }
                if (awVar4.V() != aw.b.MATCH_CONSTRAINT || zA3) {
                    if (!awVar4.o0() && yvVar11 == awVar4.U) {
                        awVar4.I0(yvVar11.f() + iE3);
                        i(i5, awVar4, bVar);
                    }
                }
            }
        }
        awVar.t0();
    }
}
