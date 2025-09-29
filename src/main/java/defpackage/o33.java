package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.location.Location;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.SparseArray;
import com.alibaba.idst.nui.Constants;
import com.facebook.imageutils.JfifUtil;
import java.util.Hashtable;
import java.util.Random;

/* loaded from: classes.dex */
public abstract class o33 {
    public static int a;
    public static String[] b;
    public static Hashtable c = new Hashtable();
    public static SparseArray d = null;
    public static String[] e = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
    public static String f = "android.permission.ACCESS_BACKGROUND_LOCATION";
    public static WifiManager g = null;
    public static boolean h = false;

    public static String A(Context context) {
        String strH = bv2.H();
        if (TextUtils.isEmpty(strH) || strH.equals("00:00:00:00:00:00")) {
            strH = n33.b(context);
        }
        String str = TextUtils.isEmpty(strH) ? "00:00:00:00:00:00" : strH;
        if (!h) {
            n33.c(context, str);
            h = true;
        }
        return str;
    }

    public static byte B(String str) {
        return Byte.parseByte(str);
    }

    public static String C() {
        return Build.VERSION.RELEASE;
    }

    public static boolean D(Context context) {
        return Build.VERSION.SDK_INT >= 28 && context.getApplicationInfo().targetSdkVersion >= 28;
    }

    public static int E() {
        return new Random().nextInt(65536) - 32768;
    }

    public static double a(double d2) {
        return ((long) (d2 * 1000000.0d)) / 1000000.0d;
    }

    public static float b(float f2) {
        return (float) (((long) (f2 * 100.0d)) / 100.0d);
    }

    public static float c(double[] dArr) {
        float[] fArr = new float[1];
        Location.distanceBetween(dArr[0], dArr[1], dArr[2], dArr[3], fArr);
        return fArr[0];
    }

    public static int d(int i) {
        return (i * 2) - 113;
    }

    public static int e(NetworkInfo networkInfo) {
        if (networkInfo != null && networkInfo.isAvailable() && networkInfo.isConnected()) {
            return networkInfo.getType();
        }
        return -1;
    }

    public static long f() {
        return System.currentTimeMillis();
    }

    public static Object g(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            return context.getApplicationContext().getSystemService(str);
        } catch (Throwable th) {
            k33.b(th, "Utils", "getServ");
            return null;
        }
    }

    public static boolean h(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return v() < 17 ? s(context, "android.provider.Settings$System") : s(context, "android.provider.Settings$Global");
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean i(String str) {
        return (TextUtils.isEmpty(str) || "00:00:00:00:00:00".equals(str) || str.contains(" :")) ? false : true;
    }

    public static byte[] j(int i, byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            bArr = new byte[2];
        }
        bArr[0] = (byte) (i & JfifUtil.MARKER_FIRST_BYTE);
        bArr[1] = (byte) ((i & 65280) >> 8);
        return bArr;
    }

    public static byte[] k(long j) {
        byte[] bArr = new byte[8];
        for (int i = 0; i < 8; i++) {
            bArr[i] = (byte) ((j >> (i * 8)) & 255);
        }
        return bArr;
    }

    public static byte[] l(byte[] bArr) {
        try {
            return mv2.t(bArr);
        } catch (Throwable th) {
            k33.b(th, "Utils", "gz");
            return null;
        }
    }

    public static String[] m(TelephonyManager telephonyManager) {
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
            k33.b(th, "Utils", "getMccMnc");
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

    public static double n(double d2) {
        return ((long) (d2 * 100.0d)) / 100.0d;
    }

    public static long o() {
        return SystemClock.elapsedRealtime();
    }

    public static String p(int i) {
        switch (i) {
            case 0:
                return "success";
            case 1:
                return "重要参数为空";
            case 2:
                return "WIFI信息不足";
            case 3:
                return "请求参数获取出现异常";
            case 4:
                return "网络连接异常";
            case 5:
                return "解析数据异常";
            case 6:
                return "定位结果错误";
            case 7:
                return "KEY错误";
            case 8:
            case 16:
            case 17:
            default:
                return "其他错误";
            case 9:
                return "初始化异常";
            case 10:
                return "定位服务启动失败";
            case 11:
                return "错误的基站信息，请检查是否插入SIM卡";
            case 12:
                return "缺少定位权限";
            case 13:
                return "网络定位失败，请检查设备是否插入sim卡，是否开启移动网络或开启了wifi模块";
            case 14:
                return "GPS 定位失败，由于设备当前 GPS 状态差,建议持设备到相对开阔的露天场所再次尝试";
            case 15:
                return "当前返回位置为模拟软件返回，请关闭模拟软件，或者在option中设置允许模拟";
            case 18:
                return "定位失败，飞行模式下关闭了WIFI开关，请关闭飞行模式或者打开WIFI开关";
            case 19:
                return "定位失败，没有检查到SIM卡，并且关闭了WIFI开关，请打开WIFI开关或者插入SIM卡";
        }
    }

    public static String q(Context context) {
        PackageInfo packageInfo;
        if (!TextUtils.isEmpty(k33.g)) {
            return k33.g;
        }
        if (context == null) {
            return null;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(yu2.f(context), 64);
        } catch (Throwable th) {
            k33.b(th, "Utils", "getAppName part");
            packageInfo = null;
        }
        try {
            if (TextUtils.isEmpty(k33.h)) {
                k33.h = null;
            }
        } catch (Throwable th2) {
            k33.b(th2, "Utils", "getAppName");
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
        if (!TextUtils.isEmpty(k33.h)) {
            sb.append(",");
            sb.append(k33.h);
        }
        String string = sb.toString();
        k33.g = string;
        return string;
    }

    public static String r(TelephonyManager telephonyManager) {
        if (d == null) {
            SparseArray sparseArray = new SparseArray();
            d = sparseArray;
            sparseArray.append(0, "UNKWN");
            d.append(1, "GPRS");
            d.append(2, "EDGE");
            d.append(3, "UMTS");
            d.append(4, "CDMA");
            d.append(5, "EVDO_0");
            d.append(6, "EVDO_A");
            d.append(7, "1xRTT");
            d.append(8, "HSDPA");
            d.append(9, "HSUPA");
            d.append(10, "HSPA");
            d.append(11, "IDEN");
            d.append(12, "EVDO_B");
            d.append(13, "LTE");
            d.append(14, "EHRPD");
            d.append(15, "HSPAP");
        }
        return (String) d.get(telephonyManager != null ? telephonyManager.getNetworkType() : 0, "UNKWN");
    }

    public static boolean s(Context context, String str) {
        return ((Integer) m33.e(str, "getInt", new Object[]{context.getContentResolver(), ((String) m33.d(str, "AIRPLANE_MODE_ON")).toString()}, new Class[]{ContentResolver.class, String.class})).intValue() == 1;
    }

    public static byte[] t(int i, byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            bArr = new byte[4];
        }
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr[i2] = (byte) ((i >> (i2 * 8)) & JfifUtil.MARKER_FIRST_BYTE);
        }
        return bArr;
    }

    public static byte[] u(String str) {
        return j(y(str), null);
    }

    public static int v() {
        int i = a;
        if (i > 0) {
            return i;
        }
        try {
            try {
                return m33.g("android.os.Build$VERSION", "SDK_INT");
            } catch (Throwable unused) {
                return Integer.parseInt(m33.d("android.os.Build$VERSION", "SDK").toString());
            }
        } catch (Throwable unused2) {
            return 0;
        }
    }

    public static boolean w(Context context) {
        boolean zIsWifiEnabled;
        if (context == null) {
            return true;
        }
        if (g == null) {
            g = (WifiManager) g(context, "wifi");
        }
        try {
            zIsWifiEnabled = g.isWifiEnabled();
        } catch (Throwable unused) {
            zIsWifiEnabled = false;
        }
        if (zIsWifiEnabled || v() <= 17) {
            return zIsWifiEnabled;
        }
        try {
            return "true".equals(String.valueOf(m33.c(g, "isScanAlwaysAvailable", new Object[0])));
        } catch (Throwable unused2) {
            return zIsWifiEnabled;
        }
    }

    public static byte[] x(String str) {
        return t(y(str), null);
    }

    public static int y(String str) {
        return Integer.parseInt(str);
    }

    public static String z() {
        return Build.MODEL;
    }
}
