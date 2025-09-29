package defpackage;

import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes.dex */
public final class x3 {
    public static final String b = n72.a("jj7QO8BXr8WfNcYkxk24goA+mgjsfY64vA/yAOF7lKegE/Ud5nGF\n", "71C0Sa8+y+s=\n");
    public static final x3 a = new x3();

    public static final class a {
        public final double a;
        public final double b;

        public a(double d, double d2) {
            this.a = d;
            this.b = d2;
        }

        public final double a() {
            return this.a;
        }

        public final double b() {
            return this.b;
        }
    }

    public static final void c(Function3 function3, Function1 function1, AMapLocation aMapLocation) {
        rt0.f(function3, n72.a("SjaEfxiqXrYdKg==\n", "blnqLG3JPdM=\n"));
        rt0.f(function1, n72.a("eWz7CRN7It8=\n", "XQOVTGEJTa0=\n"));
        if (aMapLocation != null) {
            if (aMapLocation.E() != 0) {
                function1.invoke(n72.a("lyX3G/4+7dTbD+YI5SWumr445jnlM+eA\n", "+0qUeopXgro=\n") + aMapLocation.E() + n72.a("iQuhzBMscwvKEQ==\n", "pSvEvmFlHW0=\n") + aMapLocation.F());
                return;
            }
            String str = aMapLocation.B() + ' ' + aMapLocation.v();
            a aVarE = a.e(aMapLocation.getLongitude(), aMapLocation.getLatitude());
            function3.invoke(Double.valueOf(aVarE.a()), Double.valueOf(aVarE.b()), str);
        }
    }

    public final void b(Context context, final Function3 function3, final Function1 function1) {
        rt0.f(context, n72.a("TYVIVKw6eBpFmlZ7qjdtC1SB\n", "LPU4OMVZGW4=\n"));
        rt0.f(function3, n72.a("N9EjHKHdJxEr\n", "WL9wacK+QmI=\n"));
        rt0.f(function1, n72.a("5iKI+fuRSg==\n", "iUzNi4n+OD8=\n"));
        d.g(context, true);
        d.h(context, true, true);
        d dVar = new d(context);
        dVar.c(new e() { // from class: w3
            @Override // defpackage.e
            public final void a(AMapLocation aMapLocation) {
                x3.c(function3, function1, aMapLocation);
            }
        });
        AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
        aMapLocationClientOption.I(AMapLocationClientOption.b.Hight_Accuracy);
        aMapLocationClientOption.L(true);
        aMapLocationClientOption.H(true);
        aMapLocationClientOption.F(20000L);
        dVar.d(aMapLocationClientOption);
        dVar.e();
    }

    public final a d(double d, double d2) {
        double dSqrt = Math.sqrt((d * d) + (d2 * d2)) - (Math.sin(d2 * 3.141592653589793d) * 2.0E-5d);
        double dAtan2 = Math.atan2(d2, d) - (Math.cos(d * 3.141592653589793d) * 3.0E-6d);
        return new a((dSqrt * Math.sin(dAtan2)) - 0.006d, (Math.cos(dAtan2) * dSqrt) - 0.0065d);
    }

    public final a e(double d, double d2) {
        double dSqrt = Math.sqrt((d * d) + (d2 * d2)) + (Math.sin(d2 * 3.141592653589793d) * 2.0E-5d);
        double dAtan2 = Math.atan2(d2, d) + (Math.cos(d * 3.141592653589793d) * 3.0E-6d);
        return new a((dSqrt * Math.sin(dAtan2)) + 0.006d, (Math.cos(dAtan2) * dSqrt) + 0.0065d);
    }

    public final void f(Context context) {
        rt0.f(context, n72.a("daHlkJAhbg==\n", "Fs6L5PVZGlk=\n"));
        LocationManager locationManager = (LocationManager) context.getSystemService(n72.a("T/0lxcyEYQU=\n", "I5JGpLjtDms=\n"));
        Boolean boolValueOf = locationManager != null ? Boolean.valueOf(locationManager.isProviderEnabled(n72.a("vxes\n", "2GffHcXodi4=\n"))) : null;
        Boolean boolValueOf2 = locationManager != null ? Boolean.valueOf(locationManager.isProviderEnabled(n72.a("PUwHbOv0iQ==\n", "UylzG4SG4kw=\n"))) : null;
        Boolean bool = Boolean.TRUE;
        if (rt0.a(boolValueOf, bool) || rt0.a(boolValueOf2, bool)) {
            return;
        }
        context.startActivity(new Intent(n72.a("5gzxmyeDdqL0B+GdIYR1/6ku2qoJvlvDyT3Gph24UcnYMdC9HKNcy9Q=\n", "h2KV6UjqEow=\n")));
    }
}
