package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.alibaba.idst.nui.Constants;
import com.amap.api.col.p0002sl.mt;
import com.autonavi.amap.mapcore2d.Inner_3dMap_location;
import com.cofbro.hymvvmutils.base.RetrofitCreator;
import defpackage.os0;

/* loaded from: classes.dex */
public final class x23 {
    public Context a;
    public e33 b;
    public d33 c;
    public g33 e;
    public ConnectivityManager f;
    public i33 g;
    public os0 j;
    public a d = null;
    public boolean h = false;
    public StringBuilder i = new StringBuilder();
    public String k = null;
    public mt l = null;
    public long m = 0;
    public final String n = "\"status\":\"0\"";
    public final String o = "</body></html>";

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (context == null || intent == null) {
                return;
            }
            try {
                String action = intent.getAction();
                if (TextUtils.isEmpty(action)) {
                    return;
                }
                if (action.equals("android.net.wifi.SCAN_RESULTS")) {
                    if (x23.this.b != null) {
                        x23.this.b.h();
                    }
                } else {
                    if (!action.equals("android.net.wifi.WIFI_STATE_CHANGED") || x23.this.b == null) {
                        return;
                    }
                    x23.this.b.j();
                }
            } catch (Throwable th) {
                k33.b(th, "MapNetLocation", "onReceive");
            }
        }

        public /* synthetic */ a(x23 x23Var, byte b) {
            this();
        }
    }

    public x23(Context context) {
        this.a = null;
        this.b = null;
        this.c = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.j = null;
        try {
            Context applicationContext = context.getApplicationContext();
            this.a = applicationContext;
            o33.q(applicationContext);
            e(this.a);
            this.j = new os0();
            if (this.b == null) {
                e33 e33Var = new e33(this.a, (WifiManager) o33.g(this.a, "wifi"));
                this.b = e33Var;
                e33Var.b(this.h);
            }
            if (this.c == null) {
                this.c = new d33(this.a);
            }
            if (this.e == null) {
                this.e = g33.b(this.a);
            }
            if (this.f == null) {
                this.f = (ConnectivityManager) o33.g(this.a, "connectivity");
            }
            this.g = new i33();
            h();
        } catch (Throwable th) {
            k33.b(th, "MapNetLocation", "<init>");
        }
    }

    public static mt a(mt mtVar) {
        return s23.b().a(mtVar);
    }

    public final Inner_3dMap_location b() {
        if (this.i.length() > 0) {
            StringBuilder sb = this.i;
            sb.delete(0, sb.length());
        }
        if (f(this.m) && z23.b(this.l)) {
            return this.l;
        }
        this.m = o33.o();
        if (this.a == null) {
            this.i.append("context is null");
            Inner_3dMap_location inner_3dMap_location = new Inner_3dMap_location("");
            inner_3dMap_location.B(1);
            inner_3dMap_location.F(this.i.toString());
            return inner_3dMap_location;
        }
        try {
            this.c.H();
        } catch (Throwable th) {
            k33.b(th, "MapNetLocation", "getLocation getCgiListParam");
        }
        try {
            this.b.g(true);
        } catch (Throwable th2) {
            k33.b(th2, "MapNetLocation", "getLocation getScanResultsParam");
        }
        try {
            mt mtVarI = i();
            this.l = mtVarI;
            this.l = a(mtVarI);
        } catch (Throwable th3) {
            k33.b(th3, "MapNetLocation", "getLocation getScanResultsParam");
        }
        return this.l;
    }

    public final void d(os0 os0Var) {
        this.j = os0Var;
        if (os0Var == null) {
            this.j = new os0();
        }
        try {
            e33 e33Var = this.b;
            this.j.k();
            e33Var.i(this.j.l());
        } catch (Throwable unused) {
        }
        try {
            this.e.d(this.j.c(), this.j.f().equals(os0.b.HTTPS));
        } catch (Throwable unused2) {
        }
    }

    public final void e(Context context) {
        try {
            if (context.checkCallingOrSelfPermission(mv2.u("EYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX1NFQ1VSRV9TRVRUSU5HUw==")) == 0) {
                this.h = true;
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean f(long j) {
        if (o33.o() - j < 800) {
            if ((z23.b(this.l) ? o33.f() - this.l.getTime() : 0L) <= RetrofitCreator.Config.DEFAULT_TIMEOUT) {
                return true;
            }
        }
        return false;
    }

    public final void g() {
        a aVar;
        this.h = false;
        this.k = null;
        try {
            Context context = this.a;
            if (context != null && (aVar = this.d) != null) {
                context.unregisterReceiver(aVar);
            }
            d33 d33Var = this.c;
            if (d33Var != null) {
                d33Var.I();
            }
            e33 e33Var = this.b;
            if (e33Var != null) {
                e33Var.o();
            }
            this.d = null;
        } catch (Throwable unused) {
            this.d = null;
        }
    }

    public final void h() {
        try {
            byte b = 0;
            if (this.d == null) {
                this.d = new a(this, b);
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
            intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
            this.a.registerReceiver(this.d, intentFilter);
            this.b.g(false);
            this.c.H();
        } catch (Throwable th) {
            k33.b(th, "MapNetLocation", "initBroadcastListener");
        }
    }

    public final mt i() {
        byte[] bArr;
        String str;
        StringBuilder sb;
        String str2;
        mt mtVar = new mt("");
        e33 e33Var = this.b;
        if (e33Var != null && e33Var.n()) {
            mtVar.B(15);
            return mtVar;
        }
        try {
            if (this.g == null) {
                this.g = new i33();
            }
            this.g.c(this.a, this.j.g(), this.j.h(), this.c, this.b, this.f, this.k);
            y23 y23Var = new y23();
            try {
                try {
                    mx2 mx2VarA = this.e.a(this.e.c(this.a, this.g.d(), k33.a()));
                    if (mx2VarA != null) {
                        bArr = mx2VarA.a;
                        str = mx2VarA.c;
                    } else {
                        bArr = null;
                        str = "";
                    }
                    if (bArr == null || bArr.length == 0) {
                        mtVar.B(4);
                        this.i.append("please check the network");
                        if (!TextUtils.isEmpty(str)) {
                            this.i.append(" #csid:".concat(String.valueOf(str)));
                        }
                        mtVar.F(this.i.toString());
                        return mtVar;
                    }
                    String str3 = new String(bArr, "UTF-8");
                    if (str3.contains("\"status\":\"0\"")) {
                        return y23Var.a(str3, this.a, mx2VarA);
                    }
                    if (str3.contains("</body></html>")) {
                        mtVar.B(5);
                        e33 e33Var2 = this.b;
                        if (e33Var2 == null || !e33Var2.d(this.f)) {
                            sb = this.i;
                            str2 = "request may be intercepted";
                        } else {
                            sb = this.i;
                            str2 = "make sure you are logged in to the network";
                        }
                        sb.append(str2);
                        if (!TextUtils.isEmpty(str)) {
                            this.i.append(" #csid:".concat(String.valueOf(str)));
                        }
                        mtVar.F(this.i.toString());
                        return mtVar;
                    }
                    byte[] bArrA = f33.a(bArr);
                    if (bArrA == null) {
                        mtVar.B(5);
                        this.i.append("decrypt response data error");
                        if (!TextUtils.isEmpty(str)) {
                            this.i.append(" #csid:".concat(String.valueOf(str)));
                        }
                        mtVar.F(this.i.toString());
                        return mtVar;
                    }
                    mt mtVarB = y23Var.b(bArrA);
                    this.k = mtVarB.O();
                    if (mtVarB.k() != 0) {
                        if (!TextUtils.isEmpty(str)) {
                            mtVarB.F(mtVarB.n() + " #csid:" + str);
                        }
                        return mtVarB;
                    }
                    if (!z23.b(mtVarB)) {
                        String strQ = mtVarB.Q();
                        mtVarB.B(6);
                        StringBuilder sb2 = this.i;
                        StringBuilder sb3 = new StringBuilder("location faile retype:");
                        sb3.append(mtVarB.U());
                        sb3.append(" rdesc:");
                        if (strQ == null) {
                            strQ = "null";
                        }
                        sb3.append(strQ);
                        sb2.append(sb3.toString());
                        if (!TextUtils.isEmpty(str)) {
                            this.i.append(" #csid:".concat(String.valueOf(str)));
                        }
                        mtVarB.F(this.i.toString());
                        return mtVarB;
                    }
                    mtVarB.W();
                    if (mtVarB.k() == 0 && mtVarB.o() == 0) {
                        if ("-5".equals(mtVarB.U()) || Constants.ModeFullCloud.equals(mtVarB.U()) || Constants.ModeFullLocal.equals(mtVarB.U()) || "14".equals(mtVarB.U()) || "24".equals(mtVarB.U()) || "-1".equals(mtVarB.U())) {
                            mtVarB.G(5);
                        } else {
                            mtVarB.G(6);
                        }
                        this.i.append(mtVarB.U());
                        if (!TextUtils.isEmpty(str)) {
                            this.i.append(" #csid:".concat(String.valueOf(str)));
                        }
                        mtVarB.F(this.i.toString());
                    }
                    return mtVarB;
                } catch (Throwable th) {
                    k33.b(th, "MapNetLocation", "getApsLoc req");
                    mtVar.B(4);
                    this.i.append("please check the network");
                    mtVar.F(this.i.toString());
                    return mtVar;
                }
            } catch (Throwable th2) {
                k33.b(th2, "MapNetLocation", "getApsLoc buildV4Dot2");
                mtVar.B(3);
                this.i.append("buildV4Dot2 error " + th2.getMessage());
                mtVar.F(this.i.toString());
                return mtVar;
            }
        } catch (Throwable th3) {
            k33.b(th3, "MapNetLocation", "getApsLoc");
            this.i.append("get parames error:" + th3.getMessage());
            mtVar.B(3);
            mtVar.F(this.i.toString());
            return mtVar;
        }
    }
}
