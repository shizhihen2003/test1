package defpackage;

import defpackage.z82;

/* loaded from: classes.dex */
public final class jb extends z82 {
    public final z82.b a;
    public final z82.a b;

    public jb(z82.b bVar, z82.a aVar) {
        if (bVar == null) {
            throw new NullPointerException("Null configType");
        }
        this.a = bVar;
        if (aVar == null) {
            throw new NullPointerException("Null configSize");
        }
        this.b = aVar;
    }

    @Override // defpackage.z82
    public z82.a b() {
        return this.b;
    }

    @Override // defpackage.z82
    public z82.b c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z82)) {
            return false;
        }
        z82 z82Var = (z82) obj;
        return this.a.equals(z82Var.c()) && this.b.equals(z82Var.b());
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public String toString() {
        return "SurfaceConfig{configType=" + this.a + ", configSize=" + this.b + "}";
    }
}
