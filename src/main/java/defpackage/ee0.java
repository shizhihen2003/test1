package defpackage;

import android.content.Context;
import android.os.Environment;
import cn.leancloud.cache.PersistenceUtil;
import com.facebook.common.util.ByteConstants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* loaded from: classes.dex */
public final class ee0 {
    public static boolean b;
    public static final ee0 a = new ee0();
    public static String c = "";
    public static final int d = 10001;

    public final void a(int i, String str) {
        rt0.f(str, n72.a("Ljfj3vzTICY=\n", "SF6Pu6yyVE4=\n"));
        File file = new File(str);
        if (!file.exists() || e(file) / ByteConstants.MB <= i) {
            return;
        }
        ke0.e(file);
    }

    public final long b() throws ParseException {
        Date date = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(n72.a("aQW0zvv/dkF0GA==\n", "EHzNt9ayO2w=\n"));
        String str = simpleDateFormat.format(Long.valueOf(date.getTime()));
        long jCurrentTimeMillis = System.currentTimeMillis();
        Date date2 = simpleDateFormat.parse(str);
        return jCurrentTimeMillis - (date2 != null ? date2.getTime() : 0L);
    }

    public final void c(String str) {
        rt0.f(str, n72.a("WDbWWg==\n", "KFeiMspJ/Ro=\n"));
        File file = new File(str);
        if (file.exists()) {
            if (file.isDirectory()) {
                ke0.e(file);
            } else {
                file.delete();
            }
        }
    }

    public final String d(long j) throws ParseException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Date date = new Date(j);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(n72.a("7D863TM=\n", "pHcAsF6HyAU=\n"));
        long jB = b();
        long j2 = jCurrentTimeMillis - j;
        long j3 = 86400000 + jB;
        if (j2 >= j3) {
            String str = new SimpleDateFormat(n72.a("W2+XR8qQOF0sT9c=\n", "FiK6I66wcBU=\n")).format(date);
            rt0.c(str);
            return str;
        }
        if (j2 >= j3 || j2 < jB) {
            String str2 = simpleDateFormat.format(date);
            rt0.c(str2);
            return str2;
        }
        return n72.a("e4oMyXw0QQ==\n", "nRKkLNidYS8=\n") + simpleDateFormat.format(date);
    }

    public final long e(File file) {
        File[] fileArrListFiles;
        long jE;
        long j = 0;
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    jE = file2.length();
                } else if (file2.isDirectory()) {
                    rt0.c(file2);
                    jE = e(file2);
                }
                j += jE;
            }
        }
        return j;
    }

    public final String f(Context context) {
        rt0.f(context, n72.a("VQSzyNYkTA==\n", "NmvdvLNcOGs=\n"));
        File externalCacheDir = context.getExternalCacheDir();
        rt0.c(externalCacheDir);
        String absolutePath = externalCacheDir.getAbsolutePath();
        rt0.e(absolutePath, n72.a("pdw4h8XOaG+3zSmWxslvK+yXYu8=\n", "wrlMxqe9BwM=\n"));
        return absolutePath;
    }

    public final String g(Context context, String str) {
        rt0.f(context, n72.a("KiCozd8L8g==\n", "SU/Gubpzhjk=\n"));
        File externalFilesDir = context.getExternalFilesDir(str);
        rt0.c(externalFilesDir);
        String absolutePath = externalFilesDir.getAbsolutePath();
        rt0.e(absolutePath, n72.a("jOc7iSC4LQGe9iqYI78qRcWsYeE=\n", "64JPyELLQm0=\n"));
        return absolutePath;
    }

    public final String h(Context context) {
        String strG;
        rt0.f(context, n72.a("9CZ3/+MNsQ==\n", "l0kZi4Z1xRA=\n"));
        if (c.length() != 0) {
            return c;
        }
        if (rt0.a(Environment.getExternalStorageState(), n72.a("mqtzZFdF5g==\n", "98QGCiMggsM=\n"))) {
            strG = g(context, n72.a("EPl3\n", "fJYQYQpXn2s=\n"));
        } else {
            strG = f(context) + n72.a("P82eMkM=\n", "EKHxVWyl4YM=\n");
        }
        c = strG;
        return strG;
    }

    public final void i(Object obj, String str, xq2 xq2Var) throws IOException {
        rt0.f(str, n72.a("EvRkGa++SHcd5Xs=\n", "fJETX8bSLSc=\n"));
        rt0.f(xq2Var, n72.a("BxNzxyK+0Cg=\n", "a3oAs0fQtVo=\n"));
        xq2Var.onStart();
        File file = new File(str);
        if (file.exists()) {
            file.delete();
            file.createNewFile();
        } else {
            file.createNewFile();
        }
        FileWriter fileWriter = new FileWriter(file, true);
        try {
            fileWriter.write(String.valueOf(obj));
            pi2 pi2Var = pi2.a;
            ss.a(fileWriter, null);
            xq2Var.onSuccess();
        } finally {
        }
    }

    public final void j(String str, String str2, Context context) throws IOException {
        File filesDir;
        rt0.f(str2, n72.a("ofD0B2Fu\n", "0oWSYQgWsIk=\n"));
        String absolutePath = (context == null || (filesDir = context.getFilesDir()) == null) ? null : filesDir.getAbsolutePath();
        File file = new File(absolutePath, str + str2);
        File file2 = new File(absolutePath, str);
        if (file2.exists() && file2.isDirectory()) {
            return;
        }
        ZipFile zipFile = new ZipFile(file);
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        file2.mkdirs();
        byte[] bArr = new byte[PersistenceUtil.MAX_FILE_BUF_SIZE];
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            if (zipEntryNextElement != null) {
                InputStream inputStream = zipFile.getInputStream(zipEntryNextElement);
                File file3 = new File(file2, zipEntryNextElement.getName());
                if (zipEntryNextElement.isDirectory()) {
                    file3.mkdirs();
                } else {
                    file3.createNewFile();
                    FileOutputStream fileOutputStream = new FileOutputStream(file3);
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i <= 0) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i);
                        }
                    }
                    inputStream.close();
                    fileOutputStream.close();
                }
            }
        }
    }

    public final void k(File file, String str, ZipOutputStream zipOutputStream, xq2 xq2Var) throws IOException {
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            rt0.c(fileArrListFiles);
            for (File file2 : fileArrListFiles) {
                rt0.c(file2);
                k(file2, str + '/' + file2.getName(), zipOutputStream, xq2Var);
            }
            return;
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        zipOutputStream.putNextEntry(new ZipEntry(str));
        byte[] bArr = new byte[1024];
        long length = file.length();
        long j = 0;
        while (true) {
            int i = bufferedInputStream.read(bArr);
            if (i == -1) {
                bufferedInputStream.close();
                return;
            } else {
                zipOutputStream.write(bArr, 0, i);
                j += i;
                xq2Var.onProgress((int) ((100 * j) / length));
            }
        }
    }

    public final void l(String str, String str2, xq2 xq2Var) throws IOException {
        rt0.f(str, n72.a("70DWpS5IlSLyecW0JQ==\n", "iymkwE08+lA=\n"));
        rt0.f(str2, n72.a("pL0oB1aHHMG/oDA=\n", "3tRYQT/reZE=\n"));
        rt0.f(xq2Var, n72.a("fhJl9Y5zQFA=\n", "EnsWgesdJSI=\n"));
        xq2Var.onStart();
        File file = new File(str);
        if (!file.isDirectory()) {
            xq2Var.a(10001);
            return;
        }
        ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(new File(str2))));
        String name = file.getName();
        rt0.e(name, n72.a("2wIRDxIo6IeSSUto\n", "vGdlQXNFja8=\n"));
        k(file, name, zipOutputStream, xq2Var);
        zipOutputStream.close();
        xq2Var.onSuccess();
    }

    public final void m(ArrayList arrayList, String str, xq2 xq2Var) {
        rt0.f(str, n72.a("MuNvKR4AFg==\n", "SIofb3dsc30=\n"));
        rt0.f(xq2Var, n72.a("jdLvoXaUB4g=\n", "4buc1RP6Yvo=\n"));
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(str)));
            try {
                xq2Var.onStart();
                sv1 sv1Var = new sv1();
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        if (str2 != null && new File(str2).exists()) {
                            sv1Var.a += new File(str2).length();
                        }
                    }
                }
                sv1 sv1Var2 = new sv1();
                Iterable<xr0> iterableV = arrayList != null ? vt.V(arrayList) : null;
                rt0.c(iterableV);
                for (xr0 xr0Var : iterableV) {
                    int iA = xr0Var.a();
                    String str3 = (String) xr0Var.b();
                    if (str3 != null && new File(str3).exists()) {
                        FileInputStream fileInputStream = new FileInputStream(str3);
                        try {
                            BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
                            try {
                                zipOutputStream.putNextEntry(new ZipEntry(str3));
                                long jA = sv1Var2.a + dh.a(bufferedInputStream, zipOutputStream, 1024);
                                sv1Var2.a = jA;
                                xq2Var.onProgress((int) ((jA * 100) / sv1Var.a));
                                ss.a(bufferedInputStream, null);
                                ss.a(fileInputStream, null);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    ss.a(bufferedInputStream, th);
                                    throw th2;
                                }
                            }
                        } finally {
                        }
                    }
                    if (iA == nt.h(arrayList)) {
                        xq2Var.c(iA);
                    }
                    if (b) {
                        xq2Var.b(iA);
                        ss.a(zipOutputStream, null);
                        return;
                    }
                }
                xq2Var.onSuccess();
                pi2 pi2Var = pi2.a;
                ss.a(zipOutputStream, null);
            } finally {
            }
        } catch (Exception unused) {
            xq2Var.a(d);
        }
    }
}
