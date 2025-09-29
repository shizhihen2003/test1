package defpackage;

import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.autonavi.amap.mapcore2d.Inner_3dMap_location;
import defpackage.os0;

/* loaded from: classes.dex */
public final class r23 {
    public static Inner_3dMap_location b;
    public p23 a = null;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[os0.a.values().length];
            a = iArr;
            try {
                iArr[os0.a.Battery_Saving.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[os0.a.Device_Sensors.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[os0.a.Hight_Accuracy.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static AMapLocationClientOption a(os0 os0Var) {
        AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
        aMapLocationClientOption.G(os0Var.d());
        AMapLocationClientOption.b bVar = AMapLocationClientOption.b.Battery_Saving;
        int i = a.a[os0Var.e().ordinal()];
        aMapLocationClientOption.I(i != 1 ? i != 2 ? AMapLocationClientOption.b.Hight_Accuracy : AMapLocationClientOption.b.Device_Sensors : AMapLocationClientOption.b.Battery_Saving);
        aMapLocationClientOption.L(os0Var.i());
        aMapLocationClientOption.K(os0Var.g());
        return aMapLocationClientOption;
    }

    public static Inner_3dMap_location b(AMapLocation aMapLocation) {
        Inner_3dMap_location inner_3dMap_location = new Inner_3dMap_location("");
        if (aMapLocation != null) {
            try {
                inner_3dMap_location.setLatitude(aMapLocation.getLatitude());
                inner_3dMap_location.setLongitude(aMapLocation.getLongitude());
                inner_3dMap_location.setAccuracy(aMapLocation.getAccuracy());
                inner_3dMap_location.setBearing(aMapLocation.getBearing());
                inner_3dMap_location.setAltitude(aMapLocation.getAltitude());
                inner_3dMap_location.setProvider(aMapLocation.getProvider());
                inner_3dMap_location.setSpeed(aMapLocation.getSpeed());
                inner_3dMap_location.setTime(aMapLocation.getTime());
                inner_3dMap_location.B(aMapLocation.E());
                inner_3dMap_location.C(aMapLocation.F());
                inner_3dMap_location.G(aMapLocation.I());
                inner_3dMap_location.F(aMapLocation.H());
                inner_3dMap_location.K(aMapLocation.K());
                inner_3dMap_location.x(aMapLocation.y());
                inner_3dMap_location.y(aMapLocation.z());
                inner_3dMap_location.z(aMapLocation.B());
                inner_3dMap_location.A(aMapLocation.D());
                inner_3dMap_location.u(aMapLocation.v());
                inner_3dMap_location.t(aMapLocation.u());
                inner_3dMap_location.setExtras(aMapLocation.getExtras());
                inner_3dMap_location.L(aMapLocation.L());
            } catch (Throwable th) {
                k33.b(th, "Util", "converterLocation");
            }
        }
        return inner_3dMap_location;
    }

    public static void d(Object obj, os0 os0Var) {
        if (obj == null) {
            return;
        }
        ((d) obj).d(a(os0Var));
    }

    public final void c(Object obj, ms0 ms0Var) {
        if (this.a == null) {
            this.a = new p23();
        }
        this.a.b(ms0Var);
        ((d) obj).c(this.a);
    }
}
