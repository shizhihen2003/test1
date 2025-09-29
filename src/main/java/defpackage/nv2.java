package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes.dex */
public abstract class nv2 {
    public static String a = "IVVVJRA==";
    public static String b = "IT0FJRA==";
    public static String c = "IQUFJRA==";
    public static String d = "IYWR1dA==";
    public static String e = "IVUFCQw==";
    public static String f = "QUkVTRVRUT0tFTg==";
    public static String g = "IS0VZVDE=";
    public static String h = "IS0VZVDI=";
    public static String i = "IS0VZVDM=";
    public static String j = "IS0VZUzE=";
    public static String k = "IS0VZUzI=";
    public static String l = "IS0VZUzM=";
    public static String m = "IS0VZUzQ=";
    public static String n = "IR0FJRA==";

    public static void A(Context context, String str) {
        tw2.e(context, "open_common", n, str);
    }

    public static String B(Context context) {
        return tw2.d(context, "open_common", n);
    }

    public static String a(Context context) {
        return tw2.d(context, "open_common", a);
    }

    public static void b(Context context, long j2) {
        SharedPreferences.Editor editorC = tw2.c(context, "open_common");
        editorC.putLong(d, j2);
        tw2.f(editorC);
    }

    public static void c(Context context, String str) {
        tw2.e(context, "open_common", a, str);
    }

    public static String d(Context context) {
        return tw2.d(context, "open_common", b);
    }

    public static void e(Context context, String str) {
        tw2.e(context, "open_common", b, str);
    }

    public static String f(Context context) {
        return tw2.d(context, "open_common", c);
    }

    public static void g(Context context, String str) {
        tw2.e(context, "open_common", c, str);
    }

    public static long h(Context context) {
        return tw2.b(context, "open_common", d, 0L);
    }

    public static void i(Context context, String str) {
        tw2.e(context, "open_common", e, str);
    }

    public static String j(Context context) {
        return tw2.d(context, "open_common", e);
    }

    public static void k(Context context, String str) {
        tw2.e(context, "open_common", f, str);
    }

    public static String l(Context context) {
        return tw2.d(context, "open_common", f);
    }

    public static void m(Context context, String str) {
        tw2.e(context, "open_common", g, str);
    }

    public static String n(Context context) {
        return tw2.d(context, "open_common", g);
    }

    public static void o(Context context, String str) {
        tw2.e(context, "open_common", h, str);
    }

    public static String p(Context context) {
        return tw2.d(context, "open_common", h);
    }

    public static void q(Context context, String str) {
        tw2.e(context, "open_common", i, str);
    }

    public static String r(Context context) {
        return tw2.d(context, "open_common", i);
    }

    public static void s(Context context, String str) {
        tw2.e(context, "open_common", j, str);
    }

    public static String t(Context context) {
        return tw2.d(context, "open_common", j);
    }

    public static void u(Context context, String str) {
        tw2.e(context, "open_common", k, str);
    }

    public static String v(Context context) {
        return tw2.d(context, "open_common", k);
    }

    public static void w(Context context, String str) {
        tw2.e(context, "open_common", l, str);
    }

    public static String x(Context context) {
        return tw2.d(context, "open_common", l);
    }

    public static void y(Context context, String str) {
        tw2.e(context, "open_common", m, str);
    }

    public static String z(Context context) {
        return tw2.d(context, "open_common", m);
    }
}
