package defpackage;

/* loaded from: classes.dex */
public class kv1 implements uw {
    public final String a;
    public final h5 b;
    public final h5 c;
    public final t4 d;
    public final boolean e;

    public kv1(String str, h5 h5Var, h5 h5Var2, t4 t4Var, boolean z) {
        this.a = str;
        this.b = h5Var;
        this.c = h5Var2;
        this.d = t4Var;
        this.e = z;
    }

    @Override // defpackage.uw
    public fw a(x51 x51Var, w41 w41Var, oc ocVar) {
        return new jv1(x51Var, ocVar, this);
    }

    public t4 b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public h5 d() {
        return this.b;
    }

    public h5 e() {
        return this.c;
    }

    public boolean f() {
        return this.e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.b + ", size=" + this.c + '}';
    }
}
