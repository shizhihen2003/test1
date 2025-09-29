package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.GnssStatus;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import com.alibaba.idst.nui.Constants;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.DPoint;
import com.hyphenate.chat.MessageEncoder;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class iw2 {
    public static AMapLocation D = null;
    public static long E = 0;
    public static Object F = new Object();
    public static long G = 0;
    public static boolean H = false;
    public static boolean I = false;
    public static volatile AMapLocation J;
    public Handler a;
    public Context b;
    public LocationManager c;
    public AMapLocationClientOption d;
    public s03 i;
    public GnssStatus.Callback t;
    public long e = 0;
    public long f = 0;
    public boolean g = false;
    public int h = 0;
    public int j = 240;
    public int k = 80;
    public AMapLocation l = null;
    public long m = 0;
    public float n = 0.0f;
    public Object o = new Object();
    public Object p = new Object();
    public int q = 0;
    public GpsStatus r = null;
    public GpsStatus.Listener s = null;
    public AMapLocationClientOption.e u = AMapLocationClientOption.e.DEFAULT;
    public boolean v = true;
    public long w = 0;
    public int x = 0;
    public LocationListener y = null;
    public String z = null;
    public boolean A = false;
    public int B = 0;
    public boolean C = false;

    public class a extends GnssStatus.Callback {
        public a() {
        }

        @Override // android.location.GnssStatus.Callback
        public final void onFirstFix(int i) {
            iw2.K();
        }

        @Override // android.location.GnssStatus.Callback
        public final void onSatelliteStatusChanged(GnssStatus gnssStatus) {
            iw2.this.e(gnssStatus);
        }

        @Override // android.location.GnssStatus.Callback
        public final void onStarted() {
            iw2.I();
        }

        @Override // android.location.GnssStatus.Callback
        public final void onStopped() {
            iw2.this.J();
        }
    }

    public static class b implements LocationListener {
        public iw2 a;

        public b(iw2 iw2Var) {
            this.a = iw2Var;
        }

        public final void a() {
            this.a = null;
        }

        @Override // android.location.LocationListener
        public final void onLocationChanged(Location location) {
            try {
                new StringBuilder("tid=").append(Thread.currentThread().getId());
                f23.a();
                iw2 iw2Var = this.a;
                if (iw2Var != null) {
                    iw2Var.f(location);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(String str) {
            try {
                iw2 iw2Var = this.a;
                if (iw2Var != null) {
                    iw2Var.p(str);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public final void onStatusChanged(String str, int i, Bundle bundle) {
            try {
                iw2 iw2Var = this.a;
                if (iw2Var != null) {
                    iw2Var.c(i);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public iw2(Context context, Handler handler) {
        this.i = null;
        this.b = context;
        this.a = handler;
        try {
            this.c = (LocationManager) context.getSystemService("location");
        } catch (Throwable th) {
            d23.h(th, "GpsLocation", "<init>");
        }
        this.i = new s03();
    }

    public static void G(AMapLocation aMapLocation) {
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

    public static void I() {
        f23.a();
    }

    public static void K() {
        f23.a();
    }

    public static boolean M() {
        try {
            return ((Boolean) h23.e(mv2.u("KY29tLmFtYXAuYXBpLm5hdmkuQU1hcE5hdmk="), mv2.u("UaXNOYXZpU3RhcnRlZA=="), null, null)).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean q(LocationManager locationManager) {
        try {
            if (H) {
                return I;
            }
            List<String> allProviders = locationManager.getAllProviders();
            if (allProviders == null || allProviders.size() <= 0) {
                I = false;
            } else {
                I = allProviders.contains("gps");
            }
            H = true;
            return I;
        } catch (Throwable th) {
            new StringBuilder("GpsLocation | hasProvider error: ").append(th.getMessage());
            f23.a();
            return I;
        }
    }

    public final void A(AMapLocation aMapLocation) {
        try {
            if (!d23.i(aMapLocation.getLatitude(), aMapLocation.getLongitude()) || !this.d.w()) {
                aMapLocation.u0(false);
                aMapLocation.h0("WGS84");
                return;
            }
            DPoint dPointA = g23.a(this.b, new DPoint(aMapLocation.getLatitude(), aMapLocation.getLongitude()));
            aMapLocation.setLatitude(dPointA.b());
            aMapLocation.setLongitude(dPointA.c());
            aMapLocation.u0(this.d.w());
            aMapLocation.h0("GCJ02");
        } catch (Throwable unused) {
            aMapLocation.u0(false);
            aMapLocation.h0("WGS84");
        }
    }

    public final void B(AMapLocation aMapLocation) {
        try {
            int i = this.q;
            if (i >= 4) {
                aMapLocation.p0(1);
            } else if (i == 0) {
                aMapLocation.p0(-1);
            } else {
                aMapLocation.p0(0);
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean C() {
        AMapLocationClientOption aMapLocationClientOption = this.d;
        return (aMapLocationClientOption == null || aMapLocationClientOption.x() || l23.A() - this.f <= 300000) ? false : true;
    }

    public final AMapLocation D(AMapLocation aMapLocation) {
        if (!l23.q(aMapLocation) || this.h < 3) {
            return aMapLocation;
        }
        if (aMapLocation.getAccuracy() < 0.0f || aMapLocation.getAccuracy() == Float.MAX_VALUE) {
            aMapLocation.setAccuracy(0.0f);
        }
        if (aMapLocation.getSpeed() < 0.0f || aMapLocation.getSpeed() == Float.MAX_VALUE) {
            aMapLocation.setSpeed(0.0f);
        }
        return this.i.b(aMapLocation);
    }

    public final void H() {
        if (this.c == null) {
            return;
        }
        try {
            L();
            this.v = true;
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = this.b.getMainLooper();
            }
            Looper looper = looperMyLooper;
            this.e = l23.A();
            if (!q(this.c)) {
                f23.a();
                d(8, 14, "no gps provider#1402", 0L);
                return;
            }
            try {
                if (l23.f() - G >= 259200000) {
                    if (l23.M(this.b, "WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19MT0NBVElPTl9FWFRSQV9DT01NQU5EUw==")) {
                        this.c.sendExtraCommand("gps", "force_xtra_injection", null);
                        G = l23.f();
                        SharedPreferences.Editor editorC = k23.c(this.b, "pref");
                        k23.i(editorC, "lagt", G);
                        k23.f(editorC);
                        f23.a();
                    } else {
                        d23.h(new Exception("n_alec"), "OPENSDK_GL", "rlu_n_alec");
                    }
                }
            } catch (Throwable th) {
                new StringBuilder("GpsLocation | sendExtraCommand error: ").append(th.getMessage());
                f23.a();
            }
            if (this.y == null) {
                this.y = new b(this);
            }
            if (!this.d.n().equals(AMapLocationClientOption.b.Device_Sensors) || this.d.h() <= 0.0f) {
                this.c.requestLocationUpdates("gps", 900L, 0.0f, this.y, looper);
            } else {
                this.c.requestLocationUpdates("gps", this.d.l(), this.d.h(), this.y, looper);
            }
            a aVar = new a();
            this.t = aVar;
            this.c.registerGnssStatusCallback(aVar);
            d(8, 14, "no enough satellites#1401", this.d.k());
        } catch (SecurityException e) {
            f23.a();
            this.v = false;
            j23.p(null, 2121);
            d(2, 12, e.getMessage() + "#1201", 0L);
        } catch (Throwable th2) {
            new StringBuilder("GpsLocation | requestLocationUpdates error: ").append(th2.getMessage());
            f23.a();
            d23.h(th2, "GpsLocation", "requestLocationUpdates part2");
        }
    }

    public final void J() {
        f23.a();
        this.q = 0;
    }

    public final void L() {
        if (l23.A() - E > 5000 || !l23.q(D)) {
            return;
        }
        if (this.d.u() || !D.isMock()) {
            this.f = l23.A();
            w(D);
        }
    }

    public final AMapLocation N() {
        float f;
        float f2;
        try {
            if (l23.q(this.l) && b23.B() && M()) {
                JSONObject jSONObject = new JSONObject((String) h23.e(mv2.u("KY29tLmFtYXAuYXBpLm5hdmkuQU1hcE5hdmk="), mv2.u("UZ2V0TmF2aUxvY2F0aW9u"), null, null));
                long jOptLong = jSONObject.optLong("time");
                if (!this.C) {
                    this.C = true;
                    j23.q("useNaviLoc", "use NaviLoc");
                }
                if (l23.f() - jOptLong <= 5500) {
                    double dOptDouble = jSONObject.optDouble(MessageEncoder.ATTR_LATITUDE, 0.0d);
                    double dOptDouble2 = jSONObject.optDouble(MessageEncoder.ATTR_LONGITUDE, 0.0d);
                    float f3 = 0.0f;
                    try {
                        f = Float.parseFloat(jSONObject.optString("accuracy", Constants.ModeFullMix));
                    } catch (NumberFormatException unused) {
                        f = 0.0f;
                    }
                    double dOptDouble3 = jSONObject.optDouble("altitude", 0.0d);
                    try {
                        f2 = Float.parseFloat(jSONObject.optString("bearing", Constants.ModeFullMix));
                    } catch (NumberFormatException unused2) {
                        f2 = 0.0f;
                    }
                    try {
                        f3 = (Float.parseFloat(jSONObject.optString("speed", Constants.ModeFullMix)) * 10.0f) / 36.0f;
                    } catch (NumberFormatException unused3) {
                    }
                    AMapLocation aMapLocation = new AMapLocation("lbs");
                    aMapLocation.s0(9);
                    aMapLocation.setLatitude(dOptDouble);
                    aMapLocation.setLongitude(dOptDouble2);
                    aMapLocation.setAccuracy(f);
                    aMapLocation.setAltitude(dOptDouble3);
                    aMapLocation.setBearing(f2);
                    aMapLocation.setSpeed(f3);
                    aMapLocation.setTime(jOptLong);
                    aMapLocation.h0("GCJ02");
                    if (l23.c(aMapLocation, this.l) <= 300.0f) {
                        synchronized (this.p) {
                            this.l.setLongitude(dOptDouble2);
                            this.l.setLatitude(dOptDouble);
                            this.l.setAccuracy(f);
                            this.l.setBearing(f2);
                            this.l.setSpeed(f3);
                            this.l.setTime(jOptLong);
                            this.l.h0("GCJ02");
                        }
                        return aMapLocation;
                    }
                }
            }
        } catch (Throwable unused4) {
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.amap.api.location.AMapLocation a(com.amap.api.location.AMapLocation r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw2.a(com.amap.api.location.AMapLocation, java.lang.String):com.amap.api.location.AMapLocation");
    }

    public final void b() {
        LocationManager locationManager = this.c;
        if (locationManager == null) {
            return;
        }
        try {
            LocationListener locationListener = this.y;
            if (locationListener != null) {
                locationManager.removeUpdates(locationListener);
                ((b) this.y).a();
                this.y = null;
            }
        } catch (Throwable unused) {
        }
        try {
            GpsStatus.Listener listener = this.s;
            if (listener != null) {
                this.c.removeGpsStatusListener(listener);
            }
        } catch (Throwable unused2) {
        }
        try {
            GnssStatus.Callback callback = this.t;
            if (callback != null) {
                this.c.unregisterGnssStatusCallback(callback);
            }
        } catch (Throwable unused3) {
        }
        try {
            Handler handler = this.a;
            if (handler != null) {
                handler.removeMessages(8);
            }
        } catch (Throwable unused4) {
        }
        this.q = 0;
        this.e = 0L;
        this.w = 0L;
        this.f = 0L;
        this.h = 0;
        this.x = 0;
        this.i.c();
        this.l = null;
        this.m = 0L;
        this.n = 0.0f;
        this.z = null;
        this.C = false;
    }

    public final void c(int i) {
        if (i == 0) {
            try {
                this.f = 0L;
                this.q = 0;
            } catch (Throwable unused) {
            }
        }
    }

    public final void d(int i, int i2, String str, long j) {
        try {
            if (this.a == null || this.d.n() != AMapLocationClientOption.b.Device_Sensors) {
                return;
            }
            Message messageObtain = Message.obtain();
            AMapLocation aMapLocation = new AMapLocation("");
            aMapLocation.setProvider("gps");
            aMapLocation.l0(i2);
            aMapLocation.q0(str);
            aMapLocation.s0(1);
            messageObtain.obj = aMapLocation;
            messageObtain.what = i;
            this.a.sendMessageDelayed(messageObtain, j);
        } catch (Throwable unused) {
        }
    }

    public final void e(GnssStatus gnssStatus) {
        int i = 0;
        if (gnssStatus != null) {
            try {
                int satelliteCount = gnssStatus.getSatelliteCount();
                int i2 = 0;
                while (i < satelliteCount) {
                    try {
                        if (gnssStatus.usedInFix(i)) {
                            i2++;
                        }
                        i++;
                    } catch (Throwable th) {
                        th = th;
                        i = i2;
                        d23.h(th, "GpsLocation_Gnss", "GPS_EVENT_SATELLITE_STATUS");
                        this.q = i;
                    }
                }
                i = i2;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        this.q = i;
    }

    public final void f(Location location) {
        Handler handler = this.a;
        if (handler != null) {
            handler.removeMessages(8);
        }
        if (location == null) {
            return;
        }
        try {
            AMapLocation aMapLocation = new AMapLocation(location);
            if (l23.q(aMapLocation)) {
                aMapLocation.setProvider("gps");
                aMapLocation.s0(1);
                if (!this.g && l23.q(aMapLocation)) {
                    j23.f(this.b, l23.A() - this.e, d23.i(aMapLocation.getLatitude(), aMapLocation.getLongitude()));
                    this.g = true;
                }
                if (l23.o(aMapLocation, this.q)) {
                    aMapLocation.setMock(true);
                    aMapLocation.A0(4);
                    if (!this.d.u()) {
                        int i = this.x;
                        if (i <= 3) {
                            this.x = i + 1;
                            return;
                        }
                        j23.p(null, 2152);
                        aMapLocation.l0(15);
                        aMapLocation.q0("GpsLocation has been mocked!#1501");
                        aMapLocation.setLatitude(0.0d);
                        aMapLocation.setLongitude(0.0d);
                        aMapLocation.setAltitude(0.0d);
                        aMapLocation.setSpeed(0.0f);
                        aMapLocation.setAccuracy(0.0f);
                        aMapLocation.setBearing(0.0f);
                        aMapLocation.setExtras(null);
                        w(aMapLocation);
                        return;
                    }
                } else {
                    this.x = 0;
                }
                aMapLocation.y0(this.q);
                A(aMapLocation);
                B(aMapLocation);
                G(aMapLocation);
                AMapLocation aMapLocationD = D(aMapLocation);
                h(aMapLocationD);
                r(aMapLocationD);
                synchronized (this.o) {
                    i(aMapLocationD, J);
                }
                try {
                    if (l23.q(aMapLocationD)) {
                        if (this.l != null) {
                            this.m = location.getTime() - this.l.getTime();
                            this.n = l23.c(this.l, aMapLocationD);
                        }
                        synchronized (this.p) {
                            this.l = aMapLocationD.clone();
                        }
                        this.z = null;
                        this.A = false;
                        this.B = 0;
                    }
                } catch (Throwable th) {
                    d23.h(th, "GpsLocation", "onLocationChangedLast");
                }
                w(aMapLocationD);
            }
        } catch (Throwable th2) {
            d23.h(th2, "GpsLocation", "onLocationChanged");
        }
    }

    public final void g(Bundle bundle) {
        if (bundle != null) {
            try {
                bundle.setClassLoader(AMapLocation.class.getClassLoader());
                this.j = bundle.getInt("I_MAX_GEO_DIS");
                this.k = bundle.getInt("I_MIN_GEO_DIS");
                AMapLocation aMapLocation = (AMapLocation) bundle.getParcelable("loc");
                if (TextUtils.isEmpty(aMapLocation.u())) {
                    return;
                }
                synchronized (this.o) {
                    J = aMapLocation;
                }
            } catch (Throwable th) {
                d23.h(th, "GpsLocation", "setLastGeoLocation");
            }
        }
    }

    public final void h(AMapLocation aMapLocation) {
        if (l23.q(aMapLocation)) {
            this.f = l23.A();
            synchronized (F) {
                E = l23.A();
                D = aMapLocation.clone();
            }
            this.h++;
        }
    }

    public final void i(AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        if (aMapLocation2 == null || !this.d.v() || l23.c(aMapLocation, aMapLocation2) >= this.j) {
            return;
        }
        d23.b(aMapLocation, aMapLocation2);
    }

    public final void j(AMapLocationClientOption aMapLocationClientOption) {
        this.d = aMapLocationClientOption;
        if (aMapLocationClientOption == null) {
            this.d = new AMapLocationClientOption();
        }
        try {
            G = k23.b(this.b, "pref", "lagt", G);
        } catch (Throwable unused) {
        }
        H();
    }

    public final void p(String str) {
        try {
            if ("gps".equalsIgnoreCase(str)) {
                this.f = 0L;
                this.q = 0;
            }
        } catch (Throwable unused) {
        }
    }

    public final void r(AMapLocation aMapLocation) {
        if (l23.q(aMapLocation) && this.a != null) {
            long jA = l23.A();
            if (this.d.l() <= 8000 || jA - this.w > this.d.l() - 8000) {
                Bundle bundle = new Bundle();
                bundle.putDouble(MessageEncoder.ATTR_LATITUDE, aMapLocation.getLatitude());
                bundle.putDouble("lon", aMapLocation.getLongitude());
                bundle.putFloat("radius", aMapLocation.getAccuracy());
                bundle.putLong("time", aMapLocation.getTime());
                Message messageObtain = Message.obtain();
                messageObtain.setData(bundle);
                messageObtain.what = 5;
                synchronized (this.o) {
                    try {
                        if (J == null || l23.c(aMapLocation, J) > this.k) {
                            this.a.sendMessage(messageObtain);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public final void s(AMapLocationClientOption aMapLocationClientOption) {
        Handler handler;
        if (aMapLocationClientOption == null) {
            aMapLocationClientOption = new AMapLocationClientOption();
        }
        this.d = aMapLocationClientOption;
        if (aMapLocationClientOption.n() != AMapLocationClientOption.b.Device_Sensors && (handler = this.a) != null) {
            handler.removeMessages(8);
        }
        if (this.u != this.d.i()) {
            synchronized (this.o) {
                J = null;
            }
        }
        this.u = this.d.i();
    }

    public final boolean t() {
        return l23.A() - this.f <= 2800;
    }

    public final boolean u(String str) {
        try {
            ArrayList arrayListD = l23.D(str);
            ArrayList arrayListD2 = l23.D(this.z);
            if (arrayListD.size() < 8 || arrayListD2.size() < 8) {
                return false;
            }
            return l23.s(this.z, str);
        } catch (Throwable unused) {
            return false;
        }
    }

    public final void v() {
        this.x = 0;
    }

    public final void w(AMapLocation aMapLocation) {
        if (aMapLocation.E() != 15 || AMapLocationClientOption.b.Device_Sensors.equals(this.d.n())) {
            if (this.d.n().equals(AMapLocationClientOption.b.Device_Sensors) && this.d.h() > 0.0f) {
                y(aMapLocation);
            } else if (l23.A() - this.w >= this.d.l() - 200) {
                this.w = l23.A();
                y(aMapLocation);
            }
        }
    }

    public final int x() {
        LocationManager locationManager = this.c;
        if (locationManager == null || !q(locationManager)) {
            return 1;
        }
        int i = Settings.Secure.getInt(this.b.getContentResolver(), "location_mode", 0);
        if (i == 0) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        return !this.v ? 4 : 0;
    }

    public final void y(AMapLocation aMapLocation) {
        if (this.a != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = aMapLocation;
            messageObtain.what = 2;
            this.a.sendMessage(messageObtain);
        }
    }

    public final int z() {
        return this.q;
    }
}
