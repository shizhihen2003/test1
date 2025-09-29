package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import java.util.List;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ky2 {
    public static t13 g;
    public static qw2 h;
    public static long i;
    public Context a;
    public String b = null;
    public t13 c = null;
    public t13 d = null;
    public long e = 0;
    public boolean f = false;

    public ky2(Context context) {
        this.a = context.getApplicationContext();
    }

    public final AMapLocation a(AMapLocation aMapLocation, String str, long j) {
        boolean zS;
        if (aMapLocation == null || aMapLocation.E() == 0 || aMapLocation.I() == 1 || aMapLocation.E() == 7) {
            return aMapLocation;
        }
        try {
            g();
            t13 t13Var = g;
            if (t13Var != null && t13Var.a() != null) {
                if (TextUtils.isEmpty(str)) {
                    long jA = l23.A() - g.h();
                    zS = jA >= 0 && jA <= j;
                    aMapLocation.A0(3);
                } else {
                    zS = l23.s(g.e(), str);
                    aMapLocation.A0(2);
                }
                if (!zS) {
                    return aMapLocation;
                }
                AMapLocation aMapLocationA = g.a();
                try {
                    aMapLocationA.s0(9);
                    aMapLocationA.n0(true);
                    aMapLocationA.q0(aMapLocation.H());
                    return aMapLocationA;
                } catch (Throwable th) {
                    th = th;
                    aMapLocation = aMapLocationA;
                    d23.h(th, "LastLocationManager", "fixLastLocation");
                    return aMapLocation;
                }
            }
            return aMapLocation;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void b() {
        if (this.f) {
            return;
        }
        try {
            if (this.b == null) {
                this.b = r13.b(MessageDigestAlgorithms.MD5, bv2.O());
            }
            if (h == null) {
                qw2.a(u13.class);
                h = new qw2(this.a, null);
            }
        } catch (Throwable th) {
            d23.h(th, "LastLocationManager", "<init>:DBOperation");
        }
        this.f = true;
    }

    public final boolean c(AMapLocation aMapLocation, String str) {
        if (this.a != null && aMapLocation != null && l23.q(aMapLocation) && aMapLocation.I() != 2 && !aMapLocation.isMock() && !aMapLocation.R()) {
            t13 t13Var = new t13();
            t13Var.c(aMapLocation);
            if (aMapLocation.I() == 1) {
                t13Var.d(null);
            } else {
                t13Var.d(str);
            }
            try {
                g = t13Var;
                i = l23.A();
                this.c = t13Var;
                t13 t13Var2 = this.d;
                if (t13Var2 != null && l23.c(t13Var2.a(), t13Var.a()) <= 500.0f) {
                    return false;
                }
                if (l23.A() - this.e > 30000) {
                    return true;
                }
            } catch (Throwable th) {
                d23.h(th, "LastLocationManager", "setLastFix");
            }
        }
        return false;
    }

    public final AMapLocation d() {
        g();
        t13 t13Var = g;
        if (t13Var != null && l23.q(t13Var.a())) {
            return g.a();
        }
        return null;
    }

    public final void e() {
        try {
            f();
            this.e = 0L;
            this.f = false;
            this.c = null;
            this.d = null;
        } catch (Throwable th) {
            d23.h(th, "LastLocationManager", "destroy");
        }
    }

    public final void f() {
        t13 t13Var;
        String strF;
        try {
            b();
            t13 t13Var2 = this.c;
            if (t13Var2 != null && l23.q(t13Var2.a()) && h != null && (t13Var = this.c) != this.d && t13Var.h() == 0) {
                String strC0 = this.c.a().C0();
                String strE = this.c.e();
                this.d = this.c;
                if (TextUtils.isEmpty(strC0)) {
                    strF = null;
                } else {
                    String strF2 = cv2.f(r13.e(strC0.getBytes("UTF-8"), this.b));
                    strF = TextUtils.isEmpty(strE) ? null : cv2.f(r13.e(strE.getBytes("UTF-8"), this.b));
                    str = strF2;
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                t13 t13Var3 = new t13();
                t13Var3.f(str);
                t13Var3.b(l23.A());
                t13Var3.d(strF);
                h.c(t13Var3, "_id=1");
                this.e = l23.A();
                t13 t13Var4 = g;
                if (t13Var4 != null) {
                    t13Var4.b(l23.A());
                }
            }
        } catch (Throwable th) {
            d23.h(th, "LastLocationManager", "saveLastFix");
        }
    }

    public final void g() {
        if (g == null || l23.A() - i > 180000) {
            t13 t13VarH = h();
            i = l23.A();
            if (t13VarH == null || !l23.q(t13VarH.a())) {
                return;
            }
            g = t13VarH;
        }
    }

    public final t13 h() {
        Throwable th;
        t13 t13Var;
        qw2 qw2Var;
        byte[] bArrH;
        byte[] bArrH2;
        String str = null;
        if (this.a == null) {
            return null;
        }
        b();
        try {
            qw2Var = h;
        } catch (Throwable th2) {
            th = th2;
            t13Var = null;
        }
        if (qw2Var == null) {
            return null;
        }
        List listB = qw2Var.b("_id=1", t13.class);
        if (listB == null || listB.size() <= 0) {
            t13Var = null;
        } else {
            t13Var = (t13) listB.get(0);
            try {
                byte[] bArrG = cv2.g(t13Var.g());
                String str2 = (bArrG == null || bArrG.length <= 0 || (bArrH2 = r13.h(bArrG, this.b)) == null || bArrH2.length <= 0) ? null : new String(bArrH2, "UTF-8");
                byte[] bArrG2 = cv2.g(t13Var.e());
                if (bArrG2 != null && bArrG2.length > 0 && (bArrH = r13.h(bArrG2, this.b)) != null && bArrH.length > 0) {
                    str = new String(bArrH, "UTF-8");
                }
                t13Var.d(str);
                str = str2;
            } catch (Throwable th3) {
                th = th3;
                d23.h(th, "LastLocationManager", "readLastFix");
                return t13Var;
            }
        }
        if (!TextUtils.isEmpty(str)) {
            AMapLocation aMapLocation = new AMapLocation("");
            d23.f(aMapLocation, new JSONObject(str));
            if (l23.F(aMapLocation)) {
                t13Var.c(aMapLocation);
            }
        }
        return t13Var;
    }
}
