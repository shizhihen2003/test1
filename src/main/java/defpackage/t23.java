package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.autonavi.amap.mapcore2d.Inner_3dMap_location;
import defpackage.os0;
import java.util.ArrayList;
import java.util.Iterator;
import okhttp3.internal.ws.WebSocketProtocol;

/* loaded from: classes.dex */
public class t23 implements ns0 {
    public Context a;
    public ArrayList b = new ArrayList();
    public Object c = new Object();
    public Handler d = null;
    public a e = null;
    public Handler f = null;
    public os0 g = new os0();
    public w23 h = null;
    public os0.a i = os0.a.Hight_Accuracy;
    public boolean j = false;

    public static class a extends HandlerThread {
        public t23 a;

        public a(String str, t23 t23Var) {
            super(str);
            this.a = t23Var;
        }

        @Override // android.os.HandlerThread
        public final void onLooperPrepared() {
            try {
                t23 t23Var = this.a;
                t23 t23Var2 = this.a;
                t23Var.h = new w23(t23Var2.a, t23Var2.d);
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

    public t23(Context context) {
        this.a = null;
        if (context == null) {
            throw new IllegalArgumentException("Context参数不能为null");
        }
        this.a = context.getApplicationContext();
        p();
    }

    @Override // defpackage.ns0
    public void a(ms0 ms0Var) {
        try {
            h(1002, ms0Var, 0L);
        } catch (Throwable th) {
            k33.b(th, "MapLocationManager", "setLocationListener");
        }
    }

    @Override // defpackage.ns0
    public void b(os0 os0Var) {
        try {
            h(1001, os0Var, 0L);
        } catch (Throwable th) {
            k33.b(th, "LocationClientManager", "setLocationOption");
        }
    }

    @Override // defpackage.ns0
    public void c() {
        try {
            h(1004, null, 0L);
        } catch (Throwable th) {
            k33.b(th, "MapLocationManager", "startLocation");
        }
    }

    @Override // defpackage.ns0
    public void d() {
        try {
            h(1006, null, 0L);
        } catch (Throwable th) {
            k33.b(th, "MapLocationManager", "stopLocation");
        }
    }

    @Override // defpackage.ns0
    public void destroy() {
        try {
            h(1007, null, 0L);
        } catch (Throwable th) {
            k33.b(th, "MapLocationManager", "stopLocation");
        }
    }

    public final Handler e(Looper looper) {
        u23 u23Var;
        synchronized (this.c) {
            u23Var = new u23(looper, this);
            this.f = u23Var;
        }
        return u23Var;
    }

    public final void f() {
        try {
            if (this.j) {
                return;
            }
            this.j = true;
            h(WebSocketProtocol.CLOSE_NO_STATUS_CODE, null, 0L);
        } catch (Throwable th) {
            k33.b(th, "MapLocationManager", "doStartLocation");
        }
    }

    public final void g(int i) {
        synchronized (this.c) {
            try {
                Handler handler = this.f;
                if (handler != null) {
                    handler.removeMessages(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(int i, Object obj, long j) {
        synchronized (this.c) {
            try {
                if (this.f != null) {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i;
                    messageObtain.obj = obj;
                    this.f.sendMessageDelayed(messageObtain, j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(ms0 ms0Var) {
        try {
            if (ms0Var == null) {
                throw new IllegalArgumentException("listener参数不能为null");
            }
            if (this.b == null) {
                this.b = new ArrayList();
            }
            if (this.b.contains(ms0Var)) {
                return;
            }
            this.b.add(ms0Var);
        } catch (Throwable th) {
            k33.b(th, "MapLocationManager", "doSetLocationListener");
        }
    }

    public final void j(os0 os0Var) {
        this.g = os0Var;
        if (os0Var == null) {
            this.g = new os0();
        }
        w23 w23Var = this.h;
        if (w23Var != null) {
            w23Var.b(this.g);
        }
        if (this.j && !this.i.equals(os0Var.e())) {
            n();
            f();
        }
        this.i = this.g.e();
    }

    public final void k(Inner_3dMap_location inner_3dMap_location) {
        if (inner_3dMap_location != null) {
            try {
                if (z23.c(inner_3dMap_location)) {
                    r23.b = inner_3dMap_location;
                }
            } catch (Throwable th) {
                k33.b(th, "MapLocationManager", "callBackLocation");
                return;
            }
        }
        if (this.j) {
            if (!"gps".equalsIgnoreCase(inner_3dMap_location.getProvider())) {
                inner_3dMap_location.setProvider("lbs");
            }
            inner_3dMap_location.setAltitude(o33.n(inner_3dMap_location.getAltitude()));
            inner_3dMap_location.setBearing(o33.b(inner_3dMap_location.getBearing()));
            inner_3dMap_location.setSpeed(o33.b(inner_3dMap_location.getSpeed()));
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                try {
                    ((ms0) it.next()).b(inner_3dMap_location);
                } catch (Throwable unused) {
                }
            }
        }
        if (this.g.i()) {
            n();
        }
    }

    public final void l() {
        try {
            w23 w23Var = this.h;
            if (w23Var != null) {
                w23Var.a();
            }
        } catch (Throwable th) {
            try {
                k33.b(th, "MapLocationManager", "doGetLocation");
                if (this.g.i()) {
                    return;
                }
                h(WebSocketProtocol.CLOSE_NO_STATUS_CODE, null, this.g.d() >= 1000 ? this.g.d() : 1000L);
            } finally {
                if (!this.g.i()) {
                    h(WebSocketProtocol.CLOSE_NO_STATUS_CODE, null, this.g.d() >= 1000 ? this.g.d() : 1000L);
                }
            }
        }
    }

    public final void m(ms0 ms0Var) {
        if (ms0Var != null) {
            try {
                if (!this.b.isEmpty() && this.b.contains(ms0Var)) {
                    this.b.remove(ms0Var);
                }
            } catch (Throwable th) {
                k33.b(th, "MapLocationManager", "doUnregisterListener");
                return;
            }
        }
        if (this.b.isEmpty()) {
            n();
        }
    }

    public final void n() {
        try {
            this.j = false;
            g(1004);
            g(WebSocketProtocol.CLOSE_NO_STATUS_CODE);
            w23 w23Var = this.h;
            if (w23Var != null) {
                w23Var.e();
            }
        } catch (Throwable th) {
            k33.b(th, "MapLocationManager", "doStopLocation");
        }
    }

    public final void o() {
        n();
        w23 w23Var = this.h;
        if (w23Var != null) {
            w23Var.f();
        }
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            arrayList.clear();
            this.b = null;
        }
        q();
        a aVar = this.e;
        if (aVar != null) {
            try {
                m33.b(aVar, HandlerThread.class, "quitSafely", new Object[0]);
            } catch (Throwable unused) {
                this.e.quit();
            }
        }
        this.e = null;
        Handler handler = this.d;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.d = null;
        }
    }

    public final void p() {
        try {
            this.d = Looper.myLooper() == null ? new v23(this.a.getMainLooper(), this) : new v23(this);
        } catch (Throwable th) {
            k33.b(th, "MapLocationManager", "initResultHandler");
        }
        try {
            a aVar = new a("locaitonClientActionThread", this);
            this.e = aVar;
            aVar.setPriority(5);
            this.e.start();
            this.f = e(this.e.getLooper());
        } catch (Throwable th2) {
            k33.b(th2, "MapLocationManager", "initActionThreadAndActionHandler");
        }
    }

    public final void q() {
        synchronized (this.c) {
            try {
                Handler handler = this.f;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                this.f = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
