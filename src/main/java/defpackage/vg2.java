package defpackage;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import java.util.Calendar;

/* loaded from: classes.dex */
public class vg2 {
    public static vg2 d;
    public final Context a;
    public final LocationManager b;
    public final a c = new a();

    public static class a {
        public boolean a;
        public long b;
    }

    public vg2(Context context, LocationManager locationManager) {
        this.a = context;
        this.b = locationManager;
    }

    public static vg2 a(Context context) {
        if (d == null) {
            Context applicationContext = context.getApplicationContext();
            d = new vg2(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return d;
    }

    public final Location b() {
        Location locationC = nk1.b(this.a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        Location locationC2 = nk1.b(this.a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        return (locationC2 == null || locationC == null) ? locationC2 != null ? locationC2 : locationC : locationC2.getTime() > locationC.getTime() ? locationC2 : locationC;
    }

    public final Location c(String str) {
        try {
            if (this.b.isProviderEnabled(str)) {
                return this.b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public boolean d() {
        a aVar = this.c;
        if (e()) {
            return aVar.a;
        }
        Location locationB = b();
        if (locationB != null) {
            f(locationB);
            return aVar.a;
        }
        int i = Calendar.getInstance().get(11);
        return i < 6 || i >= 22;
    }

    public final boolean e() {
        return this.c.b > System.currentTimeMillis();
    }

    public final void f(Location location) {
        long j;
        a aVar = this.c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ug2 ug2VarB = ug2.b();
        ug2VarB.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        ug2VarB.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z = ug2VarB.c == 1;
        long j2 = ug2VarB.b;
        long j3 = ug2VarB.a;
        ug2VarB.a(jCurrentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j4 = ug2VarB.b;
        if (j2 == -1 || j3 == -1) {
            j = jCurrentTimeMillis + 43200000;
        } else {
            if (jCurrentTimeMillis <= j3) {
                j4 = jCurrentTimeMillis > j2 ? j3 : j2;
            }
            j = j4 + 60000;
        }
        aVar.a = z;
        aVar.b = j;
    }
}
