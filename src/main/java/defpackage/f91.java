package defpackage;

/* loaded from: classes.dex */
public class f91 {
    public final a a;
    public final a5 b;
    public final v4 c;
    public final boolean d;

    public enum a {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public f91(a aVar, a5 a5Var, v4 v4Var, boolean z) {
        this.a = aVar;
        this.b = a5Var;
        this.c = v4Var;
        this.d = z;
    }

    public a a() {
        return this.a;
    }

    public a5 b() {
        return this.b;
    }

    public v4 c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }
}
