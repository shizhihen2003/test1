package defpackage;

import defpackage.ep;

/* loaded from: classes.dex */
public class mj implements ep.b {
    public static final mj a = new mj();

    @Override // ep.b
    public void a(nj2 nj2Var, ep.a aVar) {
        ep epVarK = nj2Var.K(null);
        ov ovVarM = si1.M();
        int iG = ep.a().g();
        if (epVarK != null) {
            iG = epVarK.g();
            aVar.a(epVarK.b());
            ovVarM = epVarK.d();
        }
        aVar.o(ovVarM);
        hk hkVar = new hk(nj2Var);
        aVar.p(hkVar.P(iG));
        aVar.c(cp.d(hkVar.S(lj.c())));
        aVar.e(hkVar.N());
    }
}
