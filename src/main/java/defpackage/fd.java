package defpackage;

import defpackage.aw;
import defpackage.yv;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class fd {
    public final ArrayList a = new ArrayList();
    public a b = new a();
    public bw c;

    public static class a {
        public static int k = 0;
        public static int l = 1;
        public static int m = 2;
        public aw.b a;
        public aw.b b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public boolean h;
        public boolean i;
        public int j;
    }

    public interface b {
        void a();

        void b(aw awVar, a aVar);
    }

    public fd(bw bwVar) {
        this.c = bwVar;
    }

    public final boolean a(b bVar, aw awVar, int i) {
        this.b.a = awVar.C();
        this.b.b = awVar.V();
        this.b.c = awVar.Y();
        this.b.d = awVar.z();
        a aVar = this.b;
        aVar.i = false;
        aVar.j = i;
        aw.b bVar2 = aVar.a;
        aw.b bVar3 = aw.b.MATCH_CONSTRAINT;
        boolean z = bVar2 == bVar3;
        boolean z2 = aVar.b == bVar3;
        boolean z3 = z && awVar.f0 > 0.0f;
        boolean z4 = z2 && awVar.f0 > 0.0f;
        if (z3 && awVar.y[0] == 4) {
            aVar.a = aw.b.FIXED;
        }
        if (z4 && awVar.y[1] == 4) {
            aVar.b = aw.b.FIXED;
        }
        bVar.b(awVar, aVar);
        awVar.o1(this.b.e);
        awVar.P0(this.b.f);
        awVar.O0(this.b.h);
        awVar.E0(this.b.g);
        a aVar2 = this.b;
        aVar2.j = a.k;
        return aVar2.i;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00a2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(defpackage.bw r13) {
        /*
            r12 = this;
            java.util.ArrayList r0 = r13.V0
            int r0 = r0.size()
            r1 = 64
            boolean r1 = r13.Y1(r1)
            fd$b r2 = r13.N1()
            r3 = 0
            r4 = r3
        L12:
            if (r4 >= r0) goto La6
            java.util.ArrayList r5 = r13.V0
            java.lang.Object r5 = r5.get(r4)
            aw r5 = (defpackage.aw) r5
            boolean r6 = r5 instanceof defpackage.uk0
            if (r6 == 0) goto L22
            goto La2
        L22:
            boolean r6 = r5 instanceof defpackage.rb
            if (r6 == 0) goto L28
            goto La2
        L28:
            boolean r6 = r5.n0()
            if (r6 == 0) goto L30
            goto La2
        L30:
            if (r1 == 0) goto L48
            gm0 r6 = r5.e
            if (r6 == 0) goto L48
            xk2 r7 = r5.f
            if (r7 == 0) goto L48
            w30 r6 = r6.e
            boolean r6 = r6.j
            if (r6 == 0) goto L48
            w30 r6 = r7.e
            boolean r6 = r6.j
            if (r6 == 0) goto L48
            goto La2
        L48:
            aw$b r6 = r5.w(r3)
            r7 = 1
            aw$b r8 = r5.w(r7)
            aw$b r9 = aw.b.MATCH_CONSTRAINT
            if (r6 != r9) goto L61
            int r10 = r5.w
            if (r10 == r7) goto L61
            if (r8 != r9) goto L61
            int r10 = r5.x
            if (r10 == r7) goto L61
            r10 = r7
            goto L62
        L61:
            r10 = r3
        L62:
            if (r10 != 0) goto L9a
            boolean r11 = r13.Y1(r7)
            if (r11 == 0) goto L9a
            boolean r11 = r5 instanceof defpackage.un2
            if (r11 != 0) goto L9a
            if (r6 != r9) goto L7d
            int r11 = r5.w
            if (r11 != 0) goto L7d
            if (r8 == r9) goto L7d
            boolean r11 = r5.k0()
            if (r11 != 0) goto L7d
            r10 = r7
        L7d:
            if (r8 != r9) goto L8c
            int r11 = r5.x
            if (r11 != 0) goto L8c
            if (r6 == r9) goto L8c
            boolean r11 = r5.k0()
            if (r11 != 0) goto L8c
            goto L8d
        L8c:
            r7 = r10
        L8d:
            if (r6 == r9) goto L91
            if (r8 != r9) goto L99
        L91:
            float r6 = r5.f0
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto L99
            goto La2
        L99:
            r10 = r7
        L9a:
            if (r10 == 0) goto L9d
            goto La2
        L9d:
            int r6 = fd.a.k
            r12.a(r2, r5, r6)
        La2:
            int r4 = r4 + 1
            goto L12
        La6:
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd.b(bw):void");
    }

    public final void c(bw bwVar, String str, int i, int i2, int i3) {
        int iK = bwVar.K();
        int iJ = bwVar.J();
        bwVar.e1(0);
        bwVar.d1(0);
        bwVar.o1(i2);
        bwVar.P0(i3);
        bwVar.e1(iK);
        bwVar.d1(iJ);
        this.c.c2(i);
        this.c.w1();
    }

    public long d(bw bwVar, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        boolean zL1;
        int i10;
        bw bwVar2;
        int i11;
        boolean z;
        int i12;
        int i13;
        boolean z2;
        fd fdVar = this;
        b bVarN1 = bwVar.N1();
        int size = bwVar.V0.size();
        int iY = bwVar.Y();
        int iZ = bwVar.z();
        boolean zB = gi1.b(i, 128);
        boolean z3 = zB || gi1.b(i, 64);
        if (z3) {
            for (int i14 = 0; i14 < size; i14++) {
                aw awVar = (aw) bwVar.V0.get(i14);
                aw.b bVarC = awVar.C();
                aw.b bVar = aw.b.MATCH_CONSTRAINT;
                boolean z4 = (bVarC == bVar) && (awVar.V() == bVar) && awVar.x() > 0.0f;
                if ((awVar.k0() && z4) || ((awVar.m0() && z4) || (awVar instanceof un2) || awVar.k0() || awVar.m0())) {
                    z3 = false;
                    break;
                }
            }
        }
        if (z3) {
            boolean z5 = z11.r;
        }
        boolean z6 = z3 & ((i4 == 1073741824 && i6 == 1073741824) || zB);
        int i15 = 2;
        if (z6) {
            int iMin = Math.min(bwVar.I(), i5);
            int iMin2 = Math.min(bwVar.H(), i7);
            if (i4 == 1073741824 && bwVar.Y() != iMin) {
                bwVar.o1(iMin);
                bwVar.R1();
            }
            if (i6 == 1073741824 && bwVar.z() != iMin2) {
                bwVar.P0(iMin2);
                bwVar.R1();
            }
            if (i4 == 1073741824 && i6 == 1073741824) {
                zL1 = bwVar.J1(zB);
                i10 = 2;
            } else {
                boolean zK1 = bwVar.K1(zB);
                if (i4 == 1073741824) {
                    zK1 &= bwVar.L1(zB, 0);
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                if (i6 == 1073741824) {
                    zL1 = bwVar.L1(zB, 1) & zK1;
                    i10++;
                } else {
                    zL1 = zK1;
                }
            }
            if (zL1) {
                bwVar.t1(i4 == 1073741824, i6 == 1073741824);
            }
        } else {
            zL1 = false;
            i10 = 0;
        }
        if (zL1 && i10 == 2) {
            return 0L;
        }
        int iO1 = bwVar.O1();
        if (size > 0) {
            b(bwVar);
        }
        e(bwVar);
        int size2 = fdVar.a.size();
        if (size > 0) {
            c(bwVar, "First pass", 0, iY, iZ);
        }
        if (size2 > 0) {
            aw.b bVarC2 = bwVar.C();
            aw.b bVar2 = aw.b.WRAP_CONTENT;
            boolean z7 = bVarC2 == bVar2;
            boolean z8 = bwVar.V() == bVar2;
            int iMax = Math.max(bwVar.Y(), fdVar.c.K());
            int iMax2 = Math.max(bwVar.z(), fdVar.c.J());
            int i16 = 0;
            boolean zJ1 = false;
            while (i16 < size2) {
                aw awVar2 = (aw) fdVar.a.get(i16);
                if (awVar2 instanceof un2) {
                    int iY2 = awVar2.Y();
                    int iZ2 = awVar2.z();
                    i13 = iO1;
                    boolean zA = fdVar.a(bVarN1, awVar2, a.l) | zJ1;
                    int iY3 = awVar2.Y();
                    int iZ3 = awVar2.z();
                    if (iY3 != iY2) {
                        awVar2.o1(iY3);
                        if (z7 && awVar2.O() > iMax) {
                            iMax = Math.max(iMax, awVar2.O() + awVar2.q(yv.b.RIGHT).f());
                        }
                        z2 = true;
                    } else {
                        z2 = zA;
                    }
                    if (iZ3 != iZ2) {
                        awVar2.P0(iZ3);
                        if (z8 && awVar2.t() > iMax2) {
                            iMax2 = Math.max(iMax2, awVar2.t() + awVar2.q(yv.b.BOTTOM).f());
                        }
                        z2 = true;
                    }
                    zJ1 = z2 | ((un2) awVar2).J1();
                } else {
                    i13 = iO1;
                }
                i16++;
                iO1 = i13;
                i15 = 2;
            }
            int i17 = iO1;
            int i18 = i15;
            int i19 = 0;
            while (i19 < i18) {
                int i20 = 0;
                while (i20 < size2) {
                    aw awVar3 = (aw) fdVar.a.get(i20);
                    if (((awVar3 instanceof ol0) && !(awVar3 instanceof un2)) || (awVar3 instanceof uk0) || awVar3.X() == 8 || ((z6 && awVar3.e.e.j && awVar3.f.e.j) || (awVar3 instanceof un2))) {
                        z = z6;
                        i12 = size2;
                    } else {
                        int iY4 = awVar3.Y();
                        int iZ4 = awVar3.z();
                        z = z6;
                        int iR = awVar3.r();
                        int i21 = a.l;
                        i12 = size2;
                        if (i19 == 1) {
                            i21 = a.m;
                        }
                        boolean zA2 = fdVar.a(bVarN1, awVar3, i21) | zJ1;
                        int iY5 = awVar3.Y();
                        int iZ5 = awVar3.z();
                        if (iY5 != iY4) {
                            awVar3.o1(iY5);
                            if (z7 && awVar3.O() > iMax) {
                                iMax = Math.max(iMax, awVar3.O() + awVar3.q(yv.b.RIGHT).f());
                            }
                            zA2 = true;
                        }
                        if (iZ5 != iZ4) {
                            awVar3.P0(iZ5);
                            if (z8 && awVar3.t() > iMax2) {
                                iMax2 = Math.max(iMax2, awVar3.t() + awVar3.q(yv.b.BOTTOM).f());
                            }
                            zA2 = true;
                        }
                        zJ1 = (!awVar3.b0() || iR == awVar3.r()) ? zA2 : true;
                    }
                    i20++;
                    fdVar = this;
                    z6 = z;
                    size2 = i12;
                }
                boolean z9 = z6;
                int i22 = size2;
                if (!zJ1) {
                    break;
                }
                i19++;
                c(bwVar, "intermediate pass", i19, iY, iZ);
                fdVar = this;
                z6 = z9;
                size2 = i22;
                i18 = 2;
                zJ1 = false;
            }
            bwVar2 = bwVar;
            i11 = i17;
        } else {
            bwVar2 = bwVar;
            i11 = iO1;
        }
        bwVar2.b2(i11);
        return 0L;
    }

    public void e(bw bwVar) {
        this.a.clear();
        int size = bwVar.V0.size();
        for (int i = 0; i < size; i++) {
            aw awVar = (aw) bwVar.V0.get(i);
            aw.b bVarC = awVar.C();
            aw.b bVar = aw.b.MATCH_CONSTRAINT;
            if (bVarC == bVar || awVar.V() == bVar) {
                this.a.add(awVar);
            }
        }
        bwVar.R1();
    }
}
