package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import cn.leancloud.im.v2.Conversation;
import cn.leancloud.websocket.OKWebSocketClient;
import defpackage.zu2;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class b23 {
    public static volatile boolean a = false;
    public static boolean b = true;
    public static int c = 1000;
    public static int d = 200;
    public static boolean e = false;
    public static int f = 20;
    public static int g;
    public static volatile int h;
    public static ArrayList i = new ArrayList();
    public static ArrayList j = new ArrayList();
    public static volatile boolean k = false;
    public static boolean l = true;
    public static long m = 300000;
    public static boolean n = false;
    public static double o = 0.618d;
    public static boolean p = true;
    public static int q = 80;
    public static int r = 5;
    public static long s = 3600000;
    public static boolean t = false;
    public static boolean u = true;
    public static boolean v = false;
    public static volatile long w = 0;
    public static boolean x = false;
    public static boolean y = true;
    public static long z = -1;
    public static boolean A = true;
    public static int B = 1;
    public static boolean C = false;
    public static int D = 5;
    public static boolean E = false;
    public static String F = "CMjAzLjEwNy4xLjEvMTU0MDgxL2Q";
    public static long G = 0;
    public static boolean H = false;
    public static boolean I = false;
    public static int J = 20480;
    public static int K = 10800000;
    public static boolean L = false;

    public class a implements zu2.b {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // zu2.b
        public final void a(zu2.c cVar) {
            b23.g(this.a, cVar);
        }
    }

    public static int A() {
        return r;
    }

    public static boolean B() {
        return u;
    }

    public static boolean C() {
        return v;
    }

    public static boolean D() {
        return x;
    }

    public static boolean E() {
        return y;
    }

    public static long F() {
        return z;
    }

    public static boolean G() {
        return E;
    }

    public static boolean H() {
        return C;
    }

    public static String I() {
        return mv2.u(F);
    }

    public static boolean J() {
        return A && B > 0;
    }

    public static int K() {
        return B;
    }

    public static long L() {
        return G;
    }

    public static void a(Context context) {
        if (a) {
            return;
        }
        a = true;
        zu2.g(context, d23.m(), d23.o(), new a(context));
    }

    public static void b(Context context, JSONObject jSONObject, SharedPreferences.Editor editor) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("13S");
            if (jSONObjectOptJSONObject != null) {
                try {
                    long jOptInt = jSONObjectOptJSONObject.optInt("at", 123) * 60000;
                    s = jOptInt;
                    k23.i(editor, "13S_at", jOptInt);
                } catch (Throwable th) {
                    d23.h(th, "AuthUtil", "requestSdkAuthInterval");
                }
                q(jSONObjectOptJSONObject, editor);
                try {
                    boolean zV = zu2.v(jSONObjectOptJSONObject.optString("nla"), true);
                    u = zV;
                    k23.k(editor, "13S_nla", zV);
                } catch (Throwable unused) {
                }
                try {
                    boolean zV2 = zu2.v(jSONObjectOptJSONObject.optString("asw"), true);
                    y = zV2;
                    k23.k(editor, "asw", zV2);
                } catch (Throwable unused2) {
                }
                try {
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("mlpl");
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0 || context == null) {
                        v = false;
                        k23.g(editor, "13S_mlpl");
                    } else {
                        k23.j(editor, "13S_mlpl", mv2.q(jSONArrayOptJSONArray.toString()));
                        v = h(context, jSONArrayOptJSONArray);
                    }
                } catch (Throwable unused3) {
                }
            }
        } catch (Throwable th2) {
            d23.h(th2, "AuthUtil", "loadConfigAbleStatus");
        }
    }

    public static void c(zu2.c cVar, SharedPreferences.Editor editor) {
        try {
            zu2.c.a aVar = cVar.g;
            if (aVar != null) {
                boolean z2 = aVar.a;
                b = z2;
                k23.k(editor, "exception", z2);
                JSONObject jSONObject = aVar.c;
                if (jSONObject != null) {
                    c = jSONObject.optInt("fn", c);
                    int iOptInt = jSONObject.optInt("mpn", d);
                    d = iOptInt;
                    if (iOptInt > 500) {
                        d = 500;
                    }
                    if (d < 30) {
                        d = 30;
                    }
                    e = zu2.v(jSONObject.optString("igu"), false);
                    f = jSONObject.optInt("ms", f);
                    h = jSONObject.optInt("rot", 0);
                    g = jSONObject.optInt("pms", 0);
                }
                qx2.b(c, e, f, g);
                sx2.f(e, g);
                k23.h(editor, "fn", c);
                k23.h(editor, "mpn", d);
                k23.k(editor, "igu", e);
                k23.h(editor, "ms", f);
                k23.h(editor, "rot", h);
                k23.h(editor, "pms", g);
            }
        } catch (Throwable th) {
            d23.h(th, "AuthUtil", "loadConfigDataUploadException");
        }
    }

    public static void d(JSONObject jSONObject, SharedPreferences.Editor editor) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("11G");
            if (jSONObjectOptJSONObject != null) {
                boolean zV = zu2.v(jSONObjectOptJSONObject.optString("able"), true);
                l = zV;
                if (zV) {
                    m = jSONObjectOptJSONObject.optInt(Conversation.CREATOR, 300) * OKWebSocketClient.CODE.NORMAL_CLOSE;
                }
                n = zu2.v(jSONObjectOptJSONObject.optString("fa"), false);
                o = Math.min(1.0d, Math.max(0.2d, jSONObjectOptJSONObject.optDouble("ms", 0.618d)));
                k23.k(editor, "ca", l);
                k23.i(editor, "ct", m);
                k23.k(editor, "11G_fa", n);
                k23.j(editor, "11G_ms", String.valueOf(o));
            }
        } catch (Throwable th) {
            d23.h(th, "AuthUtil", "loadConfigDataCacheAble");
        }
    }

    public static boolean e() {
        return b;
    }

    public static boolean f(long j2) {
        if (!l) {
            return false;
        }
        long jF = l23.f() - j2;
        long j3 = m;
        return j3 < 0 || jF < j3;
    }

    public static boolean g(Context context, zu2.c cVar) {
        SharedPreferences.Editor editorC;
        try {
            editorC = k23.c(context, "pref");
            try {
                c(cVar, editorC);
                m(context);
                JSONObject jSONObject = cVar.f;
                if (jSONObject == null) {
                    if (editorC != null) {
                        try {
                            k23.f(editorC);
                        } catch (Throwable unused) {
                        }
                    }
                    return true;
                }
                b(context, jSONObject, editorC);
                d(jSONObject, editorC);
                p(jSONObject, editorC);
                s(jSONObject, editorC);
                w(jSONObject, editorC);
                v(jSONObject, editorC);
                z(jSONObject, editorC);
                k(jSONObject, editorC);
                n(jSONObject, editorC);
                if (editorC != null) {
                    try {
                        k23.f(editorC);
                    } catch (Throwable unused2) {
                    }
                }
                return true;
            } catch (Throwable unused3) {
                if (editorC == null) {
                    return false;
                }
                try {
                    k23.f(editorC);
                    return false;
                } catch (Throwable unused4) {
                    return false;
                }
            }
        } catch (Throwable unused5) {
            editorC = null;
        }
    }

    public static boolean h(Context context, JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0 && context != null) {
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        if (l23.E(context, jSONArray.getString(i2))) {
                            return true;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static int i() {
        return d;
    }

    public static void j(Context context) {
        if (k) {
            return;
        }
        k = true;
        try {
            b = k23.l(context, "pref", "exception", b);
            m(context);
        } catch (Throwable th) {
            d23.h(th, "AuthUtil", "loadLastAbleState p1");
        }
        try {
            c = k23.a(context, "pref", "fn", c);
            d = k23.a(context, "pref", "mpn", d);
            e = k23.l(context, "pref", "igu", e);
            f = k23.a(context, "pref", "ms", f);
            h = k23.a(context, "pref", "rot", 0);
            int iA = k23.a(context, "pref", "pms", 0);
            g = iA;
            qx2.b(c, e, f, iA);
            sx2.f(e, g);
        } catch (Throwable th2) {
            d23.h(th2, "AuthUtil", "loadLastAbleState p2");
        }
        try {
            l = k23.l(context, "pref", "ca", l);
            m = k23.b(context, "pref", "ct", m);
            n = k23.l(context, "pref", "11G_fa", n);
            double dDoubleValue = Double.valueOf(k23.e(context, "pref", "11G_ms", String.valueOf(o))).doubleValue();
            o = dDoubleValue;
            o = Math.max(0.2d, dDoubleValue);
        } catch (Throwable th3) {
            d23.h(th3, "AuthUtil", "loadLastAbleState p3");
        }
        try {
            x = k23.l(context, "pref", "fr", x);
        } catch (Throwable th4) {
            d23.h(th4, "AuthUtil", "loadLastAbleState p4");
        }
        try {
            y = k23.l(context, "pref", "asw", y);
        } catch (Throwable th5) {
            d23.h(th5, "AuthUtil", "loadLastAbleState p5");
        }
        try {
            z = k23.b(context, "pref", "awsi", z);
        } catch (Throwable th6) {
            d23.h(th6, "AuthUtil", "loadLastAbleState p6");
        }
        try {
            A = k23.l(context, "pref", "15ua", A);
            B = k23.a(context, "pref", "15un", B);
            G = k23.b(context, "pref", "15ust", G);
        } catch (Throwable th7) {
            d23.h(th7, "AuthUtil", "loadLastAbleState p7");
        }
        try {
            C = k23.l(context, "pref", "ok9", C);
            D = k23.a(context, "pref", "ok10", D);
            F = k23.e(context, "pref", "ok11", F);
        } catch (Throwable th8) {
            d23.h(th8, "AuthUtil", "loadLastAbleState p8");
        }
        try {
            H = k23.l(context, "pref", "17ya", false);
            I = k23.l(context, "pref", "17ym", false);
            K = k23.a(context, "pref", "17yi", 2) * Conversation.DEFAULT_CONVERSATION_EXPIRE_TIME_IN_MILLS;
            J = k23.a(context, "pref", "17yx", 100) * 1024;
        } catch (Throwable th9) {
            d23.h(th9, "AuthUtil", "loadLastAbleState p9");
        }
        try {
            w = l23.A();
            s = k23.b(context, "pref", "13S_at", s);
            u = k23.l(context, "pref", "13S_nla", u);
            p = k23.l(context, "pref", "13J_able", p);
            q = k23.a(context, "pref", "13J_c", q);
            r = k23.a(context, "pref", "13J_t", r);
        } catch (Throwable th10) {
            d23.h(th10, "AuthUtil", "loadLastAbleState p10");
        }
        zu2.C(context);
        try {
            String strE = k23.e(context, "pref", "13S_mlpl", null);
            if (!TextUtils.isEmpty(strE)) {
                v = h(context, new JSONArray(mv2.u(strE)));
            }
        } catch (Throwable th11) {
            d23.h(th11, "AuthUtil", "loadLastAbleState p11");
        }
        try {
            boolean zL = k23.l(context, "pref", "197a", false);
            String strE2 = k23.e(context, "pref", "197dv", "");
            String strE3 = k23.e(context, "pref", "197tv", "");
            if (zL && d23.a.equals(strE2)) {
                for (String str : d23.b) {
                    if (str.equals(strE3)) {
                        d23.a = strE3;
                    }
                }
            }
        } catch (Throwable th12) {
            d23.h(th12, "AuthUtil", "loadLastAbleState p12");
        }
        try {
            L = k23.l(context, "pref", "1A6", L);
        } catch (Throwable th13) {
            d23.h(th13, "AuthUtil", "loadSdkEnableConfig p13");
        }
    }

    public static void k(JSONObject jSONObject, SharedPreferences.Editor editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("197");
            if (jSONObject2 != null) {
                boolean zV = zu2.v(jSONObject2.optString("able"), false);
                k23.k(editor, "197a", zV);
                if (zV) {
                    k23.j(editor, "197dv", jSONObject2.optString("sv", ""));
                    k23.j(editor, "197tv", jSONObject2.optString("tv", ""));
                } else {
                    k23.j(editor, "197dv", "");
                    k23.j(editor, "197tv", "");
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static int l() {
        if (h < 0) {
            h = 0;
        }
        return h;
    }

    public static void m(Context context) {
        try {
            lv2 lv2VarM = d23.m();
            lv2VarM.c(b);
            mw2.g(context, lv2VarM);
        } catch (Throwable unused) {
        }
    }

    public static void n(JSONObject jSONObject, SharedPreferences.Editor editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("1A6");
            if (jSONObject2 != null) {
                boolean zV = zu2.v(jSONObject2.optString("ic"), false);
                k23.k(editor, "1A6", zV);
                L = zV;
            }
        } catch (Throwable unused) {
        }
    }

    public static long o() {
        return m;
    }

    public static void p(JSONObject jSONObject, SharedPreferences.Editor editor) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("13J");
            if (jSONObjectOptJSONObject != null) {
                boolean zV = zu2.v(jSONObjectOptJSONObject.optString("able"), true);
                p = zV;
                if (zV) {
                    q = jSONObjectOptJSONObject.optInt(Conversation.CREATOR, q);
                    r = jSONObjectOptJSONObject.optInt("t", r);
                }
                k23.k(editor, "13J_able", p);
                k23.h(editor, "13J_c", q);
                k23.h(editor, "13J_t", r);
            }
        } catch (Throwable th) {
            d23.h(th, "AuthUtil", "loadConfigDataGpsGeoAble");
        }
    }

    public static void q(JSONObject jSONObject, SharedPreferences.Editor editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            boolean zV = zu2.v(jSONObject.optString("re"), false);
            x = zV;
            k23.k(editor, "fr", zV);
        } catch (Throwable th) {
            d23.h(th, "AuthUtil", "checkReLocationAble");
        }
    }

    public static boolean r() {
        return l;
    }

    public static void s(JSONObject jSONObject, SharedPreferences.Editor editor) {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("15O");
            if (jSONObjectOptJSONObject != null) {
                if (zu2.v(jSONObjectOptJSONObject.optString("able"), false) && ((jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("fl")) == null || jSONArrayOptJSONArray.length() <= 0 || jSONArrayOptJSONArray.toString().contains(Build.MANUFACTURER))) {
                    z = jSONObjectOptJSONObject.optInt("iv", 30) * OKWebSocketClient.CODE.NORMAL_CLOSE;
                } else {
                    z = -1L;
                }
                k23.i(editor, "awsi", z);
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean t() {
        return n;
    }

    public static double u() {
        return o;
    }

    public static void v(JSONObject jSONObject, SharedPreferences.Editor editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("17Y");
            if (jSONObject2 != null) {
                boolean zV = zu2.v(jSONObject2.optString("able"), false);
                H = zV;
                k23.k(editor, "17ya", zV);
                boolean zV2 = zu2.v(jSONObject2.optString("mup"), false);
                I = zV2;
                k23.k(editor, "17ym", zV2);
                int iOptInt = jSONObject2.optInt("max", 20);
                if (iOptInt > 0) {
                    k23.h(editor, "17yx", iOptInt);
                    J = iOptInt * 1024;
                }
                int iOptInt2 = jSONObject2.optInt("inv", 3);
                if (iOptInt2 > 0) {
                    k23.h(editor, "17yi", iOptInt2);
                    K = iOptInt2 * Conversation.DEFAULT_CONVERSATION_EXPIRE_TIME_IN_MILLS;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void w(JSONObject jSONObject, SharedPreferences.Editor editor) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("15U");
            if (jSONObjectOptJSONObject != null) {
                boolean zV = zu2.v(jSONObjectOptJSONObject.optString("able"), true);
                int iOptInt = jSONObjectOptJSONObject.optInt("yn", B);
                G = jSONObjectOptJSONObject.optLong("sysTime", G);
                k23.k(editor, "15ua", zV);
                k23.h(editor, "15un", iOptInt);
                k23.i(editor, "15ust", G);
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean x() {
        return p;
    }

    public static int y() {
        return q;
    }

    public static void z(JSONObject jSONObject, SharedPreferences.Editor editor) {
        int i2;
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("17J");
            if (jSONObjectOptJSONObject != null) {
                boolean zV = zu2.v(jSONObjectOptJSONObject.optString("able"), false);
                C = zV;
                k23.k(editor, "ok9", zV);
                if (zV) {
                    String strOptString = jSONObjectOptJSONObject.optString("auth");
                    String strOptString2 = jSONObjectOptJSONObject.optString("ht");
                    F = strOptString2;
                    k23.j(editor, "ok11", strOptString2);
                    zu2.v(strOptString, false);
                    E = zu2.v(jSONObjectOptJSONObject.optString("nr"), false);
                    String strOptString3 = jSONObjectOptJSONObject.optString("tm");
                    if (TextUtils.isEmpty(strOptString3) || (i2 = Integer.parseInt(strOptString3)) <= 0 || i2 >= 20) {
                        return;
                    }
                    D = i2;
                    k23.h(editor, "ok10", i2);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
