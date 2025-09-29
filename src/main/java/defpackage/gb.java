package defpackage;

import defpackage.ip1;

/* loaded from: classes.dex */
public final class gb extends ip1.a {
    public final j70 a;
    public final int b;

    public gb(j70 j70Var, int i) {
        if (j70Var == null) {
            throw new NullPointerException("Null edge");
        }
        this.a = j70Var;
        this.b = i;
    }

    @Override // ip1.a
    public j70 a() {
        return this.a;
    }

    @Override // ip1.a
    public int b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ip1.a)) {
            return false;
        }
        ip1.a aVar = (ip1.a) obj;
        return this.a.equals(aVar.a()) && this.b == aVar.b();
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b;
    }

    public String toString() {
        return "In{edge=" + this.a + ", format=" + this.b + "}";
    }
}
