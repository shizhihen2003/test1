package defpackage;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class k8 extends n {
    public final int d;
    public final qf e;
    public final ReentrantLock f;
    public Object[] g;
    public int i;
    private volatile /* synthetic */ int size;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[qf.values().length];
            iArr[qf.SUSPEND.ordinal()] = 1;
            iArr[qf.DROP_LATEST.ordinal()] = 2;
            iArr[qf.DROP_OLDEST.ordinal()] = 3;
            a = iArr;
        }
    }

    public k8(int i, qf qfVar, Function1 function1) {
        super(function1);
        this.d = i;
        this.e = qfVar;
        if (i < 1) {
            throw new IllegalArgumentException(("ArrayChannel capacity must be at least 1, but " + i + " was specified").toString());
        }
        this.f = new ReentrantLock();
        Object[] objArr = new Object[Math.min(i, 8)];
        b9.m(objArr, o.a, 0, 0, 6, null);
        this.g = objArr;
        this.size = 0;
    }

    @Override // defpackage.n
    public boolean E(ev1 ev1Var) {
        ReentrantLock reentrantLock = this.f;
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
        return this.size == 0;
    }

    @Override // defpackage.n
    public boolean H() {
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            return super.H();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.n
    public void I(boolean z) {
        Function1 function1 = this.a;
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            int i = this.size;
            ji2 ji2VarC = null;
            for (int i2 = 0; i2 < i; i2++) {
                Object obj = this.g[this.i];
                if (function1 != null && obj != o.a) {
                    ji2VarC = vh1.c(function1, obj, ji2VarC);
                }
                Object[] objArr = this.g;
                int i3 = this.i;
                objArr[i3] = o.a;
                this.i = (i3 + 1) % objArr.length;
            }
            this.size = 0;
            pi2 pi2Var = pi2.a;
            reentrantLock.unlock();
            super.I(z);
            if (ji2VarC != null) {
                throw ji2VarC;
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // defpackage.n
    public Object M() {
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            int i = this.size;
            if (i == 0) {
                Object objJ = j();
                if (objJ == null) {
                    objJ = o.d;
                }
                return objJ;
            }
            Object[] objArr = this.g;
            int i2 = this.i;
            Object obj = objArr[i2];
            j12 j12Var = null;
            objArr[i2] = null;
            this.size = i - 1;
            Object objZ = o.d;
            boolean z = false;
            if (i == this.d) {
                j12 j12Var2 = null;
                while (true) {
                    j12 j12VarZ = z();
                    if (j12VarZ == null) {
                        j12Var = j12Var2;
                        break;
                    }
                    rt0.c(j12VarZ);
                    if (j12VarZ.B(null) != null) {
                        objZ = j12VarZ.z();
                        z = true;
                        j12Var = j12VarZ;
                        break;
                    }
                    j12VarZ.C();
                    j12Var2 = j12VarZ;
                }
            }
            if (objZ != o.d && !(objZ instanceof ts)) {
                this.size = i;
                Object[] objArr2 = this.g;
                objArr2[(this.i + i) % objArr2.length] = objZ;
            }
            this.i = (this.i + 1) % this.g.length;
            pi2 pi2Var = pi2.a;
            if (z) {
                rt0.c(j12Var);
                j12Var.y();
            }
            return obj;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void P(int i, Object obj) {
        if (i < this.d) {
            Q(i);
            Object[] objArr = this.g;
            objArr[(this.i + i) % objArr.length] = obj;
        } else {
            Object[] objArr2 = this.g;
            int i2 = this.i;
            objArr2[i2 % objArr2.length] = null;
            objArr2[(i + i2) % objArr2.length] = obj;
            this.i = (i2 + 1) % objArr2.length;
        }
    }

    public final void Q(int i) {
        Object[] objArr = this.g;
        if (i >= objArr.length) {
            int iMin = Math.min(objArr.length * 2, this.d);
            Object[] objArr2 = new Object[iMin];
            for (int i2 = 0; i2 < i; i2++) {
                Object[] objArr3 = this.g;
                objArr2[i2] = objArr3[(this.i + i2) % objArr3.length];
            }
            b9.k(objArr2, o.a, i, iMin);
            this.g = objArr2;
            this.i = 0;
        }
    }

    public final ha2 R(int i) {
        if (i < this.d) {
            this.size = i + 1;
            return null;
        }
        int i2 = a.a[this.e.ordinal()];
        if (i2 == 1) {
            return o.c;
        }
        if (i2 == 2) {
            return o.b;
        }
        if (i2 == 3) {
            return null;
        }
        throw new ne1();
    }

    @Override // defpackage.b0
    public Object f(j12 j12Var) {
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            return super.f(j12Var);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.b0
    public String h() {
        return "(buffer:capacity=" + this.d + ",size=" + this.size + ')';
    }

    @Override // defpackage.b0
    public final boolean q() {
        return false;
    }

    @Override // defpackage.b0
    public final boolean r() {
        return this.size == this.d && this.e == qf.SUSPEND;
    }

    @Override // defpackage.b0
    public Object u(Object obj) {
        gv1 gv1VarY;
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            int i = this.size;
            ts tsVarJ = j();
            if (tsVarJ != null) {
                return tsVarJ;
            }
            ha2 ha2VarR = R(i);
            if (ha2VarR != null) {
                return ha2VarR;
            }
            if (i == 0) {
                do {
                    gv1VarY = y();
                    if (gv1VarY != null) {
                        if (gv1VarY instanceof ts) {
                            this.size = i;
                            return gv1VarY;
                        }
                        rt0.c(gv1VarY);
                    }
                } while (gv1VarY.f(obj, null) == null);
                this.size = i;
                pi2 pi2Var = pi2.a;
                reentrantLock.unlock();
                gv1VarY.e(obj);
                return gv1VarY.b();
            }
            P(i, obj);
            return o.b;
        } finally {
            reentrantLock.unlock();
        }
    }
}
