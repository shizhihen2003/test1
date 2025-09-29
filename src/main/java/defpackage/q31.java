package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes2.dex */
public class q31 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(q31.class, Object.class, "_next");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(q31.class, Object.class, "_prev");
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(q31.class, Object.class, "_removedRef");
    volatile /* synthetic */ Object _next = this;
    volatile /* synthetic */ Object _prev = this;
    private volatile /* synthetic */ Object _removedRef = null;

    public static abstract class a extends z9 {
        public final q31 b;
        public q31 c;

        public a(q31 q31Var) {
            this.b = q31Var;
        }

        @Override // defpackage.z9
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(q31 q31Var, Object obj) {
            boolean z = obj == null;
            q31 q31Var2 = z ? this.b : this.c;
            if (q31Var2 != null && a0.a(q31.a, q31Var, this, q31Var2) && z) {
                q31 q31Var3 = this.b;
                q31 q31Var4 = this.c;
                rt0.c(q31Var4);
                q31Var3.m(q31Var4);
            }
        }
    }

    public static final class b extends ai1 {
    }

    public final void h(q31 q31Var) {
        while (!p().i(q31Var, this)) {
        }
    }

    public final boolean i(q31 q31Var, q31 q31Var2) {
        b.lazySet(q31Var, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        atomicReferenceFieldUpdater.lazySet(q31Var, q31Var2);
        if (!a0.a(atomicReferenceFieldUpdater, this, q31Var2, q31Var)) {
            return false;
        }
        q31Var.m(q31Var2);
        return true;
    }

    public final boolean j(q31 q31Var) {
        b.lazySet(q31Var, this);
        a.lazySet(q31Var, this);
        while (n() == this) {
            if (a0.a(a, this, this, q31Var)) {
                q31Var.m(this);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0048, code lost:
    
        if (defpackage.a0.a(defpackage.q31.a, r3, r2, ((defpackage.lw1) r4).a) != false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.q31 k(defpackage.ai1 r8) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = r7._prev
            q31 r0 = (defpackage.q31) r0
            r1 = 0
            r2 = r0
        L6:
            r3 = r1
        L7:
            java.lang.Object r4 = r2._next
            if (r4 != r7) goto L18
            if (r0 != r2) goto Le
            return r2
        Le:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = defpackage.q31.b
            boolean r0 = defpackage.a0.a(r1, r7, r0, r2)
            if (r0 != 0) goto L17
            goto L0
        L17:
            return r2
        L18:
            boolean r5 = r7.s()
            if (r5 == 0) goto L1f
            return r1
        L1f:
            if (r4 != r8) goto L22
            return r2
        L22:
            boolean r5 = r4 instanceof defpackage.ai1
            if (r5 == 0) goto L38
            if (r8 == 0) goto L32
            r0 = r4
            ai1 r0 = (defpackage.ai1) r0
            boolean r0 = r8.b(r0)
            if (r0 == 0) goto L32
            return r1
        L32:
            ai1 r4 = (defpackage.ai1) r4
            r4.c(r2)
            goto L0
        L38:
            boolean r5 = r4 instanceof defpackage.lw1
            if (r5 == 0) goto L52
            if (r3 == 0) goto L4d
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = defpackage.q31.a
            lw1 r4 = (defpackage.lw1) r4
            q31 r4 = r4.a
            boolean r2 = defpackage.a0.a(r5, r3, r2, r4)
            if (r2 != 0) goto L4b
            goto L0
        L4b:
            r2 = r3
            goto L6
        L4d:
            java.lang.Object r2 = r2._prev
            q31 r2 = (defpackage.q31) r2
            goto L7
        L52:
            r3 = r4
            q31 r3 = (defpackage.q31) r3
            r6 = r3
            r3 = r2
            r2 = r6
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q31.k(ai1):q31");
    }

    public final q31 l(q31 q31Var) {
        while (q31Var.s()) {
            q31Var = (q31) q31Var._prev;
        }
        return q31Var;
    }

    public final void m(q31 q31Var) {
        q31 q31Var2;
        do {
            q31Var2 = (q31) q31Var._prev;
            if (n() != q31Var) {
                return;
            }
        } while (!a0.a(b, q31Var, q31Var2, this));
        if (s()) {
            q31Var.k(null);
        }
    }

    public final Object n() {
        while (true) {
            Object obj = this._next;
            if (!(obj instanceof ai1)) {
                return obj;
            }
            ((ai1) obj).c(this);
        }
    }

    public final q31 o() {
        return p31.b(n());
    }

    public final q31 p() {
        q31 q31VarK = k(null);
        return q31VarK == null ? l((q31) this._prev) : q31VarK;
    }

    public final void q() {
        ((lw1) n()).a.r();
    }

    public final void r() {
        q31 q31Var = this;
        while (true) {
            Object objN = q31Var.n();
            if (!(objN instanceof lw1)) {
                q31Var.k(null);
                return;
            }
            q31Var = ((lw1) objN).a;
        }
    }

    public boolean s() {
        return n() instanceof lw1;
    }

    public boolean t() {
        return v() == null;
    }

    public String toString() {
        return new wq1(this) { // from class: q31.c
            @Override // defpackage.mz0
            public Object get() {
                return yz.a(this.b);
            }
        } + '@' + yz.b(this);
    }

    public final q31 u() {
        while (true) {
            q31 q31Var = (q31) n();
            if (q31Var == this) {
                return null;
            }
            if (q31Var.t()) {
                return q31Var;
            }
            q31Var.q();
        }
    }

    public final q31 v() {
        Object objN;
        q31 q31Var;
        do {
            objN = n();
            if (objN instanceof lw1) {
                return ((lw1) objN).a;
            }
            if (objN == this) {
                return (q31) objN;
            }
            q31Var = (q31) objN;
        } while (!a0.a(a, this, objN, q31Var.w()));
        q31Var.k(null);
        return null;
    }

    public final lw1 w() {
        lw1 lw1Var = (lw1) this._removedRef;
        if (lw1Var != null) {
            return lw1Var;
        }
        lw1 lw1Var2 = new lw1(this);
        c.lazySet(this, lw1Var2);
        return lw1Var2;
    }

    public final int x(q31 q31Var, q31 q31Var2, a aVar) {
        b.lazySet(q31Var, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        atomicReferenceFieldUpdater.lazySet(q31Var, q31Var2);
        aVar.c = q31Var2;
        if (a0.a(atomicReferenceFieldUpdater, this, q31Var2, aVar)) {
            return aVar.c(this) == null ? 1 : 2;
        }
        return 0;
    }
}
