package defpackage;

import java.util.Locale;
import java.util.Random;

/* loaded from: classes.dex */
public final class ps2 {
    public static ps2 b;
    public String a = "http://tm.amap.com";

    public static synchronized ps2 a() {
        try {
            if (b == null) {
                b = new ps2();
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }

    public static String b() {
        int iNextInt = new Random(System.currentTimeMillis()).nextInt(100000) % 4;
        return (z33.m == 2 ? String.format(Locale.US, "http://wprd0%d.is.autonavi.com", Integer.valueOf(iNextInt + 1)) : String.format(Locale.US, "http://webrd0%d.is.autonavi.com", Integer.valueOf(iNextInt + 1))) + z33.a();
    }

    public static String d() {
        return "http://grid.amap.com/grid/%d/%d/%d?ds=" + z33.i;
    }

    public static String e() {
        return String.format(Locale.US, "http://mst0%d.is.autonavi.com", Integer.valueOf((new Random(System.currentTimeMillis()).nextInt(100000) % 4) + 1));
    }

    public final String c() {
        return this.a;
    }
}
