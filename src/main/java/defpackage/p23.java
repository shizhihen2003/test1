package defpackage;

import com.amap.api.location.AMapLocation;
import com.autonavi.amap.mapcore2d.Inner_3dMap_location;

/* loaded from: classes.dex */
public final class p23 implements e {
    public ms0 a = null;

    @Override // defpackage.e
    public final void a(AMapLocation aMapLocation) {
        try {
            Inner_3dMap_location inner_3dMap_locationB = r23.b(aMapLocation);
            if (z23.c(inner_3dMap_locationB)) {
                r23.b = inner_3dMap_locationB;
            }
            ms0 ms0Var = this.a;
            if (ms0Var != null) {
                ms0Var.b(inner_3dMap_locationB);
            }
        } catch (Throwable th) {
            k33.b(th, "LocationListener", "onLocationChanged");
        }
    }

    public final void b(ms0 ms0Var) {
        this.a = ms0Var;
    }
}
