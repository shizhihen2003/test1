package defpackage;

import defpackage.dy0;
import defpackage.q31;
import defpackage.wx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public class oy0 implements dy0, bs, sj1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(oy0.class, Object.class, "_state");
    private volatile /* synthetic */ Object _parentHandle;
    private volatile /* synthetic */ Object _state;

    public static final class a extends ny0 {
        public final oy0 e;
        public final b f;
        public final as g;
        public final Object i;

        public a(oy0 oy0Var, b bVar, as asVar, Object obj) {
            this.e = oy0Var;
            this.f = bVar;
            this.g = asVar;
            this.i = obj;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            y((Throwable) obj);
            return pi2.a;
        }

        @Override // defpackage.tu
        public void y(Throwable th) {
            this.e.H(this.f, this.g, this.i);
        }
    }

    public static final class b implements rr0 {
        private volatile /* synthetic */ Object _exceptionsHolder = null;
        private volatile /* synthetic */ int _isCompleting;
        private volatile /* synthetic */ Object _rootCause;
        public final pe1 a;

        public b(pe1 pe1Var, boolean z, Throwable th) {
            this.a = pe1Var;
            this._isCompleting = z ? 1 : 0;
            this._rootCause = th;
        }

        @Override // defpackage.rr0
        public boolean a() {
            return f() == null;
        }

        public final void b(Throwable th) {
            Throwable thF = f();
            if (thF == null) {
                m(th);
                return;
            }
            if (th == thF) {
                return;
            }
            Object objE = e();
            if (objE == null) {
                l(th);
                return;
            }
            if (objE instanceof Throwable) {
                if (th == objE) {
                    return;
                }
                ArrayList arrayListC = c();
                arrayListC.add(objE);
                arrayListC.add(th);
                l(arrayListC);
                return;
            }
            if (objE instanceof ArrayList) {
                ((ArrayList) objE).add(th);
                return;
            }
            throw new IllegalStateException(("State is " + objE).toString());
        }

        public final ArrayList c() {
            return new ArrayList(4);
        }

        @Override // defpackage.rr0
        public pe1 d() {
            return this.a;
        }

        public final Object e() {
            return this._exceptionsHolder;
        }

        public final Throwable f() {
            return (Throwable) this._rootCause;
        }

        public final boolean g() {
            return f() != null;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
        public final boolean h() {
            return this._isCompleting;
        }

        public final boolean i() {
            return e() == py0.e;
        }

        public final List j(Throwable th) {
            ArrayList arrayListC;
            Object objE = e();
            if (objE == null) {
                arrayListC = c();
            } else if (objE instanceof Throwable) {
                ArrayList arrayListC2 = c();
                arrayListC2.add(objE);
                arrayListC = arrayListC2;
            } else {
                if (!(objE instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + objE).toString());
                }
                arrayListC = (ArrayList) objE;
            }
            Throwable thF = f();
            if (thF != null) {
                arrayListC.add(0, thF);
            }
            if (th != null && !rt0.a(th, thF)) {
                arrayListC.add(th);
            }
            l(py0.e);
            return arrayListC;
        }

        public final void k(boolean z) {
            this._isCompleting = z ? 1 : 0;
        }

        public final void l(Object obj) {
            this._exceptionsHolder = obj;
        }

        public final void m(Throwable th) {
            this._rootCause = th;
        }

        public String toString() {
            return "Finishing[cancelling=" + g() + ", completing=" + h() + ", rootCause=" + f() + ", exceptions=" + e() + ", list=" + d() + ']';
        }
    }

    public static final class c extends q31.a {
        public final /* synthetic */ oy0 d;
        public final /* synthetic */ Object e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(q31 q31Var, oy0 oy0Var, Object obj) {
            super(q31Var);
            this.d = oy0Var;
            this.e = obj;
        }

        @Override // defpackage.z9
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object g(q31 q31Var) {
            if (this.d.R() == this.e) {
                return null;
            }
            return p31.a();
        }
    }

    public oy0(boolean z) {
        this._state = z ? py0.g : py0.f;
        this._parentHandle = null;
    }

    public static /* synthetic */ CancellationException q0(oy0 oy0Var, Throwable th, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return oy0Var.p0(th, str);
    }

    public final boolean A(Object obj) throws Throwable {
        Object objZ = py0.a;
        if (O() && (objZ = C(obj)) == py0.b) {
            return true;
        }
        if (objZ == py0.a) {
            objZ = Z(obj);
        }
        if (objZ == py0.a || objZ == py0.b) {
            return true;
        }
        if (objZ == py0.d) {
            return false;
        }
        y(objZ);
        return true;
    }

    public void B(Throwable th) throws Throwable {
        A(th);
    }

    public final Object C(Object obj) {
        Object objU0;
        do {
            Object objR = R();
            if (!(objR instanceof rr0) || ((objR instanceof b) && ((b) objR).h())) {
                return py0.a;
            }
            objU0 = u0(objR, new ru(I(obj), false, 2, null));
        } while (objU0 == py0.c);
        return objU0;
    }

    public final boolean D(Throwable th) {
        if (Y()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        zr zrVarQ = Q();
        return (zrVarQ == null || zrVarQ == qe1.a) ? z : zrVarQ.c(th) || z;
    }

    public String E() {
        return "Job was cancelled";
    }

    public boolean F(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return A(th) && N();
    }

    public final void G(rr0 rr0Var, Object obj) throws Throwable {
        zr zrVarQ = Q();
        if (zrVarQ != null) {
            zrVarQ.dispose();
            m0(qe1.a);
        }
        ru ruVar = obj instanceof ru ? (ru) obj : null;
        Throwable th = ruVar != null ? ruVar.a : null;
        if (!(rr0Var instanceof ny0)) {
            pe1 pe1VarD = rr0Var.d();
            if (pe1VarD != null) {
                f0(pe1VarD, th);
                return;
            }
            return;
        }
        try {
            ((ny0) rr0Var).y(th);
        } catch (Throwable th2) {
            T(new uu("Exception in completion handler " + rr0Var + " for " + this, th2));
        }
    }

    public final void H(b bVar, as asVar, Object obj) {
        as asVarD0 = d0(asVar);
        if (asVarD0 == null || !w0(bVar, asVarD0, obj)) {
            y(J(bVar, obj));
        }
    }

    public final Throwable I(Object obj) {
        if (obj == null || (obj instanceof Throwable)) {
            Throwable th = (Throwable) obj;
            return th == null ? new ey0(E(), null, this) : th;
        }
        if (obj != null) {
            return ((sj1) obj).o();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
    }

    public final Object J(b bVar, Object obj) throws Throwable {
        boolean zG;
        Throwable thM;
        ru ruVar = obj instanceof ru ? (ru) obj : null;
        Throwable th = ruVar != null ? ruVar.a : null;
        synchronized (bVar) {
            zG = bVar.g();
            List listJ = bVar.j(th);
            thM = M(bVar, listJ);
            if (thM != null) {
                x(thM, listJ);
            }
        }
        if (thM != null && thM != th) {
            obj = new ru(thM, false, 2, null);
        }
        if (thM != null && (D(thM) || S(thM))) {
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            }
            ((ru) obj).b();
        }
        if (!zG) {
            g0(thM);
        }
        h0(obj);
        a0.a(a, this, bVar, py0.g(obj));
        G(bVar, obj);
        return obj;
    }

    public final as K(rr0 rr0Var) {
        as asVar = rr0Var instanceof as ? (as) rr0Var : null;
        if (asVar != null) {
            return asVar;
        }
        pe1 pe1VarD = rr0Var.d();
        if (pe1VarD != null) {
            return d0(pe1VarD);
        }
        return null;
    }

    public final Throwable L(Object obj) {
        ru ruVar = obj instanceof ru ? (ru) obj : null;
        if (ruVar != null) {
            return ruVar.a;
        }
        return null;
    }

    public final Throwable M(b bVar, List list) {
        Object obj = null;
        if (list.isEmpty()) {
            if (bVar.g()) {
                return new ey0(E(), null, this);
            }
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (!(((Throwable) next) instanceof CancellationException)) {
                obj = next;
                break;
            }
        }
        Throwable th = (Throwable) obj;
        return th != null ? th : (Throwable) list.get(0);
    }

    public boolean N() {
        return true;
    }

    public boolean O() {
        return false;
    }

    public final pe1 P(rr0 rr0Var) {
        pe1 pe1VarD = rr0Var.d();
        if (pe1VarD != null) {
            return pe1VarD;
        }
        if (rr0Var instanceof o80) {
            return new pe1();
        }
        if (rr0Var instanceof ny0) {
            k0((ny0) rr0Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + rr0Var).toString());
    }

    public final zr Q() {
        return (zr) this._parentHandle;
    }

    public final Object R() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof ai1)) {
                return obj;
            }
            ((ai1) obj).c(this);
        }
    }

    public boolean S(Throwable th) {
        return false;
    }

    public final void U(dy0 dy0Var) {
        if (dy0Var == null) {
            m0(qe1.a);
            return;
        }
        dy0Var.start();
        zr zrVarQ = dy0Var.q(this);
        m0(zrVarQ);
        if (X()) {
            zrVarQ.dispose();
            m0(qe1.a);
        }
    }

    public final u40 V(Function1 function1) {
        return f(false, true, function1);
    }

    public final boolean W() {
        Object objR = R();
        return (objR instanceof ru) || ((objR instanceof b) && ((b) objR).g());
    }

    public final boolean X() {
        return !(R() instanceof rr0);
    }

    public boolean Y() {
        return false;
    }

    public final Object Z(Object obj) throws Throwable {
        Throwable thI = null;
        while (true) {
            Object objR = R();
            if (objR instanceof b) {
                synchronized (objR) {
                    if (((b) objR).i()) {
                        return py0.d;
                    }
                    boolean zG = ((b) objR).g();
                    if (obj != null || !zG) {
                        if (thI == null) {
                            thI = I(obj);
                        }
                        ((b) objR).b(thI);
                    }
                    Throwable thF = zG ^ true ? ((b) objR).f() : null;
                    if (thF != null) {
                        e0(((b) objR).d(), thF);
                    }
                    return py0.a;
                }
            }
            if (!(objR instanceof rr0)) {
                return py0.d;
            }
            if (thI == null) {
                thI = I(obj);
            }
            rr0 rr0Var = (rr0) objR;
            if (!rr0Var.a()) {
                Object objU0 = u0(objR, new ru(thI, false, 2, null));
                if (objU0 == py0.a) {
                    throw new IllegalStateException(("Cannot happen in " + objR).toString());
                }
                if (objU0 != py0.c) {
                    return objU0;
                }
            } else if (t0(rr0Var, thI)) {
                return py0.a;
            }
        }
    }

    @Override // defpackage.dy0
    public boolean a() {
        Object objR = R();
        return (objR instanceof rr0) && ((rr0) objR).a();
    }

    public final Object a0(Object obj) {
        Object objU0;
        do {
            objU0 = u0(R(), obj);
            if (objU0 == py0.a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, L(obj));
            }
        } while (objU0 == py0.c);
        return objU0;
    }

    @Override // defpackage.dy0
    public void b(CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new ey0(E(), null, this);
        }
        B(cancellationException);
    }

    public final ny0 b0(Function1 function1, boolean z) {
        ny0 bu0Var;
        if (z) {
            bu0Var = function1 instanceof fy0 ? (fy0) function1 : null;
            if (bu0Var == null) {
                bu0Var = new au0(function1);
            }
        } else {
            bu0Var = function1 instanceof ny0 ? (ny0) function1 : null;
            if (bu0Var == null) {
                bu0Var = new bu0(function1);
            }
        }
        bu0Var.A(this);
        return bu0Var;
    }

    public String c0() {
        return yz.a(this);
    }

    public final as d0(q31 q31Var) {
        while (q31Var.s()) {
            q31Var = q31Var.p();
        }
        while (true) {
            q31Var = q31Var.o();
            if (!q31Var.s()) {
                if (q31Var instanceof as) {
                    return (as) q31Var;
                }
                if (q31Var instanceof pe1) {
                    return null;
                }
            }
        }
    }

    public final void e0(pe1 pe1Var, Throwable th) throws Throwable {
        g0(th);
        uu uuVar = null;
        for (q31 q31VarO = (q31) pe1Var.n(); !rt0.a(q31VarO, pe1Var); q31VarO = q31VarO.o()) {
            if (q31VarO instanceof fy0) {
                ny0 ny0Var = (ny0) q31VarO;
                try {
                    ny0Var.y(th);
                } catch (Throwable th2) {
                    if (uuVar != null) {
                        ea0.a(uuVar, th2);
                    } else {
                        uuVar = new uu("Exception in completion handler " + ny0Var + " for " + this, th2);
                        pi2 pi2Var = pi2.a;
                    }
                }
            }
        }
        if (uuVar != null) {
            T(uuVar);
        }
        D(th);
    }

    @Override // defpackage.dy0
    public final u40 f(boolean z, boolean z2, Function1 function1) {
        ny0 ny0VarB0 = b0(function1, z);
        while (true) {
            Object objR = R();
            if (objR instanceof o80) {
                o80 o80Var = (o80) objR;
                if (!o80Var.a()) {
                    j0(o80Var);
                } else if (a0.a(a, this, objR, ny0VarB0)) {
                    return ny0VarB0;
                }
            } else {
                if (!(objR instanceof rr0)) {
                    if (z2) {
                        ru ruVar = objR instanceof ru ? (ru) objR : null;
                        function1.invoke(ruVar != null ? ruVar.a : null);
                    }
                    return qe1.a;
                }
                pe1 pe1VarD = ((rr0) objR).d();
                if (pe1VarD != null) {
                    u40 u40Var = qe1.a;
                    if (z && (objR instanceof b)) {
                        synchronized (objR) {
                            try {
                                thF = ((b) objR).f();
                                if (thF == null || ((function1 instanceof as) && !((b) objR).h())) {
                                    if (w(objR, pe1VarD, ny0VarB0)) {
                                        if (thF == null) {
                                            return ny0VarB0;
                                        }
                                        u40Var = ny0VarB0;
                                    }
                                }
                                pi2 pi2Var = pi2.a;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    if (thF != null) {
                        if (z2) {
                            function1.invoke(thF);
                        }
                        return u40Var;
                    }
                    if (w(objR, pe1VarD, ny0VarB0)) {
                        return ny0VarB0;
                    }
                } else {
                    if (objR == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    }
                    k0((ny0) objR);
                }
            }
        }
    }

    public final void f0(pe1 pe1Var, Throwable th) throws Throwable {
        uu uuVar = null;
        for (q31 q31VarO = (q31) pe1Var.n(); !rt0.a(q31VarO, pe1Var); q31VarO = q31VarO.o()) {
            if (q31VarO instanceof ny0) {
                ny0 ny0Var = (ny0) q31VarO;
                try {
                    ny0Var.y(th);
                } catch (Throwable th2) {
                    if (uuVar != null) {
                        ea0.a(uuVar, th2);
                    } else {
                        uuVar = new uu("Exception in completion handler " + ny0Var + " for " + this, th2);
                        pi2 pi2Var = pi2.a;
                    }
                }
            }
        }
        if (uuVar != null) {
            T(uuVar);
        }
    }

    @Override // defpackage.wx
    public Object fold(Object obj, Function2 function2) {
        return dy0.a.b(this, obj, function2);
    }

    public void g0(Throwable th) {
    }

    @Override // wx.b, defpackage.wx
    public wx.b get(wx.c cVar) {
        return dy0.a.c(this, cVar);
    }

    @Override // wx.b
    public final wx.c getKey() {
        return dy0.o;
    }

    @Override // defpackage.dy0
    public final CancellationException h() {
        Object objR = R();
        if (!(objR instanceof b)) {
            if (objR instanceof rr0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (objR instanceof ru) {
                return q0(this, ((ru) objR).a, null, 1, null);
            }
            return new ey0(yz.a(this) + " has completed normally", null, this);
        }
        Throwable thF = ((b) objR).f();
        if (thF != null) {
            CancellationException cancellationExceptionP0 = p0(thF, yz.a(this) + " is cancelling");
            if (cancellationExceptionP0 != null) {
                return cancellationExceptionP0;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    public void h0(Object obj) {
    }

    public void i0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [qr0] */
    public final void j0(o80 o80Var) {
        pe1 pe1Var = new pe1();
        if (!o80Var.a()) {
            pe1Var = new qr0(pe1Var);
        }
        a0.a(a, this, o80Var, pe1Var);
    }

    public final void k0(ny0 ny0Var) {
        ny0Var.j(new pe1());
        a0.a(a, this, ny0Var, ny0Var.o());
    }

    public final void l0(ny0 ny0Var) {
        Object objR;
        do {
            objR = R();
            if (!(objR instanceof ny0)) {
                if (!(objR instanceof rr0) || ((rr0) objR).d() == null) {
                    return;
                }
                ny0Var.t();
                return;
            }
            if (objR != ny0Var) {
                return;
            }
        } while (!a0.a(a, this, objR, py0.g));
    }

    @Override // defpackage.bs
    public final void m(sj1 sj1Var) throws Throwable {
        A(sj1Var);
    }

    public final void m0(zr zrVar) {
        this._parentHandle = zrVar;
    }

    @Override // defpackage.wx
    public wx minusKey(wx.c cVar) {
        return dy0.a.e(this, cVar);
    }

    public final int n0(Object obj) {
        if (obj instanceof o80) {
            if (((o80) obj).a()) {
                return 0;
            }
            if (!a0.a(a, this, obj, py0.g)) {
                return -1;
            }
            i0();
            return 1;
        }
        if (!(obj instanceof qr0)) {
            return 0;
        }
        if (!a0.a(a, this, obj, ((qr0) obj).d())) {
            return -1;
        }
        i0();
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    @Override // defpackage.sj1
    public CancellationException o() {
        CancellationException cancellationExceptionF;
        Object objR = R();
        if (objR instanceof b) {
            cancellationExceptionF = ((b) objR).f();
        } else if (objR instanceof ru) {
            cancellationExceptionF = ((ru) objR).a;
        } else {
            if (objR instanceof rr0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objR).toString());
            }
            cancellationExceptionF = null;
        }
        CancellationException cancellationException = cancellationExceptionF instanceof CancellationException ? cancellationExceptionF : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new ey0("Parent job is " + o0(objR), cancellationExceptionF, this);
    }

    public final String o0(Object obj) {
        if (!(obj instanceof b)) {
            return obj instanceof rr0 ? ((rr0) obj).a() ? "Active" : "New" : obj instanceof ru ? "Cancelled" : "Completed";
        }
        b bVar = (b) obj;
        return bVar.g() ? "Cancelling" : bVar.h() ? "Completing" : "Active";
    }

    public final CancellationException p0(Throwable th, String str) {
        CancellationException ey0Var = th instanceof CancellationException ? (CancellationException) th : null;
        if (ey0Var == null) {
            if (str == null) {
                str = E();
            }
            ey0Var = new ey0(str, th, this);
        }
        return ey0Var;
    }

    @Override // defpackage.wx
    public wx plus(wx wxVar) {
        return dy0.a.f(this, wxVar);
    }

    @Override // defpackage.dy0
    public final zr q(bs bsVar) {
        return (zr) dy0.a.d(this, true, false, new as(bsVar), 2, null);
    }

    public final String r0() {
        return c0() + '{' + o0(R()) + '}';
    }

    public final boolean s0(rr0 rr0Var, Object obj) throws Throwable {
        if (!a0.a(a, this, rr0Var, py0.g(obj))) {
            return false;
        }
        g0(null);
        h0(obj);
        G(rr0Var, obj);
        return true;
    }

    @Override // defpackage.dy0
    public final boolean start() {
        int iN0;
        do {
            iN0 = n0(R());
            if (iN0 == 0) {
                return false;
            }
        } while (iN0 != 1);
        return true;
    }

    public final boolean t0(rr0 rr0Var, Throwable th) throws Throwable {
        pe1 pe1VarP = P(rr0Var);
        if (pe1VarP == null) {
            return false;
        }
        if (!a0.a(a, this, rr0Var, new b(pe1VarP, false, th))) {
            return false;
        }
        e0(pe1VarP, th);
        return true;
    }

    public String toString() {
        return r0() + '@' + yz.b(this);
    }

    public final Object u0(Object obj, Object obj2) {
        return !(obj instanceof rr0) ? py0.a : ((!(obj instanceof o80) && !(obj instanceof ny0)) || (obj instanceof as) || (obj2 instanceof ru)) ? v0((rr0) obj, obj2) : s0((rr0) obj, obj2) ? obj2 : py0.c;
    }

    public final Object v0(rr0 rr0Var, Object obj) throws Throwable {
        pe1 pe1VarP = P(rr0Var);
        if (pe1VarP == null) {
            return py0.c;
        }
        b bVar = rr0Var instanceof b ? (b) rr0Var : null;
        if (bVar == null) {
            bVar = new b(pe1VarP, false, null);
        }
        tv1 tv1Var = new tv1();
        synchronized (bVar) {
            if (bVar.h()) {
                return py0.a;
            }
            bVar.k(true);
            if (bVar != rr0Var && !a0.a(a, this, rr0Var, bVar)) {
                return py0.c;
            }
            boolean zG = bVar.g();
            ru ruVar = obj instanceof ru ? (ru) obj : null;
            if (ruVar != null) {
                bVar.b(ruVar.a);
            }
            Throwable thF = Boolean.valueOf(true ^ zG).booleanValue() ? bVar.f() : null;
            tv1Var.a = thF;
            pi2 pi2Var = pi2.a;
            if (thF != null) {
                e0(pe1VarP, thF);
            }
            as asVarK = K(rr0Var);
            return (asVarK == null || !w0(bVar, asVarK, obj)) ? J(bVar, obj) : py0.b;
        }
    }

    public final boolean w(Object obj, pe1 pe1Var, ny0 ny0Var) {
        int iX;
        c cVar = new c(ny0Var, this, obj);
        do {
            iX = pe1Var.p().x(ny0Var, pe1Var, cVar);
            if (iX == 1) {
                return true;
            }
        } while (iX != 2);
        return false;
    }

    public final boolean w0(b bVar, as asVar, Object obj) {
        while (dy0.a.d(asVar.e, false, false, new a(this, bVar, asVar, obj), 1, null) == qe1.a) {
            asVar = d0(asVar);
            if (asVar == null) {
                return false;
            }
        }
        return true;
    }

    public final void x(Throwable th, List list) {
        if (list.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Throwable th2 = (Throwable) it.next();
            if (th2 != th && th2 != th && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                ea0.a(th, th2);
            }
        }
    }

    public void y(Object obj) {
    }

    public final boolean z(Throwable th) {
        return A(th);
    }

    public void T(Throwable th) throws Throwable {
        throw th;
    }
}
