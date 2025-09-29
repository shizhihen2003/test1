package defpackage;

import androidx.camera.core.i;
import defpackage.ty0;

/* loaded from: classes.dex */
public final class eb extends ty0.a {
    public final ij1 a;
    public final i.n b;

    public eb(ij1 ij1Var, i.n nVar) {
        if (ij1Var == null) {
            throw new NullPointerException("Null packet");
        }
        this.a = ij1Var;
        if (nVar == null) {
            throw new NullPointerException("Null outputFileOptions");
        }
        this.b = nVar;
    }

    @Override // ty0.a
    public i.n a() {
        return this.b;
    }

    @Override // ty0.a
    public ij1 b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ty0.a)) {
            return false;
        }
        ty0.a aVar = (ty0.a) obj;
        return this.a.equals(aVar.b()) && this.b.equals(aVar.a());
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public String toString() {
        return "In{packet=" + this.a + ", outputFileOptions=" + this.b + "}";
    }
}
