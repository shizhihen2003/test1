package defpackage;

import defpackage.od;

/* loaded from: classes.dex */
public final class sa extends od.a {
    public final ij1 a;
    public final int b;

    public sa(ij1 ij1Var, int i) {
        if (ij1Var == null) {
            throw new NullPointerException("Null packet");
        }
        this.a = ij1Var;
        this.b = i;
    }

    @Override // od.a
    public int a() {
        return this.b;
    }

    @Override // od.a
    public ij1 b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof od.a)) {
            return false;
        }
        od.a aVar = (od.a) obj;
        return this.a.equals(aVar.b()) && this.b == aVar.a();
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b;
    }

    public String toString() {
        return "In{packet=" + this.a + ", jpegQuality=" + this.b + "}";
    }
}
