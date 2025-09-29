package defpackage;

import android.util.Range;
import android.util.Size;

/* loaded from: classes.dex */
public final class ra extends aa {
    public final z82 a;
    public final int b;
    public final Size c;
    public final Range d;

    public ra(z82 z82Var, int i, Size size, Range range) {
        if (z82Var == null) {
            throw new NullPointerException("Null surfaceConfig");
        }
        this.a = z82Var;
        this.b = i;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.c = size;
        this.d = range;
    }

    @Override // defpackage.aa
    public int b() {
        return this.b;
    }

    @Override // defpackage.aa
    public Size c() {
        return this.c;
    }

    @Override // defpackage.aa
    public z82 d() {
        return this.a;
    }

    @Override // defpackage.aa
    public Range e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aa)) {
            return false;
        }
        aa aaVar = (aa) obj;
        if (this.a.equals(aaVar.d()) && this.b == aaVar.b() && this.c.equals(aaVar.c())) {
            Range range = this.d;
            if (range == null) {
                if (aaVar.e() == null) {
                    return true;
                }
            } else if (range.equals(aaVar.e())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode()) * 1000003;
        Range range = this.d;
        return iHashCode ^ (range == null ? 0 : range.hashCode());
    }

    public String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.a + ", imageFormat=" + this.b + ", size=" + this.c + ", targetFrameRate=" + this.d + "}";
    }
}
