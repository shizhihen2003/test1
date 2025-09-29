package defpackage;

import defpackage.yv;

/* loaded from: classes.dex */
public class cm1 extends un2 {
    @Override // defpackage.un2
    public void G1(int i, int i2, int i3, int i4) {
        int iD1 = D1() + E1();
        int iF1 = F1() + C1();
        if (this.W0 > 0) {
            iD1 += this.V0[0].Y();
            iF1 += this.V0[0].z();
        }
        int iMax = Math.max(K(), iD1);
        int iMax2 = Math.max(J(), iF1);
        if (i != 1073741824) {
            i2 = i == Integer.MIN_VALUE ? Math.min(iMax, i2) : i == 0 ? iMax : 0;
        }
        if (i3 != 1073741824) {
            i4 = i3 == Integer.MIN_VALUE ? Math.min(iMax2, i4) : i3 == 0 ? iMax2 : 0;
        }
        L1(i2, i4);
        o1(i2);
        P0(i4);
        K1(this.W0 > 0);
    }

    @Override // defpackage.aw
    public void g(z11 z11Var, boolean z) {
        super.g(z11Var, z);
        if (this.W0 > 0) {
            aw awVar = this.V0[0];
            awVar.w0();
            yv.b bVar = yv.b.LEFT;
            awVar.j(bVar, this, bVar);
            yv.b bVar2 = yv.b.RIGHT;
            awVar.j(bVar2, this, bVar2);
            yv.b bVar3 = yv.b.TOP;
            awVar.j(bVar3, this, bVar3);
            yv.b bVar4 = yv.b.BOTTOM;
            awVar.j(bVar4, this, bVar4);
        }
    }
}
