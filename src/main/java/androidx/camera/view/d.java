package androidx.camera.view;

import android.graphics.Bitmap;
import android.os.Handler;
import android.util.Size;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.core.q;
import androidx.camera.view.c;
import androidx.camera.view.d;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.b41;
import defpackage.dw;
import defpackage.ri0;
import defpackage.rn1;
import defpackage.yw;
import java.util.concurrent.ExecutionException;

/* loaded from: classes.dex */
public final class d extends c {
    public SurfaceView e;
    public final b f;
    public c.a g;

    public static class a {
        public static void a(SurfaceView surfaceView, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
            PixelCopy.request(surfaceView, bitmap, onPixelCopyFinishedListener, handler);
        }
    }

    public class b implements SurfaceHolder.Callback {
        public Size a;
        public q b;
        public Size c;
        public boolean d = false;

        public b() {
        }

        public final boolean b() {
            Size size;
            return (this.d || this.b == null || (size = this.a) == null || !size.equals(this.c)) ? false : true;
        }

        public final void c() {
            if (this.b != null) {
                b41.a("SurfaceViewImpl", "Request canceled: " + this.b);
                this.b.y();
            }
        }

        public final void d() {
            if (this.b != null) {
                b41.a("SurfaceViewImpl", "Surface invalidated " + this.b);
                this.b.k().c();
            }
        }

        public final /* synthetic */ void e(q.f fVar) {
            b41.a("SurfaceViewImpl", "Safe to release surface.");
            d.this.o();
        }

        public void f(q qVar) {
            c();
            this.b = qVar;
            Size sizeL = qVar.l();
            this.a = sizeL;
            this.d = false;
            if (g()) {
                return;
            }
            b41.a("SurfaceViewImpl", "Wait for new Surface creation.");
            d.this.e.getHolder().setFixedSize(sizeL.getWidth(), sizeL.getHeight());
        }

        public final boolean g() throws ExecutionException, InterruptedException {
            Surface surface = d.this.e.getHolder().getSurface();
            if (!b()) {
                return false;
            }
            b41.a("SurfaceViewImpl", "Surface set on Preview.");
            this.b.v(surface, yw.g(d.this.e.getContext()), new dw() { // from class: ca2
                @Override // defpackage.dw
                public final void accept(Object obj) {
                    this.a.e((q.f) obj);
                }
            });
            this.d = true;
            d.this.f();
            return true;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) throws ExecutionException, InterruptedException {
            b41.a("SurfaceViewImpl", "Surface changed. Size: " + i2 + "x" + i3);
            this.c = new Size(i2, i3);
            g();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            b41.a("SurfaceViewImpl", "Surface created.");
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            b41.a("SurfaceViewImpl", "Surface destroyed.");
            if (this.d) {
                d();
            } else {
                c();
            }
            this.d = false;
            this.b = null;
            this.c = null;
            this.a = null;
        }
    }

    public d(FrameLayout frameLayout, androidx.camera.view.b bVar) {
        super(frameLayout, bVar);
        this.f = new b();
    }

    public static /* synthetic */ void m(int i) {
        if (i == 0) {
            b41.a("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() succeeded");
            return;
        }
        b41.c("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() failed with error " + i);
    }

    @Override // androidx.camera.view.c
    public View b() {
        return this.e;
    }

    @Override // androidx.camera.view.c
    public Bitmap c() {
        SurfaceView surfaceView = this.e;
        if (surfaceView == null || surfaceView.getHolder().getSurface() == null || !this.e.getHolder().getSurface().isValid()) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.e.getWidth(), this.e.getHeight(), Bitmap.Config.ARGB_8888);
        a.a(this.e, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: ba2
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i) {
                d.m(i);
            }
        }, this.e.getHandler());
        return bitmapCreateBitmap;
    }

    @Override // androidx.camera.view.c
    public void d() {
    }

    @Override // androidx.camera.view.c
    public void e() {
    }

    @Override // androidx.camera.view.c
    public void g(final q qVar, c.a aVar) {
        this.a = qVar.l();
        this.g = aVar;
        l();
        qVar.i(yw.g(this.e.getContext()), new Runnable() { // from class: z92
            @Override // java.lang.Runnable
            public final void run() {
                this.a.o();
            }
        });
        this.e.post(new Runnable() { // from class: aa2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.n(qVar);
            }
        });
    }

    @Override // androidx.camera.view.c
    public ListenableFuture i() {
        return ri0.h(null);
    }

    public void l() {
        rn1.g(this.b);
        rn1.g(this.a);
        SurfaceView surfaceView = new SurfaceView(this.b.getContext());
        this.e = surfaceView;
        surfaceView.setLayoutParams(new FrameLayout.LayoutParams(this.a.getWidth(), this.a.getHeight()));
        this.b.removeAllViews();
        this.b.addView(this.e);
        this.e.getHolder().addCallback(this.f);
    }

    public final /* synthetic */ void n(q qVar) {
        this.f.f(qVar);
    }

    public void o() {
        c.a aVar = this.g;
        if (aVar != null) {
            aVar.a();
            this.g = null;
        }
    }
}
