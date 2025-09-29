package defpackage;

/* loaded from: classes.dex */
public class fs implements uw {
    public final String a;
    public final h5 b;
    public final y4 c;
    public final boolean d;
    public final boolean e;

    public fs(String str, h5 h5Var, y4 y4Var, boolean z, boolean z2) {
        this.a = str;
        this.b = h5Var;
        this.c = y4Var;
        this.d = z;
        this.e = z2;
    }

    @Override // defpackage.uw
    public fw a(x51 x51Var, w41 w41Var, oc ocVar) {
        return new x70(x51Var, ocVar, this);
    }

    public String b() {
        return this.a;
    }

    public h5 c() {
        return this.b;
    }

    public y4 d() {
        return this.c;
    }

    public boolean e() {
        return this.e;
    }

    public boolean f() {
        return this.d;
    }
}
