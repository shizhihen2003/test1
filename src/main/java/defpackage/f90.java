package defpackage;

import java.security.MessageDigest;
import java.util.Map;

/* loaded from: classes.dex */
public class f90 implements oz0 {
    public final Object b;
    public final int c;
    public final int d;
    public final Class e;
    public final Class f;
    public final oz0 g;
    public final Map h;
    public final ji1 i;
    public int j;

    public f90(Object obj, oz0 oz0Var, int i, int i2, Map map, Class cls, Class cls2, ji1 ji1Var) {
        this.b = qn1.d(obj);
        this.g = (oz0) qn1.e(oz0Var, "Signature must not be null");
        this.c = i;
        this.d = i2;
        this.h = (Map) qn1.d(map);
        this.e = (Class) qn1.e(cls, "Resource class must not be null");
        this.f = (Class) qn1.e(cls2, "Transcode class must not be null");
        this.i = (ji1) qn1.d(ji1Var);
    }

    @Override // defpackage.oz0
    public void b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.oz0
    public boolean equals(Object obj) {
        if (!(obj instanceof f90)) {
            return false;
        }
        f90 f90Var = (f90) obj;
        return this.b.equals(f90Var.b) && this.g.equals(f90Var.g) && this.d == f90Var.d && this.c == f90Var.c && this.h.equals(f90Var.h) && this.e.equals(f90Var.e) && this.f.equals(f90Var.f) && this.i.equals(f90Var.i);
    }

    @Override // defpackage.oz0
    public int hashCode() {
        if (this.j == 0) {
            int iHashCode = this.b.hashCode();
            this.j = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.g.hashCode()) * 31) + this.c) * 31) + this.d;
            this.j = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.h.hashCode();
            this.j = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.e.hashCode();
            this.j = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f.hashCode();
            this.j = iHashCode5;
            this.j = (iHashCode5 * 31) + this.i.hashCode();
        }
        return this.j;
    }

    public String toString() {
        return "EngineKey{model=" + this.b + ", width=" + this.c + ", height=" + this.d + ", resourceClass=" + this.e + ", transcodeClass=" + this.f + ", signature=" + this.g + ", hashCode=" + this.j + ", transformations=" + this.h + ", options=" + this.i + '}';
    }
}
