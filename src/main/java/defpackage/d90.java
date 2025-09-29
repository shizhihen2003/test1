package defpackage;

import defpackage.d00;
import defpackage.h90;
import defpackage.qb0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class d90 implements d00.b, qb0.f {
    public static final c D = new c();
    public d00 A;
    public volatile boolean B;
    public boolean C;
    public final e a;
    public final w62 b;
    public final h90.a c;
    public final ym1 d;
    public final c e;
    public final e90 f;
    public final sj0 g;
    public final sj0 i;
    public final sj0 j;
    public final sj0 m;
    public final AtomicInteger n;
    public oz0 p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public px1 u;
    public mz v;
    public boolean w;
    public rj0 x;
    public boolean y;
    public h90 z;

    public class a implements Runnable {
        public final tx1 a;

        public a(tx1 tx1Var) {
            this.a = tx1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.a.g()) {
                synchronized (d90.this) {
                    try {
                        if (d90.this.a.e(this.a)) {
                            d90.this.f(this.a);
                        }
                        d90.this.i();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public class b implements Runnable {
        public final tx1 a;

        public b(tx1 tx1Var) {
            this.a = tx1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.a.g()) {
                synchronized (d90.this) {
                    try {
                        if (d90.this.a.e(this.a)) {
                            d90.this.z.b();
                            d90.this.g(this.a);
                            d90.this.r(this.a);
                        }
                        d90.this.i();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public static class c {
        public h90 a(px1 px1Var, boolean z, oz0 oz0Var, h90.a aVar) {
            return new h90(px1Var, z, true, oz0Var, aVar);
        }
    }

    public static final class d {
        public final tx1 a;
        public final Executor b;

        public d(tx1 tx1Var, Executor executor) {
            this.a = tx1Var;
            this.b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.a.equals(((d) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    public static final class e implements Iterable {
        public final List a;

        public e() {
            this(new ArrayList(2));
        }

        public static d h(tx1 tx1Var) {
            return new d(tx1Var, ka0.a());
        }

        public void clear() {
            this.a.clear();
        }

        public void d(tx1 tx1Var, Executor executor) {
            this.a.add(new d(tx1Var, executor));
        }

        public boolean e(tx1 tx1Var) {
            return this.a.contains(h(tx1Var));
        }

        public e g() {
            return new e(new ArrayList(this.a));
        }

        public void i(tx1 tx1Var) {
            this.a.remove(h(tx1Var));
        }

        public boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.a.iterator();
        }

        public int size() {
            return this.a.size();
        }

        public e(List list) {
            this.a = list;
        }
    }

    public d90(sj0 sj0Var, sj0 sj0Var2, sj0 sj0Var3, sj0 sj0Var4, e90 e90Var, h90.a aVar, ym1 ym1Var) {
        this(sj0Var, sj0Var2, sj0Var3, sj0Var4, e90Var, aVar, ym1Var, D);
    }

    private synchronized void q() {
        if (this.p == null) {
            throw new IllegalArgumentException();
        }
        this.a.clear();
        this.p = null;
        this.z = null;
        this.u = null;
        this.y = false;
        this.B = false;
        this.w = false;
        this.C = false;
        this.A.w(false);
        this.A = null;
        this.x = null;
        this.v = null;
        this.d.release(this);
    }

    public synchronized void a(tx1 tx1Var, Executor executor) {
        try {
            this.b.c();
            this.a.d(tx1Var, executor);
            if (this.w) {
                k(1);
                executor.execute(new b(tx1Var));
            } else if (this.y) {
                k(1);
                executor.execute(new a(tx1Var));
            } else {
                qn1.a(!this.B, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // d00.b
    public void b(rj0 rj0Var) {
        synchronized (this) {
            this.x = rj0Var;
        }
        n();
    }

    @Override // d00.b
    public void c(px1 px1Var, mz mzVar, boolean z) {
        synchronized (this) {
            this.u = px1Var;
            this.v = mzVar;
            this.C = z;
        }
        o();
    }

    @Override // d00.b
    public void d(d00 d00Var) {
        j().execute(d00Var);
    }

    @Override // qb0.f
    public w62 e() {
        return this.b;
    }

    public void f(tx1 tx1Var) {
        try {
            tx1Var.b(this.x);
        } catch (Throwable th) {
            throw new lh(th);
        }
    }

    public void g(tx1 tx1Var) {
        try {
            tx1Var.c(this.z, this.v, this.C);
        } catch (Throwable th) {
            throw new lh(th);
        }
    }

    public void h() {
        if (m()) {
            return;
        }
        this.B = true;
        this.A.b();
        this.f.c(this, this.p);
    }

    public void i() {
        h90 h90Var;
        synchronized (this) {
            try {
                this.b.c();
                qn1.a(m(), "Not yet complete!");
                int iDecrementAndGet = this.n.decrementAndGet();
                qn1.a(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    h90Var = this.z;
                    q();
                } else {
                    h90Var = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (h90Var != null) {
            h90Var.e();
        }
    }

    public final sj0 j() {
        return this.r ? this.j : this.s ? this.m : this.i;
    }

    public synchronized void k(int i) {
        h90 h90Var;
        qn1.a(m(), "Not yet complete!");
        if (this.n.getAndAdd(i) == 0 && (h90Var = this.z) != null) {
            h90Var.b();
        }
    }

    public synchronized d90 l(oz0 oz0Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this.p = oz0Var;
        this.q = z;
        this.r = z2;
        this.s = z3;
        this.t = z4;
        return this;
    }

    public final boolean m() {
        return this.y || this.w || this.B;
    }

    public void n() {
        synchronized (this) {
            try {
                this.b.c();
                if (this.B) {
                    q();
                    return;
                }
                if (this.a.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.y) {
                    throw new IllegalStateException("Already failed once");
                }
                this.y = true;
                oz0 oz0Var = this.p;
                e eVarG = this.a.g();
                k(eVarG.size() + 1);
                this.f.b(this, oz0Var, null);
                Iterator it = eVarG.iterator();
                while (it.hasNext()) {
                    d dVar = (d) it.next();
                    dVar.b.execute(new a(dVar.a));
                }
                i();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o() {
        synchronized (this) {
            try {
                this.b.c();
                if (this.B) {
                    this.u.recycle();
                    q();
                    return;
                }
                if (this.a.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.w) {
                    throw new IllegalStateException("Already have resource");
                }
                this.z = this.e.a(this.u, this.q, this.p, this.c);
                this.w = true;
                e eVarG = this.a.g();
                k(eVarG.size() + 1);
                this.f.b(this, this.p, this.z);
                Iterator it = eVarG.iterator();
                while (it.hasNext()) {
                    d dVar = (d) it.next();
                    dVar.b.execute(new b(dVar.a));
                }
                i();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean p() {
        return this.t;
    }

    public synchronized void r(tx1 tx1Var) {
        try {
            this.b.c();
            this.a.i(tx1Var);
            if (this.a.isEmpty()) {
                h();
                if (this.w || this.y) {
                    if (this.n.get() == 0) {
                        q();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void s(d00 d00Var) {
        try {
            this.A = d00Var;
            (d00Var.C() ? this.g : j()).execute(d00Var);
        } catch (Throwable th) {
            throw th;
        }
    }

    public d90(sj0 sj0Var, sj0 sj0Var2, sj0 sj0Var3, sj0 sj0Var4, e90 e90Var, h90.a aVar, ym1 ym1Var, c cVar) {
        this.a = new e();
        this.b = w62.a();
        this.n = new AtomicInteger();
        this.g = sj0Var;
        this.i = sj0Var2;
        this.j = sj0Var3;
        this.m = sj0Var4;
        this.f = e90Var;
        this.c = aVar;
        this.d = ym1Var;
        this.e = cVar;
    }
}
