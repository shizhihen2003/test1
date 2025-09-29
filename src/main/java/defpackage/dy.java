package defpackage;

import com.cofbro.hymvvmutils.base.RetrofitCreator;
import com.facebook.common.time.Clock;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes2.dex */
public final class dy implements Executor, Closeable {
    private volatile /* synthetic */ int _isTerminated;
    public final int a;
    public final int b;
    public final long c;
    volatile /* synthetic */ long controlState;
    public final String d;
    public final xj0 e;
    public final xj0 f;
    public final kx1 g;
    private volatile /* synthetic */ long parkedWorkersStack;
    public static final a i = new a(null);
    public static final ha2 p = new ha2("NOT_IN_STACK");
    public static final /* synthetic */ AtomicLongFieldUpdater j = AtomicLongFieldUpdater.newUpdater(dy.class, "parkedWorkersStack");
    public static final /* synthetic */ AtomicLongFieldUpdater m = AtomicLongFieldUpdater.newUpdater(dy.class, "controlState");
    public static final /* synthetic */ AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(dy.class, "_isTerminated");

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.values().length];
            iArr[d.PARKING.ordinal()] = 1;
            iArr[d.BLOCKING.ordinal()] = 2;
            iArr[d.CPU_ACQUIRED.ordinal()] = 3;
            iArr[d.DORMANT.ordinal()] = 4;
            iArr[d.TERMINATED.ordinal()] = 5;
            a = iArr;
        }
    }

    public enum d {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    public dy(int i2, int i3, long j2, String str) {
        this.a = i2;
        this.b = i3;
        this.c = j2;
        this.d = str;
        if (i2 < 1) {
            throw new IllegalArgumentException(("Core pool size " + i2 + " should be at least 1").toString());
        }
        if (i3 < i2) {
            throw new IllegalArgumentException(("Max pool size " + i3 + " should be greater than or equals to core pool size " + i2).toString());
        }
        if (i3 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i3 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j2 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j2 + " must be positive").toString());
        }
        this.e = new xj0();
        this.f = new xj0();
        this.parkedWorkersStack = 0L;
        this.g = new kx1(i2 + 1);
        this.controlState = i2 << 42;
        this._isTerminated = 0;
    }

    public static /* synthetic */ void g(dy dyVar, Runnable runnable, cc2 cc2Var, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            cc2Var = jc2.f;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        dyVar.f(runnable, cc2Var, z);
    }

    public static /* synthetic */ boolean s(dy dyVar, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = dyVar.controlState;
        }
        return dyVar.r(j2);
    }

    public final boolean a(yb2 yb2Var) {
        return yb2Var.b.b() == 1 ? this.f.a(yb2Var) : this.e.a(yb2Var);
    }

    public final int b() {
        synchronized (this.g) {
            if (isTerminated()) {
                return -1;
            }
            long j2 = this.controlState;
            int i2 = (int) (j2 & 2097151);
            int iC = xr1.c(i2 - ((int) ((j2 & 4398044413952L) >> 21)), 0);
            if (iC >= this.a) {
                return 0;
            }
            if (i2 >= this.b) {
                return 0;
            }
            int i3 = ((int) (this.controlState & 2097151)) + 1;
            if (i3 <= 0 || this.g.b(i3) != null) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            c cVar = new c(this, i3);
            this.g.c(i3, cVar);
            if (i3 != ((int) (2097151 & m.incrementAndGet(this)))) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            cVar.start();
            return iC + 1;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        n(RetrofitCreator.Config.DEFAULT_TIMEOUT);
    }

    public final yb2 d(Runnable runnable, cc2 cc2Var) {
        long jA = jc2.e.a();
        if (!(runnable instanceof yb2)) {
            return new gc2(runnable, jA, cc2Var);
        }
        yb2 yb2Var = (yb2) runnable;
        yb2Var.a = jA;
        yb2Var.b = cc2Var;
        return yb2Var;
    }

    public final c e() {
        Thread threadCurrentThread = Thread.currentThread();
        c cVar = threadCurrentThread instanceof c ? (c) threadCurrentThread : null;
        if (cVar == null || !rt0.a(dy.this, this)) {
            return null;
        }
        return cVar;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        g(this, runnable, null, false, 6, null);
    }

    public final void f(Runnable runnable, cc2 cc2Var, boolean z) {
        g0.a();
        yb2 yb2VarD = d(runnable, cc2Var);
        c cVarE = e();
        yb2 yb2VarQ = q(cVarE, yb2VarD, z);
        if (yb2VarQ != null && !a(yb2VarQ)) {
            throw new RejectedExecutionException(this.d + " was terminated");
        }
        boolean z2 = z && cVarE != null;
        if (yb2VarD.b.b() != 0) {
            o(z2);
        } else {
            if (z2) {
                return;
            }
            p();
        }
    }

    public final int h(c cVar) {
        Object objH = cVar.h();
        while (objH != p) {
            if (objH == null) {
                return 0;
            }
            c cVar2 = (c) objH;
            int iG = cVar2.g();
            if (iG != 0) {
                return iG;
            }
            objH = cVar2.h();
        }
        return -1;
    }

    public final c i() {
        while (true) {
            long j2 = this.parkedWorkersStack;
            c cVar = (c) this.g.b((int) (2097151 & j2));
            if (cVar == null) {
                return null;
            }
            long j3 = (2097152 + j2) & (-2097152);
            int iH = h(cVar);
            if (iH >= 0 && j.compareAndSet(this, j2, iH | j3)) {
                cVar.p(p);
                return cVar;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean isTerminated() {
        return this._isTerminated;
    }

    public final boolean k(c cVar) {
        long j2;
        int iG;
        if (cVar.h() != p) {
            return false;
        }
        do {
            j2 = this.parkedWorkersStack;
            iG = cVar.g();
            cVar.p(this.g.b((int) (2097151 & j2)));
        } while (!j.compareAndSet(this, j2, ((2097152 + j2) & (-2097152)) | iG));
        return true;
    }

    public final void l(c cVar, int i2, int i3) {
        while (true) {
            long j2 = this.parkedWorkersStack;
            int iH = (int) (2097151 & j2);
            long j3 = (2097152 + j2) & (-2097152);
            if (iH == i2) {
                iH = i3 == 0 ? h(cVar) : i3;
            }
            if (iH >= 0 && j.compareAndSet(this, j2, j3 | iH)) {
                return;
            }
        }
    }

    public final void m(yb2 yb2Var) {
        try {
            yb2Var.run();
        } finally {
            try {
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(long r8) throws java.lang.InterruptedException {
        /*
            r7 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = defpackage.dy.n
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r7, r1, r2)
            if (r0 != 0) goto Lb
            return
        Lb:
            dy$c r0 = r7.e()
            kx1 r1 = r7.g
            monitor-enter(r1)
            long r3 = r7.controlState     // Catch: java.lang.Throwable -> L7b
            r5 = 2097151(0x1fffff, double:1.0361303E-317)
            long r3 = r3 & r5
            int r3 = (int) r3
            monitor-exit(r1)
            if (r2 > r3) goto L43
            r1 = r2
        L1d:
            kx1 r4 = r7.g
            java.lang.Object r4 = r4.b(r1)
            defpackage.rt0.c(r4)
            dy$c r4 = (dy.c) r4
            if (r4 == r0) goto L3e
        L2a:
            boolean r5 = r4.isAlive()
            if (r5 == 0) goto L37
            java.util.concurrent.locks.LockSupport.unpark(r4)
            r4.join(r8)
            goto L2a
        L37:
            lq2 r4 = r4.a
            xj0 r5 = r7.f
            r4.g(r5)
        L3e:
            if (r1 == r3) goto L43
            int r1 = r1 + 1
            goto L1d
        L43:
            xj0 r8 = r7.f
            r8.b()
            xj0 r8 = r7.e
            r8.b()
        L4d:
            if (r0 == 0) goto L55
            yb2 r8 = r0.f(r2)
            if (r8 != 0) goto L77
        L55:
            xj0 r8 = r7.e
            java.lang.Object r8 = r8.d()
            yb2 r8 = (defpackage.yb2) r8
            if (r8 != 0) goto L77
            xj0 r8 = r7.f
            java.lang.Object r8 = r8.d()
            yb2 r8 = (defpackage.yb2) r8
            if (r8 != 0) goto L77
            if (r0 == 0) goto L70
            dy$d r8 = dy.d.TERMINATED
            r0.s(r8)
        L70:
            r8 = 0
            r7.parkedWorkersStack = r8
            r7.controlState = r8
            return
        L77:
            r7.m(r8)
            goto L4d
        L7b:
            r8 = move-exception
            monitor-exit(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dy.n(long):void");
    }

    public final void o(boolean z) {
        long jAddAndGet = m.addAndGet(this, 2097152L);
        if (z || t() || r(jAddAndGet)) {
            return;
        }
        t();
    }

    public final void p() {
        if (t() || s(this, 0L, 1, null)) {
            return;
        }
        t();
    }

    public final yb2 q(c cVar, yb2 yb2Var, boolean z) {
        if (cVar == null || cVar.b == d.TERMINATED) {
            return yb2Var;
        }
        if (yb2Var.b.b() == 0 && cVar.b == d.BLOCKING) {
            return yb2Var;
        }
        cVar.f = true;
        return cVar.a.a(yb2Var, z);
    }

    public final boolean r(long j2) {
        if (xr1.c(((int) (2097151 & j2)) - ((int) ((j2 & 4398044413952L) >> 21)), 0) < this.a) {
            int iB = b();
            if (iB == 1 && this.a > 1) {
                b();
            }
            if (iB > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean t() {
        c cVarI;
        do {
            cVarI = i();
            if (cVarI == null) {
                return false;
            }
        } while (!c.i.compareAndSet(cVarI, -1, 0));
        LockSupport.unpark(cVarI);
        return true;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iA = this.g.a();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 1; i7 < iA; i7++) {
            c cVar = (c) this.g.b(i7);
            if (cVar != null) {
                int iF = cVar.a.f();
                int i8 = b.a[cVar.b.ordinal()];
                if (i8 == 1) {
                    i4++;
                } else if (i8 == 2) {
                    i3++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iF);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i8 == 3) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iF);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (i8 == 4) {
                    i5++;
                    if (iF > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iF);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (i8 == 5) {
                    i6++;
                }
            }
        }
        long j2 = this.controlState;
        return this.d + '@' + yz.b(this) + "[Pool Size {core = " + this.a + ", max = " + this.b + "}, Worker States {CPU = " + i2 + ", blocking = " + i3 + ", parked = " + i4 + ", dormant = " + i5 + ", terminated = " + i6 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.e.c() + ", global blocking queue size = " + this.f.c() + ", Control State {created workers= " + ((int) (2097151 & j2)) + ", blocking tasks = " + ((int) ((4398044413952L & j2) >> 21)) + ", CPUs acquired = " + (this.a - ((int) ((9223367638808264704L & j2) >> 42))) + "}]";
    }

    public final class c extends Thread {
        public static final /* synthetic */ AtomicIntegerFieldUpdater i = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl");
        public final lq2 a;
        public d b;
        public long c;
        public long d;
        public int e;
        public boolean f;
        private volatile int indexInArray;
        private volatile Object nextParkedWorker;
        volatile /* synthetic */ int workerCtl;

        public c() {
            setDaemon(true);
            this.a = new lq2();
            this.b = d.DORMANT;
            this.workerCtl = 0;
            this.nextParkedWorker = dy.p;
            this.e = tr1.a.c();
        }

        public final void b(int i2) {
            if (i2 == 0) {
                return;
            }
            dy.m.addAndGet(dy.this, -2097152L);
            if (this.b != d.TERMINATED) {
                this.b = d.DORMANT;
            }
        }

        public final void c(int i2) {
            if (i2 != 0 && s(d.BLOCKING)) {
                dy.this.p();
            }
        }

        public final void d(yb2 yb2Var) {
            int iB = yb2Var.b.b();
            i(iB);
            c(iB);
            dy.this.m(yb2Var);
            b(iB);
        }

        public final yb2 e(boolean z) {
            yb2 yb2VarM;
            yb2 yb2VarM2;
            if (z) {
                boolean z2 = k(dy.this.a * 2) == 0;
                if (z2 && (yb2VarM2 = m()) != null) {
                    return yb2VarM2;
                }
                yb2 yb2VarH = this.a.h();
                if (yb2VarH != null) {
                    return yb2VarH;
                }
                if (!z2 && (yb2VarM = m()) != null) {
                    return yb2VarM;
                }
            } else {
                yb2 yb2VarM3 = m();
                if (yb2VarM3 != null) {
                    return yb2VarM3;
                }
            }
            return t(false);
        }

        public final yb2 f(boolean z) {
            yb2 yb2VarH;
            if (q()) {
                return e(z);
            }
            if (!z || (yb2VarH = this.a.h()) == null) {
                yb2VarH = (yb2) dy.this.f.d();
            }
            return yb2VarH == null ? t(true) : yb2VarH;
        }

        public final int g() {
            return this.indexInArray;
        }

        public final Object h() {
            return this.nextParkedWorker;
        }

        public final void i(int i2) {
            this.c = 0L;
            if (this.b == d.PARKING) {
                this.b = d.BLOCKING;
            }
        }

        public final boolean j() {
            return this.nextParkedWorker != dy.p;
        }

        public final int k(int i2) {
            int i3 = this.e;
            int i4 = i3 ^ (i3 << 13);
            int i5 = i4 ^ (i4 >> 17);
            int i6 = i5 ^ (i5 << 5);
            this.e = i6;
            int i7 = i2 - 1;
            return (i7 & i2) == 0 ? i6 & i7 : (i6 & Integer.MAX_VALUE) % i2;
        }

        public final void l() {
            if (this.c == 0) {
                this.c = System.nanoTime() + dy.this.c;
            }
            LockSupport.parkNanos(dy.this.c);
            if (System.nanoTime() - this.c >= 0) {
                this.c = 0L;
                u();
            }
        }

        public final yb2 m() {
            if (k(2) == 0) {
                yb2 yb2Var = (yb2) dy.this.e.d();
                return yb2Var != null ? yb2Var : (yb2) dy.this.f.d();
            }
            yb2 yb2Var2 = (yb2) dy.this.f.d();
            return yb2Var2 != null ? yb2Var2 : (yb2) dy.this.e.d();
        }

        public final void n() {
            loop0: while (true) {
                boolean z = false;
                while (!dy.this.isTerminated() && this.b != d.TERMINATED) {
                    yb2 yb2VarF = f(this.f);
                    if (yb2VarF != null) {
                        this.d = 0L;
                        d(yb2VarF);
                    } else {
                        this.f = false;
                        if (this.d == 0) {
                            r();
                        } else if (z) {
                            s(d.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.d);
                            this.d = 0L;
                        } else {
                            z = true;
                        }
                    }
                }
                break loop0;
            }
            s(d.TERMINATED);
        }

        public final void o(int i2) {
            StringBuilder sb = new StringBuilder();
            sb.append(dy.this.d);
            sb.append("-worker-");
            sb.append(i2 == 0 ? "TERMINATED" : String.valueOf(i2));
            setName(sb.toString());
            this.indexInArray = i2;
        }

        public final void p(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean q() {
            long j;
            if (this.b == d.CPU_ACQUIRED) {
                return true;
            }
            dy dyVar = dy.this;
            do {
                j = dyVar.controlState;
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    return false;
                }
            } while (!dy.m.compareAndSet(dyVar, j, j - 4398046511104L));
            this.b = d.CPU_ACQUIRED;
            return true;
        }

        public final void r() {
            if (!j()) {
                dy.this.k(this);
                return;
            }
            this.workerCtl = -1;
            while (j() && this.workerCtl == -1 && !dy.this.isTerminated() && this.b != d.TERMINATED) {
                s(d.PARKING);
                Thread.interrupted();
                l();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            n();
        }

        public final boolean s(d dVar) {
            d dVar2 = this.b;
            boolean z = dVar2 == d.CPU_ACQUIRED;
            if (z) {
                dy.m.addAndGet(dy.this, 4398046511104L);
            }
            if (dVar2 != dVar) {
                this.b = dVar;
            }
            return z;
        }

        public final yb2 t(boolean z) {
            int i2 = (int) (dy.this.controlState & 2097151);
            if (i2 < 2) {
                return null;
            }
            int iK = k(i2);
            dy dyVar = dy.this;
            long jMin = Long.MAX_VALUE;
            for (int i3 = 0; i3 < i2; i3++) {
                iK++;
                if (iK > i2) {
                    iK = 1;
                }
                c cVar = (c) dyVar.g.b(iK);
                if (cVar != null && cVar != this) {
                    long jK = z ? this.a.k(cVar.a) : this.a.l(cVar.a);
                    if (jK == -1) {
                        return this.a.h();
                    }
                    if (jK > 0) {
                        jMin = Math.min(jMin, jK);
                    }
                }
            }
            if (jMin == Clock.MAX_TIME) {
                jMin = 0;
            }
            this.d = jMin;
            return null;
        }

        public final void u() {
            dy dyVar = dy.this;
            synchronized (dyVar.g) {
                try {
                    if (dyVar.isTerminated()) {
                        return;
                    }
                    if (((int) (dyVar.controlState & 2097151)) <= dyVar.a) {
                        return;
                    }
                    if (i.compareAndSet(this, -1, 1)) {
                        int i2 = this.indexInArray;
                        o(0);
                        dyVar.l(this, i2, 0);
                        int andDecrement = (int) (dy.m.getAndDecrement(dyVar) & 2097151);
                        if (andDecrement != i2) {
                            Object objB = dyVar.g.b(andDecrement);
                            rt0.c(objB);
                            c cVar = (c) objB;
                            dyVar.g.c(i2, cVar);
                            cVar.o(i2);
                            dyVar.l(cVar, andDecrement, i2);
                        }
                        dyVar.g.c(andDecrement, null);
                        pi2 pi2Var = pi2.a;
                        this.b = d.TERMINATED;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public c(dy dyVar, int i2) {
            this();
            o(i2);
        }
    }
}
