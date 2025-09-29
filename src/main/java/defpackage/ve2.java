package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.Toast;

/* loaded from: classes2.dex */
public final class ve2 {
    public static final Handler h = new Handler(Looper.getMainLooper());
    public final cz a;
    public iq2 b;
    public final String c;
    public boolean d;
    public boolean e;
    public final Runnable f;
    public final Runnable g;

    public class a implements Runnable {
        public a() {
        }

        public final /* synthetic */ void b() {
            ve2.this.g();
        }

        @Override // java.lang.Runnable
        public void run() {
            WindowManager windowManagerA = ve2.this.b.a();
            if (windowManagerA == null) {
                return;
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.height = -2;
            layoutParams.width = -2;
            layoutParams.format = -3;
            layoutParams.flags = 152;
            layoutParams.packageName = ve2.this.c;
            layoutParams.gravity = ve2.this.a.d();
            layoutParams.x = ve2.this.a.j();
            layoutParams.y = ve2.this.a.k();
            layoutParams.verticalMargin = ve2.this.a.h();
            layoutParams.horizontalMargin = ve2.this.a.e();
            layoutParams.windowAnimations = ve2.this.a.b();
            if (ve2.this.e) {
                if (Build.VERSION.SDK_INT >= 26) {
                    layoutParams.type = 2038;
                } else {
                    layoutParams.type = 2003;
                }
            }
            try {
                windowManagerA.addView(ve2.this.a.i(), layoutParams);
                ve2.h.postDelayed(new Runnable() { // from class: ue2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.b();
                    }
                }, ve2.this.a.c() == 1 ? ve2.this.a.f() : ve2.this.a.g());
                ve2.this.b.b(ve2.this);
                ve2.this.j(true);
                ve2 ve2Var = ve2.this;
                ve2Var.l(ve2Var.a.i());
            } catch (WindowManager.BadTokenException e) {
                e = e;
                e.printStackTrace();
            } catch (IllegalStateException e2) {
                e = e2;
                e.printStackTrace();
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WindowManager windowManagerA;
            try {
                try {
                    windowManagerA = ve2.this.b.a();
                } catch (IllegalArgumentException e) {
                    e.printStackTrace();
                }
                if (windowManagerA == null) {
                    return;
                }
                windowManagerA.removeViewImmediate(ve2.this.a.i());
            } finally {
                ve2.this.b.c();
                ve2.this.j(false);
            }
        }
    }

    public ve2(Activity activity, cz czVar) {
        this((Context) activity, czVar);
        this.e = false;
        this.b = new iq2(activity);
    }

    public void g() {
        if (i()) {
            Handler handler = h;
            handler.removeCallbacks(this.f);
            if (h()) {
                this.g.run();
            } else {
                handler.removeCallbacks(this.g);
                handler.post(this.g);
            }
        }
    }

    public final boolean h() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public boolean i() {
        return this.d;
    }

    public void j(boolean z) {
        this.d = z;
    }

    public void k() {
        if (i()) {
            return;
        }
        if (h()) {
            this.f.run();
            return;
        }
        Handler handler = h;
        handler.removeCallbacks(this.f);
        handler.post(this.f);
    }

    public final void l(View view) {
        Context context = view.getContext();
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(64);
            accessibilityEventObtain.setClassName(Toast.class.getName());
            accessibilityEventObtain.setPackageName(context.getPackageName());
            view.dispatchPopulateAccessibilityEvent(accessibilityEventObtain);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    public ve2(Application application, cz czVar) {
        this((Context) application, czVar);
        this.e = true;
        this.b = new iq2(application);
    }

    public ve2(Context context, cz czVar) {
        this.f = new a();
        this.g = new b();
        this.a = czVar;
        this.c = context.getPackageName();
    }
}
