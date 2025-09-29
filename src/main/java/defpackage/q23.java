package defpackage;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Looper;
import com.amap.api.maps2d.model.LatLng;
import com.autonavi.amap.mapcore2d.Inner_3dMap_location;
import com.cofbro.hymvvmutils.base.RetrofitCreator;
import com.hyphenate.chat.MessageEncoder;

/* loaded from: classes.dex */
public final class q23 {
    public Context a;
    public LocationManager b;
    public Object g;
    public volatile long c = 0;
    public volatile boolean d = false;
    public boolean e = false;
    public volatile Inner_3dMap_location f = null;
    public boolean h = false;
    public boolean i = false;
    public LocationListener j = new a();

    public class a implements LocationListener {
        public a() {
        }

        @Override // android.location.LocationListener
        public final void onLocationChanged(Location location) {
            if (location == null) {
                return;
            }
            try {
                Inner_3dMap_location inner_3dMap_location = new Inner_3dMap_location(location);
                inner_3dMap_location.setProvider("gps");
                inner_3dMap_location.G(1);
                Bundle extras = location.getExtras();
                inner_3dMap_location.M(extras != null ? extras.getInt("satellites") : 0);
                inner_3dMap_location.setTime(l33.b(inner_3dMap_location.getTime(), System.currentTimeMillis()));
                q23.this.f = inner_3dMap_location;
                q23.this.c = o33.o();
                q23.this.d = true;
            } catch (Throwable th) {
                k33.b(th, "MAPGPSLocation", "onLocationChanged");
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(String str) {
            try {
                if ("gps".equals(str)) {
                    q23.this.d = false;
                }
            } catch (Throwable th) {
                k33.b(th, "MAPGPSLocation", "onProviderDisabled");
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public final void onStatusChanged(String str, int i, Bundle bundle) {
        }
    }

    public q23(Context context) {
        this.g = null;
        if (context == null) {
            return;
        }
        this.a = context;
        e();
        try {
            if (this.g == null && !this.i) {
                this.g = this.h ? Class.forName("com.amap.api.maps.CoordinateConverter").getConstructor(Context.class).newInstance(context) : rx.class.getConstructor(new Class[0]).newInstance(new Object[0]);
            }
        } catch (Throwable unused) {
        }
        if (this.b == null) {
            this.b = (LocationManager) this.a.getSystemService("location");
        }
    }

    public final void a() {
        if (this.e) {
            return;
        }
        f();
        this.e = true;
    }

    public final void b() {
        LocationListener locationListener;
        this.e = false;
        g();
        LocationManager locationManager = this.b;
        if (locationManager == null || (locationListener = this.j) == null) {
            return;
        }
        locationManager.removeUpdates(locationListener);
    }

    public final boolean c() {
        if (!this.d) {
            return false;
        }
        if (o33.o() - this.c <= RetrofitCreator.Config.DEFAULT_TIMEOUT) {
            return true;
        }
        this.f = null;
        return false;
    }

    public final Inner_3dMap_location d() {
        Object objE;
        Object objNewInstance;
        if (this.f == null) {
            return null;
        }
        Inner_3dMap_location inner_3dMap_locationClone = this.f.clone();
        if (inner_3dMap_locationClone != null && inner_3dMap_locationClone.k() == 0) {
            try {
                if (this.g != null) {
                    if (k33.c(inner_3dMap_locationClone.getLatitude(), inner_3dMap_locationClone.getLongitude())) {
                        Object[] objArr = {"GPS"};
                        Class[] clsArr = {String.class};
                        if (this.h) {
                            objE = m33.e("com.amap.api.maps.CoordinateConverter$CoordType", "valueOf", objArr, clsArr);
                            Class<?> cls = Class.forName("com.amap.api.maps.model.LatLng");
                            Class<?> cls2 = Double.TYPE;
                            objNewInstance = cls.getConstructor(cls2, cls2).newInstance(Double.valueOf(inner_3dMap_locationClone.getLatitude()), Double.valueOf(inner_3dMap_locationClone.getLongitude()));
                        } else {
                            objE = m33.e("com.amap.api.maps2d.CoordinateConverter$CoordType", "valueOf", objArr, clsArr);
                            tu2 tu2Var = LatLng.CREATOR;
                            Class cls3 = Double.TYPE;
                            objNewInstance = LatLng.class.getConstructor(cls3, cls3).newInstance(Double.valueOf(inner_3dMap_locationClone.getLatitude()), Double.valueOf(inner_3dMap_locationClone.getLongitude()));
                        }
                        m33.c(this.g, "coord", objNewInstance);
                        m33.c(this.g, MessageEncoder.ATTR_FROM, objE);
                        Object objC = m33.c(this.g, "convert", new Object[0]);
                        double dDoubleValue = ((Double) objC.getClass().getDeclaredField("latitude").get(objC)).doubleValue();
                        double dDoubleValue2 = ((Double) objC.getClass().getDeclaredField("longitude").get(objC)).doubleValue();
                        inner_3dMap_locationClone.setLatitude(dDoubleValue);
                        inner_3dMap_locationClone.setLongitude(dDoubleValue2);
                    }
                } else if (this.i && k33.c(inner_3dMap_locationClone.getLatitude(), inner_3dMap_locationClone.getLongitude())) {
                    double[] dArrB = m23.b(inner_3dMap_locationClone.getLongitude(), inner_3dMap_locationClone.getLatitude());
                    inner_3dMap_locationClone.setLatitude(dArrB[1]);
                    inner_3dMap_locationClone.setLongitude(dArrB[0]);
                }
            } catch (Throwable unused) {
            }
        }
        return inner_3dMap_locationClone;
    }

    public final void e() {
        try {
            Class.forName("com.amap.api.maps.CoordinateConverter");
            this.h = true;
        } catch (Throwable unused) {
        }
    }

    public final void f() {
        try {
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = this.a.getMainLooper();
            }
            Looper looper = looperMyLooper;
            try {
                this.b.sendExtraCommand("gps", "force_xtra_injection", new Bundle());
            } catch (Throwable unused) {
            }
            this.b.requestLocationUpdates("gps", 800L, 0.0f, this.j, looper);
        } catch (SecurityException unused2) {
        } catch (Throwable th) {
            k33.b(th, "MAPGPSLocation", "requestLocationUpdates");
        }
    }

    public final void g() {
        this.d = false;
        this.c = 0L;
        this.f = null;
    }
}
