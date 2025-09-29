package defpackage;

import android.util.Size;
import defpackage.ip;

/* loaded from: classes.dex */
public final class xa extends ip.a {
    public final Size c;
    public final int d;
    public final j70 e;

    public xa(Size size, int i, j70 j70Var) {
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.c = size;
        this.d = i;
        if (j70Var == null) {
            throw new NullPointerException("Null requestEdge");
        }
        this.e = j70Var;
    }

    @Override // ip.a
    public int c() {
        return this.d;
    }

    @Override // ip.a
    public j70 d() {
        return this.e;
    }

    @Override // ip.a
    public Size e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ip.a)) {
            return false;
        }
        ip.a aVar = (ip.a) obj;
        return this.c.equals(aVar.e()) && this.d == aVar.c() && this.e.equals(aVar.d());
    }

    public int hashCode() {
        return ((((this.c.hashCode() ^ 1000003) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode();
    }

    public String toString() {
        return "In{size=" + this.c + ", format=" + this.d + ", requestEdge=" + this.e + "}";
    }
}
