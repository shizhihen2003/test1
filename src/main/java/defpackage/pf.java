package defpackage;

/* loaded from: classes2.dex */
public class pf {
    public final kc2 a;
    public final int b;
    public final boolean c;
    public final pf d;
    public final d20 e;
    public boolean f = true;
    public boolean g = false;

    public pf(kc2 kc2Var, int i, pf pfVar, d20 d20Var, boolean z) {
        this.a = kc2Var;
        this.b = i;
        this.c = z;
        this.d = pfVar;
        this.e = d20Var;
    }

    public static pf a(kc2 kc2Var, int i, pf pfVar, d20 d20Var) {
        return new pf(kc2Var, i, pfVar, d20Var, true);
    }

    public static pf b(kc2 kc2Var, int i, pf pfVar, d20 d20Var) {
        return new pf(kc2Var, i, pfVar, d20Var, false);
    }
}
