package defpackage;

import android.graphics.drawable.Drawable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public class zw1 implements pi0, ax1 {
    public static final a n = new a();
    public final int a;
    public final int b;
    public final boolean c;
    public final a d;
    public Object e;
    public vw1 f;
    public boolean g;
    public boolean i;
    public boolean j;
    public rj0 m;

    public static class a {
        public void a(Object obj) {
            obj.notifyAll();
        }

        public void b(Object obj, long j) throws InterruptedException {
            obj.wait(j);
        }
    }

    public zw1(int i, int i2) {
        this(i, i2, true, n);
    }

    @Override // defpackage.p11
    public void a() {
    }

    @Override // defpackage.rb2
    public void b(x42 x42Var) {
        x42Var.f(this.a, this.b);
    }

    @Override // defpackage.ax1
    public synchronized boolean c(rj0 rj0Var, Object obj, rb2 rb2Var, boolean z) {
        this.j = true;
        this.m = rj0Var;
        this.d.a(this);
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.g = true;
                this.d.a(this);
                vw1 vw1Var = null;
                if (z) {
                    vw1 vw1Var2 = this.f;
                    this.f = null;
                    vw1Var = vw1Var2;
                }
                if (vw1Var != null) {
                    vw1Var.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.rb2
    public synchronized void d(Object obj, eg2 eg2Var) {
    }

    @Override // defpackage.rb2
    public synchronized void e(vw1 vw1Var) {
        this.f = vw1Var;
    }

    @Override // defpackage.rb2
    public void f(x42 x42Var) {
    }

    @Override // defpackage.ax1
    public synchronized boolean g(Object obj, Object obj2, rb2 rb2Var, mz mzVar, boolean z) {
        this.i = true;
        this.e = obj;
        this.d.a(this);
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        try {
            return m(null);
        } catch (TimeoutException e) {
            throw new AssertionError(e);
        }
    }

    @Override // defpackage.rb2
    public synchronized void h(Drawable drawable) {
    }

    @Override // defpackage.p11
    public void i() {
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.g;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0012  */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean isDone() {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.g     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L12
            boolean r0 = r1.i     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L12
            boolean r0 = r1.j     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto Le
            goto L12
        Le:
            r0 = 0
            goto L13
        L10:
            r0 = move-exception
            goto L15
        L12:
            r0 = 1
        L13:
            monitor-exit(r1)
            return r0
        L15:
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.isDone():boolean");
    }

    @Override // defpackage.rb2
    public void j(Drawable drawable) {
    }

    @Override // defpackage.rb2
    public synchronized vw1 k() {
        return this.f;
    }

    @Override // defpackage.rb2
    public void l(Drawable drawable) {
    }

    public final synchronized Object m(Long l) {
        try {
            if (this.c && !isDone()) {
                ck2.a();
            }
            if (this.g) {
                throw new CancellationException();
            }
            if (this.j) {
                throw new ExecutionException(this.m);
            }
            if (this.i) {
                return this.e;
            }
            if (l == null) {
                this.d.b(this, 0L);
            } else if (l.longValue() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jLongValue = l.longValue() + jCurrentTimeMillis;
                while (!isDone() && jCurrentTimeMillis < jLongValue) {
                    this.d.b(this, jLongValue - jCurrentTimeMillis);
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            if (this.j) {
                throw new ExecutionException(this.m);
            }
            if (this.g) {
                throw new CancellationException();
            }
            if (!this.i) {
                throw new TimeoutException();
            }
            return this.e;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.p11
    public void onStart() {
    }

    public String toString() {
        vw1 vw1Var;
        String str;
        String str2 = super.toString() + "[status=";
        synchronized (this) {
            try {
                vw1Var = null;
                if (this.g) {
                    str = "CANCELLED";
                } else if (this.j) {
                    str = "FAILURE";
                } else if (this.i) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    vw1Var = this.f;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (vw1Var == null) {
            return str2 + str + "]";
        }
        return str2 + str + ", request=[" + vw1Var + "]]";
    }

    public zw1(int i, int i2, boolean z, a aVar) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = aVar;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return m(Long.valueOf(timeUnit.toMillis(j)));
    }
}
