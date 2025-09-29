package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes.dex */
public final class ws2 {
    public static ws2 a;
    public static SharedPreferences b;

    public static int a(String str, int i) {
        return b.getInt(str, i);
    }

    public static ws2 b() {
        if (a == null) {
            a = new ws2();
        }
        return a;
    }

    public static String c(String str) {
        return b.getString(str, null);
    }

    public static void d(Context context) {
        a = new ws2();
        b = context.getSharedPreferences("amap_preferences", 0);
    }

    public static void e(String str, String str2) {
        SharedPreferences.Editor editorEdit = b.edit();
        editorEdit.putString(str, str2);
        editorEdit.commit();
    }

    public static void f(String str, boolean z) {
        SharedPreferences sharedPreferences = b;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putBoolean(str, z).commit();
        }
    }

    public static String g(String str) {
        return b.getString(str, null);
    }

    public static void h(String str, int i) {
        SharedPreferences.Editor editorEdit = b.edit();
        editorEdit.putInt(str, i);
        editorEdit.commit();
    }

    public static boolean i(String str) {
        return b.getBoolean(str, false);
    }
}
