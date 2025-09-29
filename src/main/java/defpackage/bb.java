package defpackage;

import defpackage.fo0;

/* loaded from: classes.dex */
public final class bb extends fo0.a {
    public final ij1 a;
    public final int b;

    public bb(ij1 ij1Var, int i) {
        if (ij1Var == null) {
            throw new NullPointerException("Null packet");
        }
        this.a = ij1Var;
        this.b = i;
    }

    @Override // fo0.a
    public int a() {
        return this.b;
    }

    @Override // fo0.a
    public ij1 b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fo0.a)) {
            return false;
        }
        fo0.a aVar = (fo0.a) obj;
        return this.a.equals(aVar.b()) && this.b == aVar.a();
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b;
    }

    public String toString() {
        return "In{packet=" + this.a + ", jpegQuality=" + this.b + "}";
    }
}
