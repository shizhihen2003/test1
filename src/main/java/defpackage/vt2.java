package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ServiceInfo;

/* loaded from: classes.dex */
public final class vt2 {
    public Context a;
    public ns0 b = null;
    public Object c = null;
    public boolean d = false;
    public r23 e;
    public lv2 f;

    public vt2(Context context) {
        this.e = null;
        this.f = null;
        try {
            this.f = z23.a();
        } catch (Throwable unused) {
        }
        this.e = new r23();
        d(context);
    }

    public static ns0 e(Context context) {
        ns0 t23Var;
        try {
            mv2.u("YY29tLmFtYXAuYXBpLndyYXBwZXIuSW5uZXJfM2RNYXBfbG9jYXRpb25NYW5hZ2VyV3JhcHBlcg==");
            t23Var = (ns0) sw2.a();
        } catch (Throwable unused) {
            t23Var = new t23(context);
        }
        return t23Var == null ? new t23(context) : t23Var;
    }

    public final void a() {
        try {
            if (this.d) {
                ((d) this.c).e();
            } else {
                this.b.c();
            }
        } catch (Throwable th) {
            k33.b(th, "AMapLocationClient", "startLocation");
        }
    }

    public final void b(ms0 ms0Var) {
        try {
            if (this.d) {
                this.e.c(this.c, ms0Var);
            } else {
                this.b.a(ms0Var);
            }
        } catch (Throwable th) {
            k33.b(th, "AMapLocationClient", "setLocationListener");
        }
    }

    public final void c(os0 os0Var) {
        try {
            if (os0Var == null) {
                throw new IllegalArgumentException("LocationManagerOption参数不能为null");
            }
            if (this.d) {
                r23.d(this.c, os0Var);
            } else {
                this.b.b(os0Var);
            }
        } catch (Throwable th) {
            k33.b(th, "AMapLocationClient", "setLocationOption");
        }
    }

    public final void d(Context context) {
        ServiceInfo serviceInfo;
        try {
            if (context == null) {
                throw new IllegalArgumentException("Context参数不能为null");
            }
            this.a = context.getApplicationContext();
            try {
                try {
                    serviceInfo = this.a.getPackageManager().getServiceInfo(new ComponentName(this.a, "com.amap.api.location.APSService"), 128);
                } catch (Throwable unused) {
                    serviceInfo = null;
                }
                if (serviceInfo != null) {
                    this.d = true;
                }
            } catch (Throwable unused2) {
                this.d = false;
            }
            if (this.d) {
                this.c = new d(this.a);
            } else {
                this.b = e(this.a);
            }
        } catch (Throwable th) {
            k33.b(th, "AMapLocationClient", "AMapLocationClient 1");
        }
    }

    public final void f() {
        try {
            if (this.d) {
                ((d) this.c).f();
            } else {
                this.b.d();
            }
        } catch (Throwable th) {
            k33.b(th, "AMapLocationClient", "stopLocation");
        }
    }

    public final void g() {
        try {
            if (this.d) {
                ((d) this.c).b();
            } else {
                this.b.destroy();
            }
            if (this.e != null) {
                this.e = null;
            }
        } catch (Throwable th) {
            k33.b(th, "AMapLocationClient", "onDestroy");
        }
    }
}
