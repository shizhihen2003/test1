package defpackage;

import defpackage.lv2;

/* loaded from: classes.dex */
public abstract class zt2 {
    public static final String[] a = {"com.amap.api.services", "com.amap.api.search.admic"};

    public static lv2 a(boolean z) {
        try {
            return new lv2.a("sea", "9.7.0", "AMAP SDK Android Search 9.7.0").c(a).b(z).a("9.7.0").d();
        } catch (xu2 e) {
            au2.d(e, "ConfigableConst", "getSDKInfo");
            return null;
        }
    }

    public static String b() {
        return h22.b().d() == 1 ? "http://restsdk.amap.com/v3" : "https://restsdk.amap.com/v3";
    }

    public static String c() {
        return h22.b().d() == 1 ? "http://restsdk.amap.com/v5" : "https://restsdk.amap.com/v5";
    }
}
