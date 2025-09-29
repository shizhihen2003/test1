package androidx.camera.lifecycle;

import androidx.camera.core.r;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import defpackage.am;
import defpackage.lk;
import defpackage.um;
import defpackage.vl;
import defpackage.xn;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
final class LifecycleCamera implements LifecycleObserver, lk {
    public final LifecycleOwner b;
    public final xn c;
    public final Object a = new Object();
    public volatile boolean d = false;
    public boolean e = false;
    public boolean f = false;

    public LifecycleCamera(LifecycleOwner lifecycleOwner, xn xnVar) {
        this.b = lifecycleOwner;
        this.c = xnVar;
        if (lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            xnVar.n();
        } else {
            xnVar.v();
        }
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    @Override // defpackage.lk
    public am a() {
        return this.c.a();
    }

    @Override // defpackage.lk
    public um b() {
        return this.c.b();
    }

    public void c(vl vlVar) {
        this.c.c(vlVar);
    }

    public void d(Collection collection) {
        synchronized (this.a) {
            this.c.f(collection);
        }
    }

    public xn e() {
        return this.c;
    }

    public LifecycleOwner f() {
        LifecycleOwner lifecycleOwner;
        synchronized (this.a) {
            lifecycleOwner = this.b;
        }
        return lifecycleOwner;
    }

    public List n() {
        List listUnmodifiableList;
        synchronized (this.a) {
            listUnmodifiableList = Collections.unmodifiableList(this.c.z());
        }
        return listUnmodifiableList;
    }

    public boolean o(r rVar) {
        boolean zContains;
        synchronized (this.a) {
            zContains = this.c.z().contains(rVar);
        }
        return zContains;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        synchronized (this.a) {
            xn xnVar = this.c;
            xnVar.H(xnVar.z());
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause(LifecycleOwner lifecycleOwner) {
        this.c.j(false);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume(LifecycleOwner lifecycleOwner) {
        this.c.j(true);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart(LifecycleOwner lifecycleOwner) {
        synchronized (this.a) {
            try {
                if (!this.e && !this.f) {
                    this.c.n();
                    this.d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop(LifecycleOwner lifecycleOwner) {
        synchronized (this.a) {
            try {
                if (!this.e && !this.f) {
                    this.c.v();
                    this.d = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void p() {
        synchronized (this.a) {
            try {
                if (this.e) {
                    return;
                }
                onStop(this.b);
                this.e = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void q() {
        synchronized (this.a) {
            xn xnVar = this.c;
            xnVar.H(xnVar.z());
        }
    }

    public void r() {
        synchronized (this.a) {
            try {
                if (this.e) {
                    this.e = false;
                    if (this.b.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                        onStart(this.b);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
