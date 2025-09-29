package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import cn.leancloud.im.v2.LCIMMessageStorage;
import com.autonavi.amap.mapcore2d.Inner_3dMap_location;
import com.hyphenate.chat.MessageEncoder;
import defpackage.os0;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class w23 {
    public static int n = 200;
    public static boolean o = true;
    public Context a;
    public Handler f;
    public os0 i;
    public q23 b = null;
    public x23 c = null;
    public b d = null;
    public Handler e = null;
    public boolean g = false;
    public boolean h = false;
    public final int j = 500;
    public final int k = 30;
    public JSONArray l = null;
    public Object m = new Object();

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            w23.this.d();
        }
    }

    public static class b extends HandlerThread {
        public b(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread
        public final void onLooperPrepared() {
            super.onLooperPrepared();
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                super.run();
            } catch (Throwable unused) {
            }
        }
    }

    public w23(Context context, Handler handler) {
        this.a = null;
        this.f = null;
        this.i = null;
        try {
            if (context == null) {
                throw new IllegalArgumentException("Context参数不能为null");
            }
            this.a = context.getApplicationContext();
            this.f = handler;
            this.i = new os0();
            h();
            g();
        } catch (Throwable th) {
            k33.b(th, "LocationService", "<init>");
        }
    }

    public final void a() {
        try {
            h();
            if (!this.i.e().equals(os0.a.Battery_Saving) && !this.g) {
                this.g = true;
                this.b.a();
            }
            Handler handler = this.e;
            if (handler != null) {
                handler.sendEmptyMessage(1);
            }
        } catch (Throwable th) {
            k33.b(th, "LocationService", "getLocation");
        }
    }

    public final void b(os0 os0Var) {
        this.i = os0Var;
        if (os0Var == null) {
            this.i = new os0();
        }
        x23 x23Var = this.c;
        if (x23Var != null) {
            x23Var.d(os0Var);
        }
    }

    public final void c(Inner_3dMap_location inner_3dMap_location) {
        try {
            if (o && inner_3dMap_location != null && inner_3dMap_location.k() == 0 && inner_3dMap_location.o() == 1) {
                if (this.l == null) {
                    this.l = new JSONArray();
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("lon", inner_3dMap_location.getLongitude());
                jSONObject.put(MessageEncoder.ATTR_LATITUDE, inner_3dMap_location.getLatitude());
                jSONObject.put("type", 0);
                jSONObject.put(LCIMMessageStorage.COLUMN_TIMESTAMP, o33.f());
                JSONArray jSONArrayPut = this.l.put(jSONObject);
                this.l = jSONArrayPut;
                if (jSONArrayPut.length() >= n) {
                    j();
                }
            }
        } catch (Throwable th) {
            k33.b(th, "LocationService", "recordOfflineLocLog");
        }
    }

    public final void d() {
        try {
            if (this.i.e().equals(os0.a.Battery_Saving) && this.g) {
                this.b.b();
                this.g = false;
            }
            Inner_3dMap_location inner_3dMap_locationD = this.b.c() ? this.b.d() : !this.i.e().equals(os0.a.Device_Sensors) ? this.c.b() : null;
            if (this.f != null && inner_3dMap_locationD != null) {
                Message messageObtain = Message.obtain();
                messageObtain.obj = inner_3dMap_locationD;
                messageObtain.what = 1;
                this.f.sendMessage(messageObtain);
            }
            c(inner_3dMap_locationD);
        } catch (Throwable th) {
            k33.b(th, "LocationService", "doGetLocation");
        }
    }

    public final void e() {
        this.g = false;
        try {
            l();
            q23 q23Var = this.b;
            if (q23Var != null) {
                q23Var.b();
            }
        } catch (Throwable th) {
            k33.b(th, "LocationService", "stopLocation");
        }
    }

    public final void f() {
        try {
            e();
            k();
            b bVar = this.d;
            if (bVar != null) {
                try {
                    m33.b(bVar, HandlerThread.class, "quitSafely", new Object[0]);
                } catch (Throwable unused) {
                    this.d.quit();
                }
            }
            this.d = null;
            this.c.g();
            this.g = false;
            this.h = false;
            j();
        } catch (Throwable th) {
            k33.b(th, "LocationService", "destroy");
        }
    }

    public final void g() {
        b bVar = new b("locServiceAction");
        this.d = bVar;
        bVar.setPriority(5);
        this.d.start();
        this.e = new a(this.d.getLooper());
    }

    public final void h() {
        try {
            if (this.i == null) {
                this.i = new os0();
            }
            if (this.h) {
                return;
            }
            this.b = new q23(this.a);
            x23 x23Var = new x23(this.a);
            this.c = x23Var;
            x23Var.d(this.i);
            i();
            this.h = true;
        } catch (Throwable th) {
            k33.b(th, "LocationService", "init");
        }
    }

    public final void i() {
        try {
            o = n33.g(this.a, "maploc", "ue");
            int iA = n33.a(this.a, "maploc", "opn");
            n = iA;
            if (iA > 500) {
                n = 500;
            }
            if (n < 30) {
                n = 30;
            }
        } catch (Throwable th) {
            k33.b(th, "LocationService", "getSPConfig");
        }
    }

    public final synchronized void j() {
        try {
            JSONArray jSONArray = this.l;
            if (jSONArray != null && jSONArray.length() > 0) {
                qx2.d(new px2(this.a, k33.d(), this.l.toString()), this.a);
                this.l = null;
            }
        } catch (Throwable th) {
            k33.b(th, "LocationService", "writeOfflineLog");
        }
    }

    public final void k() {
        synchronized (this.m) {
            try {
                Handler handler = this.e;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                this.e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l() {
        synchronized (this.m) {
            try {
                Handler handler = this.e;
                if (handler != null) {
                    handler.removeMessages(1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
