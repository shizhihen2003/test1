package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public final class sc1 implements rc1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(sc1.class, Object.class, "_state");
    volatile /* synthetic */ Object _state;

    public final class a extends b {
        public final mo g;

        /* renamed from: sc1$a$a, reason: collision with other inner class name */
        public static final class C0108a extends u01 implements Function1 {
            public final /* synthetic */ sc1 a;
            public final /* synthetic */ a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0108a(sc1 sc1Var, a aVar) {
                super(1);
                this.a = sc1Var;
                this.b = aVar;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return pi2.a;
            }

            public final void invoke(Throwable th) {
                this.a.a(this.b.d);
            }
        }

        public a(Object obj, mo moVar) {
            super(obj);
            this.g = moVar;
        }

        @Override // sc1.b
        public boolean A() {
            return z() && this.g.k(pi2.a, null, new C0108a(sc1.this, this)) != null;
        }

        @Override // defpackage.q31
        public String toString() {
            return "LockCont[" + this.d + ", " + this.g + "] for " + sc1.this;
        }

        @Override // sc1.b
        public void y() {
            this.g.t(oo.a);
        }
    }

    public abstract class b extends q31 implements u40 {
        public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(b.class, "isTaken");
        public final Object d;
        private volatile /* synthetic */ int isTaken = 0;

        public b(Object obj) {
            this.d = obj;
        }

        public abstract boolean A();

        @Override // defpackage.u40
        public final void dispose() {
            t();
        }

        public abstract void y();

        public final boolean z() {
            return f.compareAndSet(this, 0, 1);
        }
    }

    public static final class c extends o31 {
        public volatile Object owner;

        public c(Object obj) {
            this.owner = obj;
        }

        @Override // defpackage.q31
        public String toString() {
            return "LockedQueue[" + this.owner + ']';
        }
    }

    public static final class d extends z9 {
        public final c b;

        public d(c cVar) {
            this.b = cVar;
        }

        @Override // defpackage.z9
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(sc1 sc1Var, Object obj) {
            a0.a(sc1.a, sc1Var, this, obj == null ? tc1.f : this.b);
        }

        @Override // defpackage.z9
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object g(sc1 sc1Var) {
            if (this.b.y()) {
                return null;
            }
            return tc1.b;
        }
    }

    public static final class e extends u01 implements Function1 {
        public final /* synthetic */ Object b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Object obj) {
            super(1);
            this.b = obj;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return pi2.a;
        }

        public final void invoke(Throwable th) {
            sc1.this.a(this.b);
        }
    }

    public sc1(boolean z) {
        this._state = z ? tc1.e : tc1.f;
    }

    @Override // defpackage.rc1
    public void a(Object obj) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof n80) {
                if (obj != null) {
                    n80 n80Var = (n80) obj2;
                    if (n80Var.a != obj) {
                        throw new IllegalStateException(("Mutex is locked by " + n80Var.a + " but expected " + obj).toString());
                    }
                } else if (((n80) obj2).a == tc1.d) {
                    throw new IllegalStateException("Mutex is not locked".toString());
                }
                if (a0.a(a, this, obj2, tc1.f)) {
                    return;
                }
            } else if (obj2 instanceof ai1) {
                ((ai1) obj2).c(this);
            } else {
                if (!(obj2 instanceof c)) {
                    throw new IllegalStateException(("Illegal state " + obj2).toString());
                }
                if (obj != null) {
                    c cVar = (c) obj2;
                    if (cVar.owner != obj) {
                        throw new IllegalStateException(("Mutex is locked by " + cVar.owner + " but expected " + obj).toString());
                    }
                }
                c cVar2 = (c) obj2;
                q31 q31VarU = cVar2.u();
                if (q31VarU == null) {
                    d dVar = new d(cVar2);
                    if (a0.a(a, this, obj2, dVar) && dVar.c(this) == null) {
                        return;
                    }
                } else {
                    b bVar = (b) q31VarU;
                    if (bVar.A()) {
                        Object obj3 = bVar.d;
                        if (obj3 == null) {
                            obj3 = tc1.c;
                        }
                        cVar2.owner = obj3;
                        bVar.y();
                        return;
                    }
                }
            }
        }
    }

    @Override // defpackage.rc1
    public Object b(Object obj, fx fxVar) {
        if (d(obj)) {
            return pi2.a;
        }
        Object objC = c(obj, fxVar);
        return objC == ut0.c() ? objC : pi2.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0069, code lost:
    
        defpackage.po.c(r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006c, code lost:
    
        r7 = r0.w();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0074, code lost:
    
        if (r7 != defpackage.ut0.c()) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0076, code lost:
    
        defpackage.xz.c(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007d, code lost:
    
        if (r7 != defpackage.ut0.c()) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0082, code lost:
    
        return defpackage.pi2.a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(java.lang.Object r7, defpackage.fx r8) {
        /*
            r6 = this;
            fx r0 = defpackage.st0.b(r8)
            no r0 = defpackage.po.b(r0)
            sc1$a r1 = new sc1$a
            r1.<init>(r7, r0)
        Ld:
            java.lang.Object r2 = r6._state
            boolean r3 = r2 instanceof defpackage.n80
            if (r3 == 0) goto L4a
            r3 = r2
            n80 r3 = (defpackage.n80) r3
            java.lang.Object r4 = r3.a
            ha2 r5 = defpackage.tc1.f()
            if (r4 == r5) goto L2b
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = defpackage.sc1.a
            sc1$c r5 = new sc1$c
            java.lang.Object r3 = r3.a
            r5.<init>(r3)
            defpackage.a0.a(r4, r6, r2, r5)
            goto Ld
        L2b:
            if (r7 != 0) goto L32
            n80 r3 = defpackage.tc1.c()
            goto L37
        L32:
            n80 r3 = new n80
            r3.<init>(r7)
        L37:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = defpackage.sc1.a
            boolean r2 = defpackage.a0.a(r4, r6, r2, r3)
            if (r2 == 0) goto Ld
            pi2 r1 = defpackage.pi2.a
            sc1$e r2 = new sc1$e
            r2.<init>(r7)
            r0.n(r1, r2)
            goto L6c
        L4a:
            boolean r3 = r2 instanceof sc1.c
            if (r3 == 0) goto L9e
            r3 = r2
            sc1$c r3 = (sc1.c) r3
            java.lang.Object r4 = r3.owner
            if (r4 == r7) goto L83
            r3.h(r1)
            java.lang.Object r3 = r6._state
            if (r3 == r2) goto L69
            boolean r2 = r1.z()
            if (r2 != 0) goto L63
            goto L69
        L63:
            sc1$a r1 = new sc1$a
            r1.<init>(r7, r0)
            goto Ld
        L69:
            defpackage.po.c(r0, r1)
        L6c:
            java.lang.Object r7 = r0.w()
            java.lang.Object r0 = defpackage.st0.c()
            if (r7 != r0) goto L79
            defpackage.xz.c(r8)
        L79:
            java.lang.Object r8 = defpackage.st0.c()
            if (r7 != r8) goto L80
            return r7
        L80:
            pi2 r7 = defpackage.pi2.a
            return r7
        L83:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r0 = "Already locked by "
            r8.append(r0)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
        L9e:
            boolean r3 = r2 instanceof defpackage.ai1
            if (r3 == 0) goto La9
            ai1 r2 = (defpackage.ai1) r2
            r2.c(r6)
            goto Ld
        La9:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r0 = "Illegal state "
            r8.append(r0)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc1.c(java.lang.Object, fx):java.lang.Object");
    }

    public boolean d(Object obj) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof n80) {
                if (((n80) obj2).a != tc1.d) {
                    return false;
                }
                if (a0.a(a, this, obj2, obj == null ? tc1.e : new n80(obj))) {
                    return true;
                }
            } else {
                if (obj2 instanceof c) {
                    if (((c) obj2).owner != obj) {
                        return false;
                    }
                    throw new IllegalStateException(("Already locked by " + obj).toString());
                }
                if (!(obj2 instanceof ai1)) {
                    throw new IllegalStateException(("Illegal state " + obj2).toString());
                }
                ((ai1) obj2).c(this);
            }
        }
    }

    public String toString() {
        while (true) {
            Object obj = this._state;
            if (obj instanceof n80) {
                return "Mutex[" + ((n80) obj).a + ']';
            }
            if (!(obj instanceof ai1)) {
                if (!(obj instanceof c)) {
                    throw new IllegalStateException(("Illegal state " + obj).toString());
                }
                return "Mutex[" + ((c) obj).owner + ']';
            }
            ((ai1) obj).c(this);
        }
    }
}
