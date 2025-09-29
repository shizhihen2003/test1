package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import com.amap.api.col.p0002sl.lf;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.DPoint;
import com.hyphenate.chat.MessageEncoder;
import java.util.List;

/* loaded from: classes.dex */
public final class hv2 {
    public static String r = "CoarseLocation";
    public static long s = 0;
    public static boolean t = false;
    public static boolean u = false;
    public static boolean v = false;
    public static boolean w = false;
    public static volatile AMapLocation x;
    public s03 d;
    public Handler h;
    public Context i;
    public LocationManager l;
    public AMapLocationClientOption m;
    public long a = 0;
    public boolean b = false;
    public int c = 0;
    public int e = 240;
    public int f = 80;
    public int g = 0;
    public long j = 0;
    public int k = 0;
    public Object n = new Object();
    public boolean o = true;
    public AMapLocationClientOption.e p = AMapLocationClientOption.e.DEFAULT;
    public LocationListener q = null;

    public static class a implements LocationListener {
        public hv2 a;

        public a(hv2 hv2Var) {
            this.a = hv2Var;
        }

        public final void a() {
            this.a = null;
        }

        @Override // android.location.LocationListener
        public final void onLocationChanged(Location location) {
            try {
                hv2 hv2Var = this.a;
                if (hv2Var != null) {
                    hv2Var.e(location);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(String str) {
            try {
                hv2 hv2Var = this.a;
                if (hv2Var != null) {
                    hv2Var.A();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderEnabled(String str) {
            if ("gps".equalsIgnoreCase(str)) {
                f23.a();
            }
        }

        @Override // android.location.LocationListener
        public final void onStatusChanged(String str, int i, Bundle bundle) {
            try {
                hv2 hv2Var = this.a;
                if (hv2Var != null) {
                    hv2Var.c(i);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public hv2(Context context, Handler handler) {
        this.d = null;
        this.i = context;
        this.h = handler;
        try {
            this.l = (LocationManager) context.getSystemService("location");
        } catch (Throwable th) {
            d23.h(th, r, "<init>");
        }
        this.d = new s03();
    }

    public static void B(AMapLocation aMapLocation) {
        if (l23.q(aMapLocation) && b23.J()) {
            long time = aMapLocation.getTime();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jC = e23.c(time, jCurrentTimeMillis, b23.K());
            if (jC != time) {
                aMapLocation.setTime(jC);
                j23.b(time, jCurrentTimeMillis);
            }
        }
    }

    public static lf a(int i, String str) {
        lf lfVar = new lf("");
        lfVar.l0(i);
        lfVar.q0(str);
        return lfVar;
    }

    public static boolean m(LocationManager locationManager) {
        try {
            if (t) {
                return u;
            }
            List<String> allProviders = locationManager.getAllProviders();
            if (allProviders == null || allProviders.size() <= 0) {
                u = false;
            } else {
                u = allProviders.contains("gps");
            }
            t = true;
            return u;
        } catch (Throwable th) {
            new StringBuilder("CoarseLocation | hasProvider error: ").append(th.getMessage());
            f23.a();
            return u;
        }
    }

    public static int o(Location location) {
        Bundle extras = location.getExtras();
        int i = extras != null ? extras.getInt("satellites") : 0;
        f23.c();
        return i;
    }

    public static boolean r(LocationManager locationManager) {
        try {
            if (v) {
                return w;
            }
            boolean zIsProviderEnabled = locationManager.isProviderEnabled("network");
            w = zIsProviderEnabled;
            v = true;
            return zIsProviderEnabled;
        } catch (Throwable th) {
            new StringBuilder("CoarseLocation | hasProvider error: ").append(th.getMessage());
            f23.a();
            return w;
        }
    }

    public final void A() {
        try {
            f23.a();
            this.g = 0;
        } catch (Throwable unused) {
        }
    }

    public final void b() {
        f23.a();
        LocationManager locationManager = this.l;
        if (locationManager == null) {
            return;
        }
        try {
            LocationListener locationListener = this.q;
            if (locationListener != null) {
                locationManager.removeUpdates(locationListener);
                ((a) this.q).a();
                this.q = null;
                f23.a();
            }
        } catch (Throwable th) {
            new StringBuilder("CoarseLocation | removeUpdates error ").append(th.getMessage());
            f23.a();
        }
        try {
            Handler handler = this.h;
            if (handler != null) {
                handler.removeMessages(100);
            }
        } catch (Throwable unused) {
        }
        this.g = 0;
        this.a = 0L;
        this.j = 0L;
        this.c = 0;
        this.k = 0;
        this.d.c();
    }

    public final void c(int i) {
        if (i == 0) {
            try {
                f23.a();
                this.g = 0;
            } catch (Throwable unused) {
            }
        }
    }

    public final void d(int i, String str, long j) {
        try {
            if (this.h != null) {
                Message messageObtain = Message.obtain();
                AMapLocation aMapLocation = new AMapLocation("");
                aMapLocation.l0(20);
                aMapLocation.q0(str);
                aMapLocation.s0(11);
                messageObtain.obj = aMapLocation;
                messageObtain.what = i;
                this.h.sendMessageDelayed(messageObtain, j);
            }
        } catch (Throwable unused) {
            f23.c();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007e A[Catch: all -> 0x002a, TryCatch #3 {all -> 0x002a, blocks: (B:7:0x000c, B:10:0x0018, B:12:0x0024, B:16:0x0032, B:18:0x003c, B:20:0x0042, B:21:0x005c, B:28:0x0078, B:30:0x007e, B:32:0x008d, B:34:0x0092, B:36:0x00be, B:39:0x00c4, B:40:0x00df, B:43:0x00e6, B:47:0x00ec, B:38:0x00c2, B:15:0x002d, B:41:0x00e0, B:42:0x00e5), top: B:57:0x000c, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c2 A[Catch: all -> 0x002a, TryCatch #3 {all -> 0x002a, blocks: (B:7:0x000c, B:10:0x0018, B:12:0x0024, B:16:0x0032, B:18:0x003c, B:20:0x0042, B:21:0x005c, B:28:0x0078, B:30:0x007e, B:32:0x008d, B:34:0x0092, B:36:0x00be, B:39:0x00c4, B:40:0x00df, B:43:0x00e6, B:47:0x00ec, B:38:0x00c2, B:15:0x002d, B:41:0x00e0, B:42:0x00e5), top: B:57:0x000c, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(android.location.Location r10) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hv2.e(android.location.Location):void");
    }

    public final void f(Bundle bundle) {
        if (bundle != null) {
            try {
                bundle.setClassLoader(AMapLocation.class.getClassLoader());
                this.e = bundle.getInt("I_MAX_GEO_DIS");
                this.f = bundle.getInt("I_MIN_GEO_DIS");
                AMapLocation aMapLocation = (AMapLocation) bundle.getParcelable("loc");
                if (TextUtils.isEmpty(aMapLocation.u())) {
                    return;
                }
                synchronized (this.n) {
                    x = aMapLocation;
                }
            } catch (Throwable th) {
                d23.h(th, "CoarseLocation", "setLastGeoLocation");
            }
        }
    }

    public final void g(AMapLocation aMapLocation) {
        if (l23.q(aMapLocation)) {
            this.c++;
        }
    }

    public final void h(AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        if (aMapLocation2 == null || !this.m.v() || l23.c(aMapLocation, aMapLocation2) >= this.e) {
            return;
        }
        d23.b(aMapLocation, aMapLocation2);
    }

    public final void i(AMapLocationClientOption aMapLocationClientOption) {
        this.m = aMapLocationClientOption;
        if (aMapLocationClientOption == null) {
            this.m = new AMapLocationClientOption();
        }
        new StringBuilder("option: ").append(this.m.toString());
        f23.a();
        if (!this.m.x()) {
            w();
        } else if (!t()) {
            u();
        } else {
            try {
                s = k23.b(this.i, "pref", "lagt", s);
            } catch (Throwable unused) {
            }
            z();
        }
    }

    public final int n() {
        LocationManager locationManager = this.l;
        if (locationManager == null || !m(locationManager)) {
            return 1;
        }
        int i = Settings.Secure.getInt(this.i.getContentResolver(), "location_mode", 0);
        if (i == 0) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        return !this.o ? 4 : 0;
    }

    public final void p(AMapLocation aMapLocation) {
        if (l23.q(aMapLocation) && this.h != null) {
            long jA = l23.A();
            if (this.m.l() <= 8000 || jA - this.j > this.m.l() - 8000) {
                Bundle bundle = new Bundle();
                bundle.putDouble(MessageEncoder.ATTR_LATITUDE, aMapLocation.getLatitude());
                bundle.putDouble("lon", aMapLocation.getLongitude());
                bundle.putFloat("radius", aMapLocation.getAccuracy());
                bundle.putLong("time", aMapLocation.getTime());
                Message messageObtain = Message.obtain();
                messageObtain.setData(bundle);
                messageObtain.what = 102;
                synchronized (this.n) {
                    try {
                        if (x == null || l23.c(aMapLocation, x) > this.f) {
                            this.h.sendMessage(messageObtain);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public final void q(AMapLocationClientOption aMapLocationClientOption) {
        if (aMapLocationClientOption == null) {
            aMapLocationClientOption = new AMapLocationClientOption();
        }
        this.m = aMapLocationClientOption;
        new StringBuilder("option: ").append(this.m.toString());
        f23.a();
        this.h.removeMessages(100);
        if (this.p != this.m.i()) {
            synchronized (this.n) {
                x = null;
            }
        }
        this.p = this.m.i();
    }

    public final void s(AMapLocation aMapLocation) {
        if (this.m.n().equals(AMapLocationClientOption.b.Device_Sensors) && this.m.h() > 0.0f) {
            v(aMapLocation);
        } else if (l23.A() - this.j >= this.m.l() - 200) {
            this.j = l23.A();
            v(aMapLocation);
        }
    }

    public final boolean t() {
        boolean zBooleanValue = true;
        try {
            if (l23.J() >= 28) {
                if (this.l == null) {
                    this.l = (LocationManager) this.i.getApplicationContext().getSystemService("location");
                }
                zBooleanValue = ((Boolean) h23.c(this.l, "isLocationEnabled", new Object[0])).booleanValue();
            }
            if (l23.J() >= 24 && l23.J() < 28) {
                if (Settings.Secure.getInt(this.i.getContentResolver(), "location_mode", 0) == 0) {
                    return false;
                }
            }
        } catch (Throwable unused) {
            f23.a();
        }
        return zBooleanValue;
    }

    public final void u() {
        s(a(12, "定位服务没有开启，请在设置中打开定位服务开关#1206"));
    }

    public final void v(AMapLocation aMapLocation) {
        if (this.h != null) {
            f23.a();
            Message messageObtain = Message.obtain();
            messageObtain.obj = aMapLocation;
            messageObtain.what = 101;
            this.h.sendMessage(messageObtain);
        }
    }

    public final void w() {
        s(a(20, "模糊权限下不支持连续定位#2006"));
    }

    public final void x(AMapLocation aMapLocation) {
        try {
            if (!d23.i(aMapLocation.getLatitude(), aMapLocation.getLongitude()) || !this.m.w()) {
                aMapLocation.u0(false);
                aMapLocation.h0("WGS84");
                return;
            }
            DPoint dPointA = g23.a(this.i, new DPoint(aMapLocation.getLatitude(), aMapLocation.getLongitude()));
            aMapLocation.setLatitude(dPointA.b());
            aMapLocation.setLongitude(dPointA.c());
            aMapLocation.u0(this.m.w());
            aMapLocation.h0("GCJ02");
        } catch (Throwable th) {
            aMapLocation.u0(false);
            aMapLocation.h0("WGS84");
            new StringBuilder("CoarseLocation | offset error: ").append(th.getMessage());
            f23.a();
        }
    }

    public final AMapLocation y(AMapLocation aMapLocation) {
        if (!l23.q(aMapLocation) || this.c < 3) {
            return aMapLocation;
        }
        if (aMapLocation.getAccuracy() < 0.0f || aMapLocation.getAccuracy() == Float.MAX_VALUE) {
            aMapLocation.setAccuracy(0.0f);
        }
        if (aMapLocation.getSpeed() < 0.0f || aMapLocation.getSpeed() == Float.MAX_VALUE) {
            aMapLocation.setSpeed(0.0f);
        }
        return this.d.b(aMapLocation);
    }

    public final void z() {
        if (this.l == null) {
            return;
        }
        try {
            this.o = true;
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = this.i.getMainLooper();
            }
            this.a = l23.A();
            if (r(this.l)) {
                if (this.q == null) {
                    this.q = new a(this);
                }
                this.l.requestLocationUpdates("network", this.m.l(), this.m.h(), this.q, looperMyLooper);
            }
            if (m(this.l)) {
                try {
                    if (l23.f() - s >= 259200000) {
                        if (l23.M(this.i, "WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19MT0NBVElPTl9FWFRSQV9DT01NQU5EUw==")) {
                            this.l.sendExtraCommand("gps", "force_xtra_injection", null);
                            s = l23.f();
                            SharedPreferences.Editor editorC = k23.c(this.i, "pref");
                            k23.i(editorC, "lagt", s);
                            k23.f(editorC);
                            f23.a();
                        } else {
                            d23.h(new Exception("n_alec"), "OPENSDK_CL", "rlu_n_alec");
                        }
                    }
                } catch (Throwable th) {
                    new StringBuilder("CoarseLocation | sendExtraCommand error: ").append(th.getMessage());
                    f23.a();
                }
                if (this.q == null) {
                    this.q = new a(this);
                }
                this.l.requestLocationUpdates("gps", this.m.l(), this.m.h(), this.q, looperMyLooper);
                f23.a();
            }
            if (u || w) {
                d(100, "系统返回定位结果超时#2002", this.m.k());
            }
            if (u || w) {
                return;
            }
            f23.a();
            d(100, "系统定位当前不可用#2003", 0L);
        } catch (SecurityException e) {
            f23.a();
            this.o = false;
            j23.p(null, 2121);
            d(101, e.getMessage() + "#2004", 0L);
        } catch (Throwable th2) {
            new StringBuilder("CoarseLocation | requestLocationUpdates error: ").append(th2.getMessage());
            f23.a();
            d23.h(th2, "CoarseLocation", "requestLocationUpdates part2");
        }
    }
}
