package defpackage;

import defpackage.aw;

/* loaded from: classes.dex */
public abstract class gi1 {
    public static boolean[] a = new boolean[3];

    public static void a(bw bwVar, z11 z11Var, aw awVar) {
        awVar.t = -1;
        awVar.u = -1;
        aw.b bVar = bwVar.b0[0];
        aw.b bVar2 = aw.b.WRAP_CONTENT;
        if (bVar != bVar2 && awVar.b0[0] == aw.b.MATCH_PARENT) {
            int i = awVar.Q.g;
            int iY = bwVar.Y() - awVar.S.g;
            yv yvVar = awVar.Q;
            yvVar.i = z11Var.q(yvVar);
            yv yvVar2 = awVar.S;
            yvVar2.i = z11Var.q(yvVar2);
            z11Var.f(awVar.Q.i, i);
            z11Var.f(awVar.S.i, iY);
            awVar.t = 2;
            awVar.S0(i, iY);
        }
        if (bwVar.b0[1] == bVar2 || awVar.b0[1] != aw.b.MATCH_PARENT) {
            return;
        }
        int i2 = awVar.R.g;
        int iZ = bwVar.z() - awVar.T.g;
        yv yvVar3 = awVar.R;
        yvVar3.i = z11Var.q(yvVar3);
        yv yvVar4 = awVar.T;
        yvVar4.i = z11Var.q(yvVar4);
        z11Var.f(awVar.R.i, i2);
        z11Var.f(awVar.T.i, iZ);
        if (awVar.n0 > 0 || awVar.X() == 8) {
            yv yvVar5 = awVar.U;
            yvVar5.i = z11Var.q(yvVar5);
            z11Var.f(awVar.U.i, awVar.n0 + i2);
        }
        awVar.u = 2;
        awVar.j1(i2, iZ);
    }

    public static final boolean b(int i, int i2) {
        return (i & i2) == i2;
    }
}
