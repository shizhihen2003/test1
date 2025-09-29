package defpackage;

import com.facebook.common.time.Clock;
import defpackage.v90;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes2.dex */
public final class k00 extends v90 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final k00 f;
    public static final long g;

    static {
        Long l;
        k00 k00Var = new k00();
        f = k00Var;
        u90.t(k00Var, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        g = timeUnit.toNanos(l.longValue());
    }

    @Override // defpackage.w90
    public Thread B() {
        Thread thread = _thread;
        return thread == null ? U() : thread;
    }

    @Override // defpackage.w90
    public void C(long j, v90.b bVar) {
        Y();
    }

    @Override // defpackage.v90
    public void I(Runnable runnable) {
        if (V()) {
            Y();
        }
        super.I(runnable);
    }

    public final synchronized void T() {
        if (W()) {
            debugStatus = 3;
            N();
            notifyAll();
        }
    }

    public final synchronized Thread U() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    public final boolean V() {
        return debugStatus == 4;
    }

    public final boolean W() {
        int i = debugStatus;
        return i == 2 || i == 3;
    }

    public final synchronized boolean X() {
        if (W()) {
            return false;
        }
        debugStatus = 1;
        notifyAll();
        return true;
    }

    public final void Y() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zL;
        vd2.a.d(this);
        g0.a();
        try {
            if (!X()) {
                if (zL) {
                    return;
                } else {
                    return;
                }
            }
            long j = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jY = y();
                if (jY == Clock.MAX_TIME) {
                    g0.a();
                    long jNanoTime = System.nanoTime();
                    if (j == Clock.MAX_TIME) {
                        j = g + jNanoTime;
                    }
                    long j2 = j - jNanoTime;
                    if (j2 <= 0) {
                        _thread = null;
                        T();
                        g0.a();
                        if (L()) {
                            return;
                        }
                        B();
                        return;
                    }
                    jY = xr1.f(jY, j2);
                } else {
                    j = Long.MAX_VALUE;
                }
                if (jY > 0) {
                    if (W()) {
                        _thread = null;
                        T();
                        g0.a();
                        if (L()) {
                            return;
                        }
                        B();
                        return;
                    }
                    g0.a();
                    LockSupport.parkNanos(this, jY);
                }
            }
        } finally {
            _thread = null;
            T();
            g0.a();
            if (!L()) {
                B();
            }
        }
    }

    @Override // defpackage.v90, defpackage.u90
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}
