package defpackage;

/* loaded from: classes2.dex */
public abstract class k80 implements e20 {
    public final char a;

    public k80(char c) {
        this.a = c;
    }

    @Override // defpackage.e20
    public int a(f20 f20Var, f20 f20Var2) {
        if ((f20Var.c() || f20Var2.b()) && f20Var2.a() % 3 != 0 && (f20Var.a() + f20Var2.a()) % 3 == 0) {
            return 0;
        }
        return (f20Var.length() < 2 || f20Var2.length() < 2) ? 1 : 2;
    }

    @Override // defpackage.e20
    public void b(kc2 kc2Var, kc2 kc2Var2, int i) {
        oe1 e82Var;
        String strValueOf = String.valueOf(e());
        if (i == 1) {
            e82Var = new j80(strValueOf);
        } else {
            e82Var = new e82(strValueOf + strValueOf);
        }
        oe1 oe1VarE = kc2Var.e();
        while (oe1VarE != null && oe1VarE != kc2Var2) {
            oe1 oe1VarE2 = oe1VarE.e();
            e82Var.b(oe1VarE);
            oe1VarE = oe1VarE2;
        }
        kc2Var.h(e82Var);
    }

    @Override // defpackage.e20
    public char c() {
        return this.a;
    }

    @Override // defpackage.e20
    public int d() {
        return 1;
    }

    @Override // defpackage.e20
    public char e() {
        return this.a;
    }
}
