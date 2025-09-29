package defpackage;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes.dex */
public abstract class fv2 {
    public static String a(String str) {
        if (str == null) {
            return null;
        }
        return mv2.A(e(str));
    }

    public static String b(byte[] bArr) {
        return mv2.A(c(bArr, mv2.u("ETUQ1")));
    }

    public static byte[] c(byte[] bArr, String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Throwable th) {
            hw2.e(th, MessageDigestAlgorithms.MD5, "gmb");
            return null;
        }
    }

    public static String d(String str) {
        return mv2.C(f(str));
    }

    public static byte[] e(String str) {
        try {
            return g(str);
        } catch (Throwable th) {
            hw2.e(th, MessageDigestAlgorithms.MD5, "gmb");
            return new byte[0];
        }
    }

    public static byte[] f(String str) {
        try {
            return g(str);
        } catch (Throwable th) {
            th.printStackTrace();
            return new byte[0];
        }
    }

    public static byte[] g(String str) throws NoSuchAlgorithmException {
        if (str == null) {
            return null;
        }
        MessageDigest messageDigest = MessageDigest.getInstance(mv2.u("ETUQ1"));
        messageDigest.update(mv2.o(str));
        return messageDigest.digest();
    }
}
