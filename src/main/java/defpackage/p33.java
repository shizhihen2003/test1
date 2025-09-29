package defpackage;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public abstract class p33 {
    public int e;
    public int f;
    public Handler a = null;
    public int b = 0;
    public boolean c = false;
    public boolean d = true;
    public Runnable g = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() throws InterruptedException {
            p33.this.o();
            if (!p33.this.l()) {
                if (p33.this.a != null) {
                    p33.this.a.removeCallbacks(this);
                }
                p33.e(p33.this);
                if (p33.this.d) {
                    p33.this.f();
                    return;
                } else {
                    p33.this.d();
                    return;
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            p33.this.a();
            p33.this.p();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            int i = p33.this.f;
            if (jCurrentTimeMillis2 < i) {
                try {
                    Thread.sleep(i - jCurrentTimeMillis2);
                } catch (InterruptedException e) {
                    ut2.j(e, "AnimBase", "run");
                }
            }
        }
    }

    public p33(int i, int i2) {
        this.e = i;
        this.f = i2;
    }

    public static /* synthetic */ Handler e(p33 p33Var) {
        p33Var.a = null;
        return null;
    }

    private void n() {
        this.c = false;
    }

    public abstract void a();

    public abstract void d();

    public abstract void f();

    public final void g() {
        if (!l()) {
            this.a = new Handler(Looper.getMainLooper());
            this.c = true;
            this.d = false;
            this.b = 0;
        }
        p();
    }

    public final void i() {
        w33.a().c();
        n();
        this.g.run();
    }

    public final void k() {
        this.c = false;
    }

    public final boolean l() {
        return this.c;
    }

    public final void m() {
        this.d = true;
    }

    public final void o() {
        int i = this.b + this.f;
        this.b = i;
        int i2 = this.e;
        if (i2 == -1 || i <= i2) {
            return;
        }
        n();
        m();
    }

    public final void p() {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(this.g);
        }
    }
}
