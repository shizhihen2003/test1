package androidx.camera.core;

import android.view.Surface;
import androidx.camera.core.e;
import androidx.camera.core.j;
import defpackage.p42;
import defpackage.rq0;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class o implements rq0 {
    public final rq0 d;
    public final Surface e;
    public e.a f;
    public final Object a = new Object();
    public int b = 0;
    public boolean c = false;
    public final e.a g = new e.a() { // from class: mz1
        @Override // androidx.camera.core.e.a
        public final void b(j jVar) {
            this.a.k(jVar);
        }
    };

    public o(rq0 rq0Var) {
        this.d = rq0Var;
        this.e = rq0Var.a();
    }

    @Override // defpackage.rq0
    public Surface a() {
        Surface surfaceA;
        synchronized (this.a) {
            surfaceA = this.d.a();
        }
        return surfaceA;
    }

    @Override // defpackage.rq0
    public j c() {
        j jVarN;
        synchronized (this.a) {
            jVarN = n(this.d.c());
        }
        return jVarN;
    }

    @Override // defpackage.rq0
    public void close() {
        synchronized (this.a) {
            try {
                Surface surface = this.e;
                if (surface != null) {
                    surface.release();
                }
                this.d.close();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.rq0
    public int d() {
        int iD;
        synchronized (this.a) {
            iD = this.d.d();
        }
        return iD;
    }

    @Override // defpackage.rq0
    public void e() {
        synchronized (this.a) {
            this.d.e();
        }
    }

    @Override // defpackage.rq0
    public void f(final rq0.a aVar, Executor executor) {
        synchronized (this.a) {
            this.d.f(new rq0.a() { // from class: nz1
                @Override // rq0.a
                public final void a(rq0 rq0Var) {
                    this.a.l(aVar, rq0Var);
                }
            }, executor);
        }
    }

    @Override // defpackage.rq0
    public int g() {
        int iG;
        synchronized (this.a) {
            iG = this.d.g();
        }
        return iG;
    }

    @Override // defpackage.rq0
    public int getHeight() {
        int height;
        synchronized (this.a) {
            height = this.d.getHeight();
        }
        return height;
    }

    @Override // defpackage.rq0
    public int getWidth() {
        int width;
        synchronized (this.a) {
            width = this.d.getWidth();
        }
        return width;
    }

    @Override // defpackage.rq0
    public j h() {
        j jVarN;
        synchronized (this.a) {
            jVarN = n(this.d.h());
        }
        return jVarN;
    }

    public int j() {
        int iG;
        synchronized (this.a) {
            iG = this.d.g() - this.b;
        }
        return iG;
    }

    public final /* synthetic */ void k(j jVar) {
        e.a aVar;
        synchronized (this.a) {
            try {
                int i = this.b - 1;
                this.b = i;
                if (this.c && i == 0) {
                    close();
                }
                aVar = this.f;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            aVar.b(jVar);
        }
    }

    public final /* synthetic */ void l(rq0.a aVar, rq0 rq0Var) {
        aVar.a(this);
    }

    public void m() {
        synchronized (this.a) {
            try {
                this.c = true;
                this.d.e();
                if (this.b == 0) {
                    close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final j n(j jVar) {
        if (jVar == null) {
            return null;
        }
        this.b++;
        p42 p42Var = new p42(jVar);
        p42Var.addOnImageCloseListener(this.g);
        return p42Var;
    }

    public void setOnImageCloseListener(e.a aVar) {
        synchronized (this.a) {
            this.f = aVar;
        }
    }
}
