package defpackage;

import android.util.Size;
import defpackage.gj;

/* loaded from: classes.dex */
public final class ta extends gj.h {
    public final String a;
    public final Class b;
    public final i22 c;
    public final nj2 d;
    public final Size e;

    public ta(String str, Class cls, i22 i22Var, nj2 nj2Var, Size size) {
        if (str == null) {
            throw new NullPointerException("Null useCaseId");
        }
        this.a = str;
        if (cls == null) {
            throw new NullPointerException("Null useCaseType");
        }
        this.b = cls;
        if (i22Var == null) {
            throw new NullPointerException("Null sessionConfig");
        }
        this.c = i22Var;
        if (nj2Var == null) {
            throw new NullPointerException("Null useCaseConfig");
        }
        this.d = nj2Var;
        this.e = size;
    }

    @Override // gj.h
    public i22 c() {
        return this.c;
    }

    @Override // gj.h
    public Size d() {
        return this.e;
    }

    @Override // gj.h
    public nj2 e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gj.h)) {
            return false;
        }
        gj.h hVar = (gj.h) obj;
        if (this.a.equals(hVar.f()) && this.b.equals(hVar.g()) && this.c.equals(hVar.c()) && this.d.equals(hVar.e())) {
            Size size = this.e;
            if (size == null) {
                if (hVar.d() == null) {
                    return true;
                }
            } else if (size.equals(hVar.d())) {
                return true;
            }
        }
        return false;
    }

    @Override // gj.h
    public String f() {
        return this.a;
    }

    @Override // gj.h
    public Class g() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = (((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        Size size = this.e;
        return iHashCode ^ (size == null ? 0 : size.hashCode());
    }

    public String toString() {
        return "UseCaseInfo{useCaseId=" + this.a + ", useCaseType=" + this.b + ", sessionConfig=" + this.c + ", useCaseConfig=" + this.d + ", surfaceResolution=" + this.e + "}";
    }
}
