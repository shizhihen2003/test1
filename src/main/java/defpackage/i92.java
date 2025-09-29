package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.p;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.nh;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class i92 implements p {
    public final Surface b;
    public final int c;
    public final int d;
    public final Size e;
    public final p.b f;
    public final Size g;
    public final Rect h;
    public final int i;
    public final boolean j;
    public dw l;
    public Executor m;
    public final ListenableFuture p;
    public nh.a q;
    public final Object a = new Object();
    public final float[] k = new float[16];
    public boolean n = false;
    public boolean o = false;

    public i92(Surface surface, int i, int i2, Size size, p.b bVar, Size size2, Rect rect, int i3, boolean z) {
        this.b = surface;
        this.c = i;
        this.d = i2;
        this.e = size;
        this.f = bVar;
        this.g = size2;
        this.h = new Rect(rect);
        this.j = z;
        if (bVar == p.b.APPLY_CROP_ROTATE_AND_MIRRORING) {
            this.i = i3;
            d();
        } else {
            this.i = 0;
        }
        this.p = nh.a(new nh.c() { // from class: g92
            @Override // nh.c
            public final Object a(nh.a aVar) {
                return this.a.f(aVar);
            }
        });
    }

    @Override // androidx.camera.core.p
    public int c() {
        return this.i;
    }

    public final void d() {
        Matrix.setIdentityM(this.k, 0);
        Matrix.translateM(this.k, 0, 0.0f, 1.0f, 0.0f);
        Matrix.scaleM(this.k, 0, 1.0f, -1.0f, 1.0f);
        p91.c(this.k, this.i, 0.5f, 0.5f);
        if (this.j) {
            Matrix.translateM(this.k, 0, 1.0f, 0.0f, 0.0f);
            Matrix.scaleM(this.k, 0, -1.0f, 1.0f, 1.0f);
        }
        android.graphics.Matrix matrixD = zf2.d(zf2.m(this.g), zf2.m(zf2.j(this.g, this.i)), this.i, this.j);
        RectF rectF = new RectF(this.h);
        matrixD.mapRect(rectF);
        float width = rectF.left / r0.getWidth();
        float height = ((r0.getHeight() - rectF.height()) - rectF.top) / r0.getHeight();
        float fWidth = rectF.width() / r0.getWidth();
        float fHeight = rectF.height() / r0.getHeight();
        Matrix.translateM(this.k, 0, width, height, 0.0f);
        Matrix.scaleM(this.k, 0, fWidth, fHeight, 1.0f);
    }

    public ListenableFuture e() {
        return this.p;
    }

    public final /* synthetic */ Object f(nh.a aVar) {
        this.q = aVar;
        return "SurfaceOutputImpl close future complete";
    }

    public final /* synthetic */ void g(AtomicReference atomicReference) {
        ((dw) atomicReference.get()).accept(p.a.c(0, this));
    }

    public void h() {
        Executor executor;
        dw dwVar;
        final AtomicReference atomicReference = new AtomicReference();
        synchronized (this.a) {
            try {
                if (this.m == null || (dwVar = this.l) == null) {
                    this.n = true;
                } else if (!this.o) {
                    atomicReference.set(dwVar);
                    executor = this.m;
                    this.n = false;
                }
                executor = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new Runnable() { // from class: h92
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.g(atomicReference);
                    }
                });
            } catch (RejectedExecutionException e) {
                b41.b("SurfaceOutputImpl", "Processor executor closed. Close request not posted.", e);
            }
        }
    }
}
