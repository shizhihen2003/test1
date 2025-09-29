package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes2.dex */
public final class to extends ru {
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(to.class, "_resumed");
    private volatile /* synthetic */ int _resumed;

    public to(fx fxVar, Throwable th, boolean z) {
        if (th == null) {
            th = new CancellationException("Continuation " + fxVar + " was cancelled normally");
        }
        super(th, z);
        this._resumed = 0;
    }

    public final boolean c() {
        return c.compareAndSet(this, 0, 1);
    }
}
