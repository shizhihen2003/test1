package defpackage;

/* loaded from: classes2.dex */
public abstract class po {
    public static final void a(mo moVar, u40 u40Var) {
        moVar.j(new v40(u40Var));
    }

    public static final no b(fx fxVar) {
        if (!(fxVar instanceof l40)) {
            return new no(fxVar, 1);
        }
        no noVarL = ((l40) fxVar).l();
        if (noVarL != null) {
            if (!noVarL.I()) {
                noVarL = null;
            }
            if (noVarL != null) {
                return noVarL;
            }
        }
        return new no(fxVar, 2);
    }

    public static final void c(mo moVar, q31 q31Var) {
        moVar.j(new kw1(q31Var));
    }
}
