package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import org.apache.commons.codec.binary.Hex;

/* loaded from: classes.dex */
public final class vk1 {
    public static final vk1 a = new vk1();

    public static /* synthetic */ String b(vk1 vk1Var, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = n72.a("gTcFAj61Yn7XAzgQCthcVo0iEy447G9xrCIpDxjrdGw=\n", "71prd1+NNSQ=\n");
        }
        return vk1Var.a(str, str2, str3);
    }

    public final String a(String str, String str2, String str3) throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        rt0.f(str, n72.a("X3ZU\n", "NBMt4W2zxH8=\n"));
        rt0.f(str2, n72.a("PBYhuPAlHLA=\n", "SWVEyp5EcdU=\n"));
        rt0.f(str3, n72.a("Fhzp/A==\n", "dXONmZWNUjY=\n"));
        String str4 = n72.a("4uGQzLsLZOej4Q==\n", "mcPlotpmAcU=\n") + str2 + n72.a("CCsy/RxMF38QJQ==\n", "KgcQnnMocl0=\n") + str3 + n72.a("1+w=\n", "9ZE9UpFaDMo=\n");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance(n72.a("eDKH\n", "PHfUipg1NkE=\n"));
        Charset charset = StandardCharsets.UTF_8;
        rt0.e(charset, n72.a("mfKUwl4=\n", "zKbSnWZXppI=\n"));
        byte[] bytes = str.getBytes(charset);
        rt0.e(bytes, n72.a("9qLblTTot4m56YH5ZA==\n", "kcev102c0vo=\n"));
        SecretKey secretKeyGenerateSecret = secretKeyFactory.generateSecret(new DESKeySpec(bytes));
        Cipher cipher = Cipher.getInstance(n72.a("B4Er\n", "Q8R42PpooU4=\n"));
        cipher.init(1, secretKeyGenerateSecret);
        byte[] bytes2 = str4.getBytes(nr.b);
        rt0.e(bytes2, n72.a("ygp+bCK2EsOFQSQAcg==\n", "rW8KLlvCd7A=\n"));
        return Hex.encodeHexString(cipher.doFinal(bytes2));
    }

    public final String c(String str, boolean z) {
        rt0.f(str, n72.a("2k9j3RNV41vZ\n", "tiAEtH0cjT0=\n"));
        StringBuilder sb = new StringBuilder();
        sb.append(n72.a("apjeO6TnM4Jpyg==\n", "Bve5UsqOXeQ=\n"));
        sb.append(str);
        sb.append(z ? n72.a("m3kFnkiAq6fedQ6OG8zv\n", "vRpq6yb02d4=\n") : "");
        sb.append(n72.a("iiDZtI//eJncKYs=\n", "rEy20+aRLOA=\n"));
        sb.append(z ? 2 : 1);
        sb.append(n72.a("VFN8nhIZeW8XQmfPAzhpZg==\n", "ciET8ndKHAM=\n"));
        return sb.toString();
    }

    public final String d(String str) {
        rt0.f(str, n72.a("lU2FxF8=\n", "5SXqqjpqN8E=\n"));
        return n72.a("7GsX\n", "mAQqsF1qc8c=\n") + str + n72.a("E3+PELz1TzlWc4QA77kLZkF1jQDv\n", "NRzgZdKBPUA=\n") + System.currentTimeMillis() + n72.a("Ma4NPJo=\n", "F8tjX6c/LnY=\n") + e(str + n72.a("h+dgFl0BaNCD9V1YSxpT4g==\n", "7ZQkbz51J5M=\n") + System.currentTimeMillis());
    }

    public final String e(String str) throws NoSuchAlgorithmException {
        if (str == null) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(n72.a("xIbv\n", "icLagdAYokE=\n"));
            byte[] bytes = str.getBytes(nr.b);
            rt0.e(bytes, n72.a("0PaQVyHvMGqfvco7cQ==\n", "t5PkFVibVRk=\n"));
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            rt0.c(bArrDigest);
            for (byte b : bArrDigest) {
                m72 m72Var = m72.a;
                String str2 = String.format(n72.a("/Hcjeg==\n", "2UcRAvoAJxo=\n"), Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
                rt0.e(str2, n72.a("bXS8nO7LjQglNec=\n", "CxvO8Y+/pSY=\n"));
                sb.append(str2);
            }
            return sb.toString();
        } catch (Exception unused) {
            return null;
        }
    }
}
