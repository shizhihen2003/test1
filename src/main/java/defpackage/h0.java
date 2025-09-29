package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public abstract class h0 extends ho2 {
    private ScheduledFuture connectionLostCheckerFuture;
    private ScheduledExecutorService connectionLostCheckerService;
    private boolean reuseAddr;
    private boolean tcpNoDelay;
    private final a41 log = c41.i(h0.class);
    private long connectionLostTimeout = TimeUnit.SECONDS.toNanos(60);
    private boolean websocketRunning = false;
    private final Object syncConnectionLost = new Object();

    public class a implements Runnable {
        public ArrayList a = new ArrayList();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.clear();
            try {
                this.a.addAll(h0.this.getConnections());
                long jNanoTime = (long) (System.nanoTime() - (h0.this.connectionLostTimeout * 1.5d));
                Iterator it = this.a.iterator();
                while (it.hasNext()) {
                    h0.this.b((go2) it.next(), jNanoTime);
                }
            } catch (Exception unused) {
            }
            this.a.clear();
        }
    }

    public final void a() {
        ScheduledExecutorService scheduledExecutorService = this.connectionLostCheckerService;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
            this.connectionLostCheckerService = null;
        }
        ScheduledFuture scheduledFuture = this.connectionLostCheckerFuture;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.connectionLostCheckerFuture = null;
        }
    }

    public final void b(go2 go2Var, long j) {
        if (go2Var instanceof jo2) {
            jo2 jo2Var = (jo2) go2Var;
            if (jo2Var.q() < j) {
                this.log.c("Closing connection due to no pong received: {}", jo2Var);
                jo2Var.e(1006, "The connection was closed because the other endpoint did not respond with a pong in time. For more information check: https://github.com/TooTallNate/Java-WebSocket/wiki/Lost-connection-detection");
            } else if (jo2Var.B()) {
                jo2Var.J();
            } else {
                this.log.c("Trying to ping a non open connection: {}", jo2Var);
            }
        }
    }

    public final void c() {
        a();
        this.connectionLostCheckerService = Executors.newSingleThreadScheduledExecutor(new zc1("connectionLostChecker"));
        a aVar = new a();
        ScheduledExecutorService scheduledExecutorService = this.connectionLostCheckerService;
        long j = this.connectionLostTimeout;
        this.connectionLostCheckerFuture = scheduledExecutorService.scheduleAtFixedRate(aVar, j, j, TimeUnit.NANOSECONDS);
    }

    public int getConnectionLostTimeout() {
        int seconds;
        synchronized (this.syncConnectionLost) {
            seconds = (int) TimeUnit.NANOSECONDS.toSeconds(this.connectionLostTimeout);
        }
        return seconds;
    }

    public abstract Collection getConnections();

    public boolean isReuseAddr() {
        return this.reuseAddr;
    }

    public boolean isTcpNoDelay() {
        return this.tcpNoDelay;
    }

    public void setConnectionLostTimeout(int i) {
        synchronized (this.syncConnectionLost) {
            try {
                long nanos = TimeUnit.SECONDS.toNanos(i);
                this.connectionLostTimeout = nanos;
                if (nanos <= 0) {
                    this.log.g("Connection lost timer stopped");
                    a();
                    return;
                }
                if (this.websocketRunning) {
                    this.log.g("Connection lost timer restarted");
                    try {
                        Iterator it = new ArrayList(getConnections()).iterator();
                        while (it.hasNext()) {
                            go2 go2Var = (go2) it.next();
                            if (go2Var instanceof jo2) {
                                ((jo2) go2Var).M();
                            }
                        }
                    } catch (Exception e) {
                        this.log.a("Exception during connection lost restart", e);
                    }
                    c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setReuseAddr(boolean z) {
        this.reuseAddr = z;
    }

    public void setTcpNoDelay(boolean z) {
        this.tcpNoDelay = z;
    }

    public void startConnectionLostTimer() {
        synchronized (this.syncConnectionLost) {
            try {
                if (this.connectionLostTimeout <= 0) {
                    this.log.g("Connection lost timer deactivated");
                    return;
                }
                this.log.g("Connection lost timer started");
                this.websocketRunning = true;
                c();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void stopConnectionLostTimer() {
        synchronized (this.syncConnectionLost) {
            try {
                if (this.connectionLostCheckerService != null || this.connectionLostCheckerFuture != null) {
                    this.websocketRunning = false;
                    this.log.g("Connection lost timer stopped");
                    a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
