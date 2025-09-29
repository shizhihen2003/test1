package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public class wb2 {
    public static final ExecutorService i = gf.a();
    public static final Executor j = gf.b();
    public static final Executor k = f4.c();
    public static wb2 l = new wb2((Object) null);
    public static wb2 m = new wb2(Boolean.TRUE);
    public static wb2 n = new wb2(Boolean.FALSE);
    public static wb2 o = new wb2(true);
    public boolean b;
    public boolean c;
    public Object d;
    public Exception e;
    public boolean f;
    public wi2 g;
    public final Object a = new Object();
    public List h = new ArrayList();

    public class a implements gx {
        public final /* synthetic */ bc2 a;
        public final /* synthetic */ gx b;
        public final /* synthetic */ Executor c;

        public a(bc2 bc2Var, gx gxVar, Executor executor, so soVar) {
            this.a = bc2Var;
            this.b = gxVar;
            this.c = executor;
        }

        @Override // defpackage.gx
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void then(wb2 wb2Var) {
            wb2.f(this.a, this.b, wb2Var, this.c, null);
            return null;
        }
    }

    public class b implements gx {
        public final /* synthetic */ bc2 a;
        public final /* synthetic */ gx b;
        public final /* synthetic */ Executor c;

        public b(bc2 bc2Var, gx gxVar, Executor executor, so soVar) {
            this.a = bc2Var;
            this.b = gxVar;
            this.c = executor;
        }

        @Override // defpackage.gx
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void then(wb2 wb2Var) {
            wb2.e(this.a, this.b, wb2Var, this.c, null);
            return null;
        }
    }

    public static class c implements Runnable {
        public final /* synthetic */ bc2 a;
        public final /* synthetic */ gx b;
        public final /* synthetic */ wb2 c;

        public c(so soVar, bc2 bc2Var, gx gxVar, wb2 wb2Var) {
            this.a = bc2Var;
            this.b = gxVar;
            this.c = wb2Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.d(this.b.then(this.c));
            } catch (CancellationException unused) {
                this.a.b();
            } catch (Exception e) {
                this.a.c(e);
            }
        }
    }

    public static class d implements Runnable {
        public final /* synthetic */ bc2 a;
        public final /* synthetic */ gx b;
        public final /* synthetic */ wb2 c;

        public class a implements gx {
            public a() {
            }

            @Override // defpackage.gx
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void then(wb2 wb2Var) {
                d.this.getClass();
                if (wb2Var.p()) {
                    d.this.a.b();
                    return null;
                }
                if (wb2Var.r()) {
                    d.this.a.c(wb2Var.m());
                    return null;
                }
                d.this.a.d(wb2Var.n());
                return null;
            }
        }

        public d(so soVar, bc2 bc2Var, gx gxVar, wb2 wb2Var) {
            this.a = bc2Var;
            this.b = gxVar;
            this.c = wb2Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                wb2 wb2Var = (wb2) this.b.then(this.c);
                if (wb2Var == null) {
                    this.a.d(null);
                } else {
                    wb2Var.g(new a());
                }
            } catch (CancellationException unused) {
                this.a.b();
            } catch (Exception e) {
                this.a.c(e);
            }
        }
    }

    public static class e implements Runnable {
        public final /* synthetic */ bc2 a;
        public final /* synthetic */ Callable b;

        public e(so soVar, bc2 bc2Var, Callable callable) {
            this.a = bc2Var;
            this.b = callable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.d(this.b.call());
            } catch (CancellationException unused) {
                this.a.b();
            } catch (Exception e) {
                this.a.c(e);
            }
        }
    }

    public interface f {
    }

    public wb2() {
    }

    public static wb2 c(Callable callable, Executor executor) {
        return d(callable, executor, null);
    }

    public static wb2 d(Callable callable, Executor executor, so soVar) {
        bc2 bc2Var = new bc2();
        try {
            executor.execute(new e(soVar, bc2Var, callable));
        } catch (Exception e2) {
            bc2Var.c(new ja0(e2));
        }
        return bc2Var.a();
    }

    public static void e(bc2 bc2Var, gx gxVar, wb2 wb2Var, Executor executor, so soVar) {
        try {
            executor.execute(new d(soVar, bc2Var, gxVar, wb2Var));
        } catch (Exception e2) {
            bc2Var.c(new ja0(e2));
        }
    }

    public static void f(bc2 bc2Var, gx gxVar, wb2 wb2Var, Executor executor, so soVar) {
        try {
            executor.execute(new c(soVar, bc2Var, gxVar, wb2Var));
        } catch (Exception e2) {
            bc2Var.c(new ja0(e2));
        }
    }

    public static wb2 k(Exception exc) {
        bc2 bc2Var = new bc2();
        bc2Var.c(exc);
        return bc2Var.a();
    }

    public static wb2 l(Object obj) {
        if (obj == null) {
            return l;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue() ? m : n;
        }
        bc2 bc2Var = new bc2();
        bc2Var.d(obj);
        return bc2Var.a();
    }

    public static f o() {
        return null;
    }

    public wb2 g(gx gxVar) {
        return h(gxVar, j, null);
    }

    public wb2 h(gx gxVar, Executor executor, so soVar) {
        boolean zQ;
        bc2 bc2Var = new bc2();
        synchronized (this.a) {
            try {
                zQ = q();
                if (!zQ) {
                    this.h.add(new a(bc2Var, gxVar, executor, soVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zQ) {
            f(bc2Var, gxVar, this, executor, soVar);
        }
        return bc2Var.a();
    }

    public wb2 i(gx gxVar) {
        return j(gxVar, j, null);
    }

    public wb2 j(gx gxVar, Executor executor, so soVar) {
        boolean zQ;
        bc2 bc2Var = new bc2();
        synchronized (this.a) {
            try {
                zQ = q();
                if (!zQ) {
                    this.h.add(new b(bc2Var, gxVar, executor, soVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zQ) {
            e(bc2Var, gxVar, this, executor, soVar);
        }
        return bc2Var.a();
    }

    public Exception m() {
        Exception exc;
        synchronized (this.a) {
            try {
                if (this.e != null) {
                    this.f = true;
                }
                exc = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return exc;
    }

    public Object n() {
        Object obj;
        synchronized (this.a) {
            obj = this.d;
        }
        return obj;
    }

    public boolean p() {
        boolean z;
        synchronized (this.a) {
            z = this.c;
        }
        return z;
    }

    public boolean q() {
        boolean z;
        synchronized (this.a) {
            z = this.b;
        }
        return z;
    }

    public boolean r() {
        boolean z;
        synchronized (this.a) {
            z = m() != null;
        }
        return z;
    }

    public final void s() {
        synchronized (this.a) {
            Iterator it = this.h.iterator();
            while (it.hasNext()) {
                try {
                    ((gx) it.next()).then(this);
                } catch (RuntimeException e2) {
                    throw e2;
                } catch (Exception e3) {
                    throw new RuntimeException(e3);
                }
            }
            this.h = null;
        }
    }

    public boolean t() {
        synchronized (this.a) {
            try {
                if (this.b) {
                    return false;
                }
                this.b = true;
                this.c = true;
                this.a.notifyAll();
                s();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean u(Exception exc) {
        synchronized (this.a) {
            try {
                if (this.b) {
                    return false;
                }
                this.b = true;
                this.e = exc;
                this.f = false;
                this.a.notifyAll();
                s();
                if (!this.f) {
                    o();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean v(Object obj) {
        synchronized (this.a) {
            try {
                if (this.b) {
                    return false;
                }
                this.b = true;
                this.d = obj;
                this.a.notifyAll();
                s();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public wb2(Object obj) {
        v(obj);
    }

    public wb2(boolean z) {
        if (z) {
            t();
        } else {
            v(null);
        }
    }
}
