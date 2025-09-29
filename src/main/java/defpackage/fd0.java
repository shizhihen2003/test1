package defpackage;

import android.util.Log;

/* loaded from: classes2.dex */
public abstract class fd0 {
    public static boolean a = false;

    public static void a(Object obj, String str, Object... objArr) {
        f(3, obj, str, objArr);
    }

    public static void b(Object obj, String str, Object... objArr) {
        f(6, obj, str, objArr);
    }

    public static void c(Object obj, Throwable th, String str, Object... objArr) {
        g(6, obj, th, str, objArr);
    }

    public static String d(Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append("FileDownloader.");
        sb.append((obj instanceof Class ? (Class) obj : obj.getClass()).getSimpleName());
        return sb.toString();
    }

    public static void e(Object obj, String str, Object... objArr) {
        f(4, obj, str, objArr);
    }

    public static void f(int i, Object obj, String str, Object... objArr) {
        g(i, obj, null, str, objArr);
    }

    public static void g(int i, Object obj, Throwable th, String str, Object... objArr) {
        if (i < 5 && !a) {
            return;
        }
        Log.println(i, d(obj), td0.n(str, objArr));
        if (th != null) {
            th.printStackTrace();
        }
    }

    public static void h(Object obj, String str, Object... objArr) {
        f(2, obj, str, objArr);
    }

    public static void i(Object obj, String str, Object... objArr) {
        f(5, obj, str, objArr);
    }
}
