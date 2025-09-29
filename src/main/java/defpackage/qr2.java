package defpackage;

import android.content.Context;
import android.os.Environment;
import com.facebook.imageutils.JfifUtil;
import java.io.File;

/* loaded from: classes.dex */
public final class qr2 {
    public Context a;
    public String c;
    public ss2 b = null;
    public final int d = 128;

    public class a implements Runnable {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                qr2.k(this.a);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public qr2(android.content.Context r2, boolean r3, defpackage.es2 r4) {
        /*
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.b = r0
            java.lang.String r0 = "/sdcard/Amap/RMap"
            r1.c = r0
            r0 = 128(0x80, float:1.794E-43)
            r1.d = r0
            r1.a = r2
            if (r4 != 0) goto L13
            return
        L13:
            r0 = 1
            if (r3 != r0) goto L21
            java.io.File r2 = r2.getFilesDir()
            java.lang.String r2 = r2.getPath()
            r1.c = r2
            goto L4c
        L21:
            java.lang.String r2 = r4.o
            if (r2 == 0) goto L44
            java.lang.String r3 = ""
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L44
            java.io.File r2 = new java.io.File
            java.lang.String r3 = r4.o
            r2.<init>(r3)
            boolean r3 = r2.exists()
            if (r3 != 0) goto L3e
            boolean r3 = r2.mkdirs()
        L3e:
            java.lang.String r2 = r4.o
            r1.c = r2
            if (r3 != 0) goto L4c
        L44:
            android.content.Context r2 = r1.a
            java.lang.String r2 = c(r2, r4)
            r1.c = r2
        L4c:
            defpackage.ws2.b()
            java.lang.String r2 = "cache_path"
            java.lang.String r3 = r1.c
            defpackage.ws2.e(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qr2.<init>(android.content.Context, boolean, es2):void");
    }

    public static int a(int i, int i2) {
        return ((i % 128) * 128) + (i2 % 128);
    }

    public static String c(Context context, es2 es2Var) {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return context.getFilesDir().getPath();
        }
        File file = new File(ut2.o(context), es2Var.d);
        if (!file.exists()) {
            file.mkdir();
        }
        return file.toString() + "/";
    }

    public static void e(String str) {
        new Thread(new a(str)).start();
    }

    public static void f(byte[] bArr) {
        if (bArr == null || bArr.length != 4) {
            return;
        }
        byte b = bArr[0];
        bArr[0] = bArr[3];
        bArr[3] = b;
        byte b2 = bArr[1];
        bArr[1] = bArr[2];
        bArr[2] = b2;
    }

    public static byte[] h(int i) {
        return new byte[]{(byte) (i & JfifUtil.MARKER_FIRST_BYTE), (byte) ((65280 & i) >> 8), (byte) ((16711680 & i) >> 16), (byte) ((i & (-16777216)) >> 24)};
    }

    public static int j(byte[] bArr) {
        return ((bArr[3] << 24) & (-16777216)) | (bArr[0] & 255) | ((bArr[1] << 8) & 65280) | ((bArr[2] << 16) & 16711680);
    }

    public static boolean k(String str) {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile() ? l(str) : m(str);
        }
        return false;
    }

    public static boolean l(String str) {
        File file = new File(str);
        if (!file.isFile() || !file.exists()) {
            return false;
        }
        file.delete();
        return true;
    }

    public static boolean m(String str) {
        String str2 = File.separator;
        if (!str.endsWith(str2)) {
            str = str + str2;
        }
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            boolean zM = true;
            for (int i = 0; i < fileArrListFiles.length; i++) {
                if (!fileArrListFiles[i].isFile()) {
                    zM = m(fileArrListFiles[i].getAbsolutePath());
                    if (!zM) {
                        break;
                    }
                } else {
                    zM = l(fileArrListFiles[i].getAbsolutePath());
                    if (!zM) {
                        break;
                    }
                }
            }
            if (zM && file.delete()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:102|65|(2:96|66)|100|73|77|(1:79)(2:80|112)) */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00c1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00c2, code lost:
    
        defpackage.ut2.j(r0, "CachManager", "getTileFromCach");
     */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00c9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ca A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #1 {all -> 0x0042, blocks: (B:3:0x0008, B:5:0x0017, B:8:0x0022, B:11:0x0030, B:15:0x003c, B:25:0x0050, B:29:0x0058, B:30:0x005a, B:34:0x0062, B:41:0x0074, B:44:0x0082, B:52:0x0091, B:56:0x0099, B:60:0x00a1, B:73:0x00bd, B:77:0x00c5, B:80:0x00ca, B:76:0x00c2, B:72:0x00ba, B:82:0x00d3, B:85:0x00d8, B:59:0x009e, B:55:0x0096, B:47:0x0089, B:38:0x006e, B:33:0x005f, B:28:0x0055, B:20:0x0046, B:35:0x0069), top: B:91:0x0008, inners: #0, #2, #3, #5, #6, #8, #9, #10, #11 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(defpackage.it2 r14) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qr2.b(it2):int");
    }

    public final void d(ss2 ss2Var) {
        this.b = ss2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0038, code lost:
    
        if (r5.createNewFile() == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00a8, code lost:
    
        if (r14.createNewFile() == false) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean g(byte[] r14, defpackage.it2 r15) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qr2.g(byte[], it2):boolean");
    }

    public final String[] i(it2 it2Var, boolean z) {
        int i = (it2Var.b / 128) / 10;
        int i2 = (it2Var.c / 128) / 10;
        String[] strArr = new String[2];
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(this.c);
            sb.append("/");
            sb.append(it2Var.d);
            sb.append("/");
            sb.append(i);
            sb.append("/");
            sb.append(i2);
            sb.append("/");
            if (!z) {
                File file = new File(sb.toString());
                if (!file.exists()) {
                    file.mkdirs();
                }
            }
            sb.append(it2Var.b());
            strArr[0] = sb.toString() + ".idx";
            strArr[1] = sb.toString() + ".dat";
        } catch (Throwable th) {
            ut2.j(th, "CachManager", "getCachFileName");
        }
        return strArr;
    }
}
