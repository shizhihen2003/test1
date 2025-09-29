package defpackage;

/* loaded from: classes.dex */
public class o32 implements uw {
    public final String a;
    public final a b;
    public final t4 c;
    public final t4 d;
    public final t4 e;
    public final boolean f;

    public enum a {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static a b(int i) {
            if (i == 1) {
                return SIMULTANEOUSLY;
            }
            if (i == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i);
        }
    }

    public o32(String str, a aVar, t4 t4Var, t4 t4Var2, t4 t4Var3, boolean z) {
        this.a = str;
        this.b = aVar;
        this.c = t4Var;
        this.d = t4Var2;
        this.e = t4Var3;
        this.f = z;
    }

    @Override // defpackage.uw
    public fw a(x51 x51Var, w41 w41Var, oc ocVar) {
        return new sg2(ocVar, this);
    }

    public t4 b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public t4 d() {
        return this.e;
    }

    public t4 e() {
        return this.c;
    }

    public a f() {
        return this.b;
    }

    public boolean g() {
        return this.f;
    }

    public String toString() {
        return "Trim Path: {start: " + this.c + ", end: " + this.d + ", offset: " + this.e + "}";
    }
}
