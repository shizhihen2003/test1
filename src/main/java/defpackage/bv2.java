package defpackage;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.StatFs;
import android.os.storage.StorageManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Xml;
import android.view.WindowManager;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.util.Map;
import java.util.UUID;
import okhttp3.internal.ws.RealWebSocket;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public abstract class bv2 {
    public static boolean A = false;
    public static int B = -1;
    public static boolean C = false;
    public static int D = -1;
    public static boolean E = false;
    public static volatile d F = null;
    public static String a = "";
    public static String b = "";
    public static volatile boolean c = true;
    public static String d = "";
    public static String e = null;
    public static String f = "";
    public static c g = null;
    public static volatile boolean h = false;
    public static String i = "";
    public static boolean j = false;
    public static String k = null;
    public static IBinder l = null;
    public static boolean m = false;
    public static boolean n = false;
    public static String o = "";
    public static String p = "";
    public static boolean q = false;
    public static String r = "";
    public static String s = "";
    public static String t = "";
    public static String u = "";
    public static long v = 0;
    public static int w = 0;
    public static String x = null;
    public static String y = "";
    public static String z = "";

    public class a extends my2 {
        public final /* synthetic */ Context b;

        public a(Context context) {
            this.b = context;
        }

        @Override // defpackage.my2
        public final void a() {
            try {
                Map mapB = bv2.g.b();
                String strC = bv2.g.c(bv2.E(this.b), "", "", bv2.S());
                if (TextUtils.isEmpty(strC)) {
                    return;
                }
                ex2.b();
                String strD = bv2.g.d(this.b, new String(ex2.h(bv2.g.e(strC.getBytes(), mapB)).a));
                if (TextUtils.isEmpty(strD)) {
                    return;
                }
                bv2.b = strD;
            } catch (Throwable unused) {
            }
        }
    }

    public class b extends my2 {
        public final /* synthetic */ Context b;

        public b(Context context) {
            this.b = context;
        }

        @Override // defpackage.my2
        public final void a() {
            bv2.a(this.b);
            bv2.a0();
        }
    }

    public interface c {
        String a();

        Map b();

        String c(String str, String str2, String str3, String str4);

        String d(Context context, String str);

        lx2 e(byte[] bArr, Map map);
    }

    public static class d {
        public static Context a;
        public static ConnectivityManager b;
        public static NetworkRequest c;
        public static ConnectivityManager.NetworkCallback d;

        public class a extends ConnectivityManager.NetworkCallback {
            public a() {
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onAvailable(Network network) {
                super.onAvailable(network);
                bv2.Y();
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onLost(Network network) {
                super.onLost(network);
                bv2.Y();
            }
        }

        public final void a(Context context) {
            if (bv2.w(context, mv2.u("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) && context != null && b == null) {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                b = connectivityManager;
                if (connectivityManager != null) {
                    c = new NetworkRequest.Builder().addCapability(12).addTransportType(1).addTransportType(0).build();
                    a aVar = new a();
                    d = aVar;
                    b.registerNetworkCallback(c, aVar);
                    a = context;
                }
            }
        }
    }

    public static class e implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            IBinder unused = bv2.l = iBinder;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public static String A() {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        try {
            String strS = S();
            return strS.length() < 5 ? "" : strS.substring(3, 5);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public static String B() {
        return "";
    }

    public static String C(Context context) {
        if (j) {
            return "";
        }
        if (!TextUtils.isEmpty(i)) {
            return i;
        }
        if (m) {
            return i;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            ly2.f().d(new b(context));
            return i;
        }
        m = true;
        return a(context);
    }

    public static String D() {
        return "";
    }

    public static String E(Context context) {
        String str;
        if (n) {
            String str2 = a;
            return str2 == null ? "" : str2;
        }
        try {
            str = a;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return a;
        }
        if (w(context, mv2.u("WYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX1NFVFRJTkdT"))) {
            a = Settings.System.getString(context.getContentResolver(), "mqBRboGZkQPcAkyk");
        }
        if (!TextUtils.isEmpty(a)) {
            n = true;
            return a;
        }
        try {
            String strE0 = e0(context);
            a = strE0;
            if (!TextUtils.isEmpty(strE0)) {
                n = true;
                return a;
            }
        } catch (Throwable unused2) {
        }
        try {
            a = f0(context);
            n = true;
        } catch (Throwable unused3) {
        }
        String str3 = a;
        return str3 == null ? "" : str3;
    }

    public static String F() {
        return "";
    }

    public static String G(Context context) {
        try {
            TelephonyManager telephonyManagerG = g(context);
            if (telephonyManagerG == null) {
                return "";
            }
            String networkOperator = telephonyManagerG.getNetworkOperator();
            if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
                return networkOperator.substring(0, 3);
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String H() {
        return o;
    }

    public static String I(Context context) {
        TelephonyManager telephonyManagerG;
        if (q) {
            return p;
        }
        try {
            l(context);
            telephonyManagerG = g(context);
        } catch (Throwable unused) {
        }
        if (telephonyManagerG == null) {
            return p;
        }
        String networkOperator = telephonyManagerG.getNetworkOperator();
        if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
            p = networkOperator.substring(3);
            q = true;
            return p;
        }
        q = true;
        return p;
    }

    public static int J(Context context) {
        try {
            return f(context);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static String[] K() {
        return new String[]{"", ""};
    }

    public static int L(Context context) {
        try {
            return d(context);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static String M() {
        return t;
    }

    public static NetworkInfo N(Context context) {
        ConnectivityManager connectivityManagerE;
        if (w(context, mv2.u("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) && (connectivityManagerE = e(context)) != null) {
            return connectivityManagerE.getActiveNetworkInfo();
        }
        return null;
    }

    public static String O() {
        return s;
    }

    public static void P() {
        try {
            gw2.a();
        } catch (Throwable unused) {
        }
    }

    public static String Q() {
        return "";
    }

    public static String R(Context context) {
        String str;
        String str2;
        try {
            str = r;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return r;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return "";
        }
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        if (i3 > i2) {
            str2 = i2 + "*" + i3;
        } else {
            str2 = i3 + "*" + i2;
        }
        r = str2;
        return r;
    }

    public static String S() {
        return "";
    }

    public static String T(Context context) {
        try {
            if (!w(context, mv2.u("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
                return y;
            }
            TelephonyManager telephonyManagerG = g(context);
            return telephonyManagerG == null ? "" : telephonyManagerG.getNetworkOperatorName();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static long U() {
        long j2 = v;
        if (j2 != 0) {
            return j2;
        }
        try {
            StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
            v = ((statFs.getBlockCountLong() * statFs.getBlockSizeLong()) / 1048576) + ((statFs2.getBlockCountLong() * statFs2.getBlockSizeLong()) / 1048576);
        } catch (Throwable unused) {
        }
        return v;
    }

    public static String V(Context context) {
        ConnectivityManager connectivityManagerE;
        NetworkInfo activeNetworkInfo;
        try {
            return (!w(context, mv2.u("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) || (connectivityManagerE = e(context)) == null || (activeNetworkInfo = connectivityManagerE.getActiveNetworkInfo()) == null) ? "" : activeNetworkInfo.getTypeName();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String W() {
        if (!TextUtils.isEmpty(x)) {
            return x;
        }
        String property = System.getProperty("os.arch");
        x = property;
        return property;
    }

    public static String X(Context context) {
        try {
            String strO = O();
            try {
                if (TextUtils.isEmpty(strO)) {
                    strO = o(context);
                }
                if (TextUtils.isEmpty(strO)) {
                    strO = E(context);
                }
                if (TextUtils.isEmpty(strO)) {
                    strO = C(context);
                }
                if (TextUtils.isEmpty(strO)) {
                    strO = F();
                }
                return TextUtils.isEmpty(strO) ? b(context) : strO;
            } catch (Throwable unused) {
                return strO;
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    public static void Y() {
        B = -1;
        C = false;
        D = -1;
        E = false;
        z = "";
        A = false;
        p = "";
        q = false;
    }

    public static int Z(Context context) {
        int i2 = w;
        if (i2 != 0) {
            return i2;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return 0;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        int i3 = ((int) (memoryInfo.totalMem / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE)) / 1024;
        w = i3;
        return i3;
    }

    public static String a(Context context) {
        String strU = mv2.u("IeGlhb21p");
        String str = Build.MANUFACTURER;
        if (!strU.equalsIgnoreCase(str)) {
            String strU2 = mv2.u("IeGlhb21p");
            String str2 = Build.BRAND;
            if (!strU2.equalsIgnoreCase(str2) && !mv2.u("IUkVETUk=").equalsIgnoreCase(str) && !mv2.u("IUkVETUk=").equalsIgnoreCase(str2)) {
                if (mv2.u("Idml2bw").equalsIgnoreCase(str) || mv2.u("Idml2bw").equalsIgnoreCase(str2)) {
                    return i0(context);
                }
                if (mv2.u("IaHVhd2Vp").equalsIgnoreCase(str) || mv2.u("IaHVhd2Vp").equalsIgnoreCase(str2) || mv2.u("ISE9OT1I=").equalsIgnoreCase(str)) {
                    return p(context, 2);
                }
                if (mv2.u("Mc2Ftc3VuZw").equalsIgnoreCase(str) || mv2.u("Mc2Ftc3VuZw").equalsIgnoreCase(str2)) {
                    return p(context, 4);
                }
                if (mv2.u("IT1BQTw").equalsIgnoreCase(str) || mv2.u("IT1BQTw").equalsIgnoreCase(str2) || mv2.u("MT25lUGx1cw").equalsIgnoreCase(str) || mv2.u("MT25lUGx1cw").equalsIgnoreCase(str2) || mv2.u("IUkVBTE1F").equalsIgnoreCase(str2)) {
                    return p(context, 5);
                }
                j = true;
                return i;
            }
        }
        return h0(context);
    }

    public static /* synthetic */ boolean a0() {
        m = true;
        return true;
    }

    public static String b(Context context) {
        if (!TextUtils.isEmpty(u)) {
            return u;
        }
        try {
            String strO = tw2.o(context, "open_common", "a1", "");
            if (TextUtils.isEmpty(strO)) {
                u = "amap" + UUID.randomUUID().toString().replace("_", "").toLowerCase();
                SharedPreferences.Editor editorC = tw2.c(context, "open_common");
                tw2.j(editorC, "a1", mv2.q(u));
                tw2.f(editorC);
            } else {
                u = mv2.u(strO);
            }
            return u;
        } catch (Throwable unused) {
            return u;
        }
    }

    public static String b0(Context context) {
        try {
            return c(context);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String c(Context context) {
        if (A) {
            return z;
        }
        l(context);
        TelephonyManager telephonyManagerG = g(context);
        if (telephonyManagerG == null) {
            return z;
        }
        String simOperatorName = telephonyManagerG.getSimOperatorName();
        z = simOperatorName;
        if (TextUtils.isEmpty(simOperatorName)) {
            z = telephonyManagerG.getNetworkOperatorName();
        }
        A = true;
        return z;
    }

    public static String c0(Context context) {
        try {
            if (TextUtils.isEmpty(f)) {
                f = tv2.a(context);
            }
        } catch (Throwable unused) {
        }
        return f;
    }

    public static int d(Context context) {
        if (C) {
            return B;
        }
        l(context);
        if (context == null || !w(context, mv2.u("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF"))) {
            return B;
        }
        ConnectivityManager connectivityManagerE = e(context);
        if (connectivityManagerE == null) {
            return B;
        }
        NetworkInfo activeNetworkInfo = connectivityManagerE.getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            C = true;
            return B;
        }
        int type = activeNetworkInfo.getType();
        B = type;
        C = true;
        return type;
    }

    public static ConnectivityManager e(Context context) {
        return (ConnectivityManager) context.getSystemService("connectivity");
    }

    public static String e0(Context context) {
        try {
            String strO = tw2.o(context, "Alvin2", "UTDID2", "");
            return TextUtils.isEmpty(strO) ? tw2.o(context, "Alvin2", "UTDID", "") : strO;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static int f(Context context) {
        if (E) {
            return D;
        }
        l(context);
        if (!w(context, mv2.u("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF"))) {
            return D;
        }
        ConnectivityManager connectivityManagerE = e(context);
        if (connectivityManagerE == null) {
            return D;
        }
        NetworkInfo activeNetworkInfo = connectivityManagerE.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
            D = activeNetworkInfo.getSubtype();
            E = true;
        }
        return D;
    }

    public static String f0(Context context) {
        FileInputStream fileInputStream = null;
        try {
            if (mv2.l(context, "android.permission.READ_EXTERNAL_STORAGE") && "mounted".equals(Environment.getExternalStorageState())) {
                File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/.UTSystemConfig/Global/Alvin2.xml");
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    xmlPullParserNewPullParser.setInput(fileInputStream2, "utf-8");
                    boolean z2 = false;
                    for (int eventType = xmlPullParserNewPullParser.getEventType(); 1 != eventType; eventType = xmlPullParserNewPullParser.next()) {
                        if (eventType != 2) {
                            if (eventType == 3) {
                                z2 = false;
                            } else if (eventType == 4 && z2) {
                                String text = xmlPullParserNewPullParser.getText();
                                try {
                                    fileInputStream2.close();
                                } catch (Throwable unused) {
                                }
                                return text;
                            }
                        } else if (xmlPullParserNewPullParser.getAttributeCount() > 0) {
                            int attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                            for (int i2 = 0; i2 < attributeCount; i2++) {
                                String attributeValue = xmlPullParserNewPullParser.getAttributeValue(i2);
                                if ("UTDID2".equals(attributeValue) || "UTDID".equals(attributeValue)) {
                                    z2 = true;
                                }
                            }
                        }
                    }
                    fileInputStream = fileInputStream2;
                } catch (Throwable unused2) {
                    fileInputStream = fileInputStream2;
                    if (fileInputStream == null) {
                        return "";
                    }
                    fileInputStream.close();
                    return "";
                }
            }
            if (fileInputStream == null) {
                return "";
            }
        } catch (Throwable unused3) {
        }
        try {
            fileInputStream.close();
            return "";
        } catch (Throwable unused4) {
            return "";
        }
    }

    public static TelephonyManager g(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    public static String g0(Context context) {
        try {
            if (!TextUtils.isEmpty(k)) {
                return k;
            }
            byte[] bArrDigest = MessageDigest.getInstance(mv2.u("IU0hBMQ")).digest(context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0].toByteArray());
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b2 : bArrDigest) {
                stringBuffer.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3));
            }
            String string = stringBuffer.toString();
            if (!TextUtils.isEmpty(string)) {
                k = string;
            }
            return string;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String h(Context context) {
        String strI;
        if (!c) {
            return "";
        }
        try {
            strI = i(context);
        } catch (Throwable unused) {
            strI = null;
        }
        if (TextUtils.isEmpty(strI)) {
            c = false;
            return "";
        }
        try {
            byte[] bytes = mv2.u("MAAAAAAAAAAAAAAAAAAAAAA").getBytes("UTF-8");
            return new String(cv2.e(mv2.u("HYW1hcGFkaXVhbWFwYWRpdWFtYXBhZGl1YW1hcGFkaXU").getBytes("UTF-8"), cv2.g(strI), bytes), "UTF-8");
        } catch (Throwable unused2) {
            c = false;
            return "";
        }
    }

    public static String h0(Context context) {
        try {
            Class<?> cls = Class.forName(mv2.u("WY29tLmFuZHJvaWQuaWQuaW1wbC5JZFByb3ZpZGVySW1wbA"));
            Object objInvoke = cls.getMethod(mv2.u("MZ2V0T0FJRA"), Context.class).invoke(cls.newInstance(), context);
            if (objInvoke != null) {
                String str = (String) objInvoke;
                i = str;
                return str;
            }
        } catch (Throwable th) {
            hw2.e(th, "oa", "xm");
            j = true;
        }
        return i;
    }

    public static String i(Context context) {
        String strJ;
        try {
            strJ = j(context);
        } catch (Throwable unused) {
            strJ = "";
        }
        return !TextUtils.isEmpty(strJ) ? strJ : context == null ? "" : context.getSharedPreferences(mv2.u("SU2hhcmVkUHJlZmVyZW5jZUFkaXU"), 0).getString(fv2.a(mv2.u("RYW1hcF9kZXZpY2VfYWRpdQ")), "");
    }

    public static String i0(Context context) {
        try {
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse(mv2.u("QY29udGVudDovL2NvbS52aXZvLnZtcy5JZFByb3ZpZGVyL0lkZW50aWZpZXJJZC9PQUlE")), null, null, null, null);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    int columnCount = cursorQuery.getColumnCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= columnCount) {
                            break;
                        }
                        if (mv2.u("IdmFsdWU").equals(cursorQuery.getColumnName(i2))) {
                            i = cursorQuery.getString(i2);
                            break;
                        }
                        i2++;
                    }
                }
                cursorQuery.close();
            }
        } catch (Throwable th) {
            j = true;
            hw2.e(th, "oa", "vivo");
        }
        return i;
    }

    public static String j(Context context) {
        RandomAccessFile randomAccessFile;
        ByteArrayOutputStream byteArrayOutputStream;
        String str;
        String[] strArrSplit;
        if (!w(context, mv2.u("EYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfRVhURVJOQUxfU1RPUkFHRQ=="))) {
            return "";
        }
        String strA = fv2.a(mv2.u("LYW1hcF9kZXZpY2VfYWRpdQ"));
        String strK = k(context);
        if (TextUtils.isEmpty(strK)) {
            return "";
        }
        File file = new File(strK + File.separator + mv2.u("KYmFja3Vwcw"), mv2.u("MLmFkaXU"));
        if (file.exists() && file.canRead()) {
            if (file.length() == 0) {
                file.delete();
                return "";
            }
            ByteArrayOutputStream byteArrayOutputStream2 = null;
            try {
                randomAccessFile = new RandomAccessFile(file, "r");
                try {
                    byte[] bArr = new byte[1024];
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        try {
                            int i2 = randomAccessFile.read(bArr);
                            if (i2 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i2);
                        } catch (Throwable unused) {
                            byteArrayOutputStream2 = byteArrayOutputStream;
                            r(byteArrayOutputStream2);
                            r(randomAccessFile);
                            return "";
                        }
                    }
                    str = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                randomAccessFile = null;
            }
            if (!TextUtils.isEmpty(str) && str.contains(mv2.u("SIw")) && (strArrSplit = str.split(mv2.u("SIw"))) != null && strArrSplit.length == 2 && TextUtils.equals(strA, strArrSplit[0])) {
                String str2 = strArrSplit[1];
                r(byteArrayOutputStream);
                r(randomAccessFile);
                return str2;
            }
            r(byteArrayOutputStream);
            r(randomAccessFile);
        }
        return "";
    }

    public static String k(Context context) {
        try {
            StorageManager storageManager = (StorageManager) context.getSystemService("storage");
            Class<?> cls = Class.forName(mv2.u("SYW5kcm9pZC5vcy5zdG9yYWdlLlN0b3JhZ2VWb2x1bWU"));
            Method method = storageManager.getClass().getMethod(mv2.u("MZ2V0Vm9sdW1lTGlzdA"), new Class[0]);
            Method method2 = cls.getMethod(mv2.u("FZ2V0UGF0aA"), new Class[0]);
            Method method3 = cls.getMethod(mv2.u("DaXNSZW1vdmFibGU"), new Class[0]);
            Object objInvoke = method.invoke(storageManager, new Object[0]);
            int length = Array.getLength(objInvoke);
            for (int i2 = 0; i2 < length; i2++) {
                Object obj = Array.get(objInvoke, i2);
                String str = (String) method2.invoke(obj, new Object[0]);
                if (!((Boolean) method3.invoke(obj, new Object[0])).booleanValue()) {
                    return str;
                }
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static synchronized d l(Context context) {
        try {
            if (F == null) {
                if (context == null) {
                    return null;
                }
                d dVar = new d();
                F = dVar;
                dVar.a(context.getApplicationContext());
            }
            return F;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static String n() {
        return e;
    }

    public static String o(Context context) {
        if (!TextUtils.isEmpty(b)) {
            return b;
        }
        if (context == null) {
            return "";
        }
        String strH = h(context);
        b = strH;
        if (!TextUtils.isEmpty(strH)) {
            return b;
        }
        if (y() == null || h) {
            return "";
        }
        h = true;
        ly2.f().d(new a(context));
        return "";
    }

    /* JADX WARN: Finally extract failed */
    public static String p(Context context, int i2) {
        try {
            Intent intent = new Intent();
            if (i2 == 2) {
                intent.setAction(mv2.u("WY29tLnVvZGlzLm9wZW5kZXZpY2UuT1BFTklEU19TRVJWSUNF"));
                intent.setPackage(mv2.u("UY29tLmh1YXdlaS5od2lk"));
            } else if (i2 == 4) {
                intent.setClassName(mv2.u("WY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2U"), mv2.u("QY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2UuRGV2aWNlSWRTZXJ2aWNl"));
            } else {
                if (i2 != 5) {
                    j = true;
                    return i;
                }
                intent.setClassName(mv2.u("YY29tLmhleXRhcC5vcGVuaWQ"), mv2.u("SY29tLmhleXRhcC5vcGVuaWQuSWRlbnRpZnlTZXJ2aWNl"));
                intent.setAction(mv2.u("EYWN0aW9uLmNvbS5oZXl0YXAub3BlbmlkLk9QRU5fSURfU0VSVklDRQ"));
            }
            e eVar = new e();
            if (context.bindService(intent, eVar, 1)) {
                int i3 = 0;
                while (i3 < 100 && TextUtils.isEmpty(i)) {
                    i3++;
                    if (l != null) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        if (i2 == 2) {
                            parcelObtain.writeInterfaceToken(mv2.u("UY29tLnVvZGlzLm9wZW5kZXZpY2UuYWlkbC5PcGVuRGV2aWNlSWRlbnRpZmllclNlcnZpY2U"));
                        } else if (i2 != 4) {
                            if (i2 == 5) {
                                try {
                                    parcelObtain.writeInterfaceToken(mv2.u("KY29tLmhleXRhcC5vcGVuaWQuSU9wZW5JRA"));
                                    parcelObtain.writeString(context.getPackageName());
                                    parcelObtain.writeString(g0(context));
                                    parcelObtain.writeString(mv2.u("IT1VJRA"));
                                } catch (Throwable th) {
                                    try {
                                        hw2.e(th, "oac", String.valueOf(i2));
                                        parcelObtain2.recycle();
                                    } catch (Throwable th2) {
                                        parcelObtain2.recycle();
                                        parcelObtain.recycle();
                                        throw th2;
                                    }
                                }
                            }
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        } else {
                            parcelObtain.writeInterfaceToken(mv2.u("UY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2UuSURldmljZUlkU2VydmljZQ"));
                        }
                        l.transact(1, parcelObtain, parcelObtain2, 0);
                        parcelObtain2.readException();
                        i = parcelObtain2.readString();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                    Thread.sleep(15L);
                }
                context.unbindService(eVar);
                l = null;
            }
            return i;
        } catch (Throwable th3) {
            hw2.e(th3, "oa", String.valueOf(i2));
            j = true;
            return i;
        }
    }

    public static void q(c cVar) {
        if (g == null) {
            g = cVar;
        }
    }

    public static void r(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static void s(String str) {
        e = str;
    }

    public static String u() {
        try {
            if (!TextUtils.isEmpty(d)) {
                return d;
            }
            c cVar = g;
            return cVar == null ? "" : cVar.a();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String v(Context context) {
        try {
            return c(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public static boolean w(Context context, String str) {
        return context != null && context.checkCallingOrSelfPermission(str) == 0;
    }

    public static int x(Context context) {
        try {
            return f(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    public static c y() {
        return g;
    }

    public static int z(Context context) {
        try {
            return d(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }
}
