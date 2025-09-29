package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.provider.Settings;
import android.text.TextUtils;
import com.alibaba.idst.nui.Constants;
import com.amap.api.col.p0002sl.kz;
import com.amap.api.col.p0002sl.lf;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.cofbro.hymvvmutils.base.RetrofitCreator;
import java.util.ArrayList;
import java.util.Locale;

/* loaded from: classes.dex */
public final class o03 {
    public static String[] P = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
    public static String Q = "android.permission.ACCESS_BACKGROUND_LOCATION";
    public static volatile boolean R = false;
    public Handler I;
    public o13 J;
    public boolean K;
    public String N;
    public p03 O;
    public Context a = null;
    public ConnectivityManager b = null;
    public q13 c = null;
    public m13 d = null;
    public s13 e = null;
    public z13 f = null;
    public ArrayList g = new ArrayList();
    public b h = null;
    public AMapLocationClientOption i = new AMapLocationClientOption();
    public lf j = null;
    public long k = 0;
    public int l = 0;
    public a23 m = null;
    public boolean n = false;
    public String o = null;
    public x13 p = null;
    public StringBuilder q = new StringBuilder();
    public boolean r = true;
    public boolean s = true;
    public AMapLocationClientOption.e t = AMapLocationClientOption.e.DEFAULT;
    public boolean u = true;
    public boolean v = false;
    public WifiInfo w = null;
    public boolean x = true;
    public String y = null;
    public StringBuilder z = null;
    public boolean A = false;
    public boolean B = false;
    public int C = 12;
    public boolean D = true;
    public u03 E = null;
    public boolean F = false;
    public s03 G = null;
    public String H = null;
    public IntentFilter L = null;
    public LocationManager M = null;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AMapLocationClientOption.e.values().length];
            a = iArr;
            try {
                iArr[AMapLocationClientOption.e.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[AMapLocationClientOption.e.ZH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[AMapLocationClientOption.e.EN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            q13 q13Var;
            q13 q13Var2;
            if (context == null || intent == null) {
                return;
            }
            try {
                String action = intent.getAction();
                if (TextUtils.isEmpty(action)) {
                    return;
                }
                if (!action.equals("android.net.wifi.SCAN_RESULTS")) {
                    if (!action.equals("android.net.wifi.WIFI_STATE_CHANGED") || (q13Var = o03.this.c) == null) {
                        return;
                    }
                    q13Var.u();
                    return;
                }
                q13 q13Var3 = o03.this.c;
                if (q13Var3 != null) {
                    q13Var3.t();
                }
                try {
                    if (intent.getExtras() == null || !intent.getExtras().getBoolean("resultsUpdated", true) || (q13Var2 = o03.this.c) == null) {
                        return;
                    }
                    q13Var2.s();
                } catch (Throwable unused) {
                }
            } catch (Throwable th) {
                d23.h(th, "Aps", "onReceive");
            }
        }
    }

    public o03(boolean z) {
        this.K = z;
    }

    public static lf b(int i, String str) {
        lf lfVar = new lf("");
        lfVar.l0(i);
        lfVar.q0(str);
        if (i == 15) {
            j23.p(null, 2151);
        }
        return lfVar;
    }

    public static void w(lf lfVar) {
        if (lfVar.E() == 0 && lfVar.I() == 0) {
            if ("-5".equals(lfVar.O0()) || Constants.ModeFullCloud.equals(lfVar.O0()) || Constants.ModeFullLocal.equals(lfVar.O0()) || "14".equals(lfVar.O0()) || "24".equals(lfVar.O0()) || "-1".equals(lfVar.O0())) {
                lfVar.s0(5);
            } else {
                lfVar.s0(6);
            }
        }
    }

    public final void A() {
        p03 p03Var = this.O;
        if (p03Var != null) {
            p03Var.s();
        }
    }

    public final void B() {
        try {
            if (this.a == null) {
                return;
            }
            if (this.O == null) {
                this.O = new p03(this.a);
            }
            this.O.h(this.d, this.c, this.I);
        } catch (Throwable th) {
            mw2.o(th, "as", "stc");
        }
    }

    public final void C() {
        p03 p03Var = this.O;
        if (p03Var != null) {
            p03Var.e();
        }
    }

    public final void D() {
        if (this.p != null) {
            try {
                if (this.i == null) {
                    this.i = new AMapLocationClientOption();
                }
                this.p.e(this.i.k(), this.i.o().equals(AMapLocationClientOption.c.HTTPS), E());
            } catch (Throwable unused) {
            }
        }
    }

    public final int E() {
        int i;
        if (this.i.i() == null || (i = a.a[this.i.i().ordinal()]) == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
    }

    public final void F() {
        boolean zV;
        boolean z;
        boolean zW;
        AMapLocationClientOption.e eVarI = AMapLocationClientOption.e.DEFAULT;
        boolean zT = true;
        try {
            eVarI = this.i.i();
            zV = this.i.v();
            try {
                zW = this.i.w();
                try {
                    zT = this.i.t();
                    this.v = this.i.y();
                    this.F = this.i.B();
                    if (zW != this.s || zV != this.r || zT != this.u || eVarI != this.t) {
                        M();
                    }
                } catch (Throwable unused) {
                    z = zT;
                    zT = zW;
                    boolean z2 = z;
                    zW = zT;
                    zT = z2;
                    this.s = zW;
                    this.r = zV;
                    this.u = zT;
                    this.t = eVarI;
                }
            } catch (Throwable unused2) {
                z = true;
            }
        } catch (Throwable unused3) {
            zV = true;
            z = true;
        }
        this.s = zW;
        this.r = zV;
        this.u = zT;
        this.t = eVarI;
    }

    public final void G() {
        try {
            if (this.h == null) {
                this.h = new b();
            }
            if (this.L == null) {
                IntentFilter intentFilter = new IntentFilter();
                this.L = intentFilter;
                intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
                this.L.addAction("android.net.wifi.SCAN_RESULTS");
            }
            this.a.registerReceiver(this.h, this.L);
        } catch (Throwable th) {
            d23.h(th, "Aps", "initBroadcastListener");
        }
    }

    public final byte[] H() {
        if (this.m == null) {
            this.m = new a23();
        }
        if (this.i == null) {
            this.i = new AMapLocationClientOption();
        }
        this.m.b(this.a, this.i.v(), this.i.w(), this.d, this.c, this.b, this.H, this.J);
        return this.m.e();
    }

    public final boolean I() {
        return this.k == 0 || l23.A() - this.k > 20000;
    }

    public final void J() {
        q13 q13Var = this.c;
        if (q13Var == null) {
            return;
        }
        q13Var.e(this.n);
    }

    public final boolean K() {
        ArrayList arrayListP = this.c.p();
        this.g = arrayListP;
        return arrayListP == null || arrayListP.size() <= 0;
    }

    public final void L() {
        if (this.y != null) {
            this.y = null;
        }
        StringBuilder sb = this.z;
        if (sb != null) {
            sb.delete(0, sb.length());
        }
    }

    public final void M() {
        try {
            s13 s13Var = this.e;
            if (s13Var != null) {
                s13Var.f();
            }
            y(null);
            this.D = false;
            s03 s03Var = this.G;
            if (s03Var != null) {
                s03Var.c();
            }
        } catch (Throwable th) {
            d23.h(th, "Aps", "cleanCache");
        }
    }

    public final lf a(double d, double d2) {
        try {
            String strB = this.p.b(this.a, d, d2);
            if (!strB.contains("\"status\":\"1\"")) {
                return null;
            }
            lf lfVarB = this.f.b(strB);
            lfVarB.setLatitude(d);
            lfVarB.setLongitude(d2);
            return lfVarB;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final lf c(kz kzVar) {
        u03 u03Var;
        x();
        kzVar.o("conitue");
        if (this.a == null) {
            kzVar.q("#0101");
            this.q.append("context is null#0101");
            return b(1, this.q.toString());
        }
        int i = this.l + 1;
        this.l = i;
        if (i == 1) {
            J();
        }
        if (o(this.k) && l23.p(this.j)) {
            if (this.u && b23.f(this.j.getTime())) {
                this.j.s0(2);
            }
            return this.j;
        }
        u03 u03Var2 = this.E;
        if (u03Var2 != null) {
            if (this.F) {
                u03Var2.a();
            } else {
                u03Var2.c();
            }
        }
        try {
            this.c.k(this.i.y() || !this.i.x());
            this.g = this.c.p();
        } catch (Throwable th) {
            d23.h(th, "Aps", "getLocation getScanResultsParam");
        }
        try {
            this.d.o(false, K());
        } catch (Throwable th2) {
            d23.h(th2, "Aps", "getLocation getCgiListParam");
        }
        String strU = u(kzVar);
        this.y = strU;
        if (TextUtils.isEmpty(strU)) {
            return b(this.C, this.q.toString());
        }
        this.z = h(this.z);
        if (this.c.y()) {
            lf lfVarB = b(15, "networkLocation has been mocked!#1502");
            kzVar.q("#1502");
            lfVarB.setMock(true);
            lfVarB.A0(4);
            return lfVarB;
        }
        lf lfVarC = this.e.c(this.d, I(), this.j, this.c, this.z, this.y, this.a, false);
        if (l23.p(lfVarC)) {
            lfVarC.A0(2);
            y(lfVarC);
        } else {
            lfVarC = p(true, kzVar);
            if (l23.p(lfVarC)) {
                lfVarC.R0("new");
                this.e.j(this.z.toString());
                this.e.n(this.d.z());
                y(lfVarC);
            } else {
                lf lfVarC2 = this.e.c(this.d, false, this.j, this.c, this.z, this.y, this.a, true);
                if (l23.p(lfVarC2)) {
                    kzVar.q("#0001");
                    lfVarC2.A0(2);
                    y(lfVarC2);
                    lfVarC = lfVarC2;
                }
            }
        }
        try {
            if (this.c != null && lfVarC != null) {
                long j = q13.j();
                if (j <= 15) {
                    lfVarC.A0(1);
                } else if (j <= 120) {
                    lfVarC.A0(2);
                } else if (j <= 600) {
                    lfVarC.A0(3);
                } else {
                    lfVarC.A0(4);
                }
            }
        } catch (Throwable unused) {
        }
        this.e.l(this.y, this.z, lfVarC, this.a, true);
        l23.p(lfVarC);
        StringBuilder sb = this.z;
        sb.delete(0, sb.length());
        if (lfVarC != null) {
            if (!this.F || (u03Var = this.E) == null) {
                lfVarC.setAltitude(0.0d);
                lfVarC.setBearing(0.0f);
                lfVarC.setSpeed(0.0f);
            } else {
                lfVarC.setAltitude(u03Var.e());
                lfVarC.setBearing(this.E.g());
                lfVarC.setSpeed((float) this.E.h());
            }
        }
        y(lfVarC);
        return this.j;
    }

    public final lf d(lf lfVar) {
        this.G.d(this.u);
        return this.G.a(lfVar);
    }

    public final lf e(lf lfVar, mx2 mx2Var, kz kzVar) {
        if (mx2Var != null) {
            try {
                byte[] bArr = mx2Var.a;
                if (bArr != null && bArr.length != 0) {
                    z13 z13Var = new z13();
                    String str = new String(mx2Var.a, "UTF-8");
                    if (str.contains("\"status\":\"0\"")) {
                        lf lfVarC = z13Var.c(str, this.a, mx2Var, kzVar);
                        lfVarC.X0(this.z.toString());
                        return lfVarC;
                    }
                    if (!str.contains("</body></html>")) {
                        return null;
                    }
                    lfVar.l0(5);
                    q13 q13Var = this.c;
                    if (q13Var == null || !q13Var.h(this.b)) {
                        kzVar.q("#0502");
                        this.q.append("请求可能被劫持了#0502");
                        j23.p(null, 2052);
                    } else {
                        kzVar.q("#0501");
                        this.q.append("您连接的是一个需要登录的网络，请确认已经登入网络#0501");
                        j23.p(null, 2051);
                    }
                    lfVar.q0(this.q.toString());
                    return lfVar;
                }
            } catch (Throwable th) {
                lfVar.l0(4);
                d23.h(th, "Aps", "checkResponseEntity");
                kzVar.q("#0403");
                this.q.append("check response exception ex is" + th.getMessage() + "#0403");
                lfVar.q0(this.q.toString());
                return lfVar;
            }
        }
        lfVar.l0(4);
        this.q.append("网络异常,请求异常#0403");
        kzVar.q("#0403");
        lfVar.X0(this.z.toString());
        lfVar.q0(this.q.toString());
        if (mx2Var != null) {
            j23.p(mx2Var.d, 2041);
        }
        return lfVar;
    }

    public final lf f(boolean z) {
        if (this.c.y()) {
            return b(15, "networkLocation has been mocked!#1502");
        }
        if (TextUtils.isEmpty(this.y)) {
            return b(this.C, this.q.toString());
        }
        lf lfVarA = this.e.a(this.a, this.y, this.z, true, z);
        if (l23.p(lfVarA)) {
            y(lfVarA);
        }
        return lfVarA;
    }

    public final lf g(boolean z, kz kzVar) {
        if (z) {
            kzVar.o("statics");
        } else {
            kzVar.o("first");
        }
        if (this.a == null) {
            kzVar.q("#0101");
            this.q.append("context is null#0101");
            j23.p(null, 2011);
            return b(1, this.q.toString());
        }
        if (this.c.y()) {
            kzVar.q("#1502");
            return b(15, "networkLocation has been mocked!#1502");
        }
        q();
        if (TextUtils.isEmpty(this.y)) {
            return b(this.C, this.q.toString());
        }
        lf lfVarP = p(z, kzVar);
        if (l23.p(lfVarP) && !R) {
            this.e.j(this.z.toString());
            this.e.n(this.d.z());
            y(lfVarP);
        }
        R = true;
        return lfVarP;
    }

    public final StringBuilder h(StringBuilder sb) {
        if (sb == null) {
            sb = new StringBuilder(700);
        } else {
            sb.delete(0, sb.length());
        }
        sb.append(this.d.H());
        sb.append(this.c.z());
        return sb;
    }

    public final void i() {
        m13 m13Var = this.d;
        if (m13Var != null) {
            m13Var.r();
        }
    }

    public final void j(Context context) {
        try {
            if (this.a != null) {
                return;
            }
            this.G = new s03();
            Context applicationContext = context.getApplicationContext();
            this.a = applicationContext;
            l23.C(applicationContext);
            if (this.c == null) {
                this.c = new q13(this.a, (WifiManager) l23.g(this.a, "wifi"), this.I);
            }
            if (this.d == null) {
                this.d = new m13(this.a, this.I);
            }
            this.J = new o13(context, this.I);
            if (this.e == null) {
                this.e = new s13();
            }
            if (this.f == null) {
                this.f = new z13();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            d23.h(th, "Aps", "initBase");
        }
    }

    public final void k(Handler handler) {
        this.I = handler;
    }

    public final void l(lf lfVar, int i) {
        if (lfVar != null && lfVar.E() == 0) {
            n13 n13Var = new n13();
            n13Var.d = lfVar.getTime();
            n13Var.e = (int) lfVar.getAccuracy();
            n13Var.b = lfVar.getLatitude();
            n13Var.c = lfVar.getLongitude();
            n13Var.a = i;
            n13Var.g = Integer.parseInt(lfVar.O0());
            n13Var.h = lfVar.d1();
            this.J.g(n13Var);
        }
    }

    public final void m(AMapLocation aMapLocation) {
        if (aMapLocation.E() != 0) {
            return;
        }
        n13 n13Var = new n13();
        n13Var.a = aMapLocation.I();
        n13Var.d = aMapLocation.getTime();
        n13Var.e = (int) aMapLocation.getAccuracy();
        n13Var.b = aMapLocation.getLatitude();
        n13Var.c = aMapLocation.getLongitude();
        if (aMapLocation.I() == 1) {
            this.J.c(n13Var);
        }
    }

    public final void n(AMapLocationClientOption aMapLocationClientOption) {
        this.i = aMapLocationClientOption;
        if (aMapLocationClientOption == null) {
            this.i = new AMapLocationClientOption();
        }
        q13 q13Var = this.c;
        if (q13Var != null) {
            this.i.C();
            q13Var.f(this.i.D(), this.i.u(), AMapLocationClientOption.z(), aMapLocationClientOption.p());
        }
        D();
        s13 s13Var = this.e;
        if (s13Var != null) {
            s13Var.i(this.i);
        }
        z13 z13Var = this.f;
        if (z13Var != null) {
            z13Var.f(this.i);
        }
        F();
    }

    public final boolean o(long j) {
        if (!this.D) {
            this.D = true;
            return false;
        }
        if (l23.A() - j < 800) {
            return (l23.p(this.j) ? l23.f() - this.j.getTime() : 0L) <= RetrofitCreator.Config.DEFAULT_TIMEOUT;
        }
        return false;
    }

    public final lf p(boolean z, kz kzVar) {
        String str;
        try {
            if (TextUtils.isEmpty(this.N)) {
                this.N = mv2.q(bv2.o(this.a) + "," + bv2.E(this.a));
            }
            StringBuilder sb = this.q;
            sb.append("#id:");
            sb.append(this.N);
        } catch (Throwable unused) {
        }
        lf lfVar = new lf("");
        try {
            byte[] bArrH = H();
            long jA = l23.A();
            this.k = jA;
            kzVar.c(jA);
            try {
                d23.n(this.a);
                y13 y13VarD = this.p.d(this.a, bArrH, d23.d(), d23.j(), z);
                y13VarD.t();
                String strM = y13VarD.m();
                zu2.f(this.a);
                boolean z2 = !TextUtils.isEmpty(strM) && strM.contains("dualstack");
                int i = v13.k;
                if (zu2.t() && zu2.K() && z2) {
                    i = v13.l;
                }
                String strC = zu2.F() ? null : v13.e(this.a).c(y13VarD, i);
                kzVar.d(i == v13.l ? "v6" : "v4");
                mx2 mx2VarA = this.p.a(y13VarD);
                long jA2 = l23.A();
                if (!TextUtils.isEmpty(strC)) {
                    if (mx2VarA.f) {
                        v13.e(this.a).g(false, i);
                        v13.e(this.a).f(i);
                    } else {
                        v13.e(this.a).g(true, i);
                    }
                }
                if (mx2VarA == null || TextUtils.isEmpty(strC)) {
                    kzVar.m("SUCCESS");
                } else if (mx2VarA.f) {
                    kzVar.g(strC);
                    kzVar.j("FAIL");
                    kzVar.m("SUCCESS");
                } else {
                    kzVar.g(strC);
                    kzVar.j("SUCCESS");
                }
                p03 p03Var = this.O;
                if (p03Var != null) {
                    p03Var.s();
                }
                kzVar.f(jA2);
                if (mx2VarA != null) {
                    if (!TextUtils.isEmpty(mx2VarA.c)) {
                        this.q.append("#csid:" + mx2VarA.c);
                    }
                    str = mx2VarA.d;
                    lfVar.X0(this.z.toString());
                } else {
                    str = "";
                }
                lf lfVarE = e(lfVar, mx2VarA, kzVar);
                if (lfVarE != null) {
                    return lfVarE;
                }
                byte[] bArrG = r13.g(mx2VarA.a);
                if (bArrG == null) {
                    lfVar.l0(5);
                    kzVar.q("#0503");
                    this.q.append("解密数据失败#0503");
                    lfVar.q0(this.q.toString());
                    j23.p(str, 2053);
                    return lfVar;
                }
                lf lfVarA = this.f.a(lfVar, bArrG, kzVar);
                if (l23.p(lfVarA)) {
                    w(lfVarA);
                    lfVarA.u0(this.s);
                    lfVarA.I0(this.r);
                    lfVarA.T0(String.valueOf(this.t));
                    lfVarA.R0("new");
                    lfVarA.q0(this.q.toString());
                    this.H = lfVarA.E0();
                    return lfVarA;
                }
                String strJ0 = lfVarA.J0();
                this.o = strJ0;
                if (TextUtils.isEmpty(strJ0)) {
                    j23.p(str, 2061);
                } else {
                    j23.p(str, 2062);
                }
                lfVarA.l0(6);
                kzVar.q("#0601");
                StringBuilder sb2 = this.q;
                StringBuilder sb3 = new StringBuilder("location faile retype:");
                sb3.append(lfVarA.O0());
                sb3.append(" rdesc:");
                sb3.append(TextUtils.isEmpty(this.o) ? "" : this.o);
                sb3.append("#0601");
                sb2.append(sb3.toString());
                lfVarA.X0(this.z.toString());
                lfVarA.q0(this.q.toString());
                return lfVarA;
            } catch (Throwable th) {
                l23.A();
                kzVar.m("FAIL");
                v13.e(this.a).g(false, v13.k);
                d23.h(th, "Aps", "getApsLoc req");
                j23.s("/mobile/binary", th);
                if (!l23.P(this.a)) {
                    kzVar.q("#0401");
                    this.q.append("网络异常，未连接到网络，请连接网络#0401");
                } else if (th instanceof xu2) {
                    xu2 xu2Var = th;
                    if (xu2Var.a().contains("网络异常状态码")) {
                        kzVar.q("#0404");
                        StringBuilder sb4 = this.q;
                        sb4.append("网络异常，状态码错误#0404");
                        sb4.append(xu2Var.h());
                    } else if (xu2Var.h() == 23 || Math.abs((l23.A() - this.k) - this.i.k()) < 500) {
                        kzVar.q("#0402");
                        this.q.append("网络异常，连接超时#0402");
                    } else {
                        kzVar.q("#0403," + th.getMessage());
                        this.q.append("网络异常,请求异常#0403");
                    }
                } else {
                    kzVar.q("#0403," + th.getMessage());
                    this.q.append("网络异常,请求异常#0403");
                }
                lf lfVarB = b(4, this.q.toString());
                lfVarB.X0(this.z.toString());
                return lfVarB;
            }
        } catch (Throwable th2) {
            kzVar.q("#0301");
            this.q.append("get parames error:" + th2.getMessage() + "#0301");
            j23.p(null, 2031);
            lf lfVarB2 = b(3, this.q.toString());
            lfVarB2.X0(this.z.toString());
            return lfVarB2;
        }
    }

    public final void q() {
        this.p = x13.c(this.a);
        D();
        if (this.b == null) {
            this.b = (ConnectivityManager) l23.g(this.a, "connectivity");
        }
        if (this.m == null) {
            this.m = new a23();
        }
    }

    public final void r(Context context) {
        try {
            if (context.checkCallingOrSelfPermission(mv2.u("EYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX1NFQ1VSRV9TRVRUSU5HUw==")) == 0) {
                this.n = true;
            }
        } catch (Throwable unused) {
        }
    }

    public final void s(kz kzVar) {
        try {
        } catch (Throwable th) {
            d23.h(th, "Aps", "initFirstLocateParam");
        }
        if (this.A) {
            return;
        }
        L();
        if (this.v) {
            G();
        }
        this.c.k(this.v);
        this.g = this.c.p();
        this.d.o(true, K());
        String strU = u(kzVar);
        this.y = strU;
        if (!TextUtils.isEmpty(strU)) {
            this.z = h(this.z);
        }
        this.A = true;
    }

    public final void t(lf lfVar) {
        if (l23.p(lfVar)) {
            this.e.l(this.y, this.z, lfVar, this.a, true);
        }
    }

    public final String u(kz kzVar) {
        int iC = this.d.C();
        w03 w03VarZ = this.d.z();
        w03 w03VarA = this.d.A();
        ArrayList arrayList = this.g;
        boolean z = arrayList == null || arrayList.isEmpty();
        String string = "";
        if (w03VarZ == null && w03VarA == null && z) {
            if (this.b == null) {
                this.b = (ConnectivityManager) l23.g(this.a, "connectivity");
            }
            if (l23.J() >= 31) {
                if (l23.m(this.a) && !this.c.w()) {
                    this.C = 18;
                    this.q.append("飞行模式下关闭了WIFI开关，请关闭飞行模式或者打开WIFI开关#1802");
                    j23.p(null, 2132);
                    kzVar.q("#1802");
                    return "";
                }
            } else if (l23.m(this.a) && !this.c.v()) {
                this.C = 18;
                this.q.append("飞行模式下关闭了WIFI开关，请关闭飞行模式或者打开WIFI开关#1801");
                j23.p(null, 2132);
                kzVar.q("#1801");
                return "";
            }
            if (l23.J() >= 28) {
                if (this.M == null) {
                    this.M = (LocationManager) this.a.getApplicationContext().getSystemService("location");
                }
                if (!((Boolean) h23.c(this.M, "isLocationEnabled", new Object[0])).booleanValue()) {
                    this.C = 12;
                    this.q.append("定位服务没有开启，请在设置中打开定位服务开关#1206");
                    kzVar.q("#1206");
                    j23.p(null, 2121);
                    return "";
                }
            }
            if (!l23.T(this.a)) {
                this.C = 12;
                this.q.append("定位权限被禁用,请授予应用定位权限#1201");
                kzVar.q("#1201");
                j23.p(null, 2121);
                return "";
            }
            if (l23.J() >= 24 && l23.J() < 28 && Settings.Secure.getInt(this.a.getContentResolver(), "location_mode", 0) == 0) {
                this.C = 12;
                kzVar.q("#1206");
                this.q.append("定位服务没有开启，请在设置中打开定位服务开关#1206");
                j23.p(null, 2121);
                return "";
            }
            String strF = this.d.F();
            String strN = this.c.n();
            if (this.c.h(this.b) && strN != null) {
                this.C = 12;
                kzVar.q("#1202");
                this.q.append("获取基站与获取WIFI的权限都被禁用，请在安全软件中打开应用的定位权限#1202");
                j23.p(null, 2121);
                return "";
            }
            if (strF != null) {
                this.C = 12;
                if (this.c.v()) {
                    kzVar.q("#1205");
                    this.q.append("获取的WIFI列表为空，并且获取基站权限被禁用，请在安全软件中打开应用的定位权限#1205");
                } else {
                    kzVar.q("#1204");
                    this.q.append("WIFI开关关闭，并且获取基站权限被禁用，请在安全软件中打开应用的定位权限或者打开WIFI开关#1204");
                }
                j23.p(null, 2121);
                return "";
            }
            if (!this.c.v() && !this.d.I()) {
                this.C = 19;
                kzVar.q("#1901");
                this.q.append("没有检查到SIM卡，并且WIFI开关关闭，请打开WIFI开关或者插入SIM卡#1901");
                j23.p(null, 2133);
                return "";
            }
            if (this.c.v()) {
                kzVar.q("#1302");
                if (this.c.l() != null) {
                    this.q.append("获取到的基站和WIFI信息均为空，请检查是否授予APP定位权限");
                    if (!l23.V(this.a)) {
                        this.q.append("或后台运行没有后台定位权限");
                    }
                    this.q.append("#1302");
                } else {
                    this.q.append("获取到的基站和WIFI信息均为空，请移动到有WIFI的区域，若确定当前区域有WIFI，请检查是否授予APP定位权限");
                    if (!l23.V(this.a)) {
                        this.q.append("或后台运行没有后台定位权限");
                    }
                    this.q.append("#1302");
                }
            } else {
                kzVar.q("#1301");
                this.q.append("获取到的基站为空，并且关闭了WIFI开关，请您打开WIFI开关再发起定位#1301");
            }
            this.C = 13;
            j23.p(null, 2131);
            return "";
        }
        WifiInfo wifiInfoX = this.c.x();
        this.w = wifiInfoX;
        this.x = q13.i(wifiInfoX);
        String str = "cgiwifi";
        if (iC == 0) {
            boolean z2 = !this.g.isEmpty() || this.x;
            boolean z3 = w03VarA != null;
            if (!z3) {
                if (this.x && this.g.isEmpty()) {
                    this.C = 2;
                    kzVar.q("#0201");
                    this.q.append("当前基站为伪基站，并且WIFI权限被禁用，请在安全软件中打开应用的定位权限#0201");
                    j23.p(null, 2021);
                    return "";
                }
                if (this.g.size() == 1) {
                    this.C = 2;
                    if (!this.x) {
                        kzVar.q("#0202");
                        this.q.append("当前基站为伪基站，并且搜到的WIFI数量不足，请移动到WIFI比较丰富的区域#0202");
                        j23.p(null, 2022);
                        return "";
                    }
                    if (((c03) this.g.get(0)).h) {
                        kzVar.q("#0202");
                        this.q.append("当前基站为伪基站，并且搜到的WIFI数量不足，请移动到WIFI比较丰富的区域#0202");
                        j23.p(null, 2021);
                        return "";
                    }
                }
            }
            String str2 = String.format(Locale.US, "#%s#", "network");
            if (z3) {
                StringBuilder sb = new StringBuilder();
                sb.append(w03VarA.b());
                if (this.g.isEmpty() && !this.x) {
                    str = "cgi";
                }
                sb.append("network");
                sb.append("#");
                sb.append(str);
                string = sb.toString();
            } else if (z2) {
                string = str2 + "wifi";
            } else {
                this.C = 2;
                if (this.c.v()) {
                    kzVar.q("#0204");
                    this.q.append("当前基站为伪基站,并且没有搜索到WIFI，请移动到WIFI比较丰富的区域#0204");
                } else {
                    kzVar.q("#0203");
                    this.q.append("当前基站为伪基站,并且关闭了WIFI开关，请在设置中打开WIFI开关#0203");
                }
                j23.p(null, 2022);
            }
        } else if (iC != 1) {
            if (iC != 2) {
                this.C = 11;
                j23.p(null, 2111);
                kzVar.q("#1101");
                this.q.append("get cgi failure#1101");
            } else if (w03VarZ != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(w03VarZ.a);
                sb2.append("#");
                sb2.append(w03VarZ.b);
                sb2.append("#");
                sb2.append(w03VarZ.h);
                sb2.append("#");
                sb2.append(w03VarZ.i);
                sb2.append("#");
                sb2.append(w03VarZ.j);
                sb2.append("#");
                sb2.append("network");
                sb2.append("#");
                if (this.g.isEmpty() && !this.x) {
                    str = "cgi";
                }
                sb2.append(str);
                string = sb2.toString();
            }
        } else if (w03VarZ != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(w03VarZ.a);
            sb3.append("#");
            sb3.append(w03VarZ.b);
            sb3.append("#");
            sb3.append(w03VarZ.c);
            sb3.append("#");
            sb3.append(w03VarZ.d);
            sb3.append("#");
            sb3.append("network");
            sb3.append("#");
            if (this.g.isEmpty() && !this.x) {
                str = "cgi";
            }
            sb3.append(str);
            string = sb3.toString();
        }
        if (TextUtils.isEmpty(string)) {
            return string;
        }
        if (!string.startsWith("#")) {
            string = "#" + string;
        }
        return l23.S() + string;
    }

    public final void v() {
        if (this.E == null) {
            this.E = new u03(this.a);
        }
        G();
        this.c.k(false);
        this.g = this.c.p();
        this.d.o(false, K());
        this.e.g(this.a);
        r(this.a);
        this.B = true;
    }

    public final void x() {
        if (this.q.length() > 0) {
            StringBuilder sb = this.q;
            sb.delete(0, sb.length());
        }
    }

    public final void y(lf lfVar) {
        if (lfVar != null) {
            this.j = lfVar;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void z() {
        /*
            r4 = this;
            r0 = 0
            r4.H = r0
            r1 = 0
            r4.A = r1
            r4.B = r1
            s13 r1 = r4.e
            if (r1 == 0) goto L11
            android.content.Context r2 = r4.a
            r1.t(r2)
        L11:
            s03 r1 = r4.G
            if (r1 == 0) goto L18
            r1.c()
        L18:
            z13 r1 = r4.f
            if (r1 == 0) goto L1e
            r4.f = r0
        L1e:
            o13 r1 = r4.J
            if (r1 == 0) goto L27
            boolean r2 = r4.K
            r1.d(r2)
        L27:
            android.content.Context r1 = r4.a     // Catch: java.lang.Throwable -> L33
            if (r1 == 0) goto L35
            o03$b r2 = r4.h     // Catch: java.lang.Throwable -> L33
            if (r2 == 0) goto L35
            r1.unregisterReceiver(r2)     // Catch: java.lang.Throwable -> L33
            goto L35
        L33:
            r1 = move-exception
            goto L38
        L35:
            r4.h = r0
            goto L40
        L38:
            java.lang.String r2 = "Aps"
            java.lang.String r3 = "destroy"
            defpackage.d23.h(r1, r2, r3)     // Catch: java.lang.Throwable -> L69
            goto L35
        L40:
            m13 r1 = r4.d
            if (r1 == 0) goto L49
            boolean r2 = r4.K
            r1.n(r2)
        L49:
            q13 r1 = r4.c
            if (r1 == 0) goto L52
            boolean r2 = r4.K
            r1.m(r2)
        L52:
            java.util.ArrayList r1 = r4.g
            if (r1 == 0) goto L59
            r1.clear()
        L59:
            u03 r1 = r4.E
            if (r1 == 0) goto L60
            r1.i()
        L60:
            r4.j = r0
            r4.a = r0
            r4.z = r0
            r4.M = r0
            return
        L69:
            r1 = move-exception
            r4.h = r0
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o03.z():void");
    }
}
