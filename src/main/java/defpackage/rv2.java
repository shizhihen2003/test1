package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class rv2 {
    public static rv2 b = null;
    public static boolean c = false;
    public static boolean d = false;
    public Context a;

    public class a extends my2 {
        public a() {
        }

        @Override // defpackage.my2
        public final void a() {
            rv2.this.d();
        }
    }

    public class b extends my2 {
        public b() {
        }

        @Override // defpackage.my2
        public final void a() {
            rv2.this.f();
        }
    }

    public rv2(Context context) {
        this.a = context;
    }

    public static rv2 a(Context context) {
        if (b == null) {
            synchronized (rv2.class) {
                try {
                    if (b == null) {
                        b = new rv2(context);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public final String b() {
        String strF = "";
        try {
            if (ov2.d) {
                strF = nv2.f(this.a);
                long jH = nv2.h(this.a);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (TextUtils.isEmpty(strF)) {
                    ly2.f().d(new a());
                } else if (jElapsedRealtime - jH > ov2.b) {
                    ly2.f().d(new b());
                }
            }
        } catch (Throwable unused) {
        }
        return strF;
    }

    public final void d() {
        try {
            if (c) {
                c = false;
                return;
            }
            c = true;
            pv2 pv2Var = new pv2(this.a);
            new ex2();
            mx2 mx2VarH = ex2.h(pv2Var);
            if (mx2VarH != null) {
                JSONObject jSONObject = new JSONObject(mv2.g(qv2.d(mx2VarH.a, mv2.u("YWDR1a2R2WEd0M3RXdHRocg==").getBytes())));
                if (jSONObject.optBoolean("suc")) {
                    nv2.m(this.a, pv2Var.m);
                    nv2.o(this.a, pv2Var.n);
                    nv2.q(this.a, pv2Var.o);
                    nv2.s(this.a, pv2Var.p);
                    nv2.u(this.a, pv2Var.q);
                    nv2.w(this.a, pv2Var.r);
                    nv2.y(this.a, pv2Var.s);
                    nv2.e(this.a, pv2Var.u);
                    nv2.A(this.a, pv2Var.t);
                    nv2.b(this.a, SystemClock.elapsedRealtime());
                    String strOptString = jSONObject.optString("aaid", "");
                    String strOptString2 = jSONObject.optString("resetToken", "");
                    String strOptString3 = jSONObject.optString("uabc", "");
                    if (!TextUtils.isEmpty(strOptString)) {
                        nv2.g(this.a, strOptString);
                    }
                    if (!TextUtils.isEmpty(strOptString2)) {
                        nv2.k(this.a, strOptString2);
                    }
                    if (!TextUtils.isEmpty(strOptString3)) {
                        nv2.i(this.a, strOptString3);
                    }
                }
            }
            c = false;
        } catch (Throwable unused) {
            c = false;
        }
    }

    public final void f() {
        try {
            if (d) {
                d = false;
                return;
            }
            d = true;
            sv2 sv2Var = new sv2(this.a);
            new ex2();
            mx2 mx2VarH = ex2.h(sv2Var);
            if (mx2VarH != null) {
                JSONObject jSONObject = new JSONObject(mv2.g(qv2.d(mx2VarH.a, mv2.u("YWDR1a2R2WEd0M3RXdHRocg==").getBytes())));
                if (jSONObject.optBoolean("suc")) {
                    nv2.m(this.a, sv2Var.m);
                    nv2.o(this.a, sv2Var.n);
                    nv2.q(this.a, sv2Var.o);
                    nv2.s(this.a, sv2Var.p);
                    nv2.u(this.a, sv2Var.q);
                    nv2.w(this.a, sv2Var.r);
                    nv2.y(this.a, sv2Var.s);
                    nv2.e(this.a, sv2Var.u);
                    nv2.A(this.a, sv2Var.t);
                    nv2.b(this.a, SystemClock.elapsedRealtime());
                    String strOptString = jSONObject.optString("aaid", "");
                    String strOptString2 = jSONObject.optString("resetToken", "");
                    String strOptString3 = jSONObject.optString("uabc", "");
                    if (!TextUtils.isEmpty(strOptString)) {
                        nv2.g(this.a, strOptString);
                    }
                    if (!TextUtils.isEmpty(strOptString2)) {
                        nv2.k(this.a, strOptString2);
                    }
                    if (!TextUtils.isEmpty(strOptString3)) {
                        nv2.i(this.a, strOptString3);
                    }
                }
            }
            d = false;
        } catch (Throwable unused) {
            d = false;
        }
    }
}
