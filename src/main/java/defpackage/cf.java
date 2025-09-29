package defpackage;

import com.facebook.common.time.Clock;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes2.dex */
public final class cf extends q {
    public final Thread c;
    public final u90 d;

    public cf(wx wxVar, Thread thread, u90 u90Var) {
        super(wxVar, true, true);
        this.c = thread;
        this.d = u90Var;
    }

    public final Object B0() throws Throwable {
        g0.a();
        try {
            u90 u90Var = this.d;
            if (u90Var != null) {
                u90.t(u90Var, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    u90 u90Var2 = this.d;
                    long jY = u90Var2 != null ? u90Var2.y() : Clock.MAX_TIME;
                    if (X()) {
                        u90 u90Var3 = this.d;
                        if (u90Var3 != null) {
                            u90.i(u90Var3, false, 1, null);
                        }
                        g0.a();
                        Object objH = py0.h(R());
                        ru ruVar = objH instanceof ru ? (ru) objH : null;
                        if (ruVar == null) {
                            return objH;
                        }
                        throw ruVar.a;
                    }
                    g0.a();
                    LockSupport.parkNanos(this, jY);
                } catch (Throwable th) {
                    u90 u90Var4 = this.d;
                    if (u90Var4 != null) {
                        u90.i(u90Var4, false, 1, null);
                    }
                    throw th;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            z(interruptedException);
            throw interruptedException;
        } catch (Throwable th2) {
            g0.a();
            throw th2;
        }
    }

    @Override // defpackage.oy0
    public boolean Y() {
        return true;
    }

    @Override // defpackage.oy0
    public void y(Object obj) {
        if (rt0.a(Thread.currentThread(), this.c)) {
            return;
        }
        Thread thread = this.c;
        g0.a();
        LockSupport.unpark(thread);
    }
}
