package defpackage;

import android.util.Pair;
import com.alibaba.idst.nui.FileUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes.dex */
public class nd1 {
    public final d61 a;

    public nd1(d61 d61Var) {
        this.a = d61Var;
    }

    public static String b(String str, vd0 vd0Var, boolean z) throws NoSuchAlgorithmException {
        String strB = z ? vd0Var.b() : vd0Var.a;
        String strReplaceAll = str.replaceAll("\\W+", "");
        int length = 242 - strB.length();
        if (strReplaceAll.length() > length) {
            strReplaceAll = d(strReplaceAll, length);
        }
        return "lottie_cache_" + strReplaceAll + strB;
    }

    public static String d(String str, int i) throws NoSuchAlgorithmException {
        try {
            byte[] bArrDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5).digest(str.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(String.format("%02x", Byte.valueOf(b)));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException unused) {
            return str.substring(0, i);
        }
    }

    public Pair a(String str) {
        try {
            File fileC = c(str);
            if (fileC == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(fileC);
            vd0 vd0Var = fileC.getAbsolutePath().endsWith(".zip") ? vd0.ZIP : vd0.JSON;
            z31.a("Cache hit for " + str + " at " + fileC.getAbsolutePath());
            return new Pair(vd0Var, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    public final File c(String str) {
        File file = new File(e(), b(str, vd0.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(e(), b(str, vd0.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    public final File e() {
        File fileA = this.a.a();
        if (fileA.isFile()) {
            fileA.delete();
        }
        if (!fileA.exists()) {
            fileA.mkdirs();
        }
        return fileA;
    }

    public void f(String str, vd0 vd0Var) throws NoSuchAlgorithmException {
        File file = new File(e(), b(str, vd0Var, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        z31.a("Copying temp file to real file (" + file2 + ")");
        if (zRenameTo) {
            return;
        }
        z31.c("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + FileUtil.FILE_EXTENSION_SEPARATOR);
    }

    public File g(String str, InputStream inputStream, vd0 vd0Var) throws NoSuchAlgorithmException, IOException {
        File file = new File(e(), b(str, vd0Var, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } finally {
            inputStream.close();
        }
    }
}
