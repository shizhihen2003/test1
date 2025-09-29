package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;
import com.cofbro.hymvvmutils.base.RetrofitCreator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class e33 {
    public static long p;
    public static long q;
    public static long r;
    public static long s;
    public static long t;
    public static HashMap u = new HashMap(36);
    public static long v = 0;
    public static int w = 0;
    public WifiManager a;
    public Context c;
    public ArrayList b = new ArrayList();
    public boolean d = false;
    public StringBuilder e = null;
    public boolean f = true;
    public boolean g = true;
    public boolean h = true;
    public volatile WifiInfo i = null;
    public String j = null;
    public TreeMap k = null;
    public boolean l = true;
    public ConnectivityManager m = null;
    public long n = 30000;
    public volatile boolean o = false;

    public e33(Context context, WifiManager wifiManager) {
        this.a = wifiManager;
        this.c = context;
    }

    public static boolean c(int i) {
        try {
            return WifiManager.calculateSignalLevel(i, 20) > 0;
        } catch (ArithmeticException e) {
            k33.b(e, "Aps", "wifiSigFine");
            return true;
        }
    }

    public static boolean e(WifiInfo wifiInfo) {
        return (wifiInfo == null || TextUtils.isEmpty(wifiInfo.getSSID()) || !o33.i(wifiInfo.getBSSID())) ? false : true;
    }

    public static String p() {
        return String.valueOf(o33.o() - s);
    }

    public final boolean A() {
        boolean zV = v();
        this.l = zV;
        if (!zV || !this.f) {
            return false;
        }
        if (r != 0) {
            if (o33.o() - r < 4900 || o33.o() - s < 1500) {
                return false;
            }
            o33.o();
        }
        return true;
    }

    public final ArrayList a() {
        if (this.b == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!this.b.isEmpty()) {
            arrayList.addAll(this.b);
        }
        return arrayList;
    }

    public final void b(boolean z) {
        Context context = this.c;
        if (!j33.a() || !this.h || this.a == null || context == null || !z || o33.v() <= 17) {
            return;
        }
        ContentResolver contentResolver = context.getContentResolver();
        try {
            if (((Integer) m33.e("android.provider.Settings$Global", "getInt", new Object[]{contentResolver, "wifi_scan_always_enabled"}, new Class[]{ContentResolver.class, String.class})).intValue() == 0) {
                m33.e("android.provider.Settings$Global", "putInt", new Object[]{contentResolver, "wifi_scan_always_enabled", 1}, new Class[]{ContentResolver.class, String.class, Integer.TYPE});
            }
        } catch (Throwable th) {
            k33.b(th, "WifiManagerWrapper", "enableWifiAlwaysScan");
        }
    }

    public final boolean d(ConnectivityManager connectivityManager) {
        WifiManager wifiManager = this.a;
        if (wifiManager == null) {
            return false;
        }
        try {
            if (o33.e(connectivityManager.getActiveNetworkInfo()) == 1) {
                return e(wifiManager.getConnectionInfo());
            }
            return false;
        } catch (Throwable th) {
            k33.b(th, "WifiManagerWrapper", "wifiAccess");
            return false;
        }
    }

    public final void f() {
        this.i = null;
        this.b.clear();
    }

    public final void g(boolean z) {
        if (z) {
            x();
        } else {
            y();
        }
        if (this.o) {
            this.o = false;
            f();
        }
        z();
        if (o33.o() - s > 20000) {
            this.b.clear();
        }
        q = o33.o();
        if (this.b.isEmpty()) {
            s = o33.o();
            List listQ = q();
            if (listQ != null) {
                this.b.addAll(listQ);
            }
        }
        w();
    }

    public final void h() {
        if (this.a != null && o33.o() - s > 4900) {
            s = o33.o();
        }
    }

    public final void i(boolean z) {
        k(z);
    }

    public final void j() {
        int iS;
        if (this.a == null) {
            return;
        }
        try {
            iS = s();
        } catch (Throwable th) {
            k33.b(th, "Aps", "onReceive part");
            iS = 4;
        }
        if (this.b == null) {
            this.b = new ArrayList();
        }
        if (iS == 0 || iS == 1 || iS == 4) {
            this.o = true;
        }
    }

    public final void k(boolean z) {
        this.f = z;
        this.g = true;
        this.h = true;
        this.n = 30000L;
    }

    public final boolean l() {
        return this.l;
    }

    public final WifiInfo m() {
        this.i = r();
        return this.i;
    }

    public final boolean n() {
        return this.d;
    }

    public final void o() {
        f();
        this.b.clear();
    }

    public final List q() {
        WifiManager wifiManager = this.a;
        if (wifiManager != null) {
            try {
                List<ScanResult> scanResults = wifiManager.getScanResults();
                HashMap map = new HashMap(36);
                for (ScanResult scanResult : scanResults) {
                    map.put(scanResult.BSSID, Long.valueOf(scanResult.timestamp));
                }
                if (u.isEmpty() || !u.equals(map)) {
                    u = map;
                    v = o33.o();
                }
                this.j = null;
                return scanResults;
            } catch (SecurityException e) {
                this.j = e.getMessage();
            } catch (Throwable th) {
                this.j = null;
                k33.b(th, "WifiManagerWrapper", "getScanResults");
            }
        }
        return null;
    }

    public final WifiInfo r() {
        try {
            WifiManager wifiManager = this.a;
            if (wifiManager != null) {
                return wifiManager.getConnectionInfo();
            }
            return null;
        } catch (Throwable th) {
            k33.b(th, "WifiManagerWrapper", "getConnectionInfo");
            return null;
        }
    }

    public final int s() {
        WifiManager wifiManager = this.a;
        if (wifiManager != null) {
            return wifiManager.getWifiState();
        }
        return 4;
    }

    public final boolean t() {
        long jO = o33.o() - p;
        if (jO < 4900) {
            return false;
        }
        if (u() && jO < 9900) {
            return false;
        }
        if (w > 1) {
            long jB = this.n;
            if (jB == 30000) {
                jB = j33.b() != -1 ? j33.b() : 30000L;
            }
            if (Build.VERSION.SDK_INT >= 28 && jO < jB) {
                return false;
            }
        }
        if (this.a == null) {
            return false;
        }
        p = o33.o();
        int i = w;
        if (i < 2) {
            w = i + 1;
        }
        return this.a.startScan();
    }

    public final boolean u() {
        if (this.m == null) {
            this.m = (ConnectivityManager) o33.g(this.c, "connectivity");
        }
        return d(this.m);
    }

    public final boolean v() {
        if (this.a == null) {
            return false;
        }
        return o33.w(this.c);
    }

    public final void w() {
        String strValueOf;
        ArrayList arrayList = this.b;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        if (o33.o() - s > 3600000) {
            f();
        }
        if (this.k == null) {
            this.k = new TreeMap(Collections.reverseOrder());
        }
        this.k.clear();
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            ScanResult scanResult = (ScanResult) this.b.get(i);
            if (o33.i(scanResult != null ? scanResult.BSSID : "") && (size <= 20 || c(scanResult.level))) {
                if (!TextUtils.isEmpty(scanResult.SSID)) {
                    strValueOf = "<unknown ssid>".equals(scanResult.SSID) ? "unkwn" : String.valueOf(i);
                    this.k.put(Integer.valueOf((scanResult.level * 25) + i), scanResult);
                }
                scanResult.SSID = strValueOf;
                this.k.put(Integer.valueOf((scanResult.level * 25) + i), scanResult);
            }
        }
        this.b.clear();
        Iterator it = this.k.values().iterator();
        while (it.hasNext()) {
            this.b.add((ScanResult) it.next());
        }
        this.k.clear();
    }

    public final void x() {
        if (A()) {
            long jO = o33.o();
            if (jO - q >= RetrofitCreator.Config.DEFAULT_TIMEOUT) {
                this.b.clear();
                t = s;
            }
            y();
            if (jO - q >= RetrofitCreator.Config.DEFAULT_TIMEOUT) {
                for (int i = 20; i > 0 && s == t; i--) {
                    try {
                        Thread.sleep(150L);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    public final void y() {
        if (A()) {
            try {
                if (t()) {
                    r = o33.o();
                }
            } catch (Throwable th) {
                k33.b(th, "WifiManager", "wifiScan");
            }
        }
    }

    public final void z() {
        List listQ;
        if (t != s) {
            try {
                listQ = q();
            } catch (Throwable th) {
                k33.b(th, "WifiManager", "updateScanResult");
                listQ = null;
            }
            t = s;
            if (listQ == null) {
                this.b.clear();
            } else {
                this.b.clear();
                this.b.addAll(listQ);
            }
        }
    }
}
