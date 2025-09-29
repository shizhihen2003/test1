package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.idst.nui.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.security.MessageDigest;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class yu2 {
    public static String a = "";
    public static String b = "";
    public static String c = "";
    public static String d = "";
    public static String e = null;
    public static boolean f = false;

    public class a extends my2 {
        public final /* synthetic */ Context b;
        public final /* synthetic */ String c;

        public a(Context context, String str) {
            this.b = context;
            this.c = str;
        }

        @Override // defpackage.my2
        public final void a() {
            FileOutputStream fileOutputStream = null;
            try {
                File file = new File(kw2.i(this.b, "k.store"));
                if (!file.getParentFile().exists()) {
                    file.getParentFile().mkdirs();
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    fileOutputStream2.write(mv2.o(this.c));
                    try {
                        fileOutputStream2.close();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    try {
                        hw2.e(th, "AI", "stf");
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                        }
                    } catch (Throwable th4) {
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th5) {
                                th5.printStackTrace();
                            }
                        }
                        throw th4;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }
    }

    public static String a(Context context) {
        try {
            return l(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return d;
        }
    }

    public static void b(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        d = str;
        if (context != null) {
            ly2.f().d(new a(context, str));
        }
    }

    public static void c(String str) {
        b = str;
    }

    public static boolean d() {
        if (f) {
            return true;
        }
        if (g(e)) {
            f = true;
            return true;
        }
        if (!TextUtils.isEmpty(e)) {
            f = false;
            e = null;
            return false;
        }
        if (g(b)) {
            f = true;
            return true;
        }
        if (!TextUtils.isEmpty(b)) {
            f = false;
            b = null;
            return false;
        }
        return true;
    }

    public static String e(Context context) {
        try {
        } catch (Throwable th) {
            hw2.e(th, "AI", "gAN");
        }
        if (!"".equals(a)) {
            return a;
        }
        PackageManager packageManager = context.getPackageManager();
        a = (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 0));
        return a;
    }

    public static String f(Context context) {
        String str;
        try {
            str = b;
        } catch (Throwable th) {
            hw2.e(th, "AI", "gpck");
        }
        if (str != null && !"".equals(str)) {
            return b;
        }
        String packageName = context.getPackageName();
        b = packageName;
        if (!g(packageName)) {
            b = context.getPackageName();
        }
        return b;
    }

    public static boolean g(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        str.toCharArray();
        for (char c2 : str.toCharArray()) {
            if (('A' > c2 || c2 > 'z') && (('0' > c2 || c2 > ':') && c2 != '.')) {
                try {
                    mw2.l(mv2.a(), str, "errorPackage");
                } catch (Throwable unused) {
                }
                return false;
            }
        }
        return true;
    }

    public static String h(Context context) {
        try {
        } catch (Throwable th) {
            hw2.e(th, "AI", "gAV");
        }
        if (!"".equals(c)) {
            return c;
        }
        c = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        String str = c;
        return str == null ? "" : str;
    }

    public static String i(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
            byte[] bArrDigest = MessageDigest.getInstance(mv2.u("IU0hBMQ")).digest(packageInfo.signatures[0].toByteArray());
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b2 : bArrDigest) {
                String upperCase = Integer.toHexString(b2 & 255).toUpperCase(Locale.US);
                if (upperCase.length() == 1) {
                    stringBuffer.append(Constants.ModeFullMix);
                }
                stringBuffer.append(upperCase);
                stringBuffer.append(":");
            }
            String strF = packageInfo.packageName;
            if (g(strF)) {
                strF = packageInfo.packageName;
            }
            if (!TextUtils.isEmpty(b)) {
                strF = f(context);
            }
            stringBuffer.append(strF);
            String string = stringBuffer.toString();
            e = string;
            return string;
        } catch (Throwable th) {
            hw2.e(th, "AI", "gsp");
            return e;
        }
    }

    public static String j(Context context) {
        try {
            zu2.f(context);
        } catch (Throwable unused) {
        }
        try {
            return l(context);
        } catch (Throwable th) {
            hw2.e(th, "AI", "gKy");
            return d;
        }
    }

    public static String k(Context context) {
        FileInputStream fileInputStream;
        Throwable th;
        File file = new File(kw2.i(context, "k.store"));
        if (!file.exists()) {
            return "";
        }
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Throwable th2) {
            fileInputStream = null;
            th = th2;
        }
        try {
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            String strG = mv2.g(bArr);
            String str = strG.length() == 32 ? strG : "";
            try {
                fileInputStream.close();
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
            return str;
        } catch (Throwable th4) {
            th = th4;
            try {
                hw2.e(th, "AI", "gKe");
                try {
                    if (file.exists()) {
                        file.delete();
                    }
                } catch (Throwable th5) {
                    th5.printStackTrace();
                }
                return "";
            } finally {
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th6) {
                        th6.printStackTrace();
                    }
                }
            }
        }
    }

    public static String l(Context context) throws PackageManager.NameNotFoundException {
        Bundle bundle;
        String str = d;
        if (str == null || str.equals("")) {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                return d;
            }
            String string = bundle.getString("com.amap.api.v2.apikey");
            d = string;
            if (string == null) {
                d = k(context);
            }
        }
        return d;
    }
}
