package defpackage;

import android.app.Application;
import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import cn.leancloud.im.v2.Conversation;
import com.alibaba.idst.nui.Constants;
import com.amap.api.col.p0002sl.kz;
import com.amap.api.col.p0002sl.lf;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.APSService;
import com.facebook.common.callercontext.ContextChain;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.ws.WebSocketProtocol;

/* loaded from: classes.dex */
public final class xt2 {
    public static boolean K = true;
    public static volatile boolean L = false;
    public static boolean M = false;
    public static AtomicBoolean N = new AtomicBoolean(false);
    public lf a;
    public Context b;
    public f d;
    public hv2 f;
    public ky2 n;
    public Intent q;
    public AMapLocationClientOption c = new AMapLocationClientOption();
    public iw2 e = null;
    public boolean g = false;
    public volatile boolean h = false;
    public ArrayList i = new ArrayList();
    public boolean j = false;
    public boolean k = true;
    public boolean l = true;
    public boolean m = true;
    public Messenger o = null;
    public Messenger p = null;
    public int r = 0;
    public boolean s = true;
    public e t = null;
    public boolean u = false;
    public AMapLocationClientOption.b v = AMapLocationClientOption.b.Hight_Accuracy;
    public Object w = new Object();
    public j23 x = null;
    public boolean y = false;
    public hu2 z = null;
    public AMapLocationClientOption A = new AMapLocationClientOption();
    public String B = null;
    public ServiceConnection C = new b();
    public com.amap.api.location.a D = null;
    public boolean E = false;
    public boolean F = false;
    public volatile boolean G = false;
    public d H = null;
    public String I = null;
    public boolean J = false;

    public class a extends my2 {
        public final /* synthetic */ Context b;

        public a(Context context) {
            this.b = context;
        }

        @Override // defpackage.my2
        public final void a() {
            bv2.P();
            bv2.o(this.b);
            bv2.E(this.b);
        }
    }

    public class b implements ServiceConnection {
        public b() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                xt2.this.o = new Messenger(iBinder);
                xt2.this.g = true;
                xt2.this.y = true;
            } catch (Throwable th) {
                d23.h(th, "ALManager", "onServiceConnected");
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            xt2 xt2Var = xt2.this;
            xt2Var.o = null;
            xt2Var.g = false;
        }
    }

    public static /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AMapLocationClientOption.b.values().length];
            a = iArr;
            try {
                iArr[AMapLocationClientOption.b.Battery_Saving.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[AMapLocationClientOption.b.Device_Sensors.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[AMapLocationClientOption.b.Hight_Accuracy.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public class d extends Handler {
        public d(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v1 */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v7 */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ?? r0 = 0;
            try {
                super.handleMessage(message);
                if (b23.L) {
                }
                int i = message.what;
                if (i == 11) {
                    xt2.this.k(message.getData());
                    return;
                }
                if (i == 12) {
                    xt2.this.F(message);
                    return;
                }
                if (i == 1011) {
                    xt2.this.e(14, null);
                    xt2.this.c0();
                    return;
                }
                try {
                    switch (i) {
                        case 1002:
                            xt2.this.O((defpackage.e) message.obj);
                            break;
                        case 1003:
                            xt2.this.j0();
                            xt2.this.e(13, null);
                            break;
                        case 1004:
                            xt2.this.m0();
                            xt2.this.e(14, null);
                            break;
                        case WebSocketProtocol.CLOSE_NO_STATUS_CODE /* 1005 */:
                            xt2.this.T((defpackage.e) message.obj);
                            break;
                        default:
                            switch (i) {
                                case 1014:
                                    xt2.this.l(message);
                                    break;
                                case 1015:
                                    xt2 xt2Var = xt2.this;
                                    xt2Var.e.j(xt2Var.c);
                                    xt2.this.f(1025, null, 300000L);
                                    break;
                                case 1016:
                                    if (!l23.e0(xt2.this.b)) {
                                        if (!xt2.this.e.t()) {
                                            xt2.this.o0();
                                            break;
                                        } else {
                                            xt2.this.f(1016, null, 1000L);
                                            break;
                                        }
                                    } else {
                                        f23.a();
                                        xt2.this.s0();
                                        break;
                                    }
                                case 1017:
                                    xt2.this.e.b();
                                    xt2.this.d(1025);
                                    break;
                                case 1018:
                                    xt2 xt2Var2 = xt2.this;
                                    AMapLocationClientOption aMapLocationClientOption = (AMapLocationClientOption) message.obj;
                                    xt2Var2.c = aMapLocationClientOption;
                                    if (aMapLocationClientOption != null) {
                                        xt2Var2.t0();
                                        break;
                                    }
                                    break;
                                default:
                                    switch (i) {
                                        case 1023:
                                            xt2.this.P(message);
                                            break;
                                        case 1024:
                                            xt2.this.U(message);
                                            break;
                                        case 1025:
                                            if (xt2.this.e.C()) {
                                                xt2.this.e.b();
                                                xt2 xt2Var3 = xt2.this;
                                                xt2Var3.e.j(xt2Var3.c);
                                            }
                                            xt2.this.f(1025, null, 300000L);
                                            break;
                                        case 1026:
                                            f23.c();
                                            xt2.this.f.i(xt2.this.c);
                                            break;
                                        case 1027:
                                            xt2.this.f.b();
                                            break;
                                        case 1028:
                                            xt2.this.d0((AMapLocation) message.obj);
                                            break;
                                    }
                            }
                    }
                } catch (Throwable th) {
                    r0 = message;
                    th = th;
                    if (r0 == 0) {
                        r0 = "handleMessage";
                    }
                    d23.h(th, "AMapLocationManage$MHandlerr", r0);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public static class e extends HandlerThread {
        public xt2 a;

        public e(String str, xt2 xt2Var) {
            super(str);
            this.a = xt2Var;
        }

        @Override // android.os.HandlerThread
        public final void onLooperPrepared() {
            try {
                this.a.n.b();
                i23.a(this.a.b);
                this.a.q0();
                xt2 xt2Var = this.a;
                if (xt2Var != null && xt2Var.b != null) {
                    b23.j(this.a.b);
                    b23.a(this.a.b);
                }
                super.onLooperPrepared();
            } catch (Throwable unused) {
            }
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                super.run();
            } catch (Throwable unused) {
            }
        }
    }

    public class f extends Handler {
        public f(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            f fVar;
            f fVar2;
            try {
                super.handleMessage(message);
                xt2 xt2Var = xt2.this;
                if (xt2Var.u) {
                    return;
                }
                int i = message.what;
                if (i == 1) {
                    Message messageObtainMessage = xt2Var.H.obtainMessage();
                    messageObtainMessage.what = 11;
                    messageObtainMessage.setData(message.getData());
                    xt2.this.H.sendMessage(messageObtainMessage);
                    return;
                }
                if (i != 2) {
                    if (i == 13) {
                        lf lfVar = xt2Var.a;
                        if (lfVar != null) {
                            xt2Var.m(lfVar);
                            return;
                        }
                        AMapLocation aMapLocation = new AMapLocation("LBS");
                        aMapLocation.l0(33);
                        xt2.this.m(aMapLocation);
                        return;
                    }
                    switch (i) {
                        case 5:
                            Bundle data = message.getData();
                            data.putBundle("optBundle", d23.a(xt2.this.c));
                            xt2.this.e(10, data);
                            return;
                        case 6:
                            Bundle data2 = message.getData();
                            iw2 iw2Var = xt2.this.e;
                            if (iw2Var != null) {
                                iw2Var.g(data2);
                                return;
                            }
                            return;
                        case 7:
                            xt2.this.s = message.getData().getBoolean("ngpsAble");
                            return;
                        case 8:
                            j23.p(null, 2141);
                            break;
                        case 9:
                            boolean unused = xt2.M = message.getData().getBoolean("installMockApp");
                            return;
                        case 10:
                            xt2Var.m((AMapLocation) message.obj);
                            return;
                        default:
                            switch (i) {
                                case 100:
                                    j23.p(null, 2155);
                                    break;
                                case 101:
                                    break;
                                case 102:
                                    Bundle data3 = message.getData();
                                    data3.putBundle("optBundle", d23.a(xt2.this.c));
                                    xt2.this.e(15, data3);
                                    return;
                                case 103:
                                    Bundle data4 = message.getData();
                                    if (xt2.this.f != null) {
                                        xt2.this.f.f(data4);
                                        return;
                                    }
                                    return;
                                default:
                                    return;
                            }
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 1028;
                            messageObtain.obj = message.obj;
                            xt2.this.H.sendMessage(messageObtain);
                            if (xt2.this.A == null || !xt2.this.A.e() || (fVar2 = xt2.this.d) == null) {
                                return;
                            }
                            fVar2.removeMessages(13);
                            return;
                    }
                }
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 12;
                messageObtain2.obj = message.obj;
                xt2.this.H.sendMessage(messageObtain2);
                if (xt2.this.A == null || !xt2.this.A.e() || (fVar = xt2.this.d) == null) {
                    return;
                }
                fVar.removeMessages(13);
            } catch (Throwable th) {
                d23.h(th, "AmapLocationManager$MainHandler", 0 == 0 ? "handleMessage" : null);
            }
        }

        public f() {
        }
    }

    public xt2(Context context, Intent intent, Looper looper) {
        this.q = null;
        this.b = context;
        this.q = intent;
        E(looper);
    }

    public static void G(AMapLocation aMapLocation) {
        if (aMapLocation == null) {
            return;
        }
        try {
            if (2 == aMapLocation.I() || 4 == aMapLocation.I()) {
                long time = aMapLocation.getTime();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis > time) {
                    aMapLocation.setTime(jCurrentTimeMillis);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void h(Context context) {
        if (N.compareAndSet(false, true)) {
            ly2.f().d(new a(context));
        }
    }

    public static void w(o03 o03Var) {
        try {
            o03Var.x();
            o03Var.n(new AMapLocationClientOption().K(false));
            o03Var.g(true, new kz());
        } catch (Throwable th) {
            d23.h(th, "ALManager", "apsLocation:doFirstNetLocate 2");
        }
    }

    public static void y(o03 o03Var, lf lfVar) {
        if (lfVar != null) {
            try {
                if (lfVar.E() == 0) {
                    o03Var.t(lfVar);
                }
            } catch (Throwable th) {
                d23.h(th, "ALManager", "apsLocation:doFirstAddCache");
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:0|2|(7:122|3|(3:101|4|(1:6))|(3:116|10|(1:12))|16|17|(2:115|18))|(5:20|(1:37)(2:22|(3:25|(2:27|(1:31))|37)(1:24))|103|88|94)(1:34)|38|(5:40|113|41|(2:43|(1:45))|48)(1:53)|(3:111|55|56)(1:59)|107|60|(1:64)|123|68|(1:72)|120|73|(1:75)|78|(1:80)|(1:87)|103|88|94|(2:(0)|(1:119))) */
    /* JADX WARN: Can't wrap try/catch for region: R(29:0|2|122|3|(3:101|4|(1:6))|(3:116|10|(1:12))|16|17|(2:115|18)|(5:20|(1:37)(2:22|(3:25|(2:27|(1:31))|37)(1:24))|103|88|94)(1:34)|38|(5:40|113|41|(2:43|(1:45))|48)(1:53)|(3:111|55|56)(1:59)|107|60|(1:64)|123|68|(1:72)|120|73|(1:75)|78|(1:80)|(1:87)|103|88|94|(2:(0)|(1:119))) */
    /* JADX WARN: Can't wrap try/catch for region: R(32:0|2|122|3|(3:101|4|(1:6))|116|10|(1:12)|16|17|115|18|(5:20|(1:37)(2:22|(3:25|(2:27|(1:31))|37)(1:24))|103|88|94)(1:34)|38|(5:40|113|41|(2:43|(1:45))|48)(1:53)|(3:111|55|56)(1:59)|107|60|(1:64)|123|68|(1:72)|120|73|(1:75)|78|(1:80)|(1:87)|103|88|94|(2:(0)|(1:119))) */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00e7, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e8, code lost:
    
        defpackage.d23.h(r8, "ALManager", "fixLastLocation");
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0119, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0124, code lost:
    
        defpackage.d23.h(r1, "ALManager", "apsLocation:callback");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.amap.api.col.p0002sl.lf B(defpackage.o03 r14) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xt2.B(o03):com.amap.api.col.2sl.lf");
    }

    public final void D() {
        f fVar;
        try {
            if (this.A.e() && (fVar = this.d) != null) {
                fVar.sendEmptyMessageDelayed(13, this.A.f());
            }
        } catch (Throwable unused) {
        }
        try {
            f(1003, null, 0L);
        } catch (Throwable th) {
            d23.h(th, "ALManager", "startLocation");
        }
    }

    public final void E(Looper looper) {
        try {
            if (looper != null) {
                this.d = new f(looper);
            } else if (Looper.myLooper() == null) {
                this.d = new f(this.b.getMainLooper());
            } else {
                this.d = new f();
            }
        } catch (Throwable th) {
            d23.h(th, "ALManager", "init 1");
        }
        try {
            try {
                this.n = new ky2(this.b);
            } catch (Throwable th2) {
                d23.h(th2, "ALManager", "init 5");
            }
        } catch (Throwable th3) {
            d23.h(th3, "ALManager", "init 2");
        }
        e eVar = new e("amapLocManagerThread", this);
        this.t = eVar;
        eVar.setPriority(5);
        this.t.start();
        this.H = c(this.t.getLooper());
        try {
            this.e = new iw2(this.b, this.d);
            this.f = new hv2(this.b, this.d);
        } catch (Throwable th4) {
            d23.h(th4, "ALManager", "init 3");
        }
        if (this.x == null) {
            this.x = new j23();
        }
        h(this.b);
    }

    public final void F(Message message) {
        try {
            AMapLocation aMapLocation = (AMapLocation) message.obj;
            if (this.k && this.o != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("optBundle", d23.a(this.c));
                e(0, bundle);
                if (this.h) {
                    e(13, null);
                }
                this.k = false;
            }
            n(aMapLocation, null);
            d(1025);
            f(1025, null, 300000L);
        } catch (Throwable th) {
            d23.h(th, "ALManager", "resultGpsLocationSuccess");
        }
    }

    public final void N() {
        try {
            f(1004, null, 0L);
        } catch (Throwable th) {
            d23.h(th, "ALManager", "stopLocation");
        }
    }

    public final void O(defpackage.e eVar) {
        if (eVar == null) {
            throw new IllegalArgumentException("listener参数不能为null");
        }
        if (this.i == null) {
            this.i = new ArrayList();
        }
        if (this.i.contains(eVar)) {
            return;
        }
        this.i.add(eVar);
    }

    public final void P(Message message) {
        if (message == null) {
            return;
        }
        try {
            Bundle data = message.getData();
            if (data == null) {
                return;
            }
            int i = data.getInt(ContextChain.TAG_INFRA, 0);
            Notification notification = (Notification) data.getParcelable("h");
            Intent intentR0 = r0();
            intentR0.putExtra(ContextChain.TAG_INFRA, i);
            intentR0.putExtra("h", notification);
            intentR0.putExtra("g", 1);
            j(intentR0, true);
        } catch (Throwable th) {
            d23.h(th, "ALManager", "doEnableBackgroundLocation");
        }
    }

    public final void Q(AMapLocation aMapLocation) {
        if (aMapLocation != null) {
            try {
                String strH = aMapLocation.H();
                StringBuilder sb = TextUtils.isEmpty(strH) ? new StringBuilder() : new StringBuilder(strH);
                boolean zM = l23.M(this.b, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF");
                boolean zM2 = l23.M(this.b, "WYW5kcm9pZC5wZXJtaXNzaW9uLkNIQU5HRV9XSUZJX1NUQVRF");
                boolean zM3 = l23.M(this.b, "WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19MT0NBVElPTl9FWFRSQV9DT01NQU5EUw==");
                boolean zM4 = l23.M(this.b, "EYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU=");
                boolean zM5 = l23.M(this.b, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O");
                boolean zM6 = l23.M(this.b, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=");
                sb.append(zM ? "#pm1" : "#pm0");
                String str = Constants.ModeFullMix;
                sb.append(zM2 ? Constants.ModeFullCloud : Constants.ModeFullMix);
                sb.append(zM3 ? Constants.ModeFullCloud : Constants.ModeFullMix);
                sb.append(zM4 ? Constants.ModeFullCloud : Constants.ModeFullMix);
                sb.append(zM5 ? Constants.ModeFullCloud : Constants.ModeFullMix);
                if (zM6) {
                    str = Constants.ModeFullCloud;
                }
                sb.append(str);
                aMapLocation.q0(sb.toString());
            } catch (Throwable unused) {
                f23.c();
            }
        }
    }

    public final void S() {
        try {
            f(1011, null, 0L);
            this.u = true;
        } catch (Throwable th) {
            d23.h(th, "ALManager", "onDestroy");
        }
    }

    public final void T(defpackage.e eVar) {
        if (!this.i.isEmpty() && this.i.contains(eVar)) {
            this.i.remove(eVar);
        }
        if (this.i.isEmpty()) {
            m0();
        }
    }

    public final void U(Message message) {
        if (message == null) {
            return;
        }
        try {
            Bundle data = message.getData();
            if (data == null) {
                return;
            }
            boolean z = data.getBoolean("j", true);
            Intent intentR0 = r0();
            intentR0.putExtra("j", z);
            intentR0.putExtra("g", 2);
            j(intentR0, false);
        } catch (Throwable th) {
            d23.h(th, "ALManager", "doDisableBackgroundLocation");
        }
    }

    public final void V(AMapLocation aMapLocation) {
        Message messageObtainMessage = this.d.obtainMessage();
        messageObtainMessage.what = 10;
        messageObtainMessage.obj = aMapLocation;
        this.d.sendMessage(messageObtainMessage);
    }

    public final synchronized void Y(AMapLocation aMapLocation) {
        if (aMapLocation == null) {
            try {
                aMapLocation = new AMapLocation("");
                aMapLocation.l0(8);
                aMapLocation.q0("coarse amapLocation is null#2005");
            } catch (Throwable th) {
                d23.h(th, "ALManager", "handlerCoarseLocation part2");
                return;
            }
        }
        if (this.D == null) {
            this.D = new com.amap.api.location.a();
        }
        this.D.e(this.c.n());
        if (this.f != null) {
            this.D.b(aMapLocation.M());
            this.D.c(this.f.n());
        }
        this.D.h(l23.X(this.b));
        this.D.g(l23.Y(this.b));
        this.D.f(0L);
        this.D.d(M);
        aMapLocation.r0(this.D);
        try {
            if (this.h) {
                j23.h(this.b, aMapLocation);
                V(aMapLocation.clone());
                i23.a(this.b).c(aMapLocation);
                i23.a(this.b).d();
            }
        } catch (Throwable th2) {
            d23.h(th2, "ALManager", "handlerCoarseLocation part");
        }
        if (this.u) {
            return;
        }
        if (this.f != null) {
            m0();
        }
        e(14, null);
    }

    public final lf a(o03 o03Var, boolean z) {
        if (!this.c.t()) {
            return null;
        }
        try {
            return o03Var.f(z);
        } catch (Throwable th) {
            d23.h(th, "ALManager", "doFirstCacheLoc");
            return null;
        }
    }

    public final void a0(AMapLocation aMapLocation) {
        AMapLocation aMapLocationA;
        if (aMapLocation == null) {
            return;
        }
        try {
            t13 t13Var = ky2.g;
            if (t13Var == null) {
                ky2 ky2Var = this.n;
                aMapLocationA = ky2Var != null ? ky2Var.d() : null;
            } else {
                aMapLocationA = t13Var.a();
            }
            j23.o(aMapLocationA, aMapLocation);
        } catch (Throwable unused) {
        }
    }

    public final d c(Looper looper) {
        d dVar;
        synchronized (this.w) {
            dVar = new d(looper);
            this.H = dVar;
        }
        return dVar;
    }

    public final void c0() {
        e(12, null);
        this.k = true;
        this.l = true;
        this.m = true;
        this.g = false;
        this.y = false;
        m0();
        j23 j23Var = this.x;
        if (j23Var != null) {
            j23Var.u(this.b);
        }
        i23.a(this.b).b();
        j23.c(this.b);
        hu2 hu2Var = this.z;
        if (hu2Var != null) {
            hu2Var.s().sendEmptyMessage(11);
        } else {
            ServiceConnection serviceConnection = this.C;
            if (serviceConnection != null) {
                this.b.unbindService(serviceConnection);
            }
        }
        try {
            if (this.J) {
                this.b.stopService(r0());
            }
        } catch (Throwable unused) {
        }
        this.J = false;
        ArrayList arrayList = this.i;
        if (arrayList != null) {
            arrayList.clear();
            this.i = null;
        }
        this.C = null;
        f0();
        e eVar = this.t;
        if (eVar != null) {
            try {
                h23.b(eVar, HandlerThread.class, "quitSafely", new Object[0]);
            } catch (Throwable unused2) {
                this.t.quit();
            }
        }
        this.t = null;
        f fVar = this.d;
        if (fVar != null) {
            fVar.removeCallbacksAndMessages(null);
        }
        ky2 ky2Var = this.n;
        if (ky2Var != null) {
            ky2Var.e();
            this.n = null;
        }
    }

    public final void d(int i) {
        synchronized (this.w) {
            try {
                d dVar = this.H;
                if (dVar != null) {
                    dVar.removeMessages(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d0(AMapLocation aMapLocation) {
        try {
            if (this.l && this.o != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("optBundle", d23.a(this.c));
                e(0, bundle);
                if (this.h) {
                    e(13, null);
                }
                this.l = false;
            }
            Y(aMapLocation);
        } catch (Throwable th) {
            d23.h(th, "ALManager", "resultGpsLocationSuccess");
        }
    }

    public final void e(int i, Bundle bundle) {
        if (bundle == null) {
            try {
                bundle = new Bundle();
            } catch (Throwable th) {
                boolean z = (th instanceof IllegalStateException) && th.getMessage().contains("sending message to a Handler on a dead thread");
                if ((th instanceof RemoteException) || z) {
                    this.o = null;
                    this.g = false;
                }
                d23.h(th, "ALManager", "sendLocMessage");
                return;
            }
        }
        if (TextUtils.isEmpty(this.B)) {
            this.B = d23.k(this.b);
        }
        bundle.putString(Conversation.CREATOR, this.B);
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        messageObtain.setData(bundle);
        messageObtain.replyTo = this.p;
        Messenger messenger = this.o;
        if (messenger != null) {
            messenger.send(messageObtain);
        }
    }

    public final void f(int i, Object obj, long j) {
        synchronized (this.w) {
            try {
                if (this.H != null) {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i;
                    if (obj instanceof Bundle) {
                        messageObtain.setData((Bundle) obj);
                    } else {
                        messageObtain.obj = obj;
                    }
                    this.H.sendMessageDelayed(messageObtain, j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f0() {
        synchronized (this.w) {
            try {
                d dVar = this.H;
                if (dVar != null) {
                    dVar.removeCallbacksAndMessages(null);
                }
                this.H = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(defpackage.e eVar) {
        try {
            f(1002, eVar, 0L);
        } catch (Throwable th) {
            d23.h(th, "ALManager", "setLocationListener");
        }
    }

    public final void i(Intent intent) {
        try {
            this.b.bindService(intent, this.C, 1);
        } catch (Throwable th) {
            d23.h(th, "ALManager", "startServiceImpl");
        }
    }

    public final boolean i0() {
        boolean z = false;
        int i = 0;
        while (this.o == null) {
            try {
                Thread.sleep(100L);
                i++;
                if (i >= 50) {
                    break;
                }
            } catch (Throwable th) {
                d23.h(th, "ALManager", "checkAPSManager");
            }
        }
        if (this.o == null) {
            Message messageObtain = Message.obtain();
            Bundle bundle = new Bundle();
            AMapLocation aMapLocation = new AMapLocation("");
            aMapLocation.l0(10);
            if (l23.c0(this.b.getApplicationContext())) {
                aMapLocation.q0("启动ApsServcie失败#1001");
            } else {
                aMapLocation.q0("请检查配置文件是否配置服务，并且manifest中service标签是否配置在application标签内#1003");
            }
            bundle.putParcelable("loc", aMapLocation);
            messageObtain.setData(bundle);
            messageObtain.what = 1;
            this.d.sendMessage(messageObtain);
        } else {
            z = true;
        }
        if (!z) {
            if (l23.c0(this.b.getApplicationContext())) {
                j23.p(null, 2101);
            } else {
                j23.p(null, 2103);
            }
        }
        return z;
    }

    public final void j(Intent intent, boolean z) {
        Context context = this.b;
        if (context != null) {
            if (Build.VERSION.SDK_INT < 26 || !z) {
                context.startService(intent);
            } else {
                if (!u0()) {
                    return;
                }
                try {
                    this.b.getClass().getMethod("startForegroundService", Intent.class).invoke(this.b, intent);
                } catch (Throwable unused) {
                    this.b.startService(intent);
                }
            }
            this.J = true;
        }
    }

    public final synchronized void j0() {
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 || l23.M(this.b, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=") || l23.M(this.b, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O")) {
                if ((i >= 31 || i < 29 || this.b.getApplicationInfo().targetSdkVersion < 29 || l23.M(this.b, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O")) && ((i >= 31 || i < 29 || this.b.getApplicationInfo().targetSdkVersion >= 29 || l23.M(this.b, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=") || l23.M(this.b, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O")) && (i < 31 || l23.M(this.b, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=") || l23.M(this.b, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O")))) {
                    if (this.c == null) {
                        this.c = new AMapLocationClientOption();
                    }
                    if (this.h) {
                        return;
                    }
                    this.h = true;
                    int i2 = c.a[this.c.n().ordinal()];
                    long j = 0;
                    if (i2 == 1) {
                        f(1027, null, 0L);
                        f(1017, null, 0L);
                        f(1016, null, 0L);
                        return;
                    }
                    if (i2 == 2) {
                        if (l23.e0(this.b)) {
                            d(1016);
                            f(1017, null, 0L);
                            f(1026, null, 0L);
                            return;
                        } else {
                            d(1016);
                            f(1027, null, 0L);
                            f(1015, null, 0L);
                            return;
                        }
                    }
                    if (i2 == 3) {
                        if (l23.e0(this.b)) {
                            d(1016);
                            f(1017, null, 0L);
                            f(1026, null, 0L);
                            return;
                        } else {
                            f(1027, null, 0L);
                            f(1015, null, 0L);
                            if (this.c.r() && this.c.x()) {
                                j = this.c.j();
                            }
                            f(1016, null, j);
                        }
                    }
                    return;
                }
            }
            l0();
        } finally {
        }
    }

    public final void k(Bundle bundle) {
        kz kzVar;
        AMapLocation aMapLocation;
        iw2 iw2Var;
        AMapLocation aMapLocationA = null;
        if (bundle != null) {
            try {
                bundle.setClassLoader(AMapLocation.class.getClassLoader());
                aMapLocation = (AMapLocation) bundle.getParcelable("loc");
                this.I = bundle.getString("nb");
                kzVar = (kz) bundle.getParcelable("statics");
                if (aMapLocation != null) {
                    try {
                        if (aMapLocation.E() == 0 && (iw2Var = this.e) != null) {
                            iw2Var.v();
                            if (!TextUtils.isEmpty(aMapLocation.u())) {
                                iw2.J = aMapLocation;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        d23.h(th, "AmapLocationManager", "resultLbsLocationSuccess");
                        n(aMapLocationA, kzVar);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                kzVar = null;
                d23.h(th, "AmapLocationManager", "resultLbsLocationSuccess");
                n(aMapLocationA, kzVar);
            }
        } else {
            kzVar = null;
            aMapLocation = null;
        }
        iw2 iw2Var2 = this.e;
        aMapLocationA = iw2Var2 != null ? iw2Var2.a(aMapLocation, this.I) : aMapLocation;
        n(aMapLocationA, kzVar);
    }

    public final void l(Message message) {
        try {
            Bundle data = message.getData();
            AMapLocation aMapLocation = (AMapLocation) data.getParcelable("loc");
            String string = data.getString("lastLocNb");
            a0(aMapLocation);
            if (this.n.c(aMapLocation, string)) {
                this.n.f();
            }
        } catch (Throwable th) {
            d23.h(th, "ALManager", "doSaveLastLocation");
        }
    }

    public final void l0() {
        AMapLocation aMapLocation = new AMapLocation("");
        aMapLocation.l0(12);
        aMapLocation.q0("定位权限被禁用,请授予应用定位权限 #1201");
        if (this.D == null) {
            this.D = new com.amap.api.location.a();
        }
        com.amap.api.location.a aVar = new com.amap.api.location.a();
        this.D = aVar;
        aVar.c(4);
        this.D.b(0);
        this.D.e(this.c.n());
        this.D.h(l23.X(this.b));
        this.D.g(l23.Y(this.b));
        this.D.f(0L);
        aMapLocation.r0(this.D);
        j23.p(null, 2121);
        V(aMapLocation);
    }

    public final void m(AMapLocation aMapLocation) {
        try {
            if (aMapLocation.E() != 0) {
                aMapLocation.s0(0);
            }
            if (aMapLocation.E() == 0) {
                double latitude = aMapLocation.getLatitude();
                double longitude = aMapLocation.getLongitude();
                if ((latitude == 0.0d && longitude == 0.0d) || latitude < -90.0d || latitude > 90.0d || longitude < -180.0d || longitude > 180.0d) {
                    j23.q("errorLatLng", aMapLocation.C0());
                    aMapLocation.s0(0);
                    aMapLocation.l0(8);
                    aMapLocation.q0("LatLng is error#0802");
                }
            }
            if ("gps".equalsIgnoreCase(aMapLocation.getProvider()) || !this.e.t()) {
                aMapLocation.setAltitude(l23.H(aMapLocation.getAltitude()));
                aMapLocation.setBearing(l23.b(aMapLocation.getBearing()));
                aMapLocation.setSpeed(l23.b(aMapLocation.getSpeed()));
                Q(aMapLocation);
                G(aMapLocation);
                Iterator it = this.i.iterator();
                while (it.hasNext()) {
                    try {
                        ((defpackage.e) it.next()).a(aMapLocation);
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public final void m0() {
        try {
            d(1025);
            iw2 iw2Var = this.e;
            if (iw2Var != null) {
                iw2Var.b();
            }
            hv2 hv2Var = this.f;
            if (hv2Var != null) {
                hv2Var.b();
            }
            d(1016);
            this.h = false;
            this.r = 0;
        } catch (Throwable th) {
            d23.h(th, "ALManager", "stopLocation");
        }
    }

    public final synchronized void n(AMapLocation aMapLocation, kz kzVar) {
        if (aMapLocation == null) {
            try {
                aMapLocation = new AMapLocation("");
                aMapLocation.l0(8);
                aMapLocation.q0("amapLocation is null#0801");
            } catch (Throwable th) {
                d23.h(th, "ALManager", "handlerLocation part3");
                return;
            }
        }
        if (!"gps".equalsIgnoreCase(aMapLocation.getProvider())) {
            aMapLocation.setProvider("lbs");
        }
        if (this.D == null) {
            this.D = new com.amap.api.location.a();
        }
        this.D.e(this.c.n());
        iw2 iw2Var = this.e;
        if (iw2Var != null) {
            this.D.b(iw2Var.z());
            this.D.c(this.e.x());
        }
        this.D.h(l23.X(this.b));
        this.D.g(l23.Y(this.b));
        if (aMapLocation.I() == 1 || "gps".equalsIgnoreCase(aMapLocation.getProvider())) {
            this.D.f(0L);
        }
        if (kzVar != null) {
            this.D.f(kzVar.b());
        }
        this.D.d(M);
        aMapLocation.r0(this.D);
        try {
            if (this.h) {
                o(aMapLocation, this.I);
                if (kzVar != null) {
                    kzVar.l(l23.A());
                }
                j23.i(this.b, aMapLocation, kzVar);
                j23.h(this.b, aMapLocation);
                V(aMapLocation.clone());
                i23.a(this.b).c(aMapLocation);
                i23.a(this.b).d();
            }
        } catch (Throwable th2) {
            d23.h(th2, "ALManager", "handlerLocation part2");
        }
        if (this.u) {
            return;
        }
        if (this.c.x()) {
            m0();
            e(14, null);
        }
    }

    public final void n0() {
        lf lfVarB = B(new o03(true));
        if (i0()) {
            Bundle bundle = new Bundle();
            String str = (lfVarB == null || !(lfVarB.I() == 2 || lfVarB.I() == 4)) ? Constants.ModeFullMix : Constants.ModeFullCloud;
            bundle.putBundle("optBundle", d23.a(this.c));
            bundle.putString("isCacheLoc", str);
            e(0, bundle);
            if (this.h) {
                e(13, null);
            }
        }
    }

    public final void o(AMapLocation aMapLocation, String str) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("loc", aMapLocation);
        bundle.putString("lastLocNb", str);
        f(1014, bundle, 0L);
    }

    public final void o0() {
        try {
            if (K || !(this.y || this.G)) {
                K = false;
                this.G = true;
                n0();
            } else {
                try {
                    if (this.y && !z() && !this.F) {
                        this.F = true;
                        q0();
                    }
                } catch (Throwable th) {
                    this.F = true;
                    d23.h(th, "ALManager", "doLBSLocation reStartService");
                }
                if (i0()) {
                    this.F = false;
                    Bundle bundle = new Bundle();
                    bundle.putBundle("optBundle", d23.a(this.c));
                    bundle.putString("d", hi2.a());
                    if (!this.e.t()) {
                        e(1, bundle);
                    }
                }
            }
        } catch (Throwable th2) {
            try {
                d23.h(th2, "ALManager", "doLBSLocation");
                try {
                    if (this.c.x()) {
                        return;
                    }
                    p0();
                } catch (Throwable unused) {
                }
            } finally {
                try {
                    if (!this.c.x()) {
                        p0();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void p(AMapLocationClientOption aMapLocationClientOption) {
        try {
            this.A = aMapLocationClientOption.clone();
            f(1018, aMapLocationClientOption.clone(), 0L);
        } catch (Throwable th) {
            d23.h(th, "ALManager", "setLocationOption");
        }
    }

    public final void p0() {
        if (this.c.n() != AMapLocationClientOption.b.Device_Sensors) {
            f(1016, null, this.c.l() >= 1000 ? this.c.l() : 1000L);
        }
    }

    public final void q0() {
        try {
            if (this.p == null) {
                this.p = new Messenger(this.d);
            }
            i(r0());
        } catch (Throwable unused) {
        }
    }

    public final Intent r0() {
        String strD;
        if (this.q == null) {
            this.q = new Intent(this.b, (Class<?>) APSService.class);
        }
        try {
            strD = !TextUtils.isEmpty(AMapLocationClientOption.d()) ? AMapLocationClientOption.d() : yu2.j(this.b);
        } catch (Throwable th) {
            d23.h(th, "ALManager", "startServiceImpl p2");
            strD = "";
        }
        this.q.putExtra("a", strD);
        this.q.putExtra("b", yu2.f(this.b));
        this.q.putExtra("d", hi2.a());
        return this.q;
    }

    public final void s0() {
        try {
            StringBuilder sb = new StringBuilder();
            new kz().q("#2001");
            sb.append("模糊权限下不支持低功耗定位#2001");
            j23.p(null, 2153);
            lf lfVar = new lf("");
            lfVar.l0(20);
            lfVar.q0(sb.toString());
            d0(lfVar);
        } catch (Throwable th) {
            d23.h(th, "ALManager", "apsLocation:callback");
        }
    }

    public final void t0() {
        this.e.s(this.c);
        this.f.q(this.c);
        if (this.h && !this.c.n().equals(this.v)) {
            m0();
            j0();
        }
        this.v = this.c.n();
        if (this.x != null) {
            if (this.c.x()) {
                this.x.d(this.b, 0);
            } else {
                this.x.d(this.b, 1);
            }
            this.x.j(this.b, this.c);
        }
    }

    public final boolean u0() {
        if (l23.b0(this.b)) {
            if (h23.f(((Application) this.b.getApplicationContext()).getBaseContext(), "checkSelfPermission", "android.permission.FOREGROUND_SERVICE") != 0) {
                return false;
            }
        }
        return true;
    }

    public final void x(o03 o03Var, kz kzVar) {
        try {
            o03Var.j(this.b);
            o03Var.n(this.c);
            o03Var.s(kzVar);
        } catch (Throwable th) {
            d23.h(th, "ALManager", "initApsBase");
        }
    }

    public final boolean z() {
        return this.g;
    }
}
