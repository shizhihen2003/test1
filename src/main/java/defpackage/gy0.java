package defpackage;

/* loaded from: classes2.dex */
public abstract class gy0 extends oy0 implements ou {
    public final boolean b;

    public gy0(dy0 dy0Var) {
        super(true);
        U(dy0Var);
        this.b = x0();
    }

    @Override // defpackage.oy0
    public boolean N() {
        return this.b;
    }

    @Override // defpackage.oy0
    public boolean O() {
        return true;
    }

    public final boolean x0() {
        oy0 oy0VarZ;
        zr zrVarQ = Q();
        as asVar = zrVarQ instanceof as ? (as) zrVarQ : null;
        if (asVar != null && (oy0VarZ = asVar.z()) != null) {
            while (!oy0VarZ.N()) {
                zr zrVarQ2 = oy0VarZ.Q();
                as asVar2 = zrVarQ2 instanceof as ? (as) zrVarQ2 : null;
                if (asVar2 == null || (oy0VarZ = asVar2.z()) == null) {
                }
            }
            return true;
        }
        return false;
    }
}
