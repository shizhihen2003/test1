package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageWriter;
import androidx.camera.core.f;
import defpackage.b41;
import defpackage.fi1;
import defpackage.gr0;
import defpackage.nh;
import defpackage.or0;
import defpackage.rq0;
import defpackage.s22;
import defpackage.tq0;
import defpackage.zf2;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class g implements rq0.a {
    public f.a a;
    public volatile int b;
    public volatile int c;
    public volatile boolean e;
    public volatile boolean f;
    public Executor g;
    public o h;
    public ImageWriter i;
    public ByteBuffer n;
    public ByteBuffer o;
    public ByteBuffer p;
    public ByteBuffer q;
    public volatile int d = 1;
    public Rect j = new Rect();
    public Rect k = new Rect();
    public Matrix l = new Matrix();
    public Matrix m = new Matrix();
    public final Object r = new Object();
    public boolean s = true;

    public static o i(int i, int i2, int i3, int i4, int i5) {
        boolean z = i3 == 90 || i3 == 270;
        int i6 = z ? i2 : i;
        if (!z) {
            i = i2;
        }
        return new o(tq0.a(i6, i, i4, i5));
    }

    public static Matrix k(int i, int i2, int i3, int i4, int i5) {
        Matrix matrix = new Matrix();
        if (i5 > 0) {
            matrix.setRectToRect(new RectF(0.0f, 0.0f, i, i2), zf2.a, Matrix.ScaleToFit.FILL);
            matrix.postRotate(i5);
            matrix.postConcat(zf2.b(new RectF(0.0f, 0.0f, i3, i4)));
        }
        return matrix;
    }

    public static Rect l(Rect rect, Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    @Override // rq0.a
    public void a(rq0 rq0Var) {
        try {
            j jVarD = d(rq0Var);
            if (jVarD != null) {
                o(jVarD);
            }
        } catch (IllegalStateException e) {
            b41.d("ImageAnalysisAnalyzer", "Failed to acquire image.", e);
        }
    }

    public abstract j d(rq0 rq0Var);

    /* JADX WARN: Removed duplicated region for block: B:41:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.common.util.concurrent.ListenableFuture e(final androidx.camera.core.j r15) {
        /*
            Method dump skipped, instructions count: 199
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.g.e(androidx.camera.core.j):com.google.common.util.concurrent.ListenableFuture");
    }

    public void f() {
        this.s = true;
    }

    public abstract void g();

    public final void h(j jVar) {
        if (this.d != 1) {
            if (this.d == 2 && this.n == null) {
                this.n = ByteBuffer.allocateDirect(jVar.getWidth() * jVar.getHeight() * 4);
                return;
            }
            return;
        }
        if (this.o == null) {
            this.o = ByteBuffer.allocateDirect(jVar.getWidth() * jVar.getHeight());
        }
        this.o.position(0);
        if (this.p == null) {
            this.p = ByteBuffer.allocateDirect((jVar.getWidth() * jVar.getHeight()) / 4);
        }
        this.p.position(0);
        if (this.q == null) {
            this.q = ByteBuffer.allocateDirect((jVar.getWidth() * jVar.getHeight()) / 4);
        }
        this.q.position(0);
    }

    public void j() {
        this.s = false;
        g();
    }

    public final /* synthetic */ void m(j jVar, Matrix matrix, j jVar2, Rect rect, f.a aVar, nh.a aVar2) {
        if (!this.s) {
            aVar2.f(new fi1("ImageAnalysis is detached"));
            return;
        }
        s22 s22Var = new s22(jVar2, or0.e(jVar.getImageInfo().b(), jVar.getImageInfo().getTimestamp(), this.e ? 0 : this.b, matrix));
        if (!rect.isEmpty()) {
            s22Var.x(rect);
        }
        aVar.b(s22Var);
        aVar2.c(null);
    }

    public final /* synthetic */ Object n(Executor executor, final j jVar, final Matrix matrix, final j jVar2, final Rect rect, final f.a aVar, final nh.a aVar2) {
        executor.execute(new Runnable() { // from class: lo0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.m(jVar, matrix, jVar2, rect, aVar, aVar2);
            }
        });
        return "analyzeImage";
    }

    public abstract void o(j jVar);

    public final void p(int i, int i2, int i3, int i4) {
        Matrix matrixK = k(i, i2, i3, i4, this.b);
        this.k = l(this.j, matrixK);
        this.m.setConcat(this.l, matrixK);
    }

    public final void q(j jVar, int i) {
        o oVar = this.h;
        if (oVar == null) {
            return;
        }
        oVar.m();
        this.h = i(jVar.getWidth(), jVar.getHeight(), i, this.h.d(), this.h.g());
        if (this.d == 1) {
            ImageWriter imageWriter = this.i;
            if (imageWriter != null) {
                gr0.a(imageWriter);
            }
            this.i = gr0.c(this.h.a(), this.h.g());
        }
    }

    public void r(Executor executor, f.a aVar) {
        if (aVar == null) {
            g();
        }
        synchronized (this.r) {
            this.a = aVar;
            this.g = executor;
        }
    }

    public void s(boolean z) {
        this.f = z;
    }

    public void t(int i) {
        this.d = i;
    }

    public void u(boolean z) {
        this.e = z;
    }

    public void v(o oVar) {
        synchronized (this.r) {
            this.h = oVar;
        }
    }

    public void w(int i) {
        this.b = i;
    }

    public void x(Matrix matrix) {
        synchronized (this.r) {
            this.l = matrix;
            this.m = new Matrix(this.l);
        }
    }

    public void y(Rect rect) {
        synchronized (this.r) {
            this.j = rect;
            this.k = new Rect(this.j);
        }
    }
}
