package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.text.TextUtils;
import cn.leancloud.websocket.OKWebSocketClient;
import com.amap.api.col.p0002sl.kz;
import com.amap.api.col.p0002sl.lf;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.hyphenate.chat.MessageEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class hu2 {
    public static boolean z = false;
    public Context l;
    public List s;
    public boolean a = false;
    public boolean b = false;
    public String c = null;
    public b d = null;
    public long e = 0;
    public long f = 0;
    public lf g = null;
    public AMapLocation h = null;
    public long i = 0;
    public int j = 0;
    public a k = null;
    public ky2 m = null;
    public o03 n = null;
    public HashMap o = new HashMap();
    public j23 p = null;
    public long q = 0;
    public long r = 0;
    public long t = 0;
    public String u = null;
    public boolean v = true;
    public String w = "";
    public AMapLocationClientOption x = null;
    public AMapLocationClientOption y = new AMapLocationClientOption();

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0114 A[Catch: all -> 0x0072, TryCatch #0 {all -> 0x0072, blocks: (B:22:0x0059, B:25:0x005f, B:57:0x011e, B:27:0x0064, B:30:0x0075, B:32:0x0079, B:34:0x0081, B:36:0x008d, B:37:0x0096, B:39:0x009e, B:41:0x00aa, B:42:0x00b2, B:44:0x00b6, B:46:0x00be, B:48:0x00ca, B:50:0x00df, B:51:0x00e5, B:52:0x00eb, B:53:0x00f1, B:54:0x00fe, B:55:0x0109, B:56:0x0114, B:21:0x0052), top: B:61:0x0052 }] */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void handleMessage(android.os.Message r9) {
            /*
                Method dump skipped, instructions count: 316
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: hu2.a.handleMessage(android.os.Message):void");
        }
    }

    public class b extends HandlerThread {
        public b(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread
        public final void onLooperPrepared() {
            try {
                try {
                    hu2.this.m = new ky2(hu2.this.l);
                } catch (Throwable th) {
                    d23.h(th, "APSManager$ActionThread", "init 2");
                }
                try {
                    b23.j(hu2.this.l);
                    b23.a(hu2.this.l);
                } catch (Throwable th2) {
                    d23.h(th2, "APSManager$ActionThread", "init 3");
                }
                hu2.this.n = new o03(false);
                super.onLooperPrepared();
            } catch (Throwable th3) {
                d23.h(th3, "APSManager$ActionThread", "onLooperPrepared");
            }
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                super.run();
            } catch (Throwable th) {
                d23.h(th, "APSManager$ActionThread", "run");
            }
        }
    }

    public hu2(Context context) {
        this.l = null;
        this.l = context;
    }

    public static void C() {
        z = false;
    }

    public static lf a(int i, String str) {
        try {
            lf lfVar = new lf("");
            lfVar.l0(i);
            lfVar.q0(str);
            return lfVar;
        } catch (Throwable th) {
            d23.h(th, "ApsServiceCore", "newInstanceAMapLoc");
            return null;
        }
    }

    public static void g(Messenger messenger, int i, Bundle bundle) {
        if (messenger != null) {
            try {
                Message messageObtain = Message.obtain();
                messageObtain.setData(bundle);
                messageObtain.what = i;
                messenger.send(messageObtain);
            } catch (Throwable th) {
                d23.h(th, "ApsServiceCore", "sendMessage");
            }
        }
    }

    public static /* synthetic */ lf t(String str) {
        return a(10, str);
    }

    public static AMapLocationClientOption u(Bundle bundle) {
        AMapLocationClientOption aMapLocationClientOptionC = null;
        try {
            aMapLocationClientOptionC = d23.c(bundle.getBundle("optBundle"));
            try {
                String string = bundle.getString("d");
                if (!TextUtils.isEmpty(string)) {
                    bv2.s(string);
                }
            } catch (Throwable th) {
                d23.h(th, "APSManager", "doLocation setUmidToken");
            }
        } catch (Throwable th2) {
            d23.h(th2, "APSManager", "parseBundle");
        }
        return aMapLocationClientOptionC;
    }

    public final void A() {
        try {
            HashMap map = this.o;
            if (map != null) {
                map.clear();
                this.o = null;
            }
            try {
                List list = this.s;
                if (list != null) {
                    list.clear();
                }
            } catch (Throwable th) {
                d23.h(th, "apm", "des1");
            }
            ky2 ky2Var = this.m;
            if (ky2Var != null) {
                ky2Var.e();
                this.m = null;
            }
            this.a = false;
            this.b = false;
            this.n.z();
            a aVar = this.k;
            if (aVar != null) {
                aVar.removeCallbacksAndMessages(null);
            }
            this.k = null;
            b bVar = this.d;
            if (bVar != null) {
                try {
                    h23.b(bVar, HandlerThread.class, "quitSafely", new Object[0]);
                } catch (Throwable unused) {
                    this.d.quit();
                }
            }
            this.d = null;
            if (this.p != null && this.q != 0 && this.r != 0) {
                long jA = l23.A() - this.q;
                j23.e(this.l, this.p.w(this.l), this.p.x(this.l), this.r, jA);
                this.p.y(this.l);
            }
            j23.c(this.l);
            mw2.k();
            if (z) {
                Process.killProcess(Process.myPid());
            }
        } catch (Throwable th2) {
            d23.h(th2, "apm", "tdest");
        }
    }

    public final void D() {
        if (l23.e0(this.l)) {
            f23.a();
            return;
        }
        try {
            o03 o03Var = this.n;
            if (o03Var == null || o03Var == null) {
                return;
            }
            o03Var.k(this.k);
            this.n.B();
        } catch (Throwable th) {
            d23.h(th, "ApsServiceCore", "startColl");
        }
    }

    public final void E() {
        try {
            b23.m(this.l);
        } catch (Throwable th) {
            d23.h(th, "ApsServiceCore", "doCallOtherSer");
        }
    }

    public final void c() {
        try {
            this.p = new j23();
            b bVar = new b("amapLocCoreThread");
            this.d = bVar;
            bVar.setPriority(5);
            this.d.start();
            this.k = new a(this.d.getLooper());
            this.s = new ArrayList();
        } catch (Throwable th) {
            d23.h(th, "ApsServiceCore", "onCreate");
        }
    }

    public final void d(Intent intent) {
        a aVar;
        if (!"true".equals(intent.getStringExtra("as")) || (aVar = this.k) == null) {
            return;
        }
        aVar.sendEmptyMessageDelayed(9, 100L);
    }

    public final void e(Bundle bundle) {
        try {
            if (this.a) {
                o03 o03Var = this.n;
                if (o03Var != null) {
                    o03Var.i();
                    return;
                }
                return;
            }
            d23.e(this.l);
            if (bundle != null) {
                this.y = d23.c(bundle.getBundle("optBundle"));
            }
            this.n.j(this.l);
            this.n.q();
            l(this.y);
            this.n.v();
            this.a = true;
            this.v = true;
            this.w = "";
            List list = this.s;
            if (list == null || list.size() <= 0) {
                return;
            }
            D();
        } catch (Throwable th) {
            this.v = false;
            th.printStackTrace();
            this.w = th.getMessage();
            d23.h(th, "ApsServiceCore", "init");
        }
    }

    public final void f(Messenger messenger) {
        this.o.remove(messenger);
    }

    public final void h(Messenger messenger, Bundle bundle) {
        if (bundle != null) {
            try {
                if (bundle.isEmpty() || this.b) {
                    return;
                }
                this.b = true;
                x(messenger);
            } catch (Throwable th) {
                d23.h(th, "ApsServiceCore", "doInitAuth");
            }
        }
    }

    public final void i(Messenger messenger, Bundle bundle, String str) {
        AMapLocationClientOption aMapLocationClientOptionU;
        float fD;
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    return;
                }
                double d = bundle.getDouble(MessageEncoder.ATTR_LATITUDE);
                double d2 = bundle.getDouble("lon");
                float f = bundle.getFloat("radius");
                long j = bundle.getLong("time");
                if ("FINE_LOC".equals(str)) {
                    AMapLocation aMapLocation = new AMapLocation("gps");
                    aMapLocation.setLatitude(d);
                    aMapLocation.s0(1);
                    aMapLocation.setLongitude(d2);
                    aMapLocation.setAccuracy(f);
                    aMapLocation.setTime(j);
                    this.n.m(aMapLocation);
                }
                if (b23.x() && (aMapLocationClientOptionU = u(bundle)) != null && aMapLocationClientOptionU.v()) {
                    l(aMapLocationClientOptionU);
                    AMapLocation aMapLocation2 = this.h;
                    if (aMapLocation2 != null) {
                        fD = l23.d(new double[]{d, d2, aMapLocation2.getLatitude(), this.h.getLongitude()});
                        if (fD < b23.y() * 3) {
                            k(messenger, str);
                        }
                    } else {
                        fD = -1.0f;
                    }
                    if (fD == -1.0f || (fD > b23.y() && l23.A() - this.t > b23.A() * OKWebSocketClient.CODE.NORMAL_CLOSE)) {
                        e(bundle);
                        this.h = this.n.a(d, d2);
                        this.t = l23.A();
                        AMapLocation aMapLocation3 = this.h;
                        if (aMapLocation3 == null || TextUtils.isEmpty(aMapLocation3.u())) {
                            return;
                        }
                        k(messenger, str);
                    }
                }
            } catch (Throwable th) {
                d23.h(th, "ApsServiceCore", "doLocationGeo");
            }
        }
    }

    public final void j(Messenger messenger, AMapLocation aMapLocation, String str, kz kzVar) {
        Bundle bundle = new Bundle();
        bundle.setClassLoader(AMapLocation.class.getClassLoader());
        bundle.putParcelable("loc", aMapLocation);
        bundle.putString("nb", str);
        bundle.putParcelable("statics", kzVar);
        this.o.put(messenger, Long.valueOf(l23.A()));
        g(messenger, 1, bundle);
    }

    public final void k(Messenger messenger, String str) {
        Bundle bundle = new Bundle();
        bundle.setClassLoader(AMapLocation.class.getClassLoader());
        bundle.putInt("I_MAX_GEO_DIS", b23.y() * 3);
        bundle.putInt("I_MIN_GEO_DIS", b23.y());
        bundle.putParcelable("loc", this.h);
        if ("COARSE_LOC".equals(str)) {
            g(messenger, 103, bundle);
        } else {
            g(messenger, 6, bundle);
        }
    }

    public final void l(AMapLocationClientOption aMapLocationClientOption) {
        try {
            o03 o03Var = this.n;
            if (o03Var != null) {
                o03Var.n(aMapLocationClientOption);
            }
            if (aMapLocationClientOption != null) {
                z = aMapLocationClientOption.s();
                if (this.x != null) {
                    if (aMapLocationClientOption.w() != this.x.w() || aMapLocationClientOption.v() != this.x.v() || aMapLocationClientOption.t() != this.x.t() || this.x.i() != aMapLocationClientOption.i()) {
                        this.f = 0L;
                    }
                    if (aMapLocationClientOption.w() != this.x.w() || this.x.i() != aMapLocationClientOption.i()) {
                        this.h = null;
                    }
                }
                this.x = aMapLocationClientOption;
            }
        } catch (Throwable th) {
            d23.h(th, "ApsServiceCore", "setExtra");
        }
    }

    public final boolean r(String str) {
        if (TextUtils.isEmpty(this.u)) {
            this.u = d23.k(this.l);
        }
        return !TextUtils.isEmpty(str) && str.equals(this.u);
    }

    public final Handler s() {
        return this.k;
    }

    public final void w(Intent intent) {
        String stringExtra = intent.getStringExtra("a");
        if (!TextUtils.isEmpty(stringExtra)) {
            zu2.j(this.l, stringExtra);
        }
        String stringExtra2 = intent.getStringExtra("b");
        this.c = stringExtra2;
        yu2.c(stringExtra2);
        String stringExtra3 = intent.getStringExtra("d");
        if (TextUtils.isEmpty(stringExtra3)) {
            return;
        }
        bv2.s(stringExtra3);
    }

    public final void x(Messenger messenger) {
        try {
            this.n.A();
            if (b23.C()) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("installMockApp", true);
                g(messenger, 9, bundle);
            }
        } catch (Throwable th) {
            d23.h(th, "ApsServiceCore", "initAuth");
        }
    }

    public final void y(Messenger messenger, Bundle bundle) {
        String str;
        ky2 ky2Var;
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    return;
                }
                kz kzVar = new kz();
                kzVar.o("conitue");
                AMapLocationClientOption aMapLocationClientOptionU = u(bundle);
                l(aMapLocationClientOptionU);
                if (this.o.containsKey(messenger) && !aMapLocationClientOptionU.x()) {
                    if (l23.A() - ((Long) this.o.get(messenger)).longValue() < 800) {
                        return;
                    }
                }
                AMapLocation aMapLocationA = null;
                if (!this.v) {
                    this.g = a(9, "init error : " + this.w + "#0901");
                    kzVar.q("#0901");
                    lf lfVar = this.g;
                    j(messenger, lfVar, lfVar.c1(), kzVar);
                    j23.p(null, 2091);
                    return;
                }
                long jA = l23.A();
                if (l23.p(this.g) && jA - this.f < 600) {
                    lf lfVar2 = this.g;
                    j(messenger, lfVar2, lfVar2.c1(), kzVar);
                    this.n.l(this.g, 3);
                    return;
                }
                kzVar.i(l23.A());
                try {
                    lf lfVarC = this.n.c(kzVar);
                    this.g = lfVarC;
                    if (lfVarC.I() == 6 || this.g.I() == 5) {
                        this.n.l(this.g, 2);
                    } else if (this.g.I() == 2) {
                        this.n.l(this.g, 3);
                    } else if (this.g.I() == 4) {
                        this.n.l(this.g, 4);
                    }
                    this.g = this.n.d(this.g);
                } catch (Throwable th) {
                    j23.p(null, 2081);
                    kzVar.q("#0801");
                    this.g = a(8, "loc error : " + th.getMessage() + "#0801");
                    d23.h(th, "ApsServiceCore", "run part2");
                }
                if (l23.p(this.g)) {
                    this.f = l23.A();
                }
                if (this.g == null) {
                    this.g = a(8, "loc is null#0801");
                    kzVar.q("#0801");
                }
                lf lfVar3 = this.g;
                if (lfVar3 != null) {
                    String strC1 = lfVar3.c1();
                    aMapLocationA = this.g.clone();
                    str = strC1;
                } else {
                    str = null;
                }
                try {
                    if (aMapLocationClientOptionU.t() && (ky2Var = this.m) != null) {
                        aMapLocationA = ky2Var.a(aMapLocationA, str, aMapLocationClientOptionU.m());
                    }
                } catch (Throwable th2) {
                    d23.h(th2, "ApsServiceCore", "fixLastLocation");
                }
                j(messenger, aMapLocationA, str, kzVar);
            } catch (Throwable th3) {
                d23.h(th3, "ApsServiceCore", "doLocation");
            }
        }
    }
}
