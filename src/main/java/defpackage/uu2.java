package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Messenger;

/* loaded from: classes.dex */
public final class uu2 {
    public hu2 a;
    public Context b;
    public Messenger c = null;

    public uu2(Context context) {
        this.a = null;
        this.b = null;
        this.b = context.getApplicationContext();
        this.a = new hu2(this.b);
    }

    public final IBinder a(Intent intent) {
        this.a.w(intent);
        this.a.d(intent);
        Messenger messenger = new Messenger(this.a.s());
        this.c = messenger;
        return messenger.getBinder();
    }

    public final void b() {
        try {
            hu2.C();
            this.a.q = l23.A();
            this.a.r = l23.f();
            this.a.c();
        } catch (Throwable th) {
            d23.h(th, "ApsServiceCore", "onCreate");
        }
    }

    public final int c() {
        hu2 hu2Var = this.a;
        return (hu2Var == null || hu2Var.y.A()) ? 0 : 2;
    }

    public final void d() {
        try {
            hu2 hu2Var = this.a;
            if (hu2Var != null) {
                hu2Var.s().sendEmptyMessage(11);
            }
        } catch (Throwable th) {
            d23.h(th, "ApsServiceCore", "onDestroy");
        }
    }
}
