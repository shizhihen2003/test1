package defpackage;

import android.os.Build;
import android.util.Log;

/* loaded from: classes.dex */
public abstract class b41 {
    public static int a = 3;

    public static void a(String str, String str2) {
        g(j(str), 3);
    }

    public static void b(String str, String str2, Throwable th) {
        g(j(str), 3);
    }

    public static void c(String str, String str2) {
        g(j(str), 6);
    }

    public static void d(String str, String str2, Throwable th) {
        g(j(str), 6);
    }

    public static void e(String str, String str2) {
        g(j(str), 4);
    }

    public static boolean f(String str) {
        return g(j(str), 3);
    }

    public static boolean g(String str, int i) {
        return a <= i || Log.isLoggable(str, i);
    }

    public static void h() {
        a = 3;
    }

    public static void i(int i) {
        a = i;
    }

    public static String j(String str) {
        return (Build.VERSION.SDK_INT > 25 || 23 >= str.length()) ? str : str.substring(0, 23);
    }

    public static void k(String str, String str2) {
        g(j(str), 5);
    }

    public static void l(String str, String str2, Throwable th) {
        g(j(str), 5);
    }
}
