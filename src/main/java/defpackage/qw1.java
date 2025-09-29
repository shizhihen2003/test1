package defpackage;

/* loaded from: classes.dex */
public class qw1 implements uw {
    public final String a;
    public final t4 b;
    public final t4 c;
    public final f5 d;
    public final boolean e;

    public qw1(String str, t4 t4Var, t4 t4Var2, f5 f5Var, boolean z) {
        this.a = str;
        this.b = t4Var;
        this.c = t4Var2;
        this.d = f5Var;
        this.e = z;
    }

    @Override // defpackage.uw
    public fw a(x51 x51Var, w41 w41Var, oc ocVar) {
        return new rw1(x51Var, ocVar, this);
    }

    public t4 b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public t4 d() {
        return this.c;
    }

    public f5 e() {
        return this.d;
    }

    public boolean f() {
        return this.e;
    }
}
