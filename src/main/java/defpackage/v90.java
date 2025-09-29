package defpackage;

import com.facebook.common.time.Clock;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes2.dex */
public abstract class v90 extends w90 implements x10 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(v90.class, Object.class, "_queue");
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(v90.class, Object.class, "_delayed");
    private volatile /* synthetic */ Object _queue = null;
    private volatile /* synthetic */ Object _delayed = null;
    private volatile /* synthetic */ int _isCompleted = 0;

    public final class a extends b {
        public final mo c;

        public a(long j, mo moVar) {
            super(j);
            this.c = moVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.i(v90.this, pi2.a);
        }

        @Override // v90.b
        public String toString() {
            return super.toString() + this.c;
        }
    }

    public static abstract class b implements Runnable, Comparable, u40, xd2 {
        private volatile Object _heap;
        public long a;
        public int b = -1;

        public b(long j) {
            this.a = j;
        }

        @Override // defpackage.xd2
        public int a() {
            return this.b;
        }

        @Override // defpackage.xd2
        public wd2 b() {
            Object obj = this._heap;
            if (obj instanceof wd2) {
                return (wd2) obj;
            }
            return null;
        }

        @Override // defpackage.xd2
        public void d(int i) {
            this.b = i;
        }

        @Override // defpackage.u40
        public final synchronized void dispose() {
            try {
                Object obj = this._heap;
                if (obj == y90.a) {
                    return;
                }
                c cVar = obj instanceof c ? (c) obj : null;
                if (cVar != null) {
                    cVar.g(this);
                }
                this._heap = y90.a;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // defpackage.xd2
        public void e(wd2 wd2Var) {
            if (this._heap == y90.a) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this._heap = wd2Var;
        }

        @Override // java.lang.Comparable
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            long j = this.a - bVar.a;
            if (j > 0) {
                return 1;
            }
            return j < 0 ? -1 : 0;
        }

        public final synchronized int g(long j, c cVar, v90 v90Var) {
            if (this._heap == y90.a) {
                return 2;
            }
            synchronized (cVar) {
                try {
                    b bVar = (b) cVar.b();
                    if (v90Var.K()) {
                        return 1;
                    }
                    if (bVar == null) {
                        cVar.b = j;
                    } else {
                        long j2 = bVar.a;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        if (j - cVar.b > 0) {
                            cVar.b = j;
                        }
                    }
                    long j3 = this.a;
                    long j4 = cVar.b;
                    if (j3 - j4 < 0) {
                        this.a = j4;
                    }
                    cVar.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final boolean h(long j) {
            return j - this.a >= 0;
        }

        public String toString() {
            return "Delayed[nanos=" + this.a + ']';
        }
    }

    public static final class c extends wd2 {
        public long b;

        public c(long j) {
            this.b = j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean K() {
        return this._isCompleted;
    }

    public final void F() {
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                if (a0.a(d, this, null, y90.b)) {
                    return;
                }
            } else if (obj instanceof s31) {
                ((s31) obj).d();
                return;
            } else {
                if (obj == y90.b) {
                    return;
                }
                s31 s31Var = new s31(8, true);
                s31Var.a((Runnable) obj);
                if (a0.a(d, this, obj, s31Var)) {
                    return;
                }
            }
        }
    }

    public final Runnable G() {
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                return null;
            }
            if (obj instanceof s31) {
                s31 s31Var = (s31) obj;
                Object objJ = s31Var.j();
                if (objJ != s31.h) {
                    return (Runnable) objJ;
                }
                a0.a(d, this, obj, s31Var.i());
            } else {
                if (obj == y90.b) {
                    return null;
                }
                if (a0.a(d, this, obj, null)) {
                    return (Runnable) obj;
                }
            }
        }
    }

    public void I(Runnable runnable) {
        if (J(runnable)) {
            D();
        } else {
            k00.f.I(runnable);
        }
    }

    public final boolean J(Runnable runnable) {
        while (true) {
            Object obj = this._queue;
            if (K()) {
                return false;
            }
            if (obj == null) {
                if (a0.a(d, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof s31) {
                s31 s31Var = (s31) obj;
                int iA = s31Var.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    a0.a(d, this, obj, s31Var.i());
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == y90.b) {
                    return false;
                }
                s31 s31Var2 = new s31(8, true);
                s31Var2.a((Runnable) obj);
                s31Var2.a(runnable);
                if (a0.a(d, this, obj, s31Var2)) {
                    return true;
                }
            }
        }
    }

    public boolean L() {
        if (!v()) {
            return false;
        }
        c cVar = (c) this._delayed;
        if (cVar != null && !cVar.d()) {
            return false;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (obj instanceof s31) {
                return ((s31) obj).g();
            }
            if (obj != y90.b) {
                return false;
            }
        }
        return true;
    }

    public final void M() {
        b bVar;
        g0.a();
        long jNanoTime = System.nanoTime();
        while (true) {
            c cVar = (c) this._delayed;
            if (cVar == null || (bVar = (b) cVar.i()) == null) {
                return;
            } else {
                C(jNanoTime, bVar);
            }
        }
    }

    public final void N() {
        this._queue = null;
        this._delayed = null;
    }

    public final void O(long j, b bVar) {
        int iP = P(j, bVar);
        if (iP == 0) {
            if (R(bVar)) {
                D();
            }
        } else if (iP == 1) {
            C(j, bVar);
        } else if (iP != 2) {
            throw new IllegalStateException("unexpected result".toString());
        }
    }

    public final int P(long j, b bVar) {
        if (K()) {
            return 1;
        }
        c cVar = (c) this._delayed;
        if (cVar == null) {
            a0.a(e, this, null, new c(j));
            Object obj = this._delayed;
            rt0.c(obj);
            cVar = (c) obj;
        }
        return bVar.g(j, cVar, this);
    }

    public final void Q(boolean z) {
        this._isCompleted = z ? 1 : 0;
    }

    public final boolean R(b bVar) {
        c cVar = (c) this._delayed;
        return (cVar != null ? (b) cVar.e() : null) == bVar;
    }

    @Override // defpackage.x10
    public void d(long j, mo moVar) {
        long jC = y90.c(j);
        if (jC < 4611686018427387903L) {
            g0.a();
            long jNanoTime = System.nanoTime();
            a aVar = new a(jC + jNanoTime, moVar);
            O(jNanoTime, aVar);
            po.a(moVar, aVar);
        }
    }

    @Override // defpackage.yx
    public final void dispatch(wx wxVar, Runnable runnable) {
        I(runnable);
    }

    @Override // defpackage.u90
    public long n() {
        b bVar;
        if (super.n() == 0) {
            return 0L;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (!(obj instanceof s31)) {
                if (obj == y90.b) {
                    return Clock.MAX_TIME;
                }
                return 0L;
            }
            if (!((s31) obj).g()) {
                return 0L;
            }
        }
        c cVar = (c) this._delayed;
        if (cVar == null || (bVar = (b) cVar.e()) == null) {
            return Clock.MAX_TIME;
        }
        long j = bVar.a;
        g0.a();
        return xr1.d(j - System.nanoTime(), 0L);
    }

    @Override // defpackage.u90
    public void shutdown() {
        vd2.a.c();
        Q(true);
        F();
        while (y() <= 0) {
        }
        M();
    }

    @Override // defpackage.u90
    public long y() {
        xd2 xd2VarH;
        if (z()) {
            return 0L;
        }
        c cVar = (c) this._delayed;
        if (cVar != null && !cVar.d()) {
            g0.a();
            long jNanoTime = System.nanoTime();
            do {
                synchronized (cVar) {
                    xd2 xd2VarB = cVar.b();
                    xd2VarH = null;
                    if (xd2VarB != null) {
                        b bVar = (b) xd2VarB;
                        if (bVar.h(jNanoTime) && J(bVar)) {
                            xd2VarH = cVar.h(0);
                        }
                    }
                }
            } while (((b) xd2VarH) != null);
        }
        Runnable runnableG = G();
        if (runnableG == null) {
            return n();
        }
        runnableG.run();
        return 0L;
    }
}
