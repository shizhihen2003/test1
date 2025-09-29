package defpackage;

import android.app.Application;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.alibaba.idst.nui.Constants;
import com.alibaba.idst.nui.FileUtil;
import com.amap.api.col.p0002sl.lf;
import com.amap.api.location.AMapLocation;
import com.facebook.imageutils.JfifUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class l23 {
    public static int a;
    public static String[] b;
    public static WifiManager c;
    public static String d;

    public static long A() {
        return SystemClock.elapsedRealtime();
    }

    public static FileInputStream B(File file) throws IOException {
        if (!file.exists()) {
            throw new FileNotFoundException("File '" + file + "' does not exist");
        }
        if (file.isDirectory()) {
            throw new IOException("File '" + file + "' exists but is a directory");
        }
        if (file.canRead()) {
            return new FileInputStream(file);
        }
        throw new IOException("File '" + file + "' cannot be read");
    }

    public static String C(Context context) {
        PackageInfo packageInfo;
        if (!TextUtils.isEmpty(d23.k)) {
            return d23.k;
        }
        if (context == null) {
            return null;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(yu2.f(context), 64);
        } catch (Throwable th) {
            d23.h(th, "Utils", "getAppName part");
            packageInfo = null;
        }
        try {
            if (TextUtils.isEmpty(d23.l)) {
                d23.l = null;
            }
        } catch (Throwable th2) {
            d23.h(th2, "Utils", "getAppName");
        }
        StringBuilder sb = new StringBuilder();
        if (packageInfo != null) {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            CharSequence charSequenceLoadLabel = applicationInfo != null ? applicationInfo.loadLabel(context.getPackageManager()) : null;
            if (charSequenceLoadLabel != null) {
                sb.append(charSequenceLoadLabel.toString());
            }
            if (!TextUtils.isEmpty(packageInfo.versionName)) {
                sb.append(packageInfo.versionName);
            }
        }
        String strF = yu2.f(context);
        if (!TextUtils.isEmpty(strF)) {
            sb.append(",");
            sb.append(strF);
        }
        if (!TextUtils.isEmpty(d23.l)) {
            sb.append(",");
            sb.append(d23.l);
        }
        String string = sb.toString();
        d23.k = string;
        return string;
    }

    public static ArrayList D(String str) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("#");
            for (int i = 0; i < strArrSplit.length; i++) {
                if (strArrSplit[i].contains(",nb") || strArrSplit[i].contains(",access")) {
                    arrayList.add(strArrSplit[i]);
                }
            }
        }
        return arrayList;
    }

    public static boolean E(Context context, String str) {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getApplicationContext().getPackageManager().getPackageInfo(str, 256);
        } catch (Throwable unused) {
            packageInfo = null;
        }
        return packageInfo != null;
    }

    public static boolean F(AMapLocation aMapLocation) {
        double longitude = aMapLocation.getLongitude();
        double latitude = aMapLocation.getLatitude();
        return !(longitude == 0.0d && latitude == 0.0d) && longitude <= 180.0d && latitude <= 90.0d && longitude >= -180.0d && latitude >= -90.0d;
    }

    public static byte[] G(int i, byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            bArr = new byte[4];
        }
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr[i2] = (byte) ((i >> (i2 * 8)) & JfifUtil.MARKER_FIRST_BYTE);
        }
        return bArr;
    }

    public static double H(double d2) {
        return ((long) (d2 * 100.0d)) / 100.0d;
    }

    public static double I(String str) {
        return Double.parseDouble(str);
    }

    public static int J() {
        int i = a;
        if (i > 0) {
            return i;
        }
        try {
            try {
                return h23.g("android.os.Build$VERSION", "SDK_INT");
            } catch (Throwable unused) {
                return Integer.parseInt(h23.d("android.os.Build$VERSION", "SDK").toString());
            }
        } catch (Throwable unused2) {
            return 0;
        }
    }

    public static NetworkInfo K(Context context) {
        try {
            return bv2.N(context);
        } catch (Throwable th) {
            d23.h(th, "Utils", "getNetWorkInfo");
            return null;
        }
    }

    public static FileOutputStream L(File file) throws IOException {
        if (!file.exists()) {
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                    throw new IOException("Directory '" + parentFile + "' could not be created");
                }
                file.createNewFile();
            }
        } else {
            if (file.isDirectory()) {
                throw new IOException("File '" + file + "' exists but is a directory");
            }
            if (!file.canWrite()) {
                throw new IOException("File '" + file + "' cannot be written to");
            }
        }
        return new FileOutputStream(file, false);
    }

    public static boolean M(Context context, String str) {
        if (context == null) {
            return false;
        }
        try {
            return context.checkSelfPermission(mv2.u(str)) == 0;
        } catch (Throwable unused) {
            f23.c();
            return false;
        }
    }

    public static float N(String str) {
        return Float.parseFloat(str);
    }

    public static int O() {
        return new Random().nextInt(65536) - 32768;
    }

    public static boolean P(Context context) {
        try {
            NetworkInfo networkInfoK = K(context);
            if (networkInfoK != null) {
                if (networkInfoK.isConnectedOrConnecting()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean Q(Context context, String str) {
        return ((Integer) h23.e(str, "getInt", new Object[]{context.getContentResolver(), ((String) h23.d(str, "AIRPLANE_MODE_ON")).toString()}, new Class[]{ContentResolver.class, String.class})).intValue() == 1;
    }

    public static int R(String str) {
        return Integer.parseInt(str);
    }

    public static String S() {
        try {
            return cv2.f("S128DF1572465B890OE3F7A13167KLEI".getBytes("UTF-8")).substring(20);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static boolean T(Context context) {
        if (context.getApplicationInfo().targetSdkVersion >= 23) {
            Application application = (Application) context;
            for (String str : o03.P) {
                if (h23.f(application.getBaseContext(), "checkSelfPermission", str) != 0) {
                    return false;
                }
            }
        } else {
            for (String str2 : o03.P) {
                if (context.checkCallingOrSelfPermission(str2) != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public static int U(String str) {
        return Integer.parseInt(str, 16);
    }

    public static boolean V(Context context) {
        if (context.getApplicationInfo().targetSdkVersion < 29 || Build.VERSION.SDK_INT < 29) {
            return true;
        }
        try {
            return h23.f(((Application) context).getBaseContext(), "checkSelfPermission", o03.Q) == 0;
        } catch (Throwable unused) {
            return true;
        }
    }

    public static byte W(String str) {
        return Byte.parseByte(str);
    }

    public static boolean X(Context context) {
        boolean zIsWifiEnabled;
        if (context == null) {
            return true;
        }
        if (c == null) {
            c = (WifiManager) g(context, "wifi");
        }
        try {
            if (M(context, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
                zIsWifiEnabled = c.isWifiEnabled();
            } else {
                d23.h(new Exception("n_aws"), "OPENSDK_UTS", "iwfal_n_aws");
                zIsWifiEnabled = false;
            }
            try {
                f23.c();
            } catch (Throwable unused) {
                f23.d();
                return zIsWifiEnabled ? zIsWifiEnabled : zIsWifiEnabled;
            }
        } catch (Throwable unused2) {
            zIsWifiEnabled = false;
        }
        if (zIsWifiEnabled && J() > 17) {
            try {
                return "true".equals(String.valueOf(h23.c(c, "isScanAlwaysAvailable", new Object[0])));
            } catch (Throwable unused3) {
                return zIsWifiEnabled;
            }
        }
    }

    public static String Y(Context context) {
        NetworkInfo networkInfoK = K(context);
        if (networkInfoK == null || !networkInfoK.isConnectedOrConnecting()) {
            return "DISCONNECTED";
        }
        int type = networkInfoK.getType();
        if (type == 1) {
            return "WIFI";
        }
        if (type != 0) {
            return "UNKNOWN";
        }
        String subtypeName = networkInfoK.getSubtypeName();
        switch (networkInfoK.getSubtype()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return "2G";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return "3G";
            case 13:
                return "4G";
            default:
                if (!"GSM".equalsIgnoreCase(subtypeName)) {
                    if (!"TD-SCDMA".equalsIgnoreCase(subtypeName) && !"WCDMA".equalsIgnoreCase(subtypeName) && !"CDMA2000".equalsIgnoreCase(subtypeName)) {
                        return subtypeName;
                    }
                    return "3G";
                }
                return "2G";
        }
    }

    public static boolean Z(String str) {
        try {
            String str2 = Build.MANUFACTURER;
            String str3 = Build.BRAND;
            if (!str2.equalsIgnoreCase(str)) {
                if (!str3.toLowerCase().contains(str)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            f23.c();
            return false;
        }
    }

    public static double a(double d2) {
        return y(d2);
    }

    public static String a0(Context context) {
        String strH = bv2.H();
        if (TextUtils.isEmpty(strH) || strH.equals("00:00:00:00:00:00")) {
            strH = k23.d(context);
        }
        return TextUtils.isEmpty(strH) ? "00:00:00:00:00:00" : strH;
    }

    public static float b(float f) {
        return (float) (((long) (f * 100.0d)) / 100.0d);
    }

    public static boolean b0(Context context) {
        return Build.VERSION.SDK_INT >= 28 && context.getApplicationInfo().targetSdkVersion >= 28;
    }

    public static float c(AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        return d(new double[]{aMapLocation.getLatitude(), aMapLocation.getLongitude(), aMapLocation2.getLatitude(), aMapLocation2.getLongitude()});
    }

    public static boolean c0(Context context) {
        ServiceInfo serviceInfo;
        try {
            serviceInfo = context.getPackageManager().getServiceInfo(new ComponentName(context, "com.amap.api.location.APSService"), 128);
        } catch (Throwable unused) {
            serviceInfo = null;
        }
        return serviceInfo != null;
    }

    public static float d(double[] dArr) {
        float[] fArr = new float[1];
        Location.distanceBetween(dArr[0], dArr[1], dArr[2], dArr[3], fArr);
        return fArr[0];
    }

    public static String d0(Context context) {
        if (d == null) {
            d = r13.b(MessageDigestAlgorithms.MD5, yu2.f(context));
        }
        return d;
    }

    public static int e(NetworkInfo networkInfo) {
        if (networkInfo != null && networkInfo.isAvailable() && networkInfo.isConnected()) {
            return networkInfo.getType();
        }
        return -1;
    }

    public static boolean e0(Context context) {
        try {
            if (!h0(context) && !g0(context)) {
                if (!f0(context)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            f23.c();
            return false;
        }
    }

    public static long f() {
        return System.currentTimeMillis();
    }

    public static boolean f0(Context context) {
        return Z("huawei") && i0(context) && k0(context);
    }

    public static Object g(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            return context.getApplicationContext().getSystemService(str);
        } catch (Throwable th) {
            d23.h(th, "Utils", "getServ");
            return null;
        }
    }

    public static boolean g0(Context context) {
        return Z("vivo") && i0(context) && j0(context);
    }

    public static String h(int i) {
        if (i == 33) {
            return "补偿定位失败，未命中缓存";
        }
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                break;
            default:
                switch (i) {
                }
        }
        return "其他错误";
    }

    public static boolean h0(Context context) {
        try {
            if (Build.VERSION.SDK_INT < 31 || context == null || context.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
                return false;
            }
            return context.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0;
        } catch (Throwable unused) {
            f23.c();
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String i(long r4, java.lang.String r6) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 == 0) goto L8
            java.lang.String r6 = "yyyy-MM-dd HH:mm:ss"
        L8:
            r0 = 0
            java.text.SimpleDateFormat r1 = new java.text.SimpleDateFormat     // Catch: java.lang.Throwable -> L17
            java.util.Locale r2 = java.util.Locale.CHINA     // Catch: java.lang.Throwable -> L17
            r1.<init>(r6, r2)     // Catch: java.lang.Throwable -> L17
            r1.applyPattern(r6)     // Catch: java.lang.Throwable -> L14
            goto L20
        L14:
            r6 = move-exception
            r0 = r1
            goto L18
        L17:
            r6 = move-exception
        L18:
            java.lang.String r1 = "Utils"
            java.lang.String r2 = "formatUTC"
            defpackage.d23.h(r6, r1, r2)
            r1 = r0
        L20:
            r2 = 0
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 > 0) goto L2a
            long r4 = f()
        L2a:
            if (r1 != 0) goto L2f
            java.lang.String r4 = "NULL"
            return r4
        L2f:
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.String r4 = r1.format(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l23.i(long, java.lang.String):java.lang.String");
    }

    public static boolean i0(Context context) {
        try {
            int i = Build.VERSION.SDK_INT;
            int i2 = context.getApplicationInfo().targetSdkVersion;
            return ((i == 30) && (i2 >= 23)) || ((i == 31) && (i2 <= 30 && i2 >= 23));
        } catch (Throwable unused) {
            f23.c();
            return false;
        }
    }

    public static String j(ConnectivityManager connectivityManager) {
        int subtype = 0;
        if (connectivityManager != null) {
            try {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null) {
                    subtype = activeNetworkInfo.getSubtype();
                }
            } catch (Throwable unused) {
            }
        }
        switch (subtype) {
            case 1:
                return "GPRS";
            case 2:
                return "EDGE";
            case 3:
                return "UMTS";
            case 4:
                return "CDMA";
            case 5:
                return "EVDO_0";
            case 6:
                return "EVDO_A";
            case 7:
                return "1xRTT";
            case 8:
                return "HSDPA";
            case 9:
                return "HSUPA";
            case 10:
                return "HSPA";
            case 11:
                return "IDEN";
            case 12:
                return "EVDO_B";
            case 13:
                return "LTE";
            case 14:
                return "EHRPD";
            case 15:
                return "HSPAP";
            default:
                return "UNKWN";
        }
    }

    public static boolean j0(Context context) {
        Cursor cursorQuery;
        boolean z = false;
        try {
            cursorQuery = context.getContentResolver().query(Uri.parse("content://com.vivo.permissionmanager.provider.permission/fuzzy_location_apps"), new String[]{"package_name", "selected_fuzzy"}, "package_name=?", new String[]{context.getPackageName()}, null);
            boolean z2 = false;
            while (cursorQuery != null) {
                try {
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                    if (cursorQuery.getString(0) != null && cursorQuery.getInt(1) == 1) {
                        z2 = true;
                    }
                } catch (Throwable unused) {
                    z = z2;
                    try {
                        f23.c();
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return z;
                    } catch (Throwable unused2) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return z;
                    }
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return z2;
        } catch (Throwable unused3) {
            cursorQuery = null;
        }
    }

    public static List k(File file) throws IOException {
        FileInputStream fileInputStreamB;
        InputStreamReader inputStreamReader;
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = null;
        try {
            try {
                fileInputStreamB = B(file);
                try {
                    inputStreamReader = new InputStreamReader(fileInputStreamB, Charset.defaultCharset());
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                        while (true) {
                            try {
                                String line = bufferedReader2.readLine();
                                if (line == null) {
                                    break;
                                }
                                arrayList.add(line);
                            } catch (Throwable unused) {
                                bufferedReader = bufferedReader2;
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (inputStreamReader != null) {
                                    inputStreamReader.close();
                                }
                                if (fileInputStreamB != null) {
                                    fileInputStreamB.close();
                                }
                                return arrayList;
                            }
                        }
                        bufferedReader2.close();
                        inputStreamReader.close();
                        fileInputStreamB.close();
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    inputStreamReader = null;
                }
            } catch (Throwable unused4) {
                fileInputStreamB = null;
                inputStreamReader = null;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public static boolean k0(Context context) {
        if (context == null) {
            return false;
        }
        try {
            try {
                return context.checkSelfPermission("com.huawei.permission.ACCESS_APPROXIMATELY_LOCATION") == 0;
            } catch (Throwable unused) {
                f23.c();
                return false;
            }
        } catch (Throwable unused2) {
            return false;
        }
    }

    public static void l(File file, String str) throws IOException {
        FileOutputStream fileOutputStreamL = null;
        try {
            try {
                fileOutputStreamL = L(file);
                if (str != null) {
                    fileOutputStreamL.write(str.getBytes());
                }
                try {
                    fileOutputStreamL.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } catch (Throwable th) {
                if (fileOutputStreamL != null) {
                    try {
                        fileOutputStreamL.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException e3) {
            e3.printStackTrace();
            if (fileOutputStreamL != null) {
                try {
                    fileOutputStreamL.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
        }
    }

    public static boolean m(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return J() < 17 ? Q(context, "android.provider.Settings$System") : Q(context, "android.provider.Settings$Global");
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean n(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursorQuery;
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String strReplace = "2.0.201501131131".replace(FileUtil.FILE_EXTENSION_SEPARATOR, "");
        if (sQLiteDatabase != null) {
            try {
                if (sQLiteDatabase.isOpen()) {
                    cursorQuery = sQLiteDatabase.query("sqlite_master", new String[]{"count(*) as c"}, "type = 'table' AND name = '" + str.trim() + strReplace + "'", null, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                if (cursorQuery.getInt(0) > 0) {
                                    z = true;
                                }
                            }
                        } catch (Throwable unused) {
                            if (cursorQuery == null) {
                                return true;
                            }
                            cursorQuery.close();
                            return true;
                        }
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return z;
                }
            } catch (Throwable unused2) {
                cursorQuery = null;
            }
        }
        return false;
    }

    public static boolean o(Location location, int i) {
        try {
            if (location.isFromMockProvider()) {
                return true;
            }
        } catch (Throwable unused) {
        }
        try {
            Bundle extras = location.getExtras();
            if (extras != null && extras.getInt("satellites") > 0) {
                if (i == 0 && location.getAltitude() == 0.0d && location.getBearing() == 0.0f) {
                    if (location.getSpeed() == 0.0f) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        } catch (Throwable unused2) {
            return false;
        }
    }

    public static boolean p(lf lfVar) {
        if (lfVar == null || "8".equals(lfVar.O0()) || Constants.ModeAsrLocal.equals(lfVar.O0()) || "6".equals(lfVar.O0())) {
            return false;
        }
        return F(lfVar);
    }

    public static boolean q(AMapLocation aMapLocation) {
        if (aMapLocation != null && aMapLocation.E() == 0) {
            return F(aMapLocation);
        }
        return false;
    }

    public static boolean r(String str) {
        return (TextUtils.isEmpty(str) || "00:00:00:00:00:00".equals(str) || "02:00:00:00:00:00".equals(str) || str.contains(" :")) ? false : true;
    }

    public static boolean s(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ArrayList arrayListD = D(str);
            String[] strArrSplit = str2.toString().split("#");
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                if (strArrSplit[i3].contains(",nb") || strArrSplit[i3].contains(",access")) {
                    i++;
                    if (arrayListD.contains(strArrSplit[i3])) {
                        i2++;
                    }
                }
            }
            if (i2 * 2 >= (arrayListD.size() + i) * 0.618d) {
                return true;
            }
        }
        return false;
    }

    public static boolean t(JSONObject jSONObject, String str) {
        return mv2.m(jSONObject, str);
    }

    public static byte[] u(int i, byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            bArr = new byte[2];
        }
        bArr[0] = (byte) (i & JfifUtil.MARKER_FIRST_BYTE);
        bArr[1] = (byte) ((i & 65280) >> 8);
        return bArr;
    }

    public static byte[] v(long j) {
        byte[] bArr = new byte[8];
        for (int i = 0; i < 8; i++) {
            bArr[i] = (byte) ((j >> (i * 8)) & 255);
        }
        return bArr;
    }

    public static byte[] w(byte[] bArr) {
        return mv2.t(bArr);
    }

    public static String[] x(TelephonyManager telephonyManager) {
        String[] strArr;
        String networkOperator = telephonyManager != null ? telephonyManager.getNetworkOperator() : null;
        String[] strArr2 = {Constants.ModeFullMix, Constants.ModeFullMix};
        if (!TextUtils.isEmpty(networkOperator) && TextUtils.isDigitsOnly(networkOperator) && networkOperator.length() > 4) {
            strArr2[0] = networkOperator.substring(0, 3);
            char[] charArray = networkOperator.substring(3).toCharArray();
            int i = 0;
            while (i < charArray.length && Character.isDigit(charArray[i])) {
                i++;
            }
            strArr2[1] = networkOperator.substring(3, i + 3);
        }
        try {
        } catch (Throwable th) {
            d23.h(th, "Utils", "getMccMnc");
        }
        if (Integer.parseInt(strArr2[0]) == 0) {
            strArr2[0] = Constants.ModeFullMix;
        }
        if (Constants.ModeFullMix.equals(strArr2[0]) || Constants.ModeFullMix.equals(strArr2[1])) {
            return (Constants.ModeFullMix.equals(strArr2[0]) && Constants.ModeFullMix.equals(strArr2[1]) && (strArr = b) != null) ? strArr : strArr2;
        }
        b = strArr2;
        return strArr2;
    }

    public static double y(double d2) {
        return ((long) (d2 * 1000000.0d)) / 1000000.0d;
    }

    public static int z(byte[] bArr) {
        int i = 0;
        for (int i2 = 0; i2 < 2; i2++) {
            i |= (bArr[i2] & 255) << ((1 - i2) * 8);
        }
        return i;
    }
}
