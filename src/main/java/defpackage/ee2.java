package defpackage;

import defpackage.xw1;

/* loaded from: classes.dex */
public class ee2 implements xw1, vw1 {
    public final xw1 a;
    public final Object b;
    public volatile vw1 c;
    public volatile vw1 d;
    public xw1.a e;
    public xw1.a f;
    public boolean g;

    public ee2(Object obj, xw1 xw1Var) {
        xw1.a aVar = xw1.a.CLEARED;
        this.e = aVar;
        this.f = aVar;
        this.b = obj;
        this.a = xw1Var;
    }

    private boolean l() {
        xw1 xw1Var = this.a;
        return xw1Var == null || xw1Var.f(this);
    }

    private boolean m() {
        xw1 xw1Var = this.a;
        return xw1Var == null || xw1Var.g(this);
    }

    private boolean n() {
        xw1 xw1Var = this.a;
        return xw1Var == null || xw1Var.h(this);
    }

    @Override // defpackage.xw1, defpackage.vw1
    public boolean a() {
        boolean z;
        synchronized (this.b) {
            try {
                z = this.d.a() || this.c.a();
            } finally {
            }
        }
        return z;
    }

    @Override // defpackage.xw1
    public void b(vw1 vw1Var) {
        synchronized (this.b) {
            try {
                if (!vw1Var.equals(this.c)) {
                    this.f = xw1.a.FAILED;
                    return;
                }
                this.e = xw1.a.FAILED;
                xw1 xw1Var = this.a;
                if (xw1Var != null) {
                    xw1Var.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.xw1
    public void c(vw1 vw1Var) {
        synchronized (this.b) {
            try {
                if (vw1Var.equals(this.d)) {
                    this.f = xw1.a.SUCCESS;
                    return;
                }
                this.e = xw1.a.SUCCESS;
                xw1 xw1Var = this.a;
                if (xw1Var != null) {
                    xw1Var.c(this);
                }
                if (!this.f.a()) {
                    this.d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.vw1
    public void clear() {
        synchronized (this.b) {
            this.g = false;
            xw1.a aVar = xw1.a.CLEARED;
            this.e = aVar;
            this.f = aVar;
            this.d.clear();
            this.c.clear();
        }
    }

    @Override // defpackage.vw1
    public boolean d(vw1 vw1Var) {
        if (!(vw1Var instanceof ee2)) {
            return false;
        }
        ee2 ee2Var = (ee2) vw1Var;
        if (this.c == null) {
            if (ee2Var.c != null) {
                return false;
            }
        } else if (!this.c.d(ee2Var.c)) {
            return false;
        }
        if (this.d == null) {
            if (ee2Var.d != null) {
                return false;
            }
        } else if (!this.d.d(ee2Var.d)) {
            return false;
        }
        return true;
    }

    @Override // defpackage.vw1
    public void e() {
        synchronized (this.b) {
            try {
                if (!this.f.a()) {
                    this.f = xw1.a.PAUSED;
                    this.d.e();
                }
                if (!this.e.a()) {
                    this.e = xw1.a.PAUSED;
                    this.c.e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.xw1
    public boolean f(vw1 vw1Var) {
        boolean z;
        synchronized (this.b) {
            try {
                z = l() && vw1Var.equals(this.c) && this.e != xw1.a.PAUSED;
            } finally {
            }
        }
        return z;
    }

    @Override // defpackage.xw1
    public boolean g(vw1 vw1Var) {
        boolean z;
        synchronized (this.b) {
            try {
                z = m() && vw1Var.equals(this.c) && !a();
            } finally {
            }
        }
        return z;
    }

    @Override // defpackage.xw1
    public xw1 getRoot() {
        xw1 root;
        synchronized (this.b) {
            try {
                xw1 xw1Var = this.a;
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
        synchronized (this.b) {
            try {
                z = n() && (vw1Var.equals(this.c) || this.e != xw1.a.SUCCESS);
            } finally {
            }
        }
        return z;
    }

    @Override // defpackage.vw1
    public boolean i() {
        boolean z;
        synchronized (this.b) {
            z = this.e == xw1.a.CLEARED;
        }
        return z;
    }

    @Override // defpackage.vw1
    public boolean isRunning() {
        boolean z;
        synchronized (this.b) {
            z = this.e == xw1.a.RUNNING;
        }
        return z;
    }

    @Override // defpackage.vw1
    public void j() {
        synchronized (this.b) {
            try {
                this.g = true;
                try {
                    if (this.e != xw1.a.SUCCESS) {
                        xw1.a aVar = this.f;
                        xw1.a aVar2 = xw1.a.RUNNING;
                        if (aVar != aVar2) {
                            this.f = aVar2;
                            this.d.j();
                        }
                    }
                    if (this.g) {
                        xw1.a aVar3 = this.e;
                        xw1.a aVar4 = xw1.a.RUNNING;
                        if (aVar3 != aVar4) {
                            this.e = aVar4;
                            this.c.j();
                        }
                    }
                    this.g = false;
                } catch (Throwable th) {
                    this.g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.vw1
    public boolean k() {
        boolean z;
        synchronized (this.b) {
            z = this.e == xw1.a.SUCCESS;
        }
        return z;
    }

    public void o(vw1 vw1Var, vw1 vw1Var2) {
        this.c = vw1Var;
        this.d = vw1Var2;
    }
}
