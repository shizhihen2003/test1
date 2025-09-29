package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class xe2 implements yn0 {
    public static final Handler h = new Handler(Looper.getMainLooper());
    public Application a;
    public w2 b;
    public WeakReference c;
    public zn0 d;
    public volatile CharSequence e;
    public final Runnable f = new a();
    public final Runnable g = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            wn0 wn0Var = xe2.this.c != null ? (wn0) xe2.this.c.get() : null;
            if (wn0Var != null) {
                wn0Var.cancel();
            }
            xe2 xe2Var = xe2.this;
            wn0 wn0VarI = xe2Var.i(xe2Var.a);
            xe2.this.c = new WeakReference(wn0VarI);
            xe2 xe2Var2 = xe2.this;
            wn0VarI.setDuration(xe2Var2.j(xe2Var2.e));
            wn0VarI.setText(xe2.this.e);
            wn0VarI.show();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            wn0 wn0Var = xe2.this.c != null ? (wn0) xe2.this.c.get() : null;
            if (wn0Var == null) {
                return;
            }
            wn0Var.cancel();
        }
    }

    @Override // defpackage.yn0
    public void a(zn0 zn0Var) {
        this.d = zn0Var;
    }

    @Override // defpackage.yn0
    public void b(Application application) {
        this.a = application;
        this.b = w2.b(application);
    }

    @Override // defpackage.yn0
    public void c(CharSequence charSequence, long j) {
        this.e = charSequence;
        Handler handler = h;
        handler.removeCallbacks(this.f);
        handler.postDelayed(this.f, j + 200);
    }

    public boolean h(Context context) {
        return ((NotificationManager) context.getSystemService(NotificationManager.class)).areNotificationsEnabled();
    }

    public wn0 i(Application application) {
        Activity activityA = this.b.a();
        int i = Build.VERSION.SDK_INT;
        wn0 jq2Var = Settings.canDrawOverlays(application) ? new jq2(application) : activityA != null ? new x2(activityA) : i == 25 ? new qz1(application) : (i >= 29 || h(application)) ? new eb2(application) : new of1(application);
        if ((jq2Var instanceof cz) || i < 30 || application.getApplicationInfo().targetSdkVersion < 30) {
            jq2Var.setView(this.d.c(application));
            jq2Var.setGravity(this.d.a(), this.d.e(), this.d.f());
            jq2Var.setMargin(this.d.b(), this.d.d());
        }
        return jq2Var;
    }

    public int j(CharSequence charSequence) {
        return charSequence.length() > 20 ? 1 : 0;
    }
}
