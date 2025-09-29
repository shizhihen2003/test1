package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* loaded from: classes.dex */
public abstract class n33 {
    public static int a(Context context, String str, String str2) {
        try {
            return context.getSharedPreferences(str, 0).getInt(str2, 200);
        } catch (Throwable th) {
            k33.b(th, "SpUtil", "getPrefsInt");
            return 200;
        }
    }

    public static String b(Context context) {
        return context == null ? "00:00:00:00:00:00" : f(context, "pref", "smac", "00:00:00:00:00:00");
    }

    public static void c(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        d(context, "pref", "smac", str);
    }

    public static void d(Context context, String str, String str2, String str3) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
            editorEdit.putString(str2, str3);
            e(editorEdit);
        } catch (Throwable th) {
            k33.b(th, "SpUtil", "setPrefsStr");
        }
    }

    public static void e(SharedPreferences.Editor editor) {
        if (editor == null) {
            return;
        }
        editor.apply();
    }

    public static String f(Context context, String str, String str2, String str3) {
        try {
            return context.getSharedPreferences(str, 0).getString(str2, str3);
        } catch (Throwable th) {
            k33.b(th, "SpUtil", "getPrefsInt");
            return str3;
        }
    }

    public static boolean g(Context context, String str, String str2) {
        try {
            return context.getSharedPreferences(str, 0).getBoolean(str2, true);
        } catch (Throwable th) {
            k33.b(th, "SpUtil", "getPrefsBoolean");
            return true;
        }
    }
}
