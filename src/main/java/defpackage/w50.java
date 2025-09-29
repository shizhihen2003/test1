package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class w50 {
    public static final String b = n72.a("plshna3P\n", "Q8ineDhpRXE=\n");
    public static final w50 a = new w50();

    public final String a(Context context, String str) throws IOException {
        rt0.f(context, n72.a("6iJzM/n5jA==\n", "iU0dR5yB+Hg=\n"));
        rt0.f(str, n72.a("mQlX1dda0i4=\n", "/2A7sLk7v0s=\n"));
        String str2 = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(context.getFilesDir().getPath() + File.separatorChar + str));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                str2 = str2 + line;
            }
            bufferedReader.close();
        } catch (Exception unused) {
        }
        return str2;
    }

    public final void b(Context context, String str) {
        rt0.f(context, n72.a("W4PyFGWTPw==\n", "OOycYADrS74=\n"));
        rt0.f(str, n72.a("YeFvAhuyueQ=\n", "B4gDZ3XT1IE=\n"));
        File file = new File(context.getFilesDir().getPath() + File.separatorChar + str);
        if (file.exists()) {
            c(file);
        }
    }

    public final void c(File file) {
        rt0.f(file, n72.a("M5GOlBKN\n", "Vf7i8Hf/TGs=\n"));
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    rt0.c(file2);
                    c(file2);
                } else {
                    file2.delete();
                }
            }
        }
        file.delete();
    }

    public final void d(Context context, Uri uri, Function2 function2) throws FileNotFoundException {
        rt0.f(context, n72.a("nqawlCMCFw==\n", "/cne4EZ6Ywo=\n"));
        rt0.f(uri, n72.a("A4VF\n", "dvcsBGl6ww4=\n"));
        rt0.f(function2, n72.a("lerMNVx0\n", "84OiXC8czqs=\n"));
        try {
            String strH = h(context, uri);
            if (strH == null) {
                strH = n72.a("noKYq8LNobCeiJ0=\n", "+uf+yreh1Z4=\n");
            }
            String str = context.getFilesDir().getPath() + File.separatorChar + strH;
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                try {
                    w50 w50Var = a;
                    rt0.c(inputStreamOpenInputStream);
                    w50Var.j(inputStreamOpenInputStream, str, function2);
                    pi2 pi2Var = pi2.a;
                } finally {
                }
            }
            ss.a(inputStreamOpenInputStream, null);
        } catch (Exception unused) {
            function2.invoke(Boolean.FALSE, "");
        }
    }

    public final void e(Context context, String str, String str2) throws IOException {
        rt0.f(context, n72.a("5Vc9V3Z+nA==\n", "hjhTIxMG6BE=\n"));
        rt0.f(str, n72.a("HrHrwz00vwQ=\n", "eNiHplNV0mE=\n"));
        rt0.f(str2, n72.a("CSWrWQ==\n", "Y1bEN/PDFSk=\n"));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(context.getFilesDir().getPath() + File.separatorChar + str));
            byte[] bytes = str2.getBytes(nr.b);
            rt0.e(bytes, n72.a("cpmCPJeF7Z490thQxw==\n", "Ffz2fu7xiO0=\n"));
            fileOutputStream.write(bytes);
            fileOutputStream.close();
        } catch (Exception unused) {
        }
    }

    public final void f(Context context, String str, Function2 function2) throws FileNotFoundException {
        rt0.f(context, n72.a("I82N8HR/lg==\n", "QKLjhBEH4qs=\n"));
        rt0.f(str, n72.a("7Nsl\n", "malM1KqVPI0=\n"));
        rt0.f(function2, n72.a("9nyQWwLw\n", "kBX+MnGYb4s=\n"));
        try {
            String str2 = context.getFilesDir().getPath() + File.separatorChar + (System.currentTimeMillis() + n72.a("M76PJA==\n", "HdT/Q6EvJJ8=\n"));
            if (Build.VERSION.SDK_INT < 29) {
                j(new FileInputStream(new File(str)), str2, function2);
                return;
            }
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(Uri.parse(str));
            if (inputStreamOpenInputStream != null) {
                try {
                    w50 w50Var = a;
                    rt0.c(inputStreamOpenInputStream);
                    w50Var.j(inputStreamOpenInputStream, str2, function2);
                    pi2 pi2Var = pi2.a;
                } finally {
                }
            }
            ss.a(inputStreamOpenInputStream, null);
        } catch (Exception unused) {
            function2.invoke(Boolean.FALSE, "");
        }
    }

    public final void g(Context context, byte[] bArr, String str, Function1 function1) throws IOException {
        rt0.f(context, n72.a("BICtYYSfmw==\n", "Z+/DFeHn76s=\n"));
        rt0.f(bArr, n72.a("xPNaCwIV8gjf\n", "pooubkNngGk=\n"));
        rt0.f(str, n72.a("7GRWbRQaQJs=\n", "ig06CHp7Lf4=\n"));
        rt0.f(function1, n72.a("DBT8L85cnwgGHg==\n", "Y3q6RqA17GA=\n"));
        try {
            String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
            StringBuilder sb = new StringBuilder();
            sb.append(absolutePath);
            char c = File.separatorChar;
            sb.append(c);
            sb.append(b);
            String string = sb.toString();
            File file = new File(string);
            if (!file.exists()) {
                file.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(new File(string + c + str));
            fileOutputStream.write(bArr);
            fileOutputStream.close();
            function1.invoke(Boolean.TRUE);
        } catch (Exception unused) {
            function1.invoke(Boolean.FALSE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String h(android.content.Context r9, android.net.Uri r10) throws java.io.IOException {
        /*
            r8 = this;
            java.lang.String r0 = r10.getScheme()
            java.lang.String r1 = "BBE48c+sIg==\n"
            java.lang.String r2 = "Z35WharCViM=\n"
            java.lang.String r1 = defpackage.n72.a(r1, r2)
            boolean r0 = defpackage.rt0.a(r0, r1)
            r1 = 0
            if (r0 == 0) goto L4c
            android.content.ContentResolver r2 = r9.getContentResolver()
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r3 = r10
            android.database.Cursor r9 = r2.query(r3, r4, r5, r6, r7)
            if (r9 == 0) goto L3e
            boolean r0 = r9.moveToFirst()     // Catch: java.lang.Throwable -> L3c
            if (r0 == 0) goto L3e
            java.lang.String r0 = "ybNIxVgh1tjJuUDbTQ==\n"
            java.lang.String r2 = "ltchtihNt6E=\n"
            java.lang.String r0 = defpackage.n72.a(r0, r2)     // Catch: java.lang.Throwable -> L3c
            int r0 = r9.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L3c
            r2 = -1
            if (r0 == r2) goto L3e
            java.lang.String r0 = r9.getString(r0)     // Catch: java.lang.Throwable -> L3c
            goto L3f
        L3c:
            r10 = move-exception
            goto L46
        L3e:
            r0 = r1
        L3f:
            pi2 r2 = defpackage.pi2.a     // Catch: java.lang.Throwable -> L3c
            defpackage.ss.a(r9, r1)
            r1 = r0
            goto L4c
        L46:
            throw r10     // Catch: java.lang.Throwable -> L47
        L47:
            r0 = move-exception
            defpackage.ss.a(r9, r10)
            throw r0
        L4c:
            if (r1 != 0) goto L52
            java.lang.String r1 = r10.getLastPathSegment()
        L52:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w50.h(android.content.Context, android.net.Uri):java.lang.String");
    }

    public final String i(String str) {
        rt0.f(str, n72.a("Ll0Lh5Tg/GA=\n", "SDRn4vqBkQU=\n"));
        String str2 = (String) vt.D(a82.o0(str, new String[]{n72.a("mg==\n", "tAh/LPKW+jk=\n")}, false, 0, 6, null), 1);
        return str2 == null ? n72.a("+Ycr\n", "ieNNrG+3oQs=\n") : str2;
    }

    public final void j(InputStream inputStream, String str, Function2 function2) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str));
            try {
                byte[] bArr = new byte[1024];
                for (int i = bufferedInputStream.read(bArr, 0, 1024); i != -1; i = bufferedInputStream.read(bArr, 0, 1024)) {
                    bufferedOutputStream.write(bArr, 0, i);
                }
                bufferedOutputStream.flush();
                function2.invoke(Boolean.TRUE, str);
                pi2 pi2Var = pi2.a;
                ss.a(bufferedOutputStream, null);
                ss.a(bufferedInputStream, null);
            } finally {
            }
        } finally {
        }
    }
}
