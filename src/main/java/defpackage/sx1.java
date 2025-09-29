package defpackage;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class sx1 implements oz0 {
    public static final r61 j = new r61(50);
    public final r8 b;
    public final oz0 c;
    public final oz0 d;
    public final int e;
    public final int f;
    public final Class g;
    public final ji1 h;
    public final ag2 i;

    public sx1(r8 r8Var, oz0 oz0Var, oz0 oz0Var2, int i, int i2, ag2 ag2Var, Class cls, ji1 ji1Var) {
        this.b = r8Var;
        this.c = oz0Var;
        this.d = oz0Var2;
        this.e = i;
        this.f = i2;
        this.i = ag2Var;
        this.g = cls;
        this.h = ji1Var;
    }

    @Override // defpackage.oz0
    public void b(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.b.c(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.e).putInt(this.f).array();
        this.d.b(messageDigest);
        this.c.b(messageDigest);
        messageDigest.update(bArr);
        ag2 ag2Var = this.i;
        if (ag2Var != null) {
            ag2Var.b(messageDigest);
        }
        this.h.b(messageDigest);
        messageDigest.update(c());
        this.b.put(bArr);
    }

    public final byte[] c() {
        r61 r61Var = j;
        byte[] bArr = (byte[]) r61Var.g(this.g);
        if (bArr != null) {
            return bArr;
        }
        byte[] bytes = this.g.getName().getBytes(oz0.a);
        r61Var.k(this.g, bytes);
        return bytes;
    }

    @Override // defpackage.oz0
    public boolean equals(Object obj) {
        if (!(obj instanceof sx1)) {
            return false;
        }
        sx1 sx1Var = (sx1) obj;
        return this.f == sx1Var.f && this.e == sx1Var.e && ck2.d(this.i, sx1Var.i) && this.g.equals(sx1Var.g) && this.c.equals(sx1Var.c) && this.d.equals(sx1Var.d) && this.h.equals(sx1Var.h);
    }

    @Override // defpackage.oz0
    public int hashCode() {
        int iHashCode = (((((this.c.hashCode() * 31) + this.d.hashCode()) * 31) + this.e) * 31) + this.f;
        ag2 ag2Var = this.i;
        if (ag2Var != null) {
            iHashCode = (iHashCode * 31) + ag2Var.hashCode();
        }
        return (((iHashCode * 31) + this.g.hashCode()) * 31) + this.h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.c + ", signature=" + this.d + ", width=" + this.e + ", height=" + this.f + ", decodedResourceClass=" + this.g + ", transformation='" + this.i + "', options=" + this.h + '}';
    }
}
