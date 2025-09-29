package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes2.dex */
public final class lq2 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(lq2.class, Object.class, "lastScheduledTask");
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(lq2.class, "producerIndex");
    public static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(lq2.class, "consumerIndex");
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(lq2.class, "blockingTasksInBuffer");
    public final AtomicReferenceArray a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ Object lastScheduledTask = null;
    private volatile /* synthetic */ int producerIndex = 0;
    private volatile /* synthetic */ int consumerIndex = 0;
    private volatile /* synthetic */ int blockingTasksInBuffer = 0;

    public static /* synthetic */ yb2 b(lq2 lq2Var, yb2 yb2Var, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return lq2Var.a(yb2Var, z);
    }

    public final yb2 a(yb2 yb2Var, boolean z) {
        if (z) {
            return c(yb2Var);
        }
        yb2 yb2Var2 = (yb2) b.getAndSet(this, yb2Var);
        if (yb2Var2 == null) {
            return null;
        }
        return c(yb2Var2);
    }

    public final yb2 c(yb2 yb2Var) {
        if (yb2Var.b.b() == 1) {
            e.incrementAndGet(this);
        }
        if (e() == 127) {
            return yb2Var;
        }
        int i = this.producerIndex & 127;
        while (this.a.get(i) != null) {
            Thread.yield();
        }
        this.a.lazySet(i, yb2Var);
        c.incrementAndGet(this);
        return null;
    }

    public final void d(yb2 yb2Var) {
        if (yb2Var == null || yb2Var.b.b() != 1) {
            return;
        }
        e.decrementAndGet(this);
    }

    public final int e() {
        return this.producerIndex - this.consumerIndex;
    }

    public final int f() {
        return this.lastScheduledTask != null ? e() + 1 : e();
    }

    public final void g(xj0 xj0Var) {
        yb2 yb2Var = (yb2) b.getAndSet(this, null);
        if (yb2Var != null) {
            xj0Var.a(yb2Var);
        }
        while (j(xj0Var)) {
        }
    }

    public final yb2 h() {
        yb2 yb2Var = (yb2) b.getAndSet(this, null);
        return yb2Var == null ? i() : yb2Var;
    }

    public final yb2 i() {
        yb2 yb2Var;
        while (true) {
            int i = this.consumerIndex;
            if (i - this.producerIndex == 0) {
                return null;
            }
            int i2 = i & 127;
            if (d.compareAndSet(this, i, i + 1) && (yb2Var = (yb2) this.a.getAndSet(i2, null)) != null) {
                d(yb2Var);
                return yb2Var;
            }
        }
    }

    public final boolean j(xj0 xj0Var) {
        yb2 yb2VarI = i();
        if (yb2VarI == null) {
            return false;
        }
        xj0Var.a(yb2VarI);
        return true;
    }

    public final long k(lq2 lq2Var) {
        int i = lq2Var.producerIndex;
        AtomicReferenceArray atomicReferenceArray = lq2Var.a;
        for (int i2 = lq2Var.consumerIndex; i2 != i; i2++) {
            int i3 = i2 & 127;
            if (lq2Var.blockingTasksInBuffer == 0) {
                break;
            }
            yb2 yb2Var = (yb2) atomicReferenceArray.get(i3);
            if (yb2Var != null && yb2Var.b.b() == 1 && kq2.a(atomicReferenceArray, i3, yb2Var, null)) {
                e.decrementAndGet(lq2Var);
                b(this, yb2Var, false, 2, null);
                return -1L;
            }
        }
        return m(lq2Var, true);
    }

    public final long l(lq2 lq2Var) {
        yb2 yb2VarI = lq2Var.i();
        if (yb2VarI == null) {
            return m(lq2Var, false);
        }
        b(this, yb2VarI, false, 2, null);
        return -1L;
    }

    public final long m(lq2 lq2Var, boolean z) {
        yb2 yb2Var;
        do {
            yb2Var = (yb2) lq2Var.lastScheduledTask;
            if (yb2Var == null) {
                return -2L;
            }
            if (z && yb2Var.b.b() != 1) {
                return -2L;
            }
            long jA = jc2.e.a() - yb2Var.a;
            long j = jc2.a;
            if (jA < j) {
                return j - jA;
            }
        } while (!a0.a(b, lq2Var, yb2Var, null));
        b(this, yb2Var, false, 2, null);
        return -1L;
    }
}
