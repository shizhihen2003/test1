package defpackage;

import cn.leancloud.utils.NotificationCompat;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import defpackage.aw;
import defpackage.fd;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class bw extends no2 {
    public int Y0;
    public int c1;
    public int d1;
    public int e1;
    public int f1;
    public fd W0 = new fd(this);
    public k20 X0 = new k20(this);
    public fd.b Z0 = null;
    public boolean a1 = false;
    public z11 b1 = new z11();
    public int g1 = 0;
    public int h1 = 0;
    public rq[] i1 = new rq[4];
    public rq[] j1 = new rq[4];
    public boolean k1 = false;
    public boolean l1 = false;
    public boolean m1 = false;
    public int n1 = 0;
    public int o1 = 0;
    public int p1 = 257;
    public boolean q1 = false;
    public boolean r1 = false;
    public boolean s1 = false;
    public int t1 = 0;
    public WeakReference u1 = null;
    public WeakReference v1 = null;
    public WeakReference w1 = null;
    public WeakReference x1 = null;
    public HashSet y1 = new HashSet();
    public fd.a z1 = new fd.a();

    public static boolean X1(int i, aw awVar, fd.b bVar, fd.a aVar, int i2) {
        int i3;
        int i4;
        if (bVar == null) {
            return false;
        }
        if (awVar.X() == 8 || (awVar instanceof uk0) || (awVar instanceof rb)) {
            aVar.e = 0;
            aVar.f = 0;
            return false;
        }
        aVar.a = awVar.C();
        aVar.b = awVar.V();
        aVar.c = awVar.Y();
        aVar.d = awVar.z();
        aVar.i = false;
        aVar.j = i2;
        aw.b bVar2 = aVar.a;
        aw.b bVar3 = aw.b.MATCH_CONSTRAINT;
        boolean z = bVar2 == bVar3;
        boolean z2 = aVar.b == bVar3;
        boolean z3 = z && awVar.f0 > 0.0f;
        boolean z4 = z2 && awVar.f0 > 0.0f;
        if (z && awVar.c0(0) && awVar.w == 0 && !z3) {
            aVar.a = aw.b.WRAP_CONTENT;
            if (z2 && awVar.x == 0) {
                aVar.a = aw.b.FIXED;
            }
            z = false;
        }
        if (z2 && awVar.c0(1) && awVar.x == 0 && !z4) {
            aVar.b = aw.b.WRAP_CONTENT;
            if (z && awVar.w == 0) {
                aVar.b = aw.b.FIXED;
            }
            z2 = false;
        }
        if (awVar.p0()) {
            aVar.a = aw.b.FIXED;
            z = false;
        }
        if (awVar.q0()) {
            aVar.b = aw.b.FIXED;
            z2 = false;
        }
        if (z3) {
            if (awVar.y[0] == 4) {
                aVar.a = aw.b.FIXED;
            } else if (!z2) {
                aw.b bVar4 = aVar.b;
                aw.b bVar5 = aw.b.FIXED;
                if (bVar4 == bVar5) {
                    i4 = aVar.d;
                } else {
                    aVar.a = aw.b.WRAP_CONTENT;
                    bVar.b(awVar, aVar);
                    i4 = aVar.f;
                }
                aVar.a = bVar5;
                aVar.c = (int) (awVar.x() * i4);
            }
        }
        if (z4) {
            if (awVar.y[1] == 4) {
                aVar.b = aw.b.FIXED;
            } else if (!z) {
                aw.b bVar6 = aVar.a;
                aw.b bVar7 = aw.b.FIXED;
                if (bVar6 == bVar7) {
                    i3 = aVar.c;
                } else {
                    aVar.b = aw.b.WRAP_CONTENT;
                    bVar.b(awVar, aVar);
                    i3 = aVar.e;
                }
                aVar.b = bVar7;
                if (awVar.y() == -1) {
                    aVar.d = (int) (i3 / awVar.x());
                } else {
                    aVar.d = (int) (awVar.x() * i3);
                }
            }
        }
        bVar.b(awVar, aVar);
        awVar.o1(aVar.e);
        awVar.P0(aVar.f);
        awVar.O0(aVar.h);
        awVar.E0(aVar.g);
        aVar.j = fd.a.k;
        return aVar.i;
    }

    public boolean A1(z11 z11Var) {
        boolean zY1 = Y1(64);
        g(z11Var, zY1);
        int size = this.V0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            aw awVar = (aw) this.V0.get(i);
            awVar.W0(0, false);
            awVar.W0(1, false);
            if (awVar instanceof rb) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                aw awVar2 = (aw) this.V0.get(i2);
                if (awVar2 instanceof rb) {
                    ((rb) awVar2).C1();
                }
            }
        }
        this.y1.clear();
        for (int i3 = 0; i3 < size; i3++) {
            aw awVar3 = (aw) this.V0.get(i3);
            if (awVar3.f()) {
                if (awVar3 instanceof un2) {
                    this.y1.add(awVar3);
                } else {
                    awVar3.g(z11Var, zY1);
                }
            }
        }
        while (this.y1.size() > 0) {
            int size2 = this.y1.size();
            Iterator it = this.y1.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                un2 un2Var = (un2) ((aw) it.next());
                if (un2Var.z1(this.y1)) {
                    un2Var.g(z11Var, zY1);
                    this.y1.remove(un2Var);
                    break;
                }
            }
            if (size2 == this.y1.size()) {
                Iterator it2 = this.y1.iterator();
                while (it2.hasNext()) {
                    ((aw) it2.next()).g(z11Var, zY1);
                }
                this.y1.clear();
            }
        }
        if (z11.r) {
            HashSet hashSet = new HashSet();
            for (int i4 = 0; i4 < size; i4++) {
                aw awVar4 = (aw) this.V0.get(i4);
                if (!awVar4.f()) {
                    hashSet.add(awVar4);
                }
            }
            e(this, z11Var, hashSet, C() == aw.b.WRAP_CONTENT ? 0 : 1, false);
            Iterator it3 = hashSet.iterator();
            while (it3.hasNext()) {
                aw awVar5 = (aw) it3.next();
                gi1.a(this, z11Var, awVar5);
                awVar5.g(z11Var, zY1);
            }
        } else {
            for (int i5 = 0; i5 < size; i5++) {
                aw awVar6 = (aw) this.V0.get(i5);
                if (awVar6 instanceof bw) {
                    aw.b[] bVarArr = awVar6.b0;
                    aw.b bVar = bVarArr[0];
                    aw.b bVar2 = bVarArr[1];
                    aw.b bVar3 = aw.b.WRAP_CONTENT;
                    if (bVar == bVar3) {
                        awVar6.T0(aw.b.FIXED);
                    }
                    if (bVar2 == bVar3) {
                        awVar6.k1(aw.b.FIXED);
                    }
                    awVar6.g(z11Var, zY1);
                    if (bVar == bVar3) {
                        awVar6.T0(bVar);
                    }
                    if (bVar2 == bVar3) {
                        awVar6.k1(bVar2);
                    }
                } else {
                    gi1.a(this, z11Var, awVar6);
                    if (!awVar6.f()) {
                        awVar6.g(z11Var, zY1);
                    }
                }
            }
        }
        if (this.g1 > 0) {
            qq.b(this, z11Var, null, 0);
        }
        if (this.h1 > 0) {
            qq.b(this, z11Var, null, 1);
        }
        return true;
    }

    public final void B1(aw awVar) {
        int i = this.g1 + 1;
        rq[] rqVarArr = this.j1;
        if (i >= rqVarArr.length) {
            this.j1 = (rq[]) Arrays.copyOf(rqVarArr, rqVarArr.length * 2);
        }
        this.j1[this.g1] = new rq(awVar, 0, U1());
        this.g1++;
    }

    public void C1(yv yvVar) {
        WeakReference weakReference = this.x1;
        if (weakReference == null || weakReference.get() == null || yvVar.e() > ((yv) this.x1.get()).e()) {
            this.x1 = new WeakReference(yvVar);
        }
    }

    public void D1(yv yvVar) {
        WeakReference weakReference = this.v1;
        if (weakReference == null || weakReference.get() == null || yvVar.e() > ((yv) this.v1.get()).e()) {
            this.v1 = new WeakReference(yvVar);
        }
    }

    public final void E1(yv yvVar, m52 m52Var) {
        this.b1.h(m52Var, this.b1.q(yvVar), 0, 5);
    }

    public final void F1(yv yvVar, m52 m52Var) {
        this.b1.h(this.b1.q(yvVar), m52Var, 0, 5);
    }

    public final void G1(aw awVar) {
        int i = this.h1 + 1;
        rq[] rqVarArr = this.i1;
        if (i >= rqVarArr.length) {
            this.i1 = (rq[]) Arrays.copyOf(rqVarArr, rqVarArr.length * 2);
        }
        this.i1[this.h1] = new rq(awVar, 1, U1());
        this.h1++;
    }

    public void H1(yv yvVar) {
        WeakReference weakReference = this.w1;
        if (weakReference == null || weakReference.get() == null || yvVar.e() > ((yv) this.w1.get()).e()) {
            this.w1 = new WeakReference(yvVar);
        }
    }

    public void I1(yv yvVar) {
        WeakReference weakReference = this.u1;
        if (weakReference == null || weakReference.get() == null || yvVar.e() > ((yv) this.u1.get()).e()) {
            this.u1 = new WeakReference(yvVar);
        }
    }

    public boolean J1(boolean z) {
        return this.X0.f(z);
    }

    public boolean K1(boolean z) {
        return this.X0.g(z);
    }

    public boolean L1(boolean z, int i) {
        return this.X0.h(z, i);
    }

    public void M1(lb1 lb1Var) {
        this.b1.v(lb1Var);
    }

    public fd.b N1() {
        return this.Z0;
    }

    public int O1() {
        return this.p1;
    }

    public z11 P1() {
        return this.b1;
    }

    @Override // defpackage.aw
    public void Q(StringBuilder sb) {
        sb.append(this.o + ":{\n");
        sb.append("  actualWidth:" + this.d0);
        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb.append("  actualHeight:" + this.e0);
        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        Iterator it = v1().iterator();
        while (it.hasNext()) {
            ((aw) it.next()).Q(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }

    public boolean Q1() {
        return false;
    }

    public void R1() {
        this.X0.j();
    }

    public void S1() {
        this.X0.k();
    }

    public boolean T1() {
        return this.s1;
    }

    public boolean U1() {
        return this.a1;
    }

    public boolean V1() {
        return this.r1;
    }

    public long W1(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.c1 = i8;
        this.d1 = i9;
        return this.W0.d(this, i, i8, i9, i2, i3, i4, i5, i6, i7);
    }

    public boolean Y1(int i) {
        return (this.p1 & i) == i;
    }

    public final void Z1() {
        this.g1 = 0;
        this.h1 = 0;
    }

    public void a2(fd.b bVar) {
        this.Z0 = bVar;
        this.X0.n(bVar);
    }

    public void b2(int i) {
        this.p1 = i;
        z11.r = Y1(NotificationCompat.FLAG_GROUP_SUMMARY);
    }

    public void c2(int i) {
        this.Y0 = i;
    }

    public void d2(boolean z) {
        this.a1 = z;
    }

    public boolean e2(z11 z11Var, boolean[] zArr) {
        zArr[2] = false;
        boolean zY1 = Y1(64);
        u1(z11Var, zY1);
        int size = this.V0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            aw awVar = (aw) this.V0.get(i);
            awVar.u1(z11Var, zY1);
            if (awVar.e0()) {
                z = true;
            }
        }
        return z;
    }

    public void f2() {
        this.W0.e(this);
    }

    @Override // defpackage.aw
    public void t1(boolean z, boolean z2) {
        super.t1(z, z2);
        int size = this.V0.size();
        for (int i = 0; i < size; i++) {
            ((aw) this.V0.get(i)).t1(z, z2);
        }
    }

    @Override // defpackage.no2, defpackage.aw
    public void v0() {
        this.b1.E();
        this.c1 = 0;
        this.e1 = 0;
        this.d1 = 0;
        this.f1 = 0;
        this.q1 = false;
        super.v0();
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x0307 A[PHI: r2 r16
      0x0307: PHI (r2v15 boolean) = (r2v14 boolean), (r2v19 boolean), (r2v19 boolean), (r2v19 boolean) binds: [B:138:0x02c8, B:146:0x02ed, B:147:0x02ef, B:149:0x02f5] A[DONT_GENERATE, DONT_INLINE]
      0x0307: PHI (r16v4 boolean) = (r16v3 boolean), (r16v5 boolean), (r16v5 boolean), (r16v5 boolean) binds: [B:138:0x02c8, B:146:0x02ed, B:147:0x02ef, B:149:0x02f5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // defpackage.no2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void w1() {
        /*
            Method dump skipped, instructions count: 813
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw.w1():void");
    }

    public void z1(aw awVar, int i) {
        if (i == 0) {
            B1(awVar);
        } else if (i == 1) {
            G1(awVar);
        }
    }
}
