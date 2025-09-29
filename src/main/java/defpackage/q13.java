package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.cofbro.hymvvmutils.base.RetrofitCreator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class q13 {
    public static long A;
    public static HashMap B = new HashMap(36);
    public static long C = 0;
    public static int D = 0;
    public static long E = 0;
    public static long w;
    public static long x;
    public static long y;
    public static long z;
    public WifiManager a;
    public Context d;
    public p13 p;
    public p03 u;
    public ArrayList b = new ArrayList();
    public ArrayList c = new ArrayList();
    public boolean e = false;
    public StringBuilder f = null;
    public boolean g = true;
    public boolean h = true;
    public boolean i = true;
    public volatile WifiInfo j = null;
    public String k = null;
    public TreeMap l = null;
    public boolean m = true;
    public boolean n = true;
    public boolean o = false;
    public String q = "";
    public long r = 0;
    public ConnectivityManager s = null;
    public long t = 30000;
    public volatile boolean v = false;

    public q13(Context context, WifiManager wifiManager, Handler handler) {
        this.a = wifiManager;
        this.d = context;
        p13 p13Var = new p13(context, "wifiAgee", handler);
        this.p = p13Var;
        p13Var.c();
    }

    public static String A() {
        return String.valueOf(l23.A() - z);
    }

    public static boolean g(int i) {
        try {
            return WifiManager.calculateSignalLevel(i, 20) > 0;
        } catch (ArithmeticException e) {
            d23.h(e, "Aps", "wifiSigFine");
            return true;
        }
    }

    public static boolean i(WifiInfo wifiInfo) {
        return (wifiInfo == null || TextUtils.isEmpty(wifiInfo.getSSID()) || !l23.r(wifiInfo.getBSSID())) ? false : true;
    }

    public static long j() {
        return ((l23.A() - C) / 1000) + 1;
    }

    public final long B() {
        return this.r;
    }

    public final List C() {
        List<ScanResult> scanResults;
        if (this.a != null) {
            try {
                if (l23.M(this.d, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
                    scanResults = this.a.getScanResults();
                } else {
                    d23.h(new Exception("gst_n_aws"), "OPENSDK_WMW", "gsr_n_aws");
                    scanResults = null;
                }
                HashMap map = new HashMap(36);
                if (scanResults != null) {
                    for (ScanResult scanResult : scanResults) {
                        map.put(scanResult.BSSID, Long.valueOf(scanResult.timestamp));
                    }
                }
                if (B.isEmpty() || !B.equals(map)) {
                    B = map;
                    C = l23.A();
                }
                this.k = null;
                ArrayList arrayList = new ArrayList();
                this.q = "";
                this.j = x();
                if (i(this.j)) {
                    this.q = this.j.getBSSID();
                }
                if (scanResults != null && scanResults.size() > 0) {
                    int size = scanResults.size();
                    for (int i = 0; i < size; i++) {
                        ScanResult scanResult2 = scanResults.get(i);
                        c03 c03Var = new c03(!TextUtils.isEmpty(this.q) && this.q.equals(scanResult2.BSSID));
                        c03Var.b = scanResult2.SSID;
                        c03Var.d = scanResult2.frequency;
                        c03Var.e = scanResult2.timestamp;
                        c03Var.a = c03.a(scanResult2.BSSID);
                        c03Var.c = (short) scanResult2.level;
                        short sElapsedRealtime = (short) ((SystemClock.elapsedRealtime() - (scanResult2.timestamp / 1000)) / 1000);
                        c03Var.g = sElapsedRealtime;
                        if (sElapsedRealtime < 0) {
                            c03Var.g = (short) 0;
                        }
                        c03Var.f = l23.A();
                        arrayList.add(c03Var);
                    }
                }
                this.p.f(arrayList);
                return arrayList;
            } catch (SecurityException e) {
                this.k = e.getMessage();
            } catch (Throwable th) {
                this.k = null;
                d23.h(th, "WifiManagerWrapper", "getScanResults");
            }
        }
        return null;
    }

    public final int D() {
        WifiManager wifiManager = this.a;
        if (wifiManager != null) {
            return wifiManager.getWifiState();
        }
        return 4;
    }

    public final boolean E() {
        long jA = l23.A() - w;
        if (jA < 4900) {
            return false;
        }
        if (F() && jA < 9900) {
            return false;
        }
        if (D > 1) {
            long jF = this.t;
            if (jF == 30000) {
                jF = b23.F() != -1 ? b23.F() : 30000L;
            }
            if (Build.VERSION.SDK_INT >= 28 && jA < jF) {
                return false;
            }
        }
        if (this.a != null) {
            w = l23.A();
            int i = D;
            if (i < 2) {
                D = i + 1;
            }
            if (l23.M(this.d, "WYW5kcm9pZC5wZXJtaXNzaW9uLkNIQU5HRV9XSUZJX1NUQVRF")) {
                return this.a.startScan();
            }
            d23.h(new Exception("n_cws"), "OPENSDK_WMW", "wfs_n_cws");
        }
        return false;
    }

    public final boolean F() {
        if (this.s == null) {
            this.s = (ConnectivityManager) l23.g(this.d, "connectivity");
        }
        return h(this.s);
    }

    public final boolean G() {
        if (this.a == null) {
            return false;
        }
        return l23.X(this.d);
    }

    public final void H() {
        if (b()) {
            long jA = l23.A();
            if (jA - x >= RetrofitCreator.Config.DEFAULT_TIMEOUT) {
                this.b.clear();
                A = z;
            }
            I();
            if (jA - x >= RetrofitCreator.Config.DEFAULT_TIMEOUT) {
                for (int i = 20; i > 0 && z == A; i--) {
                    try {
                        Thread.sleep(150L);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    public final void I() {
        if (b()) {
            try {
                if (E()) {
                    y = l23.A();
                }
            } catch (Throwable th) {
                d23.h(th, "WifiManager", "wifiScan");
            }
        }
    }

    public final void J() {
        List listC;
        if (A != z) {
            try {
                listC = C();
            } catch (Throwable th) {
                d23.h(th, "WifiManager", "updateScanResult");
                listC = null;
            }
            A = z;
            if (listC == null) {
                this.b.clear();
            } else {
                this.b.clear();
                this.b.addAll(listC);
            }
        }
    }

    public final void K() {
        int iD;
        try {
            if (this.a == null) {
                return;
            }
            try {
                iD = D();
            } catch (Throwable th) {
                d23.h(th, "OPENSDK_WMW", "cwsc");
                iD = 4;
            }
            if (this.b == null) {
                this.b = new ArrayList();
            }
            if (iD == 0 || iD == 1 || iD == 4) {
                r();
            }
        } catch (Throwable unused) {
        }
    }

    public final void a() {
        try {
            if (l23.M(this.d, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
                this.n = this.a.isWifiEnabled();
            }
        } catch (Throwable unused) {
            f23.c();
        }
    }

    public final boolean b() {
        this.m = G();
        a();
        if (!this.m || !this.g) {
            return false;
        }
        if (y != 0) {
            if (l23.A() - y < 4900 || l23.A() - z < 1500) {
                return false;
            }
            l23.A();
        }
        return true;
    }

    public final ArrayList c() {
        if (!this.o) {
            return this.c;
        }
        k(true);
        return this.c;
    }

    public final void d(p03 p03Var) {
        this.u = p03Var;
    }

    public final void e(boolean z2) {
        Context context = this.d;
        if (!b23.E() || !this.i || this.a == null || context == null || !z2 || l23.J() <= 17) {
            return;
        }
        ContentResolver contentResolver = context.getContentResolver();
        try {
            if (((Integer) h23.e("android.provider.Settings$Global", "getInt", new Object[]{contentResolver, "wifi_scan_always_enabled"}, new Class[]{ContentResolver.class, String.class})).intValue() == 0) {
                h23.e("android.provider.Settings$Global", "putInt", new Object[]{contentResolver, "wifi_scan_always_enabled", 1}, new Class[]{ContentResolver.class, String.class, Integer.TYPE});
            }
        } catch (Throwable th) {
            d23.h(th, "WifiManagerWrapper", "enableWifiAlwaysScan");
        }
    }

    public final void f(boolean z2, boolean z3, boolean z4, long j) {
        this.g = z2;
        this.h = z3;
        this.i = z4;
        if (j < RetrofitCreator.Config.DEFAULT_TIMEOUT) {
            this.t = RetrofitCreator.Config.DEFAULT_TIMEOUT;
        } else {
            this.t = j;
        }
    }

    public final boolean h(ConnectivityManager connectivityManager) {
        try {
            if (l23.e(connectivityManager.getActiveNetworkInfo()) == 1) {
                return i(l());
            }
            return false;
        } catch (Throwable th) {
            d23.h(th, "WifiManagerWrapper", "wifiAccess");
            return false;
        }
    }

    public final void k(boolean z2) {
        if (z2) {
            H();
        } else {
            I();
        }
        boolean z3 = false;
        if (this.v) {
            this.v = false;
            K();
        }
        J();
        if (l23.A() - z > 20000) {
            this.b.clear();
        }
        x = l23.A();
        if (this.b.isEmpty()) {
            z = l23.A();
            List listC = C();
            if (listC != null) {
                this.b.addAll(listC);
                z3 = true;
            }
        }
        o(z3);
    }

    public final WifiInfo l() {
        try {
            if (this.a == null) {
                return null;
            }
            if (l23.M(this.d, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
                return this.a.getConnectionInfo();
            }
            d23.h(new Exception("gci_n_aws"), "OPENSDK_WMW", "gci_n_aws");
            return null;
        } catch (Throwable th) {
            d23.h(th, "WifiManagerWrapper", "getConnectionInfo");
            return null;
        }
    }

    public final void m(boolean z2) {
        r();
        this.b.clear();
        this.p.g(z2);
    }

    public final String n() {
        return this.k;
    }

    public final void o(boolean z2) {
        ArrayList arrayList = this.b;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        if (l23.A() - z > 3600000) {
            r();
        }
        if (this.l == null) {
            this.l = new TreeMap(Collections.reverseOrder());
        }
        this.l.clear();
        if (this.o && z2) {
            try {
                this.c.clear();
            } catch (Throwable unused) {
            }
        }
        int size = this.b.size();
        this.r = 0L;
        for (int i = 0; i < size; i++) {
            c03 c03Var = (c03) this.b.get(i);
            if (c03Var.h) {
                this.r = c03Var.f;
            }
            if (l23.r(c03.c(c03Var.a)) && (size <= 20 || g(c03Var.c))) {
                if (this.o && z2) {
                    this.c.add(c03Var);
                }
                if (TextUtils.isEmpty(c03Var.b)) {
                    c03Var.b = "unkwn";
                } else if (!"<unknown ssid>".equals(c03Var.b)) {
                    c03Var.b = String.valueOf(i);
                }
                this.l.put(Integer.valueOf((c03Var.c * 25) + i), c03Var);
            }
        }
        this.b.clear();
        Iterator it = this.l.values().iterator();
        while (it.hasNext()) {
            this.b.add((c03) it.next());
        }
        this.l.clear();
    }

    public final ArrayList p() {
        if (this.b == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!this.b.isEmpty()) {
            arrayList.addAll(this.b);
        }
        return arrayList;
    }

    public final void q() {
        try {
            this.o = true;
            List listC = C();
            if (listC != null) {
                this.b.clear();
                this.b.addAll(listC);
            }
            o(true);
        } catch (Throwable unused) {
        }
    }

    public final void r() {
        this.j = null;
        this.b.clear();
    }

    public final void s() {
        E = System.currentTimeMillis();
        p03 p03Var = this.u;
        if (p03Var != null) {
            p03Var.m();
        }
    }

    public final void t() {
        if (this.a != null && l23.A() - z > 4900) {
            z = l23.A();
        }
    }

    public final void u() {
        if (this.a == null) {
            return;
        }
        this.v = true;
    }

    public final boolean v() {
        return this.m;
    }

    public final boolean w() {
        return this.n;
    }

    public final WifiInfo x() {
        this.j = l();
        return this.j;
    }

    public final boolean y() {
        return this.e;
    }

    public final String z() {
        String str;
        StringBuilder sb = this.f;
        int i = 0;
        if (sb == null) {
            this.f = new StringBuilder(700);
        } else {
            sb.delete(0, sb.length());
        }
        this.e = false;
        int size = this.b.size();
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            boolean z4 = true;
            if (i >= size) {
                break;
            }
            String strC = c03.c(((c03) this.b.get(i)).a);
            if (!this.h && !"<unknown ssid>".equals(((c03) this.b.get(i)).b)) {
                z2 = true;
            }
            if (TextUtils.isEmpty(this.q) || !this.q.equals(strC)) {
                z4 = z3;
                str = "nb";
            } else {
                str = "access";
            }
            this.f.append(String.format(Locale.US, "#%s,%s", strC, str));
            i++;
            z3 = z4;
        }
        if (this.b.size() == 0) {
            z2 = true;
        }
        if (!this.h && !z2) {
            this.e = true;
        }
        if (!z3 && !TextUtils.isEmpty(this.q)) {
            StringBuilder sb2 = this.f;
            sb2.append("#");
            sb2.append(this.q);
            this.f.append(",access");
        }
        return this.f.toString();
    }
}
