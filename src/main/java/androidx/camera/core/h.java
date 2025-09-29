package androidx.camera.core;

import androidx.camera.core.e;
import androidx.camera.core.j;
import defpackage.go;
import defpackage.ni0;
import defpackage.ri0;
import defpackage.rq0;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class h extends g {
    public final Executor t;
    public final Object u = new Object();
    public j v;
    public b w;

    public class a implements ni0 {
        public final /* synthetic */ b a;

        public a(b bVar) {
            this.a = bVar;
        }

        @Override // defpackage.ni0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r1) {
        }

        @Override // defpackage.ni0
        public void onFailure(Throwable th) {
            this.a.close();
        }
    }

    public static class b extends e {
        public final WeakReference d;

        public b(j jVar, h hVar) {
            super(jVar);
            this.d = new WeakReference(hVar);
            addOnImageCloseListener(new e.a() { // from class: oo0
                @Override // androidx.camera.core.e.a
                public final void b(j jVar2) {
                    this.a.f(jVar2);
                }
            });
        }

        public final /* synthetic */ void f(j jVar) {
            final h hVar = (h) this.d.get();
            if (hVar != null) {
                hVar.t.execute(new Runnable() { // from class: po0
                    @Override // java.lang.Runnable
                    public final void run() {
                        hVar.z();
                    }
                });
            }
        }
    }

    public h(Executor executor) {
        this.t = executor;
    }

    @Override // androidx.camera.core.g
    public j d(rq0 rq0Var) {
        return rq0Var.c();
    }

    @Override // androidx.camera.core.g
    public void g() {
        synchronized (this.u) {
            try {
                j jVar = this.v;
                if (jVar != null) {
                    jVar.close();
                    this.v = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.g
    public void o(j jVar) {
        synchronized (this.u) {
            try {
                if (!this.s) {
                    jVar.close();
                    return;
                }
                if (this.w == null) {
                    b bVar = new b(jVar, this);
                    this.w = bVar;
                    ri0.b(e(bVar), new a(bVar), go.a());
                } else {
                    if (jVar.getImageInfo().getTimestamp() <= this.w.getImageInfo().getTimestamp()) {
                        jVar.close();
                    } else {
                        j jVar2 = this.v;
                        if (jVar2 != null) {
                            jVar2.close();
                        }
                        this.v = jVar;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void z() {
        synchronized (this.u) {
            try {
                this.w = null;
                j jVar = this.v;
                if (jVar != null) {
                    this.v = null;
                    o(jVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
