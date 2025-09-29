package defpackage;

import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class hz implements oz0 {
    public final oz0 b;
    public final oz0 c;

    public hz(oz0 oz0Var, oz0 oz0Var2) {
        this.b = oz0Var;
        this.c = oz0Var2;
    }

    @Override // defpackage.oz0
    public void b(MessageDigest messageDigest) {
        this.b.b(messageDigest);
        this.c.b(messageDigest);
    }

    @Override // defpackage.oz0
    public boolean equals(Object obj) {
        if (!(obj instanceof hz)) {
            return false;
        }
        hz hzVar = (hz) obj;
        return this.b.equals(hzVar.b) && this.c.equals(hzVar.c);
    }

    @Override // defpackage.oz0
    public int hashCode() {
        return (this.b.hashCode() * 31) + this.c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.b + ", signature=" + this.c + '}';
    }
}
