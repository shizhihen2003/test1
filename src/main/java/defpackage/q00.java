package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class q00 extends ia0 implements Executor {
    public static final q00 b = new q00();
    public static final yx c = vi2.a.limitedParallelism(db2.d("kotlinx.coroutines.io.parallelism", xr1.c(64, bb2.a()), 0, 0, 12, null));

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // defpackage.yx
    public void dispatch(wx wxVar, Runnable runnable) {
        c.dispatch(wxVar, runnable);
    }

    @Override // defpackage.yx
    public void dispatchYield(wx wxVar, Runnable runnable) {
        c.dispatchYield(wxVar, runnable);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        dispatch(p80.a, runnable);
    }

    @Override // defpackage.yx
    public yx limitedParallelism(int i) {
        return vi2.a.limitedParallelism(i);
    }

    @Override // defpackage.yx
    public String toString() {
        return "Dispatchers.IO";
    }
}
