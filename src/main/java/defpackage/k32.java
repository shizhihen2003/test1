package defpackage;

/* loaded from: classes.dex */
public class k32 implements uw {
    public final String a;
    public final int b;
    public final a5 c;
    public final boolean d;

    public k32(String str, int i, a5 a5Var, boolean z) {
        this.a = str;
        this.b = i;
        this.c = a5Var;
        this.d = z;
    }

    @Override // defpackage.uw
    public fw a(x51 x51Var, w41 w41Var, oc ocVar) {
        return new a32(x51Var, ocVar, this);
    }

    public String b() {
        return this.a;
    }

    public a5 c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }

    public String toString() {
        return "ShapePath{name=" + this.a + ", index=" + this.b + '}';
    }
}
