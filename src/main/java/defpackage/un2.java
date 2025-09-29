package defpackage;

import defpackage.aw;
import defpackage.fd;
import java.util.HashSet;

/* loaded from: classes.dex */
public abstract class un2 extends ql0 {
    public int X0 = 0;
    public int Y0 = 0;
    public int Z0 = 0;
    public int a1 = 0;
    public int b1 = 0;
    public int c1 = 0;
    public int d1 = 0;
    public int e1 = 0;
    public boolean f1 = false;
    public int g1 = 0;
    public int h1 = 0;
    public fd.a i1 = new fd.a();
    public fd.b j1 = null;

    public int A1() {
        return this.h1;
    }

    public int B1() {
        return this.g1;
    }

    public int C1() {
        return this.Y0;
    }

    public int D1() {
        return this.d1;
    }

    public int E1() {
        return this.e1;
    }

    public int F1() {
        return this.X0;
    }

    public abstract void G1(int i, int i2, int i3, int i4);

    public void H1(aw awVar, aw.b bVar, int i, aw.b bVar2, int i2) {
        while (this.j1 == null && M() != null) {
            this.j1 = ((bw) M()).N1();
        }
        fd.a aVar = this.i1;
        aVar.a = bVar;
        aVar.b = bVar2;
        aVar.c = i;
        aVar.d = i2;
        this.j1.b(awVar, aVar);
        awVar.o1(this.i1.e);
        awVar.P0(this.i1.f);
        awVar.O0(this.i1.h);
        awVar.E0(this.i1.g);
    }

    public boolean I1() {
        aw awVar = this.c0;
        fd.b bVarN1 = awVar != null ? ((bw) awVar).N1() : null;
        if (bVarN1 == null) {
            return false;
        }
        for (int i = 0; i < this.W0; i++) {
            aw awVar2 = this.V0[i];
            if (awVar2 != null && !(awVar2 instanceof uk0)) {
                aw.b bVarW = awVar2.w(0);
                aw.b bVarW2 = awVar2.w(1);
                aw.b bVar = aw.b.MATCH_CONSTRAINT;
                if (bVarW != bVar || awVar2.w == 1 || bVarW2 != bVar || awVar2.x == 1) {
                    if (bVarW == bVar) {
                        bVarW = aw.b.WRAP_CONTENT;
                    }
                    if (bVarW2 == bVar) {
                        bVarW2 = aw.b.WRAP_CONTENT;
                    }
                    fd.a aVar = this.i1;
                    aVar.a = bVarW;
                    aVar.b = bVarW2;
                    aVar.c = awVar2.Y();
                    this.i1.d = awVar2.z();
                    bVarN1.b(awVar2, this.i1);
                    awVar2.o1(this.i1.e);
                    awVar2.P0(this.i1.f);
                    awVar2.E0(this.i1.g);
                }
            }
        }
        return true;
    }

    public boolean J1() {
        return this.f1;
    }

    public void K1(boolean z) {
        this.f1 = z;
    }

    public void L1(int i, int i2) {
        this.g1 = i;
        this.h1 = i2;
    }

    public void M1(int i) {
        this.Z0 = i;
        this.X0 = i;
        this.a1 = i;
        this.Y0 = i;
        this.b1 = i;
        this.c1 = i;
    }

    public void N1(int i) {
        this.Y0 = i;
    }

    public void O1(int i) {
        this.c1 = i;
    }

    public void P1(int i) {
        this.Z0 = i;
        this.d1 = i;
    }

    public void Q1(int i) {
        this.a1 = i;
        this.e1 = i;
    }

    public void R1(int i) {
        this.b1 = i;
        this.d1 = i;
        this.e1 = i;
    }

    public void S1(int i) {
        this.X0 = i;
    }

    @Override // defpackage.ql0, defpackage.ol0
    public void c(bw bwVar) {
        y1();
    }

    public void x1(boolean z) {
        int i = this.b1;
        if (i > 0 || this.c1 > 0) {
            if (z) {
                this.d1 = this.c1;
                this.e1 = i;
            } else {
                this.d1 = i;
                this.e1 = this.c1;
            }
        }
    }

    public void y1() {
        for (int i = 0; i < this.W0; i++) {
            aw awVar = this.V0[i];
            if (awVar != null) {
                awVar.Y0(true);
            }
        }
    }

    public boolean z1(HashSet hashSet) {
        for (int i = 0; i < this.W0; i++) {
            if (hashSet.contains(this.V0[i])) {
                return true;
            }
        }
        return false;
    }
}
