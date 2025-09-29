package defpackage;

import defpackage.ip;

/* loaded from: classes.dex */
public final class ya extends ip.b {
    public final j70 a;
    public final j70 b;
    public final int c;

    public ya(j70 j70Var, j70 j70Var2, int i) {
        if (j70Var == null) {
            throw new NullPointerException("Null imageEdge");
        }
        this.a = j70Var;
        if (j70Var2 == null) {
            throw new NullPointerException("Null requestEdge");
        }
        this.b = j70Var2;
        this.c = i;
    }

    @Override // ip.b
    public int a() {
        return this.c;
    }

    @Override // ip.b
    public j70 b() {
        return this.a;
    }

    @Override // ip.b
    public j70 c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ip.b)) {
            return false;
        }
        ip.b bVar = (ip.b) obj;
        return this.a.equals(bVar.b()) && this.b.equals(bVar.c()) && this.c == bVar.a();
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c;
    }

    public String toString() {
        return "Out{imageEdge=" + this.a + ", requestEdge=" + this.b + ", format=" + this.c + "}";
    }
}
