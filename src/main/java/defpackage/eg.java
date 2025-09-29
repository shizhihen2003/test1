package defpackage;

import defpackage.ix;
import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public abstract /* synthetic */ class eg {
    public static final dy0 a(ey eyVar, wx wxVar, iy iyVar, Function2 function2) throws Throwable {
        wx wxVarE = xx.e(eyVar, wxVar);
        n62 i11Var = iyVar.c() ? new i11(wxVarE, function2) : new n62(wxVarE, true);
        i11Var.A0(iyVar, i11Var, function2);
        return i11Var;
    }

    public static /* synthetic */ dy0 b(ey eyVar, wx wxVar, iy iyVar, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            wxVar = p80.a;
        }
        if ((i & 2) != 0) {
            iyVar = iy.DEFAULT;
        }
        return cg.a(eyVar, wxVar, iyVar, function2);
    }

    public static final Object c(wx wxVar, Function2 function2, fx fxVar) throws Throwable {
        Object objB0;
        wx context = fxVar.getContext();
        wx wxVarD = xx.d(context, wxVar);
        ly0.c(wxVarD);
        if (wxVarD == context) {
            h02 h02Var = new h02(wxVarD, fxVar);
            objB0 = mi2.b(h02Var, h02Var, function2);
        } else {
            ix.b bVar = ix.k;
            if (rt0.a(wxVarD.get(bVar), context.get(bVar))) {
                li2 li2Var = new li2(wxVarD, fxVar);
                Object objC = ud2.c(wxVarD, null);
                try {
                    Object objB = mi2.b(li2Var, li2Var, function2);
                    ud2.a(wxVarD, objC);
                    objB0 = objB;
                } catch (Throwable th) {
                    ud2.a(wxVarD, objC);
                    throw th;
                }
            } else {
                n40 n40Var = new n40(wxVarD, fxVar);
                qo.d(function2, n40Var, n40Var, null, 4, null);
                objB0 = n40Var.B0();
            }
        }
        if (objB0 == ut0.c()) {
            xz.c(fxVar);
        }
        return objB0;
    }
}
