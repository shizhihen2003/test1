package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes2.dex */
public final class l40 extends o40 implements hy, fx {
    public static final /* synthetic */ AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(l40.class, Object.class, "_reusableCancellableContinuation");
    private volatile /* synthetic */ Object _reusableCancellableContinuation;
    public final yx d;
    public final fx e;
    public Object f;
    public final Object g;

    public l40(yx yxVar, fx fxVar) {
        super(-1);
        this.d = yxVar;
        this.e = fxVar;
        this.f = m40.a;
        this.g = ud2.b(getContext());
        this._reusableCancellableContinuation = null;
    }

    @Override // defpackage.o40
    public void a(Object obj, Throwable th) {
        if (obj instanceof su) {
            ((su) obj).b.invoke(th);
        }
    }

    @Override // defpackage.o40
    public fx b() {
        return this;
    }

    @Override // defpackage.o40
    public Object g() {
        Object obj = this.f;
        this.f = m40.a;
        return obj;
    }

    @Override // defpackage.hy
    public hy getCallerFrame() {
        fx fxVar = this.e;
        if (fxVar instanceof hy) {
            return (hy) fxVar;
        }
        return null;
    }

    @Override // defpackage.fx
    public wx getContext() {
        return this.e.getContext();
    }

    public final void h() {
        while (this._reusableCancellableContinuation == m40.b) {
        }
    }

    public final no l() {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            if (obj == null) {
                this._reusableCancellableContinuation = m40.b;
                return null;
            }
            if (obj instanceof no) {
                if (a0.a(i, this, obj, m40.b)) {
                    return (no) obj;
                }
            } else if (obj != m40.b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final no m() {
        Object obj = this._reusableCancellableContinuation;
        if (obj instanceof no) {
            return (no) obj;
        }
        return null;
    }

    public final boolean o() {
        return this._reusableCancellableContinuation != null;
    }

    public final boolean p(Throwable th) {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            ha2 ha2Var = m40.b;
            if (rt0.a(obj, ha2Var)) {
                if (a0.a(i, this, ha2Var, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (a0.a(i, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public final void q() {
        h();
        no noVarM = m();
        if (noVarM != null) {
            noVarM.r();
        }
    }

    public final Throwable r(mo moVar) {
        ha2 ha2Var;
        do {
            Object obj = this._reusableCancellableContinuation;
            ha2Var = m40.b;
            if (obj != ha2Var) {
                if (obj instanceof Throwable) {
                    if (a0.a(i, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!a0.a(i, this, ha2Var, moVar));
        return null;
    }

    @Override // defpackage.fx
    public void resumeWith(Object obj) {
        wx context = this.e.getContext();
        Object objD = vu.d(obj, null, 1, null);
        if (this.d.isDispatchNeeded(context)) {
            this.f = objD;
            this.c = 0;
            this.d.dispatch(context, this);
            return;
        }
        u90 u90VarB = vd2.a.b();
        if (u90VarB.u()) {
            this.f = objD;
            this.c = 0;
            u90VarB.l(this);
            return;
        }
        u90VarB.s(true);
        try {
            wx context2 = getContext();
            Object objC = ud2.c(context2, this.g);
            try {
                this.e.resumeWith(obj);
                pi2 pi2Var = pi2.a;
                while (u90VarB.z()) {
                }
            } finally {
                ud2.a(context2, objC);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public String toString() {
        return "DispatchedContinuation[" + this.d + ", " + yz.c(this.e) + ']';
    }
}
