package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Looper;
import android.util.Range;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.am;
import defpackage.hk;
import defpackage.nh;
import defpackage.ti;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class dr2 {
    public final ti a;
    public final Executor b;
    public final fr2 c;
    public final MutableLiveData d;
    public final b e;
    public boolean f = false;
    public ti.c g = new a();

    public class a implements ti.c {
        public a() {
        }

        @Override // ti.c
        public boolean a(TotalCaptureResult totalCaptureResult) {
            dr2.this.e.a(totalCaptureResult);
            return false;
        }
    }

    public interface b {
        void a(TotalCaptureResult totalCaptureResult);

        float b();

        float c();

        Rect d();

        void e(hk.a aVar);

        void f(float f, nh.a aVar);

        void g();
    }

    public dr2(ti tiVar, sl slVar, Executor executor) {
        this.a = tiVar;
        this.b = executor;
        b bVarF = f(slVar);
        this.e = bVarF;
        fr2 fr2Var = new fr2(bVarF.b(), bVarF.c());
        this.c = fr2Var;
        fr2Var.h(1.0f);
        this.d = new MutableLiveData(pr0.e(fr2Var));
        tiVar.w(this.g);
    }

    public static b f(sl slVar) {
        return k(slVar) ? new n4(slVar) : new qy(slVar);
    }

    public static er2 h(sl slVar) {
        b bVarF = f(slVar);
        fr2 fr2Var = new fr2(bVarF.b(), bVarF.c());
        fr2Var.h(1.0f);
        return pr0.e(fr2Var);
    }

    public static Range i(sl slVar) {
        try {
            return (Range) slVar.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
        } catch (AssertionError e) {
            b41.l("ZoomControl", "AssertionError, fail to get camera characteristic.", e);
            return null;
        }
    }

    public static boolean k(sl slVar) {
        return Build.VERSION.SDK_INT >= 30 && i(slVar) != null;
    }

    public void e(hk.a aVar) {
        this.e.e(aVar);
    }

    public Rect g() {
        return this.e.d();
    }

    public LiveData j() {
        return this.d;
    }

    public final /* synthetic */ Object m(final er2 er2Var, final nh.a aVar) {
        this.b.execute(new Runnable() { // from class: br2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.l(aVar, er2Var);
            }
        });
        return "setLinearZoom";
    }

    public final /* synthetic */ Object o(final er2 er2Var, final nh.a aVar) {
        this.b.execute(new Runnable() { // from class: cr2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.n(aVar, er2Var);
            }
        });
        return "setZoomRatio";
    }

    public void p(boolean z) {
        er2 er2VarE;
        if (this.f == z) {
            return;
        }
        this.f = z;
        if (z) {
            return;
        }
        synchronized (this.c) {
            this.c.h(1.0f);
            er2VarE = pr0.e(this.c);
        }
        t(er2VarE);
        this.e.g();
        this.a.o0();
    }

    public ListenableFuture q(float f) {
        final er2 er2VarE;
        synchronized (this.c) {
            try {
                this.c.g(f);
                er2VarE = pr0.e(this.c);
            } catch (IllegalArgumentException e) {
                return ri0.f(e);
            }
        }
        t(er2VarE);
        return nh.a(new nh.c() { // from class: ar2
            @Override // nh.c
            public final Object a(nh.a aVar) {
                return this.a.m(er2VarE, aVar);
            }
        });
    }

    public ListenableFuture r(float f) {
        final er2 er2VarE;
        synchronized (this.c) {
            try {
                this.c.h(f);
                er2VarE = pr0.e(this.c);
            } catch (IllegalArgumentException e) {
                return ri0.f(e);
            }
        }
        t(er2VarE);
        return nh.a(new nh.c() { // from class: zq2
            @Override // nh.c
            public final Object a(nh.a aVar) {
                return this.a.o(er2VarE, aVar);
            }
        });
    }

    /* renamed from: s, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void n(nh.a aVar, er2 er2Var) {
        er2 er2VarE;
        if (this.f) {
            t(er2Var);
            this.e.f(er2Var.c(), aVar);
            this.a.o0();
        } else {
            synchronized (this.c) {
                this.c.h(1.0f);
                er2VarE = pr0.e(this.c);
            }
            t(er2VarE);
            aVar.f(new am.a("Camera is not active."));
        }
    }

    public final void t(er2 er2Var) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.d.setValue(er2Var);
        } else {
            this.d.postValue(er2Var);
        }
    }
}
