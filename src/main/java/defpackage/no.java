package defpackage;

import defpackage.dy0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class no extends o40 implements mo, hy {
    public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(no.class, "_decision");
    public static final /* synthetic */ AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(no.class, Object.class, "_state");
    private volatile /* synthetic */ int _decision;
    private volatile /* synthetic */ Object _state;
    public final fx d;
    public final wx e;
    public u40 f;

    public no(fx fxVar, int i2) {
        super(i2);
        this.d = fxVar;
        this.e = fxVar.getContext();
        this._decision = 0;
        this._state = h2.a;
    }

    private final boolean C() {
        return p40.c(this.c) && ((l40) this.d).o();
    }

    public static /* synthetic */ void K(no noVar, Object obj, int i2, Function1 function1, int i3, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i3 & 4) != 0) {
            function1 = null;
        }
        noVar.J(obj, i2, function1);
    }

    public final u40 A() {
        dy0 dy0Var = (dy0) getContext().get(dy0.o);
        if (dy0Var == null) {
            return null;
        }
        u40 u40VarD = dy0.a.d(dy0Var, true, false, new yr(this), 2, null);
        this.f = u40VarD;
        return u40VarD;
    }

    public boolean B() {
        return !(x() instanceof ue1);
    }

    public final jo D(Function1 function1) {
        return function1 instanceof jo ? (jo) function1 : new zt0(function1);
    }

    public final void E(Function1 function1, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + function1 + ", already has " + obj).toString());
    }

    public String F() {
        return "CancellableContinuation";
    }

    public final void G(Throwable th) {
        if (q(th)) {
            return;
        }
        p(th);
        s();
    }

    public final void H() {
        Throwable thR;
        fx fxVar = this.d;
        l40 l40Var = fxVar instanceof l40 ? (l40) fxVar : null;
        if (l40Var == null || (thR = l40Var.r(this)) == null) {
            return;
        }
        r();
        p(thR);
    }

    public final boolean I() {
        Object obj = this._state;
        if ((obj instanceof pu) && ((pu) obj).d != null) {
            r();
            return false;
        }
        this._decision = 0;
        this._state = h2.a;
        return true;
    }

    public final void J(Object obj, int i2, Function1 function1) {
        Object obj2;
        do {
            obj2 = this._state;
            if (!(obj2 instanceof ue1)) {
                if (obj2 instanceof to) {
                    to toVar = (to) obj2;
                    if (toVar.c()) {
                        if (function1 != null) {
                            o(function1, toVar.a);
                            return;
                        }
                        return;
                    }
                }
                h(obj);
                throw new l01();
            }
        } while (!a0.a(i, this, obj2, L((ue1) obj2, obj, i2, function1, null)));
        s();
        u(i2);
    }

    public final Object L(ue1 ue1Var, Object obj, int i2, Function1 function1, Object obj2) {
        if (obj instanceof ru) {
            return obj;
        }
        if (!p40.b(i2) && obj2 == null) {
            return obj;
        }
        if (function1 != null || (((ue1Var instanceof jo) && !(ue1Var instanceof jd)) || obj2 != null)) {
            return new pu(obj, ue1Var instanceof jo ? (jo) ue1Var : null, function1, obj2, null, 16, null);
        }
        return obj;
    }

    public final boolean M() {
        do {
            int i2 = this._decision;
            if (i2 != 0) {
                if (i2 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!g.compareAndSet(this, 0, 2));
        return true;
    }

    public final ha2 N(Object obj, Object obj2, Function1 function1) {
        Object obj3;
        do {
            obj3 = this._state;
            if (!(obj3 instanceof ue1)) {
                if ((obj3 instanceof pu) && obj2 != null && ((pu) obj3).d == obj2) {
                    return oo.a;
                }
                return null;
            }
        } while (!a0.a(i, this, obj3, L((ue1) obj3, obj, this.c, function1, obj2)));
        s();
        return oo.a;
    }

    public final boolean O() {
        do {
            int i2 = this._decision;
            if (i2 != 0) {
                if (i2 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!g.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // defpackage.o40
    public void a(Object obj, Throwable th) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof ue1) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj2 instanceof ru) {
                return;
            }
            if (obj2 instanceof pu) {
                pu puVar = (pu) obj2;
                if (!(!puVar.c())) {
                    throw new IllegalStateException("Must be called at most once".toString());
                }
                if (a0.a(i, this, obj2, pu.b(puVar, null, null, null, null, th, 15, null))) {
                    puVar.d(this, th);
                    return;
                }
            } else if (a0.a(i, this, obj2, new pu(obj2, null, null, null, th, 14, null))) {
                return;
            }
        }
    }

    @Override // defpackage.o40
    public final fx b() {
        return this.d;
    }

    @Override // defpackage.mo
    public Object c(Object obj, Object obj2) {
        return N(obj, obj2, null);
    }

    @Override // defpackage.o40
    public Throwable d(Object obj) {
        Throwable thD = super.d(obj);
        if (thD != null) {
            return thD;
        }
        return null;
    }

    @Override // defpackage.o40
    public Object e(Object obj) {
        return obj instanceof pu ? ((pu) obj).a : obj;
    }

    @Override // defpackage.o40
    public Object g() {
        return x();
    }

    @Override // defpackage.hy
    public hy getCallerFrame() {
        fx fxVar = this.d;
        if (fxVar instanceof hy) {
            return (hy) fxVar;
        }
        return null;
    }

    @Override // defpackage.fx
    public wx getContext() {
        return this.e;
    }

    public final Void h(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    @Override // defpackage.mo
    public void i(yx yxVar, Object obj) {
        fx fxVar = this.d;
        l40 l40Var = fxVar instanceof l40 ? (l40) fxVar : null;
        K(this, obj, (l40Var != null ? l40Var.d : null) == yxVar ? 4 : this.c, null, 4, null);
    }

    @Override // defpackage.mo
    public void j(Function1 function1) {
        jo joVarD = D(function1);
        while (true) {
            Object obj = this._state;
            if (obj instanceof h2) {
                if (a0.a(i, this, obj, joVarD)) {
                    return;
                }
            } else if (obj instanceof jo) {
                E(function1, obj);
            } else {
                boolean z = obj instanceof ru;
                if (z) {
                    ru ruVar = (ru) obj;
                    if (!ruVar.b()) {
                        E(function1, obj);
                    }
                    if (obj instanceof to) {
                        if (!z) {
                            ruVar = null;
                        }
                        m(function1, ruVar != null ? ruVar.a : null);
                        return;
                    }
                    return;
                }
                if (obj instanceof pu) {
                    pu puVar = (pu) obj;
                    if (puVar.b != null) {
                        E(function1, obj);
                    }
                    if (joVarD instanceof jd) {
                        return;
                    }
                    if (puVar.c()) {
                        m(function1, puVar.e);
                        return;
                    } else {
                        if (a0.a(i, this, obj, pu.b(puVar, null, joVarD, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (joVarD instanceof jd) {
                        return;
                    }
                    if (a0.a(i, this, obj, new pu(obj, joVarD, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    @Override // defpackage.mo
    public Object k(Object obj, Object obj2, Function1 function1) {
        return N(obj, obj2, function1);
    }

    public final void l(jo joVar, Throwable th) {
        try {
            joVar.a(th);
        } catch (Throwable th2) {
            cy.a(getContext(), new uu("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void m(Function1 function1, Throwable th) {
        try {
            function1.invoke(th);
        } catch (Throwable th2) {
            cy.a(getContext(), new uu("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // defpackage.mo
    public void n(Object obj, Function1 function1) {
        J(obj, this.c, function1);
    }

    public final void o(Function1 function1, Throwable th) {
        try {
            function1.invoke(th);
        } catch (Throwable th2) {
            cy.a(getContext(), new uu("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public boolean p(Throwable th) {
        Object obj;
        boolean z;
        do {
            obj = this._state;
            if (!(obj instanceof ue1)) {
                return false;
            }
            z = obj instanceof jo;
        } while (!a0.a(i, this, obj, new to(this, th, z)));
        jo joVar = z ? (jo) obj : null;
        if (joVar != null) {
            l(joVar, th);
        }
        s();
        u(this.c);
        return true;
    }

    public final boolean q(Throwable th) {
        if (C()) {
            return ((l40) this.d).p(th);
        }
        return false;
    }

    public final void r() {
        u40 u40Var = this.f;
        if (u40Var == null) {
            return;
        }
        u40Var.dispose();
        this.f = qe1.a;
    }

    @Override // defpackage.fx
    public void resumeWith(Object obj) {
        K(this, vu.b(obj, this), this.c, null, 4, null);
    }

    public final void s() {
        if (C()) {
            return;
        }
        r();
    }

    @Override // defpackage.mo
    public void t(Object obj) {
        u(this.c);
    }

    public String toString() {
        return F() + '(' + yz.c(this.d) + "){" + y() + "}@" + yz.b(this);
    }

    public final void u(int i2) {
        if (M()) {
            return;
        }
        p40.a(this, i2);
    }

    public Throwable v(dy0 dy0Var) {
        return dy0Var.h();
    }

    public final Object w() {
        dy0 dy0Var;
        boolean zC = C();
        if (O()) {
            if (this.f == null) {
                A();
            }
            if (zC) {
                H();
            }
            return ut0.c();
        }
        if (zC) {
            H();
        }
        Object objX = x();
        if (objX instanceof ru) {
            throw ((ru) objX).a;
        }
        if (!p40.b(this.c) || (dy0Var = (dy0) getContext().get(dy0.o)) == null || dy0Var.a()) {
            return e(objX);
        }
        CancellationException cancellationExceptionH = dy0Var.h();
        a(objX, cancellationExceptionH);
        throw cancellationExceptionH;
    }

    public final Object x() {
        return this._state;
    }

    public final String y() {
        Object objX = x();
        return objX instanceof ue1 ? "Active" : objX instanceof to ? "Cancelled" : "Completed";
    }

    public void z() {
        u40 u40VarA = A();
        if (u40VarA != null && B()) {
            u40VarA.dispose();
            this.f = qe1.a;
        }
    }
}
