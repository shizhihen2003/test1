package defpackage;

import defpackage.mn;

/* loaded from: classes.dex */
public final class ua extends mn {
    public final mn.b a;
    public final mn.a b;

    public ua(mn.b bVar, mn.a aVar) {
        if (bVar == null) {
            throw new NullPointerException("Null type");
        }
        this.a = bVar;
        this.b = aVar;
    }

    @Override // defpackage.mn
    public mn.a c() {
        return this.b;
    }

    @Override // defpackage.mn
    public mn.b d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mn)) {
            return false;
        }
        mn mnVar = (mn) obj;
        if (this.a.equals(mnVar.d())) {
            mn.a aVar = this.b;
            if (aVar == null) {
                if (mnVar.c() == null) {
                    return true;
                }
            } else if (aVar.equals(mnVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        mn.a aVar = this.b;
        return iHashCode ^ (aVar == null ? 0 : aVar.hashCode());
    }

    public String toString() {
        return "CameraState{type=" + this.a + ", error=" + this.b + "}";
    }
}
