package defpackage;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class qv extends n {
    public final ReentrantLock d;
    public Object e;

    public qv(Function1 function1) {
        super(function1);
        this.d = new ReentrantLock();
        this.e = o.a;
    }

    @Override // defpackage.n
    public boolean E(ev1 ev1Var) {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            return super.E(ev1Var);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.n
    public final boolean F() {
        return false;
    }

    @Override // defpackage.n
    public final boolean G() {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            return this.e == o.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.n
    public void I(boolean z) {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            ji2 ji2VarP = P(o.a);
            pi2 pi2Var = pi2.a;
            reentrantLock.unlock();
            super.I(z);
            if (ji2VarP != null) {
                throw ji2VarP;
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // defpackage.n
    public Object M() {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            Object obj = this.e;
            ha2 ha2Var = o.a;
            if (obj != ha2Var) {
                this.e = ha2Var;
                pi2 pi2Var = pi2.a;
                return obj;
            }
            Object objJ = j();
            if (objJ == null) {
                objJ = o.d;
            }
            return objJ;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final ji2 P(Object obj) {
        Function1 function1;
        Object obj2 = this.e;
        ji2 ji2VarD = null;
        if (obj2 != o.a && (function1 = this.a) != null) {
            ji2VarD = vh1.d(function1, obj2, null, 2, null);
        }
        this.e = obj;
        return ji2VarD;
    }

    @Override // defpackage.b0
    public String h() {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            return "(value=" + this.e + ')';
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.b0
    public final boolean q() {
        return false;
    }

    @Override // defpackage.b0
    public final boolean r() {
        return false;
    }

    @Override // defpackage.b0
    public Object u(Object obj) {
        gv1 gv1VarY;
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            ts tsVarJ = j();
            if (tsVarJ != null) {
                return tsVarJ;
            }
            if (this.e == o.a) {
                do {
                    gv1VarY = y();
                    if (gv1VarY != null) {
                        if (gv1VarY instanceof ts) {
                            return gv1VarY;
                        }
                        rt0.c(gv1VarY);
                    }
                } while (gv1VarY.f(obj, null) == null);
                pi2 pi2Var = pi2.a;
                reentrantLock.unlock();
                gv1VarY.e(obj);
                return gv1VarY.b();
            }
            ji2 ji2VarP = P(obj);
            if (ji2VarP == null) {
                return o.b;
            }
            throw ji2VarP;
        } finally {
            reentrantLock.unlock();
        }
    }
}
