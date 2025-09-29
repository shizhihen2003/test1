package defpackage;

/* loaded from: classes2.dex */
public final class u11 extends yx implements Runnable, x10 {
    public final yx a;
    public final int b;
    public final /* synthetic */ x10 c;
    public final r31 d;
    public final Object e;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public u11(yx yxVar, int i) {
        this.a = yxVar;
        this.b = i;
        x10 x10Var = yxVar instanceof x10 ? (x10) yxVar : null;
        this.c = x10Var == null ? l00.a() : x10Var;
        this.d = new r31(false);
        this.e = new Object();
    }

    @Override // defpackage.x10
    public void d(long j, mo moVar) {
        this.c.d(j, moVar);
    }

    @Override // defpackage.yx
    public void dispatch(wx wxVar, Runnable runnable) {
        if (g(runnable) || !i()) {
            return;
        }
        this.a.dispatch(this, this);
    }

    @Override // defpackage.yx
    public void dispatchYield(wx wxVar, Runnable runnable) {
        if (g(runnable) || !i()) {
            return;
        }
        this.a.dispatchYield(this, this);
    }

    public final boolean g(Runnable runnable) {
        this.d.a(runnable);
        return this.runningWorkers >= this.b;
    }

    public final boolean i() {
        synchronized (this.e) {
            if (this.runningWorkers >= this.b) {
                return false;
            }
            this.runningWorkers++;
            return true;
        }
    }

    @Override // defpackage.yx
    public yx limitedParallelism(int i) {
        v11.a(i);
        return i >= this.b ? this : super.limitedParallelism(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002a, code lost:
    
        r1 = r4.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        monitor-enter(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
    
        r4.runningWorkers--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0039, code lost:
    
        if (r4.d.c() != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003b, code lost:
    
        monitor-exit(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003d, code lost:
    
        r4.runningWorkers++;
        r2 = defpackage.pi2.a;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r4 = this;
            r0 = 0
        L1:
            r1 = r0
        L2:
            r31 r2 = r4.d
            java.lang.Object r2 = r2.d()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            if (r2 == 0) goto L2a
            r2.run()     // Catch: java.lang.Throwable -> L10
            goto L16
        L10:
            r2 = move-exception
            p80 r3 = defpackage.p80.a
            defpackage.cy.a(r3, r2)
        L16:
            int r1 = r1 + 1
            r2 = 16
            if (r1 < r2) goto L2
            yx r2 = r4.a
            boolean r2 = r2.isDispatchNeeded(r4)
            if (r2 == 0) goto L2
            yx r0 = r4.a
            r0.dispatch(r4, r4)
            return
        L2a:
            java.lang.Object r1 = r4.e
            monitor-enter(r1)
            int r2 = r4.runningWorkers     // Catch: java.lang.Throwable -> L47
            int r2 = r2 + (-1)
            r4.runningWorkers = r2     // Catch: java.lang.Throwable -> L47
            r31 r2 = r4.d     // Catch: java.lang.Throwable -> L47
            int r2 = r2.c()     // Catch: java.lang.Throwable -> L47
            if (r2 != 0) goto L3d
            monitor-exit(r1)
            return
        L3d:
            int r2 = r4.runningWorkers     // Catch: java.lang.Throwable -> L47
            int r2 = r2 + 1
            r4.runningWorkers = r2     // Catch: java.lang.Throwable -> L47
            pi2 r2 = defpackage.pi2.a     // Catch: java.lang.Throwable -> L47
            monitor-exit(r1)
            goto L1
        L47:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u11.run():void");
    }
}
