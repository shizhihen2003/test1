package com.hyphenate.chat.adapter;

import android.util.Base64;
import com.alibaba.idst.nui.Constants;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.hyphenate.util.EMLog;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes2.dex */
public class EMAREncryptUtils {
    public static final String TAG = "EMAREncryptUtils";
    Cipher cipher;
    Cipher decipher;

    public enum B64_ENCODE_FLAG {
        ONESDK_B64_DEFAULT,
        ONESDK_B64_NO_WRAP
    }

    public static byte[] b64Decode(String str) {
        return Base64.decode(str, 0);
    }

    public static String b64Encode(byte[] bArr, int i) {
        return Base64.encodeToString(bArr, 0, bArr.length, i == B64_ENCODE_FLAG.ONESDK_B64_NO_WRAP.ordinal() ? 2 : 0);
    }

    public static byte[] encryptByRSAPublicKey(String str, byte[] bArr, AtomicBoolean atomicBoolean) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str.replace("-----BEGIN PUBLIC KEY-----", "").replace("-----END PUBLIC KEY-----", "").replace(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "").getBytes(), 2)));
            EMLog.d(TAG, "publicKey.getFormat:" + publicKeyGeneratePublic.getFormat());
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(1, publicKeyGeneratePublic);
            byte[] bArrDoFinal = cipher.doFinal(bArr);
            atomicBoolean.set(true);
            return bArrDoFinal;
        } catch (Exception e) {
            e.printStackTrace();
            EMLog.d(TAG, Arrays.toString(e.getStackTrace()));
            return null;
        }
    }

    public static byte[] generateAESKey() throws NoSuchAlgorithmException {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            keyGenerator.init(128);
            return keyGenerator.generateKey().getEncoded();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String messageDigest(int i, byte[] bArr) throws NoSuchAlgorithmException {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
        } catch (Exception e) {
            e.printStackTrace();
            messageDigest = null;
        }
        byte[] bArrDigest = messageDigest != null ? messageDigest.digest(bArr) : null;
        StringBuffer stringBuffer = new StringBuffer();
        if (bArrDigest != null) {
            for (byte b : bArrDigest) {
                int i2 = b & 255;
                if (i2 < 16) {
                    stringBuffer.append(Constants.ModeFullMix);
                }
                stringBuffer.append(Integer.toHexString(i2));
            }
        }
        return stringBuffer.toString();
    }

    public String aesDecrypt(String str) {
        try {
            return new String(this.decipher.doFinal(b64Decode(str)));
        } catch (Exception e) {
            e.printStackTrace();
            EMLog.d(TAG, Arrays.toString(e.getStackTrace()));
            return null;
        }
    }

    public byte[] aesDecryptInner(byte[] bArr) {
        try {
            return this.decipher.doFinal(bArr);
        } catch (Exception e) {
            e.printStackTrace();
            EMLog.d(TAG, Arrays.toString(e.getStackTrace()));
            return null;
        }
    }

    public String aesEncrypt(String str, int i) throws UnsupportedEncodingException {
        try {
            return b64Encode(this.cipher.doFinal(str.getBytes("UTF-8")), i);
        } catch (Exception e) {
            e.printStackTrace();
            EMLog.d(TAG, Arrays.toString(e.getStackTrace()));
            return null;
        }
    }

    public byte[] aesEncryptInner(byte[] bArr) {
        try {
            return this.cipher.doFinal(bArr);
        } catch (Exception e) {
            e.printStackTrace();
            EMLog.d(TAG, Arrays.toString(e.getStackTrace()));
            return null;
        }
    }

    public void initAES(byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        initAEScbc(bArr);
    }

    public void initAEScbc(byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec("0000000000000000".getBytes());
            IvParameterSpec ivParameterSpec2 = new IvParameterSpec("0000000000000000".getBytes());
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            this.cipher = cipher;
            cipher.init(1, secretKeySpec, ivParameterSpec);
            Cipher cipher2 = Cipher.getInstance("AES/CBC/PKCS5Padding");
            this.decipher = cipher2;
            cipher2.init(2, secretKeySpec, ivParameterSpec2);
            EMLog.d("encrypt", "init for AES cbc");
        } catch (Exception e) {
            e.printStackTrace();
            EMLog.d(TAG, Arrays.toString(e.getStackTrace()));
        }
    }

    public void initAESecb(byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            this.cipher = cipher;
            cipher.init(1, secretKeySpec);
            Cipher cipher2 = Cipher.getInstance("AES/ECB/PKCS5Padding");
            this.decipher = cipher2;
            cipher2.init(2, secretKeySpec);
            EMLog.d("encrypt", "init for AES ecb");
        } catch (Exception e) {
            e.printStackTrace();
            EMLog.d(TAG, Arrays.toString(e.getStackTrace()));
        }
    }

    public void unInitAES() {
    }
}
