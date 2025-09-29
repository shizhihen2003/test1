package defpackage;

import defpackage.qb0;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes.dex */
public class pz1 {
    public final r61 a = new r61(1000);
    public final ym1 b = qb0.d(10, new a());

    public class a implements qb0.d {
        public a() {
        }

        @Override // qb0.d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b create() {
            try {
                return new b(MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static final class b implements qb0.f {
        public final MessageDigest a;
        public final w62 b = w62.a();

        public b(MessageDigest messageDigest) {
            this.a = messageDigest;
        }

        @Override // qb0.f
        public w62 e() {
            return this.b;
        }
    }

    public final String a(oz0 oz0Var) {
        b bVar = (b) qn1.d(this.b.acquire());
        try {
            oz0Var.b(bVar.a);
            return ck2.x(bVar.a.digest());
        } finally {
            this.b.release(bVar);
        }
    }

    public String b(oz0 oz0Var) {
        String strA;
        synchronized (this.a) {
            strA = (String) this.a.g(oz0Var);
        }
        if (strA == null) {
            strA = a(oz0Var);
        }
        synchronized (this.a) {
            this.a.k(oz0Var, strA);
        }
        return strA;
    }
}
