package defpackage;

/* loaded from: classes.dex */
public abstract class z33 {
    public static float a = 0.9f;
    public static String b = "";
    public static int c = 19;
    public static int d = 3;
    public static String g;
    public static String h;
    public static int l;
    public static volatile lv2 p;
    public static final int e = a.a;
    public static final String[] f = {"com.amap.api.mapcore2d", "com.amap.api.maps2d"};
    public static int i = 1;
    public static int j = 256;
    public static int k = 21;
    public static int m = 0;
    public static int n = 0;
    public static int o = 0;
    public static int q = 7;
    public static boolean r = true;
    public static boolean s = true;
    public static boolean t = false;

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class a {
        public static final int a = 1;
        public static final /* synthetic */ int[] b = {1, 2, 3, 4};
    }

    public static String a() {
        return c == 18 ? "/appmaptile?z=%d&x=%d&y=%d&lang=%s&size=1&scale=1&style=8" : "/appmaptile?z=%d&x=%d&y=%d&lang=%s&size=1&scale=1&style=7";
    }

    public static void b(int i2) {
        c = i2;
    }

    public static void c(boolean z) {
        t = z;
    }

    public static void d(int i2) {
        d = i2;
    }

    public static boolean e() {
        return t;
    }
}
