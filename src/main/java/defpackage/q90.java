package defpackage;

import defpackage.xw1;

/* loaded from: classes.dex */
public final class q90 implements xw1, vw1 {
    public final Object a;
    public final xw1 b;
    public volatile vw1 c;
    public volatile vw1 d;
    public xw1.a e;
    public xw1.a f;

    public q90(Object obj, xw1 xw1Var) {
        xw1.a aVar = xw1.a.CLEARED;
        this.e = aVar;
        this.f = aVar;
        this.a = obj;
        this.b = xw1Var;
    }

    @Override // defpackage.xw1, defpackage.vw1
    public boolean a() {
        boolean z;
        synchronized (this.a) {
            try {
                z = this.c.a() || this.d.a();
            } finally {
            }
        }
        return z;
    }

    @Override // defpackage.xw1
    public void b(vw1 vw1Var) {
        synchronized (this.a) {
            try {
                if (vw1Var.equals(this.d)) {
                    this.f = xw1.a.FAILED;
                    xw1 xw1Var = this.b;
                    if (xw1Var != null) {
                        xw1Var.b(this);
                    }
                    return;
                }
                this.e = xw1.a.FAILED;
                xw1.a aVar = this.f;
                xw1.a aVar2 = xw1.a.RUNNING;
                if (aVar != aVar2) {
                    this.f = aVar2;
                    this.d.j();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.xw1
    public void c(vw1 vw1Var) {
        synchronized (this.a) {
            try {
                if (vw1Var.equals(this.c)) {
                    this.e = xw1.a.SUCCESS;
                } else if (vw1Var.equals(this.d)) {
                    this.f = xw1.a.SUCCESS;
                }
                xw1 xw1Var = this.b;
                if (xw1Var != null) {
                    xw1Var.c(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.vw1
    public void clear() {
        synchronized (this.a) {
            try {
                xw1.a aVar = xw1.a.CLEARED;
                this.e = aVar;
                this.c.clear();
                if (this.f != aVar) {
                    this.f = aVar;
                    this.d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.vw1
    public boolean d(vw1 vw1Var) {
        if (!(vw1Var instanceof q90)) {
            return false;
        }
        q90 q90Var = (q90) vw1Var;
        return this.c.d(q90Var.c) && this.d.d(q90Var.d);
    }

    @Override // defpackage.vw1
    public void e() {
        synchronized (this.a) {
            try {
                xw1.a aVar = this.e;
                xw1.a aVar2 = xw1.a.RUNNING;
                if (aVar == aVar2) {
                    this.e = xw1.a.PAUSED;
                    this.c.e();
                }
                if (this.f == aVar2) {
                    this.f = xw1.a.PAUSED;
                    this.d.e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.xw1
    public boolean f(vw1 vw1Var) {
        boolean z;
        synchronized (this.a) {
            try {
                z = m() && l(vw1Var);
            } finally {
            }
        }
        return z;
    }

    @Override // defpackage.xw1
    public boolean g(vw1 vw1Var) {
        boolean z;
        synchronized (this.a) {
            try {
                z = n() && l(vw1Var);
            } finally {
            }
        }
        return z;
    }

    @Override // defpackage.xw1
    public xw1 getRoot() {
        xw1 root;
        synchronized (this.a) {
            try {
                xw1 xw1Var = this.b;
                root = xw1Var != null ? xw1Var.getRoot() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // defpackage.xw1
    public boolean h(vw1 vw1Var) {
        boolean z;
        synchronized (this.a) {
            try {
                z = o() && l(vw1Var);
            } finally {
            }
        }
        return z;
    }

    @Override // defpackage.vw1
    public boolean i() {
        boolean z;
        synchronized (this.a) {
            try {
                xw1.a aVar = this.e;
                xw1.a aVar2 = xw1.a.CLEARED;
                z = aVar == aVar2 && this.f == aVar2;
            } finally {
            }
        }
        return z;
    }

    @Override // defpackage.vw1
    public boolean isRunning() {
        boolean z;
        synchronized (this.a) {
            try {
                xw1.a aVar = this.e;
                xw1.a aVar2 = xw1.a.RUNNING;
                z = aVar == aVar2 || this.f == aVar2;
            } finally {
            }
        }
        return z;
    }

    @Override // defpackage.vw1
    public void j() {
        synchronized (this.a) {
            try {
                xw1.a aVar = this.e;
                xw1.a aVar2 = xw1.a.RUNNING;
                if (aVar != aVar2) {
                    this.e = aVar2;
                    this.c.j();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.vw1
    public boolean k() {
        boolean z;
        synchronized (this.a) {
            try {
                xw1.a aVar = this.e;
                xw1.a aVar2 = xw1.a.SUCCESS;
                z = aVar == aVar2 || this.f == aVar2;
            } finally {
            }
        }
        return z;
    }

    public final boolean l(vw1 vw1Var) {
        return vw1Var.equals(this.c) || (this.e == xw1.a.FAILED && vw1Var.equals(this.d));
    }

    public final boolean m() {
        xw1 xw1Var = this.b;
        return xw1Var == null || xw1Var.f(this);
    }

    public final boolean n() {
        xw1 xw1Var = this.b;
        return xw1Var == null || xw1Var.g(this);
    }

    public final boolean o() {
        xw1 xw1Var = this.b;
        return xw1Var == null || xw1Var.h(this);
    }

    public void p(vw1 vw1Var, vw1 vw1Var2) {
        this.c = vw1Var;
        this.d = vw1Var2;
    }
}
