package defpackage;

import defpackage.aw;
import defpackage.fd;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class k20 {
    public bw a;
    public bw d;
    public boolean b = true;
    public boolean c = true;
    public ArrayList e = new ArrayList();
    public ArrayList f = new ArrayList();
    public fd.b g = null;
    public fd.a h = new fd.a();
    public ArrayList i = new ArrayList();

    public k20(bw bwVar) {
        this.a = bwVar;
        this.d = bwVar;
    }

    public final void a(l20 l20Var, int i, int i2, l20 l20Var2, ArrayList arrayList, fz1 fz1Var) {
        qo2 qo2Var = l20Var.d;
        if (qo2Var.c == null) {
            bw bwVar = this.a;
            if (qo2Var == bwVar.e || qo2Var == bwVar.f) {
                return;
            }
            if (fz1Var == null) {
                fz1Var = new fz1(qo2Var, i2);
                arrayList.add(fz1Var);
            }
            qo2Var.c = fz1Var;
            fz1Var.a(qo2Var);
            for (j20 j20Var : qo2Var.h.k) {
                if (j20Var instanceof l20) {
                    a((l20) j20Var, i, 0, l20Var2, arrayList, fz1Var);
                }
            }
            for (j20 j20Var2 : qo2Var.i.k) {
                if (j20Var2 instanceof l20) {
                    a((l20) j20Var2, i, 1, l20Var2, arrayList, fz1Var);
                }
            }
            if (i == 1 && (qo2Var instanceof xk2)) {
                for (j20 j20Var3 : ((xk2) qo2Var).k.k) {
                    if (j20Var3 instanceof l20) {
                        a((l20) j20Var3, i, 2, l20Var2, arrayList, fz1Var);
                    }
                }
            }
            for (l20 l20Var3 : qo2Var.h.l) {
                if (l20Var3 == l20Var2) {
                    fz1Var.b = true;
                }
                a(l20Var3, i, 0, l20Var2, arrayList, fz1Var);
            }
            for (l20 l20Var4 : qo2Var.i.l) {
                if (l20Var4 == l20Var2) {
                    fz1Var.b = true;
                }
                a(l20Var4, i, 1, l20Var2, arrayList, fz1Var);
            }
            if (i == 1 && (qo2Var instanceof xk2)) {
                Iterator it = ((xk2) qo2Var).k.l.iterator();
                while (it.hasNext()) {
                    a((l20) it.next(), i, 2, l20Var2, arrayList, fz1Var);
                }
            }
        }
    }

    public final boolean b(bw bwVar) {
        int iY;
        aw.b bVar;
        int iZ;
        aw.b bVar2;
        aw.b bVar3;
        aw.b bVar4;
        Iterator it = bwVar.V0.iterator();
        while (it.hasNext()) {
            aw awVar = (aw) it.next();
            aw.b[] bVarArr = awVar.b0;
            aw.b bVar5 = bVarArr[0];
            aw.b bVar6 = bVarArr[1];
            if (awVar.X() == 8) {
                awVar.a = true;
            } else {
                if (awVar.B < 1.0f && bVar5 == aw.b.MATCH_CONSTRAINT) {
                    awVar.w = 2;
                }
                if (awVar.E < 1.0f && bVar6 == aw.b.MATCH_CONSTRAINT) {
                    awVar.x = 2;
                }
                if (awVar.x() > 0.0f) {
                    aw.b bVar7 = aw.b.MATCH_CONSTRAINT;
                    if (bVar5 == bVar7 && (bVar6 == aw.b.WRAP_CONTENT || bVar6 == aw.b.FIXED)) {
                        awVar.w = 3;
                    } else if (bVar6 == bVar7 && (bVar5 == aw.b.WRAP_CONTENT || bVar5 == aw.b.FIXED)) {
                        awVar.x = 3;
                    } else if (bVar5 == bVar7 && bVar6 == bVar7) {
                        if (awVar.w == 0) {
                            awVar.w = 3;
                        }
                        if (awVar.x == 0) {
                            awVar.x = 3;
                        }
                    }
                }
                aw.b bVar8 = aw.b.MATCH_CONSTRAINT;
                if (bVar5 == bVar8 && awVar.w == 1 && (awVar.Q.f == null || awVar.S.f == null)) {
                    bVar5 = aw.b.WRAP_CONTENT;
                }
                aw.b bVar9 = bVar5;
                if (bVar6 == bVar8 && awVar.x == 1 && (awVar.R.f == null || awVar.T.f == null)) {
                    bVar6 = aw.b.WRAP_CONTENT;
                }
                aw.b bVar10 = bVar6;
                gm0 gm0Var = awVar.e;
                gm0Var.d = bVar9;
                int i = awVar.w;
                gm0Var.a = i;
                xk2 xk2Var = awVar.f;
                xk2Var.d = bVar10;
                int i2 = awVar.x;
                xk2Var.a = i2;
                aw.b bVar11 = aw.b.MATCH_PARENT;
                if ((bVar9 == bVar11 || bVar9 == aw.b.FIXED || bVar9 == aw.b.WRAP_CONTENT) && (bVar10 == bVar11 || bVar10 == aw.b.FIXED || bVar10 == aw.b.WRAP_CONTENT)) {
                    int iY2 = awVar.Y();
                    if (bVar9 == bVar11) {
                        iY = (bwVar.Y() - awVar.Q.g) - awVar.S.g;
                        bVar = aw.b.FIXED;
                    } else {
                        iY = iY2;
                        bVar = bVar9;
                    }
                    int iZ2 = awVar.z();
                    if (bVar10 == bVar11) {
                        iZ = (bwVar.z() - awVar.R.g) - awVar.T.g;
                        bVar2 = aw.b.FIXED;
                    } else {
                        iZ = iZ2;
                        bVar2 = bVar10;
                    }
                    l(awVar, bVar, iY, bVar2, iZ);
                    awVar.e.e.d(awVar.Y());
                    awVar.f.e.d(awVar.z());
                    awVar.a = true;
                } else {
                    if (bVar9 == bVar8 && (bVar10 == (bVar4 = aw.b.WRAP_CONTENT) || bVar10 == aw.b.FIXED)) {
                        if (i == 3) {
                            if (bVar10 == bVar4) {
                                l(awVar, bVar4, 0, bVar4, 0);
                            }
                            int iZ3 = awVar.z();
                            int i3 = (int) ((iZ3 * awVar.f0) + 0.5f);
                            aw.b bVar12 = aw.b.FIXED;
                            l(awVar, bVar12, i3, bVar12, iZ3);
                            awVar.e.e.d(awVar.Y());
                            awVar.f.e.d(awVar.z());
                            awVar.a = true;
                        } else if (i == 1) {
                            l(awVar, bVar4, 0, bVar10, 0);
                            awVar.e.e.m = awVar.Y();
                        } else if (i == 2) {
                            aw.b bVar13 = bwVar.b0[0];
                            aw.b bVar14 = aw.b.FIXED;
                            if (bVar13 == bVar14 || bVar13 == bVar11) {
                                l(awVar, bVar14, (int) ((awVar.B * bwVar.Y()) + 0.5f), bVar10, awVar.z());
                                awVar.e.e.d(awVar.Y());
                                awVar.f.e.d(awVar.z());
                                awVar.a = true;
                            }
                        } else {
                            yv[] yvVarArr = awVar.Y;
                            if (yvVarArr[0].f == null || yvVarArr[1].f == null) {
                                l(awVar, bVar4, 0, bVar10, 0);
                                awVar.e.e.d(awVar.Y());
                                awVar.f.e.d(awVar.z());
                                awVar.a = true;
                            }
                        }
                    }
                    if (bVar10 == bVar8 && (bVar9 == (bVar3 = aw.b.WRAP_CONTENT) || bVar9 == aw.b.FIXED)) {
                        if (i2 == 3) {
                            if (bVar9 == bVar3) {
                                l(awVar, bVar3, 0, bVar3, 0);
                            }
                            int iY3 = awVar.Y();
                            float f = awVar.f0;
                            if (awVar.y() == -1) {
                                f = 1.0f / f;
                            }
                            aw.b bVar15 = aw.b.FIXED;
                            l(awVar, bVar15, iY3, bVar15, (int) ((iY3 * f) + 0.5f));
                            awVar.e.e.d(awVar.Y());
                            awVar.f.e.d(awVar.z());
                            awVar.a = true;
                        } else if (i2 == 1) {
                            l(awVar, bVar9, 0, bVar3, 0);
                            awVar.f.e.m = awVar.z();
                        } else if (i2 == 2) {
                            aw.b bVar16 = bwVar.b0[1];
                            aw.b bVar17 = aw.b.FIXED;
                            if (bVar16 == bVar17 || bVar16 == bVar11) {
                                l(awVar, bVar9, awVar.Y(), bVar17, (int) ((awVar.E * bwVar.z()) + 0.5f));
                                awVar.e.e.d(awVar.Y());
                                awVar.f.e.d(awVar.z());
                                awVar.a = true;
                            }
                        } else {
                            yv[] yvVarArr2 = awVar.Y;
                            if (yvVarArr2[2].f == null || yvVarArr2[3].f == null) {
                                l(awVar, bVar3, 0, bVar10, 0);
                                awVar.e.e.d(awVar.Y());
                                awVar.f.e.d(awVar.z());
                                awVar.a = true;
                            }
                        }
                    }
                    if (bVar9 == bVar8 && bVar10 == bVar8) {
                        if (i == 1 || i2 == 1) {
                            aw.b bVar18 = aw.b.WRAP_CONTENT;
                            l(awVar, bVar18, 0, bVar18, 0);
                            awVar.e.e.m = awVar.Y();
                            awVar.f.e.m = awVar.z();
                        } else if (i2 == 2 && i == 2) {
                            aw.b[] bVarArr2 = bwVar.b0;
                            aw.b bVar19 = bVarArr2[0];
                            aw.b bVar20 = aw.b.FIXED;
                            if (bVar19 == bVar20 && bVarArr2[1] == bVar20) {
                                l(awVar, bVar20, (int) ((awVar.B * bwVar.Y()) + 0.5f), bVar20, (int) ((awVar.E * bwVar.z()) + 0.5f));
                                awVar.e.e.d(awVar.Y());
                                awVar.f.e.d(awVar.z());
                                awVar.a = true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public void c() {
        d(this.e);
        this.i.clear();
        fz1.h = 0;
        i(this.a.e, 0, this.i);
        i(this.a.f, 1, this.i);
        this.b = false;
    }

    public void d(ArrayList arrayList) {
        arrayList.clear();
        this.d.e.f();
        this.d.f.f();
        arrayList.add(this.d.e);
        arrayList.add(this.d.f);
        Iterator it = this.d.V0.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            aw awVar = (aw) it.next();
            if (awVar instanceof uk0) {
                arrayList.add(new vk0(awVar));
            } else {
                if (awVar.k0()) {
                    if (awVar.c == null) {
                        awVar.c = new sq(awVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(awVar.c);
                } else {
                    arrayList.add(awVar.e);
                }
                if (awVar.m0()) {
                    if (awVar.d == null) {
                        awVar.d = new sq(awVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(awVar.d);
                } else {
                    arrayList.add(awVar.f);
                }
                if (awVar instanceof ql0) {
                    arrayList.add(new pl0(awVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((qo2) it2.next()).f();
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            qo2 qo2Var = (qo2) it3.next();
            if (qo2Var.b != this.d) {
                qo2Var.d();
            }
        }
    }

    public final int e(bw bwVar, int i) {
        int size = this.i.size();
        long jMax = 0;
        for (int i2 = 0; i2 < size; i2++) {
            jMax = Math.max(jMax, ((fz1) this.i.get(i2)).b(bwVar, i));
        }
        return (int) jMax;
    }

    public boolean f(boolean z) {
        boolean z2;
        boolean z3 = true;
        boolean z4 = z & true;
        if (this.b || this.c) {
            Iterator it = this.a.V0.iterator();
            while (it.hasNext()) {
                aw awVar = (aw) it.next();
                awVar.p();
                awVar.a = false;
                awVar.e.r();
                awVar.f.q();
            }
            this.a.p();
            bw bwVar = this.a;
            bwVar.a = false;
            bwVar.e.r();
            this.a.f.q();
            this.c = false;
        }
        if (b(this.d)) {
            return false;
        }
        this.a.q1(0);
        this.a.r1(0);
        aw.b bVarW = this.a.w(0);
        aw.b bVarW2 = this.a.w(1);
        if (this.b) {
            c();
        }
        int iZ = this.a.Z();
        int iA0 = this.a.a0();
        this.a.e.h.d(iZ);
        this.a.f.h.d(iA0);
        m();
        aw.b bVar = aw.b.WRAP_CONTENT;
        if (bVarW == bVar || bVarW2 == bVar) {
            if (z4) {
                Iterator it2 = this.e.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (!((qo2) it2.next()).m()) {
                        z4 = false;
                        break;
                    }
                }
            }
            if (z4 && bVarW == aw.b.WRAP_CONTENT) {
                this.a.T0(aw.b.FIXED);
                bw bwVar2 = this.a;
                bwVar2.o1(e(bwVar2, 0));
                bw bwVar3 = this.a;
                bwVar3.e.e.d(bwVar3.Y());
            }
            if (z4 && bVarW2 == aw.b.WRAP_CONTENT) {
                this.a.k1(aw.b.FIXED);
                bw bwVar4 = this.a;
                bwVar4.P0(e(bwVar4, 1));
                bw bwVar5 = this.a;
                bwVar5.f.e.d(bwVar5.z());
            }
        }
        bw bwVar6 = this.a;
        aw.b bVar2 = bwVar6.b0[0];
        aw.b bVar3 = aw.b.FIXED;
        if (bVar2 == bVar3 || bVar2 == aw.b.MATCH_PARENT) {
            int iY = bwVar6.Y() + iZ;
            this.a.e.i.d(iY);
            this.a.e.e.d(iY - iZ);
            m();
            bw bwVar7 = this.a;
            aw.b bVar4 = bwVar7.b0[1];
            if (bVar4 == bVar3 || bVar4 == aw.b.MATCH_PARENT) {
                int iZ2 = bwVar7.z() + iA0;
                this.a.f.i.d(iZ2);
                this.a.f.e.d(iZ2 - iA0);
            }
            m();
            z2 = true;
        } else {
            z2 = false;
        }
        Iterator it3 = this.e.iterator();
        while (it3.hasNext()) {
            qo2 qo2Var = (qo2) it3.next();
            if (qo2Var.b != this.a || qo2Var.g) {
                qo2Var.e();
            }
        }
        Iterator it4 = this.e.iterator();
        while (it4.hasNext()) {
            qo2 qo2Var2 = (qo2) it4.next();
            if (z2 || qo2Var2.b != this.a) {
                if (!qo2Var2.h.j || ((!qo2Var2.i.j && !(qo2Var2 instanceof vk0)) || (!qo2Var2.e.j && !(qo2Var2 instanceof sq) && !(qo2Var2 instanceof vk0)))) {
                    z3 = false;
                    break;
                }
            }
        }
        this.a.T0(bVarW);
        this.a.k1(bVarW2);
        return z3;
    }

    public boolean g(boolean z) {
        if (this.b) {
            Iterator it = this.a.V0.iterator();
            while (it.hasNext()) {
                aw awVar = (aw) it.next();
                awVar.p();
                awVar.a = false;
                gm0 gm0Var = awVar.e;
                gm0Var.e.j = false;
                gm0Var.g = false;
                gm0Var.r();
                xk2 xk2Var = awVar.f;
                xk2Var.e.j = false;
                xk2Var.g = false;
                xk2Var.q();
            }
            this.a.p();
            bw bwVar = this.a;
            bwVar.a = false;
            gm0 gm0Var2 = bwVar.e;
            gm0Var2.e.j = false;
            gm0Var2.g = false;
            gm0Var2.r();
            xk2 xk2Var2 = this.a.f;
            xk2Var2.e.j = false;
            xk2Var2.g = false;
            xk2Var2.q();
            c();
        }
        if (b(this.d)) {
            return false;
        }
        this.a.q1(0);
        this.a.r1(0);
        this.a.e.h.d(0);
        this.a.f.h.d(0);
        return true;
    }

    public boolean h(boolean z, int i) {
        boolean z2;
        aw.b bVar;
        boolean z3 = true;
        boolean z4 = z & true;
        aw.b bVarW = this.a.w(0);
        aw.b bVarW2 = this.a.w(1);
        int iZ = this.a.Z();
        int iA0 = this.a.a0();
        if (z4 && (bVarW == (bVar = aw.b.WRAP_CONTENT) || bVarW2 == bVar)) {
            Iterator it = this.e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                qo2 qo2Var = (qo2) it.next();
                if (qo2Var.f == i && !qo2Var.m()) {
                    z4 = false;
                    break;
                }
            }
            if (i == 0) {
                if (z4 && bVarW == aw.b.WRAP_CONTENT) {
                    this.a.T0(aw.b.FIXED);
                    bw bwVar = this.a;
                    bwVar.o1(e(bwVar, 0));
                    bw bwVar2 = this.a;
                    bwVar2.e.e.d(bwVar2.Y());
                }
            } else if (z4 && bVarW2 == aw.b.WRAP_CONTENT) {
                this.a.k1(aw.b.FIXED);
                bw bwVar3 = this.a;
                bwVar3.P0(e(bwVar3, 1));
                bw bwVar4 = this.a;
                bwVar4.f.e.d(bwVar4.z());
            }
        }
        if (i == 0) {
            bw bwVar5 = this.a;
            aw.b bVar2 = bwVar5.b0[0];
            if (bVar2 == aw.b.FIXED || bVar2 == aw.b.MATCH_PARENT) {
                int iY = bwVar5.Y() + iZ;
                this.a.e.i.d(iY);
                this.a.e.e.d(iY - iZ);
                z2 = true;
            }
            z2 = false;
        } else {
            bw bwVar6 = this.a;
            aw.b bVar3 = bwVar6.b0[1];
            if (bVar3 == aw.b.FIXED || bVar3 == aw.b.MATCH_PARENT) {
                int iZ2 = bwVar6.z() + iA0;
                this.a.f.i.d(iZ2);
                this.a.f.e.d(iZ2 - iA0);
                z2 = true;
            }
            z2 = false;
        }
        m();
        Iterator it2 = this.e.iterator();
        while (it2.hasNext()) {
            qo2 qo2Var2 = (qo2) it2.next();
            if (qo2Var2.f == i && (qo2Var2.b != this.a || qo2Var2.g)) {
                qo2Var2.e();
            }
        }
        Iterator it3 = this.e.iterator();
        while (it3.hasNext()) {
            qo2 qo2Var3 = (qo2) it3.next();
            if (qo2Var3.f == i && (z2 || qo2Var3.b != this.a)) {
                if (!qo2Var3.h.j || !qo2Var3.i.j || (!(qo2Var3 instanceof sq) && !qo2Var3.e.j)) {
                    z3 = false;
                    break;
                }
            }
        }
        this.a.T0(bVarW);
        this.a.k1(bVarW2);
        return z3;
    }

    public final void i(qo2 qo2Var, int i, ArrayList arrayList) {
        for (j20 j20Var : qo2Var.h.k) {
            if (j20Var instanceof l20) {
                a((l20) j20Var, i, 0, qo2Var.i, arrayList, null);
            } else if (j20Var instanceof qo2) {
                a(((qo2) j20Var).h, i, 0, qo2Var.i, arrayList, null);
            }
        }
        for (j20 j20Var2 : qo2Var.i.k) {
            if (j20Var2 instanceof l20) {
                a((l20) j20Var2, i, 1, qo2Var.h, arrayList, null);
            } else if (j20Var2 instanceof qo2) {
                a(((qo2) j20Var2).i, i, 1, qo2Var.h, arrayList, null);
            }
        }
        if (i == 1) {
            for (j20 j20Var3 : ((xk2) qo2Var).k.k) {
                if (j20Var3 instanceof l20) {
                    a((l20) j20Var3, i, 2, null, arrayList, null);
                }
            }
        }
    }

    public void j() {
        this.b = true;
    }

    public void k() {
        this.c = true;
    }

    public final void l(aw awVar, aw.b bVar, int i, aw.b bVar2, int i2) {
        fd.a aVar = this.h;
        aVar.a = bVar;
        aVar.b = bVar2;
        aVar.c = i;
        aVar.d = i2;
        this.g.b(awVar, aVar);
        awVar.o1(this.h.e);
        awVar.P0(this.h.f);
        awVar.O0(this.h.h);
        awVar.E0(this.h.g);
    }

    public void m() {
        w30 w30Var;
        Iterator it = this.a.V0.iterator();
        while (it.hasNext()) {
            aw awVar = (aw) it.next();
            if (!awVar.a) {
                aw.b[] bVarArr = awVar.b0;
                boolean z = false;
                aw.b bVar = bVarArr[0];
                aw.b bVar2 = bVarArr[1];
                int i = awVar.w;
                int i2 = awVar.x;
                aw.b bVar3 = aw.b.WRAP_CONTENT;
                boolean z2 = bVar == bVar3 || (bVar == aw.b.MATCH_CONSTRAINT && i == 1);
                if (bVar2 == bVar3 || (bVar2 == aw.b.MATCH_CONSTRAINT && i2 == 1)) {
                    z = true;
                }
                w30 w30Var2 = awVar.e.e;
                boolean z3 = w30Var2.j;
                w30 w30Var3 = awVar.f.e;
                boolean z4 = w30Var3.j;
                if (z3 && z4) {
                    aw.b bVar4 = aw.b.FIXED;
                    l(awVar, bVar4, w30Var2.g, bVar4, w30Var3.g);
                    awVar.a = true;
                } else if (z3 && z) {
                    l(awVar, aw.b.FIXED, w30Var2.g, bVar3, w30Var3.g);
                    if (bVar2 == aw.b.MATCH_CONSTRAINT) {
                        awVar.f.e.m = awVar.z();
                    } else {
                        awVar.f.e.d(awVar.z());
                        awVar.a = true;
                    }
                } else if (z4 && z2) {
                    l(awVar, bVar3, w30Var2.g, aw.b.FIXED, w30Var3.g);
                    if (bVar == aw.b.MATCH_CONSTRAINT) {
                        awVar.e.e.m = awVar.Y();
                    } else {
                        awVar.e.e.d(awVar.Y());
                        awVar.a = true;
                    }
                }
                if (awVar.a && (w30Var = awVar.f.l) != null) {
                    w30Var.d(awVar.r());
                }
            }
        }
    }

    public void n(fd.b bVar) {
        this.g = bVar;
    }
}
