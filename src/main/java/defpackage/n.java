package defpackage;

import defpackage.my1;
import defpackage.q31;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public abstract class n extends b0 implements vq {

    public static class a extends ev1 {
        public final mo d;
        public final int e;

        public a(mo moVar, int i) {
            this.d = moVar;
            this.e = i;
        }

        @Override // defpackage.ev1
        public void A(ts tsVar) {
            if (this.e == 1) {
                this.d.resumeWith(my1.a(ar.a(ar.b.a(tsVar.d))));
                return;
            }
            mo moVar = this.d;
            my1.a aVar = my1.a;
            moVar.resumeWith(my1.a(oy1.a(tsVar.F())));
        }

        public final Object B(Object obj) {
            return this.e == 1 ? ar.a(ar.b.b(obj)) : obj;
        }

        @Override // defpackage.gv1
        public void e(Object obj) {
            this.d.t(oo.a);
        }

        @Override // defpackage.gv1
        public ha2 f(Object obj, q31.b bVar) {
            if (this.d.k(B(obj), null, z(obj)) == null) {
                return null;
            }
            return oo.a;
        }

        @Override // defpackage.q31
        public String toString() {
            return "ReceiveElement@" + yz.b(this) + "[receiveMode=" + this.e + ']';
        }
    }

    public static final class b extends a {
        public final Function1 f;

        public b(mo moVar, int i, Function1 function1) {
            super(moVar, i);
            this.f = function1;
        }

        @Override // defpackage.ev1
        public Function1 z(Object obj) {
            return vh1.a(this.f, obj, this.d.getContext());
        }
    }

    public final class c extends jd {
        public final ev1 a;

        public c(ev1 ev1Var) {
            this.a = ev1Var;
        }

        @Override // defpackage.ko
        public void a(Throwable th) {
            if (this.a.t()) {
                n.this.K();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return pi2.a;
        }

        public String toString() {
            return "RemoveReceiveOnCancel[" + this.a + ']';
        }
    }

    public static final class d extends q31.a {
        public final /* synthetic */ n d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(q31 q31Var, n nVar) {
            super(q31Var);
            this.d = nVar;
        }

        @Override // defpackage.z9
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object g(q31 q31Var) {
            if (this.d.G()) {
                return null;
            }
            return p31.a();
        }
    }

    public static final class e extends hx {
        public /* synthetic */ Object a;
        public int c;

        public e(fx fxVar) {
            super(fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objD = n.this.d(this);
            return objD == ut0.c() ? objD : ar.a(objD);
        }
    }

    public n(Function1 function1) {
        super(function1);
    }

    public final boolean C(Throwable th) {
        boolean zL = l(th);
        I(zL);
        return zL;
    }

    public final boolean D(ev1 ev1Var) {
        boolean zE = E(ev1Var);
        if (zE) {
            L();
        }
        return zE;
    }

    public boolean E(ev1 ev1Var) {
        int iX;
        q31 q31VarP;
        if (!F()) {
            o31 o31VarK = k();
            d dVar = new d(ev1Var, this);
            do {
                q31 q31VarP2 = o31VarK.p();
                if (!(!(q31VarP2 instanceof j12))) {
                    return false;
                }
                iX = q31VarP2.x(ev1Var, o31VarK, dVar);
                if (iX != 1) {
                }
            } while (iX != 2);
            return false;
        }
        o31 o31VarK2 = k();
        do {
            q31VarP = o31VarK2.p();
            if (!(!(q31VarP instanceof j12))) {
                return false;
            }
        } while (!q31VarP.i(ev1Var, o31VarK2));
        return true;
    }

    public abstract boolean F();

    public abstract boolean G();

    public boolean H() {
        return i() != null && G();
    }

    public void I(boolean z) {
        ts tsVarJ = j();
        if (tsVarJ == null) {
            throw new IllegalStateException("Cannot happen".toString());
        }
        Object objB = fs0.b(null, 1, null);
        while (true) {
            q31 q31VarP = tsVarJ.p();
            if (q31VarP instanceof o31) {
                J(objB, tsVarJ);
                return;
            } else if (q31VarP.t()) {
                objB = fs0.c(objB, (j12) q31VarP);
            } else {
                q31VarP.q();
            }
        }
    }

    public void J(Object obj, ts tsVar) {
        if (obj == null) {
            return;
        }
        if (!(obj instanceof ArrayList)) {
            ((j12) obj).A(tsVar);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        int size = arrayList.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            } else {
                ((j12) arrayList.get(size)).A(tsVar);
            }
        }
    }

    public void K() {
    }

    public void L() {
    }

    public Object M() {
        while (true) {
            j12 j12VarZ = z();
            if (j12VarZ == null) {
                return o.d;
            }
            if (j12VarZ.B(null) != null) {
                j12VarZ.y();
                return j12VarZ.z();
            }
            j12VarZ.C();
        }
    }

    public final Object N(int i, fx fxVar) {
        no noVarB = po.b(tt0.b(fxVar));
        a aVar = this.a == null ? new a(noVarB, i) : new b(noVarB, i, this.a);
        while (true) {
            if (D(aVar)) {
                O(noVarB, aVar);
                break;
            }
            Object objM = M();
            if (objM instanceof ts) {
                aVar.A((ts) objM);
                break;
            }
            if (objM != o.d) {
                noVarB.n(aVar.B(objM), aVar.z(objM));
                break;
            }
        }
        Object objW = noVarB.w();
        if (objW == ut0.c()) {
            xz.c(fxVar);
        }
        return objW;
    }

    public final void O(mo moVar, ev1 ev1Var) {
        moVar.j(new c(ev1Var));
    }

    @Override // defpackage.fv1
    public final void b(CancellationException cancellationException) {
        if (H()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new CancellationException(yz.a(this) + " was cancelled");
        }
        C(cancellationException);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fv1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(defpackage.fx r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof n.e
            if (r0 == 0) goto L13
            r0 = r5
            n$e r0 = (n.e) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            n$e r0 = new n$e
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.a
            java.lang.Object r1 = defpackage.st0.c()
            int r2 = r0.c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            defpackage.oy1.b(r5)
            goto L5b
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            defpackage.oy1.b(r5)
            java.lang.Object r5 = r4.M()
            ha2 r2 = defpackage.o.d
            if (r5 == r2) goto L52
            boolean r0 = r5 instanceof defpackage.ts
            if (r0 == 0) goto L4b
            ar$b r0 = defpackage.ar.b
            ts r5 = (defpackage.ts) r5
            java.lang.Throwable r5 = r5.d
            java.lang.Object r5 = r0.a(r5)
            goto L51
        L4b:
            ar$b r0 = defpackage.ar.b
            java.lang.Object r5 = r0.b(r5)
        L51:
            return r5
        L52:
            r0.c = r3
            java.lang.Object r5 = r4.N(r3, r0)
            if (r5 != r1) goto L5b
            return r1
        L5b:
            ar r5 = (defpackage.ar) r5
            java.lang.Object r5 = r5.i()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n.d(fx):java.lang.Object");
    }

    @Override // defpackage.b0
    public gv1 y() {
        gv1 gv1VarY = super.y();
        if (gv1VarY != null && !(gv1VarY instanceof ts)) {
            K();
        }
        return gv1VarY;
    }
}
