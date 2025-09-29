package defpackage;

import defpackage.i22;

/* loaded from: classes.dex */
public final class jk implements i22.d {
    public static final jk a = new jk();

    @Override // i22.d
    public void a(nj2 nj2Var, i22.b bVar) {
        i22 i22VarF = nj2Var.F(null);
        ov ovVarM = si1.M();
        int iL = i22.a().l();
        if (i22VarF != null) {
            iL = i22VarF.l();
            bVar.a(i22VarF.b());
            bVar.c(i22VarF.i());
            bVar.b(i22VarF.g());
            ovVarM = i22VarF.d();
        }
        bVar.q(ovVarM);
        hk hkVar = new hk(nj2Var);
        bVar.s(hkVar.P(iL));
        bVar.e(hkVar.Q(mm.b()));
        bVar.j(hkVar.T(pl.b()));
        bVar.d(cp.d(hkVar.S(lj.c())));
        nc1 nc1VarP = nc1.P();
        nc1VarP.o(hk.G, hkVar.M(pm.e()));
        nc1VarP.o(hk.I, hkVar.R(null));
        nc1VarP.o(hk.C, Long.valueOf(hkVar.U(-1L)));
        bVar.g(nc1VarP);
        bVar.g(hkVar.N());
    }
}
