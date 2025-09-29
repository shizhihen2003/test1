package defpackage;

import com.alibaba.idst.nui.Constants;
import com.amap.api.col.p0002sl.mt;
import com.autonavi.amap.mapcore2d.Inner_3dMap_location;
import defpackage.lv2;

/* loaded from: classes.dex */
public abstract class z23 {
    public static final String[] a = {"com.amap.api.maps", "com.amap.api.mapcore", "com.autonavi.amap.mapcore", "com.amap.api.3dmap.admic", "com.amap.api.trace", "com.amap.api.trace.core"};
    public static final String[] b = {"com.amap.api.mapcore2d", "com.amap.api.maps2d"};
    public static final String[] c = {"com.amap.trace"};
    public static lv2 d = null;

    public static lv2 a() {
        Class<?> cls;
        Class<?> cls2;
        lv2 lv2Var = d;
        if (lv2Var != null) {
            return lv2Var;
        }
        try {
            cls = Class.forName("com.amap.api.maps.MapsInitializer");
        } catch (Throwable unused) {
            cls = null;
        }
        try {
            if (cls != null) {
                String str = (String) m33.a(cls, "getVersion", null, null);
                d = new lv2.a("3dmap", str, "AMAP_SDK_Android_Map_".concat(String.valueOf(str))).c(a).d();
            } else {
                String str2 = h81.a;
                try {
                    String str3 = (String) m33.a(h81.class, "getVersion", null, null);
                    d = new lv2.a("2dmap", str3, "AMAP_SDK_Android_2DMap_".concat(String.valueOf(str3))).c(b).d();
                } catch (Throwable unused2) {
                }
                cls = h81.class;
            }
        } catch (Throwable unused3) {
        }
        if (cls == null) {
            try {
                cls2 = Class.forName("com.amap.trace.AMapTraceClient");
            } catch (Throwable unused4) {
                cls2 = null;
            }
            if (cls2 != null) {
                try {
                    String str4 = (String) m33.a(cls2, "getVersion", null, null);
                    d = new lv2.a("trace", str4, "AMAP_TRACE_Android_".concat(String.valueOf(str4))).c(c).d();
                } catch (Throwable unused5) {
                }
            }
        }
        return d;
    }

    public static boolean b(mt mtVar) {
        if (mtVar == null || mtVar.U().equals("8") || mtVar.U().equals(Constants.ModeAsrLocal) || mtVar.U().equals("6")) {
            return false;
        }
        return c(mtVar);
    }

    public static boolean c(Inner_3dMap_location inner_3dMap_location) {
        double longitude = inner_3dMap_location.getLongitude();
        double latitude = inner_3dMap_location.getLatitude();
        return !(longitude == 0.0d && latitude == 0.0d) && longitude <= 180.0d && latitude <= 90.0d && longitude >= -180.0d && latitude >= -90.0d;
    }
}
