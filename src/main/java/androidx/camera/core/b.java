package androidx.camera.core;

import androidx.camera.core.p;

/* loaded from: classes.dex */
public final class b extends p.a {
    public final int a;
    public final p b;

    public b(int i, p pVar) {
        this.a = i;
        if (pVar == null) {
            throw new NullPointerException("Null surfaceOutput");
        }
        this.b = pVar;
    }

    @Override // androidx.camera.core.p.a
    public int a() {
        return this.a;
    }

    @Override // androidx.camera.core.p.a
    public p b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p.a)) {
            return false;
        }
        p.a aVar = (p.a) obj;
        return this.a == aVar.a() && this.b.equals(aVar.b());
    }

    public int hashCode() {
        return ((this.a ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public String toString() {
        return "Event{eventCode=" + this.a + ", surfaceOutput=" + this.b + "}";
    }
}
