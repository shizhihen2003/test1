package defpackage;

import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class hi1 {
    public static final b e = new a();
    public final Object a;
    public final b b;
    public final String c;
    public volatile byte[] d;

    public class a implements b {
        @Override // hi1.b
        public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }

    public interface b {
        void a(byte[] bArr, Object obj, MessageDigest messageDigest);
    }

    public hi1(String str, Object obj, b bVar) {
        this.c = qn1.b(str);
        this.a = obj;
        this.b = (b) qn1.d(bVar);
    }

    public static hi1 a(String str, Object obj, b bVar) {
        return new hi1(str, obj, bVar);
    }

    public static b b() {
        return e;
    }

    public static hi1 e(String str) {
        return new hi1(str, null, b());
    }

    public static hi1 f(String str, Object obj) {
        return new hi1(str, obj, b());
    }

    public Object c() {
        return this.a;
    }

    public final byte[] d() {
        if (this.d == null) {
            this.d = this.c.getBytes(oz0.a);
        }
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof hi1) {
            return this.c.equals(((hi1) obj).c);
        }
        return false;
    }

    public void g(Object obj, MessageDigest messageDigest) {
        this.b.a(d(), obj, messageDigest);
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.c + "'}";
    }
}
