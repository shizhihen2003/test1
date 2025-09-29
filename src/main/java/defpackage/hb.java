package defpackage;

import androidx.camera.core.j;
import defpackage.ip1;

/* loaded from: classes.dex */
public final class hb extends ip1.b {
    public final jp1 a;
    public final j b;

    public hb(jp1 jp1Var, j jVar) {
        if (jp1Var == null) {
            throw new NullPointerException("Null processingRequest");
        }
        this.a = jp1Var;
        if (jVar == null) {
            throw new NullPointerException("Null imageProxy");
        }
        this.b = jVar;
    }

    @Override // ip1.b
    public j a() {
        return this.b;
    }

    @Override // ip1.b
    public jp1 b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ip1.b)) {
            return false;
        }
        ip1.b bVar = (ip1.b) obj;
        return this.a.equals(bVar.b()) && this.b.equals(bVar.a());
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public String toString() {
        return "InputPacket{processingRequest=" + this.a + ", imageProxy=" + this.b + "}";
    }
}
