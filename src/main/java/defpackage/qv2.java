package defpackage;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.idst.nui.FileUtil;
import com.facebook.imageutils.JfifUtil;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes.dex */
public abstract class qv2 {
    public static String a() {
        String str;
        str = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/sys/kernel/random/boot_id"));
            String line = bufferedReader.readLine();
            str = line != null ? line : "";
            bufferedReader.close();
        } catch (Throwable unused) {
        }
        return str;
    }

    public static String b(Context context) {
        try {
            String strA = nv2.a(context);
            try {
                if (!TextUtils.isEmpty(strA)) {
                    return strA;
                }
                strA = UUID.randomUUID().toString();
                nv2.c(context, strA);
                return strA;
            } catch (Throwable unused) {
                return strA;
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    public static Date c(String str) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static byte[] d(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr.length != 0 && bArr2 != null && bArr2.length != 0) {
            for (int i = 0; i < bArr.length; i++) {
                bArr[i] = (byte) ((bArr[i] ^ bArr2[i % bArr2.length]) ^ (i & JfifUtil.MARKER_FIRST_BYTE));
            }
        }
        return bArr;
    }

    public static String e() {
        String strValueOf = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("stat -c %z /data/app").getInputStream()));
            String line = bufferedReader.readLine();
            if (line != null) {
                String[] strArrSplit = line.split("\\.");
                Date dateC = c(strArrSplit[0]);
                String str = strArrSplit[1];
                String strTrim = str != null ? str.split("\\+")[0].trim() : "";
                if (TextUtils.isEmpty(strTrim)) {
                    strValueOf = String.valueOf(dateC.getTime() / 1000);
                } else {
                    strValueOf = (dateC.getTime() / 1000) + FileUtil.FILE_EXTENSION_SEPARATOR + g(strTrim);
                }
            }
            bufferedReader.close();
        } catch (Throwable unused) {
        }
        return strValueOf;
    }

    public static String f(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : bArrDigest) {
                stringBuffer.append(Integer.toHexString(b & 255));
            }
            return stringBuffer.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static int g(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            return Integer.parseInt(str);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static String h() {
        String strValueOf = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("stat -c %z /data/").getInputStream()));
            String line = bufferedReader.readLine();
            if (line != null) {
                String[] strArrSplit = line.split("\\.");
                Date dateC = c(strArrSplit[0]);
                String str = strArrSplit[1];
                String strTrim = str != null ? str.split("\\+")[0].trim() : "";
                if (TextUtils.isEmpty(strTrim)) {
                    strValueOf = String.valueOf(dateC.getTime() / 1000);
                } else {
                    strValueOf = (dateC.getTime() / 1000) + FileUtil.FILE_EXTENSION_SEPARATOR + g(strTrim);
                }
            }
            bufferedReader.close();
        } catch (Throwable unused) {
        }
        return strValueOf;
    }

    public static String i() {
        String strValueOf = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("stat -c %x /data/data").getInputStream()));
            String line = bufferedReader.readLine();
            if (line != null) {
                String[] strArrSplit = line.split("\\.");
                Date dateC = c(strArrSplit[0]);
                String str = strArrSplit[1];
                String strTrim = str != null ? str.split("\\+")[0].trim() : "";
                if (TextUtils.isEmpty(strTrim)) {
                    strValueOf = String.valueOf(dateC.getTime() / 1000);
                } else {
                    strValueOf = (dateC.getTime() / 1000) + FileUtil.FILE_EXTENSION_SEPARATOR + g(strTrim);
                }
            }
            bufferedReader.close();
        } catch (Throwable unused) {
        }
        return strValueOf;
    }

    public static String j() {
        String strValueOf = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("stat -c %x /data/app").getInputStream()));
            String line = bufferedReader.readLine();
            if (line != null) {
                String[] strArrSplit = line.split("\\.");
                Date dateC = c(strArrSplit[0]);
                String str = strArrSplit[1];
                String strTrim = str != null ? str.split("\\+")[0].trim() : "";
                if (TextUtils.isEmpty(strTrim)) {
                    strValueOf = String.valueOf(dateC.getTime() / 1000);
                } else {
                    strValueOf = (dateC.getTime() / 1000) + FileUtil.FILE_EXTENSION_SEPARATOR + g(strTrim);
                }
            }
            bufferedReader.close();
        } catch (Throwable unused) {
        }
        return strValueOf;
    }

    public static String k() {
        String str;
        str = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("stat -c %i /data/data").getInputStream()));
            String line = bufferedReader.readLine();
            str = line != null ? line : "";
            bufferedReader.close();
        } catch (Throwable unused) {
        }
        return str;
    }

    public static String l() {
        String str;
        str = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("stat -c %i /data/app").getInputStream()));
            String line = bufferedReader.readLine();
            str = line != null ? line : "";
            bufferedReader.close();
        } catch (Throwable unused) {
        }
        return str;
    }

    public static String m() throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = Build.class.getDeclaredMethod("getString", String.class);
            declaredMethod.setAccessible(true);
            String string = declaredMethod.invoke(null, "net.hostname").toString();
            return (string == null || string.equalsIgnoreCase("")) ? string : f(string);
        } catch (Exception unused) {
            return null;
        }
    }
}
