package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Size;
import android.view.Surface;
import androidx.arch.core.util.Function;
import androidx.camera.core.j;
import androidx.camera.core.l;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.r10;
import defpackage.rq0;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class np1 extends r10 {
    public final Object m;
    public final rq0.a n;
    public boolean o;
    public final Size p;
    public final l q;
    public final Surface r;
    public final Handler s;
    public final bq t;
    public final jp u;
    public final ok v;
    public final r10 w;
    public String x;

    public class a implements ni0 {
        public a() {
        }

        @Override // defpackage.ni0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Surface surface) {
            synchronized (np1.this.m) {
                np1.this.u.a(surface, 1);
            }
        }

        @Override // defpackage.ni0
        public void onFailure(Throwable th) {
            b41.d("ProcessingSurfaceTextur", "Failed to extract Listenable<Surface>.", th);
        }
    }

    public np1(int i, int i2, int i3, Handler handler, bq bqVar, jp jpVar, r10 r10Var, String str) {
        super(new Size(i, i2), i3);
        this.m = new Object();
        rq0.a aVar = new rq0.a() { // from class: kp1
            @Override // rq0.a
            public final void a(rq0 rq0Var) {
                this.a.u(rq0Var);
            }
        };
        this.n = aVar;
        this.o = false;
        Size size = new Size(i, i2);
        this.p = size;
        if (handler != null) {
            this.s = handler;
        } else {
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                throw new IllegalStateException("Creating a ProcessingSurface requires a non-null Handler, or be created  on a thread with a Looper.");
            }
            this.s = new Handler(looperMyLooper);
        }
        ScheduledExecutorService scheduledExecutorServiceE = go.e(this.s);
        l lVar = new l(i, i2, i3, 2);
        this.q = lVar;
        lVar.f(aVar, scheduledExecutorServiceE);
        this.r = lVar.a();
        this.v = lVar.n();
        this.u = jpVar;
        jpVar.c(size);
        this.t = bqVar;
        this.w = r10Var;
        this.x = str;
        ri0.b(r10Var.h(), new a(), go.a());
        i().addListener(new Runnable() { // from class: lp1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.w();
            }
        }, go.a());
    }

    @Override // defpackage.r10
    public ListenableFuture n() {
        return oi0.a(this.w.h()).d(new Function() { // from class: mp1
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return this.a.v((Surface) obj);
            }
        }, go.a());
    }

    public ok s() {
        ok okVar;
        synchronized (this.m) {
            try {
                if (this.o) {
                    throw new IllegalStateException("ProcessingSurface already released!");
                }
                okVar = this.v;
            } catch (Throwable th) {
                throw th;
            }
        }
        return okVar;
    }

    public void t(rq0 rq0Var) {
        j jVarH;
        if (this.o) {
            return;
        }
        try {
            jVarH = rq0Var.h();
        } catch (IllegalStateException e) {
            b41.d("ProcessingSurfaceTextur", "Failed to acquire next image.", e);
            jVarH = null;
        }
        if (jVarH == null) {
            return;
        }
        bq0 imageInfo = jVarH.getImageInfo();
        if (imageInfo == null) {
            jVarH.close();
            return;
        }
        Integer num = (Integer) imageInfo.b().c(this.x);
        if (num == null) {
            jVarH.close();
            return;
        }
        if (this.t.getId() != num.intValue()) {
            b41.k("ProcessingSurfaceTextur", "ImageProxyBundle does not contain this id: " + num);
            jVarH.close();
            return;
        }
        r42 r42Var = new r42(jVarH, this.x);
        try {
            j();
            this.u.d(r42Var);
            r42Var.c();
            d();
        } catch (r10.a unused) {
            b41.a("ProcessingSurfaceTextur", "The ProcessingSurface has been closed. Don't process the incoming image.");
            r42Var.c();
        }
    }

    public final /* synthetic */ void u(rq0 rq0Var) {
        synchronized (this.m) {
            t(rq0Var);
        }
    }

    public final /* synthetic */ Surface v(Surface surface) {
        return this.r;
    }

    public final void w() {
        synchronized (this.m) {
            try {
                if (this.o) {
                    return;
                }
                this.q.e();
                this.q.close();
                this.r.release();
                this.w.c();
                this.o = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
