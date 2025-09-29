package defpackage;

import defpackage.my1;
import defpackage.q31;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public abstract class b0 implements k12 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(b0.class, Object.class, "onCloseHandler");
    public final Function1 a;
    public final o31 b = new o31();
    private volatile /* synthetic */ Object onCloseHandler = null;

    public static final class a extends j12 {
        public final Object d;

        public a(Object obj) {
            this.d = obj;
        }

        @Override // defpackage.j12
        public void A(ts tsVar) {
        }

        @Override // defpackage.j12
        public ha2 B(q31.b bVar) {
            return oo.a;
        }

        @Override // defpackage.q31
        public String toString() {
            return "SendBuffered@" + yz.b(this) + '(' + this.d + ')';
        }

        @Override // defpackage.j12
        public void y() {
        }

        @Override // defpackage.j12
        public Object z() {
            return this.d;
        }
    }

    public static final class b extends q31.a {
        public final /* synthetic */ b0 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(q31 q31Var, b0 b0Var) {
            super(q31Var);
            this.d = b0Var;
        }

        @Override // defpackage.z9
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object g(q31 q31Var) {
            if (this.d.r()) {
                return null;
            }
            return p31.a();
        }
    }

    public b0(Function1 function1) {
        this.a = function1;
    }

    public final int e() {
        o31 o31Var = this.b;
        int i = 0;
        for (q31 q31VarO = (q31) o31Var.n(); !rt0.a(q31VarO, o31Var); q31VarO = q31VarO.o()) {
            if (q31VarO instanceof q31) {
                i++;
            }
        }
        return i;
    }

    public Object f(j12 j12Var) {
        int iX;
        q31 q31VarP;
        if (q()) {
            q31 q31Var = this.b;
            do {
                q31VarP = q31Var.p();
                if (q31VarP instanceof gv1) {
                    return q31VarP;
                }
            } while (!q31VarP.i(j12Var, q31Var));
            return null;
        }
        q31 q31Var2 = this.b;
        b bVar = new b(j12Var, this);
        do {
            q31 q31VarP2 = q31Var2.p();
            if (q31VarP2 instanceof gv1) {
                return q31VarP2;
            }
            iX = q31VarP2.x(j12Var, q31Var2, bVar);
            if (iX == 1) {
                return null;
            }
        } while (iX != 2);
        return o.e;
    }

    @Override // defpackage.k12
    public final Object g(Object obj, fx fxVar) {
        if (u(obj) == o.b) {
            return pi2.a;
        }
        Object objX = x(obj, fxVar);
        return objX == ut0.c() ? objX : pi2.a;
    }

    public String h() {
        return "";
    }

    public final ts i() {
        q31 q31VarO = this.b.o();
        ts tsVar = q31VarO instanceof ts ? (ts) q31VarO : null;
        if (tsVar == null) {
            return null;
        }
        n(tsVar);
        return tsVar;
    }

    public final ts j() {
        q31 q31VarP = this.b.p();
        ts tsVar = q31VarP instanceof ts ? (ts) q31VarP : null;
        if (tsVar == null) {
            return null;
        }
        n(tsVar);
        return tsVar;
    }

    public final o31 k() {
        return this.b;
    }

    @Override // defpackage.k12
    public boolean l(Throwable th) {
        boolean z;
        ts tsVar = new ts(th);
        q31 q31Var = this.b;
        while (true) {
            q31 q31VarP = q31Var.p();
            z = true;
            if (!(!(q31VarP instanceof ts))) {
                z = false;
                break;
            }
            if (q31VarP.i(tsVar, q31Var)) {
                break;
            }
        }
        if (!z) {
            tsVar = (ts) this.b.p();
        }
        n(tsVar);
        if (z) {
            p(th);
        }
        return z;
    }

    public final String m() {
        String string;
        q31 q31VarO = this.b.o();
        if (q31VarO == this.b) {
            return "EmptyQueue";
        }
        if (q31VarO instanceof ts) {
            string = q31VarO.toString();
        } else if (q31VarO instanceof ev1) {
            string = "ReceiveQueued";
        } else if (q31VarO instanceof j12) {
            string = "SendQueued";
        } else {
            string = "UNEXPECTED:" + q31VarO;
        }
        q31 q31VarP = this.b.p();
        if (q31VarP == q31VarO) {
            return string;
        }
        String str = string + ",queueSize=" + e();
        if (!(q31VarP instanceof ts)) {
            return str;
        }
        return str + ",closedForSend=" + q31VarP;
    }

    public final void n(ts tsVar) {
        Object objB = fs0.b(null, 1, null);
        while (true) {
            q31 q31VarP = tsVar.p();
            ev1 ev1Var = q31VarP instanceof ev1 ? (ev1) q31VarP : null;
            if (ev1Var == null) {
                break;
            } else if (ev1Var.t()) {
                objB = fs0.c(objB, ev1Var);
            } else {
                ev1Var.q();
            }
        }
        if (objB != null) {
            if (objB instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) objB;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    ((ev1) arrayList.get(size)).A(tsVar);
                }
            } else {
                ((ev1) objB).A(tsVar);
            }
        }
        v(tsVar);
    }

    public final void o(fx fxVar, Object obj, ts tsVar) {
        ji2 ji2VarD;
        n(tsVar);
        Throwable thG = tsVar.G();
        Function1 function1 = this.a;
        if (function1 == null || (ji2VarD = vh1.d(function1, obj, null, 2, null)) == null) {
            my1.a aVar = my1.a;
            fxVar.resumeWith(my1.a(oy1.a(thG)));
        } else {
            ea0.a(ji2VarD, thG);
            my1.a aVar2 = my1.a;
            fxVar.resumeWith(my1.a(oy1.a(ji2VarD)));
        }
    }

    public final void p(Throwable th) {
        ha2 ha2Var;
        Object obj = this.onCloseHandler;
        if (obj == null || obj == (ha2Var = o.f) || !a0.a(c, this, obj, ha2Var)) {
            return;
        }
        ((Function1) yg2.b(obj, 1)).invoke(th);
    }

    public abstract boolean q();

    public abstract boolean r();

    @Override // defpackage.k12
    public final boolean s() {
        return j() != null;
    }

    public final boolean t() {
        return !(this.b.o() instanceof gv1) && r();
    }

    public String toString() {
        return yz.a(this) + '@' + yz.b(this) + '{' + m() + '}' + h();
    }

    public Object u(Object obj) {
        gv1 gv1VarY;
        do {
            gv1VarY = y();
            if (gv1VarY == null) {
                return o.c;
            }
        } while (gv1VarY.f(obj, null) == null);
        gv1VarY.e(obj);
        return gv1VarY.b();
    }

    public void v(q31 q31Var) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final gv1 w(Object obj) {
        q31 q31VarP;
        o31 o31Var = this.b;
        a aVar = new a(obj);
        do {
            q31VarP = o31Var.p();
            if (q31VarP instanceof gv1) {
                return (gv1) q31VarP;
            }
        } while (!q31VarP.i(aVar, o31Var));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x005f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object x(java.lang.Object r4, defpackage.fx r5) {
        /*
            r3 = this;
            fx r0 = defpackage.st0.b(r5)
            no r0 = defpackage.po.b(r0)
        L8:
            boolean r1 = c(r3)
            if (r1 == 0) goto L57
            kotlin.jvm.functions.Function1 r1 = r3.a
            if (r1 != 0) goto L18
            l12 r1 = new l12
            r1.<init>(r4, r0)
            goto L1f
        L18:
            m12 r1 = new m12
            kotlin.jvm.functions.Function1 r2 = r3.a
            r1.<init>(r4, r0, r2)
        L1f:
            java.lang.Object r2 = r3.f(r1)
            if (r2 != 0) goto L29
            defpackage.po.c(r0, r1)
            goto L78
        L29:
            boolean r1 = r2 instanceof defpackage.ts
            if (r1 == 0) goto L33
            ts r2 = (defpackage.ts) r2
            a(r3, r0, r4, r2)
            goto L78
        L33:
            ha2 r1 = defpackage.o.e
            if (r2 == r1) goto L57
            boolean r1 = r2 instanceof defpackage.ev1
            if (r1 == 0) goto L3c
            goto L57
        L3c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = "enqueueSend returned "
            r5.append(r0)
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L57:
            java.lang.Object r1 = r3.u(r4)
            ha2 r2 = defpackage.o.b
            if (r1 != r2) goto L6b
            my1$a r4 = defpackage.my1.a
            pi2 r4 = defpackage.pi2.a
            java.lang.Object r4 = defpackage.my1.a(r4)
            r0.resumeWith(r4)
            goto L78
        L6b:
            ha2 r2 = defpackage.o.c
            if (r1 == r2) goto L8
            boolean r2 = r1 instanceof defpackage.ts
            if (r2 == 0) goto L8f
            ts r1 = (defpackage.ts) r1
            a(r3, r0, r4, r1)
        L78:
            java.lang.Object r4 = r0.w()
            java.lang.Object r0 = defpackage.st0.c()
            if (r4 != r0) goto L85
            defpackage.xz.c(r5)
        L85:
            java.lang.Object r5 = defpackage.st0.c()
            if (r4 != r5) goto L8c
            return r4
        L8c:
            pi2 r4 = defpackage.pi2.a
            return r4
        L8f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = "offerInternal returned "
            r5.append(r0)
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0.x(java.lang.Object, fx):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000b, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [q31] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.gv1 y() {
        /*
            r4 = this;
            o31 r0 = r4.b
        L2:
            java.lang.Object r1 = r0.n()
            q31 r1 = (defpackage.q31) r1
            r2 = 0
            if (r1 != r0) goto Ld
        Lb:
            r1 = r2
            goto L26
        Ld:
            boolean r3 = r1 instanceof defpackage.gv1
            if (r3 != 0) goto L12
            goto Lb
        L12:
            r2 = r1
            gv1 r2 = (defpackage.gv1) r2
            boolean r2 = r2 instanceof defpackage.ts
            if (r2 == 0) goto L20
            boolean r2 = r1.s()
            if (r2 != 0) goto L20
            goto L26
        L20:
            q31 r2 = r1.v()
            if (r2 != 0) goto L29
        L26:
            gv1 r1 = (defpackage.gv1) r1
            return r1
        L29:
            r2.r()
            goto L2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0.y():gv1");
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000b, code lost:
    
        r1 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.j12 z() {
        /*
            r4 = this;
            o31 r0 = r4.b
        L2:
            java.lang.Object r1 = r0.n()
            q31 r1 = (defpackage.q31) r1
            r2 = 0
            if (r1 != r0) goto Ld
        Lb:
            r1 = r2
            goto L26
        Ld:
            boolean r3 = r1 instanceof defpackage.j12
            if (r3 != 0) goto L12
            goto Lb
        L12:
            r2 = r1
            j12 r2 = (defpackage.j12) r2
            boolean r2 = r2 instanceof defpackage.ts
            if (r2 == 0) goto L20
            boolean r2 = r1.s()
            if (r2 != 0) goto L20
            goto L26
        L20:
            q31 r2 = r1.v()
            if (r2 != 0) goto L29
        L26:
            j12 r1 = (defpackage.j12) r1
            return r1
        L29:
            r2.r()
            goto L2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0.z():j12");
    }
}
