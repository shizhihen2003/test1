package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.core.q;
import androidx.camera.view.c;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.b41;
import defpackage.dw;
import defpackage.go;
import defpackage.nh;
import defpackage.ni0;
import defpackage.ri0;
import defpackage.rn1;
import defpackage.yw;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class e extends c {
    public TextureView e;
    public SurfaceTexture f;
    public ListenableFuture g;
    public q h;
    public boolean i;
    public SurfaceTexture j;
    public AtomicReference k;
    public c.a l;
    public Executor m;

    public class a implements TextureView.SurfaceTextureListener {

        /* renamed from: androidx.camera.view.e$a$a, reason: collision with other inner class name */
        public class C0013a implements ni0 {
            public final /* synthetic */ SurfaceTexture a;

            public C0013a(SurfaceTexture surfaceTexture) {
                this.a = surfaceTexture;
            }

            @Override // defpackage.ni0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(q.f fVar) {
                rn1.j(fVar.a() != 3, "Unexpected result from SurfaceRequest. Surface was provided twice.");
                b41.a("TextureViewImpl", "SurfaceTexture about to manually be destroyed");
                this.a.release();
                e eVar = e.this;
                if (eVar.j != null) {
                    eVar.j = null;
                }
            }

            @Override // defpackage.ni0
            public void onFailure(Throwable th) {
                throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th);
            }
        }

        public a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            b41.a("TextureViewImpl", "SurfaceTexture available. Size: " + i + "x" + i2);
            e eVar = e.this;
            eVar.f = surfaceTexture;
            if (eVar.g == null) {
                eVar.u();
                return;
            }
            rn1.g(eVar.h);
            b41.a("TextureViewImpl", "Surface invalidated " + e.this.h);
            e.this.h.k().c();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            e eVar = e.this;
            eVar.f = null;
            ListenableFuture listenableFuture = eVar.g;
            if (listenableFuture == null) {
                b41.a("TextureViewImpl", "SurfaceTexture about to be destroyed");
                return true;
            }
            ri0.b(listenableFuture, new C0013a(surfaceTexture), yw.g(e.this.e.getContext()));
            e.this.j = surfaceTexture;
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            b41.a("TextureViewImpl", "SurfaceTexture size changed: " + i + "x" + i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            nh.a aVar = (nh.a) e.this.k.getAndSet(null);
            if (aVar != null) {
                aVar.c(null);
            }
            e.this.getClass();
            Executor executor = e.this.m;
        }
    }

    public e(FrameLayout frameLayout, b bVar) {
        super(frameLayout, bVar);
        this.i = false;
        this.k = new AtomicReference();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(q qVar) {
        q qVar2 = this.h;
        if (qVar2 != null && qVar2 == qVar) {
            this.h = null;
            this.g = null;
        }
        s();
    }

    private void s() {
        c.a aVar = this.l;
        if (aVar != null) {
            aVar.a();
            this.l = null;
        }
    }

    @Override // androidx.camera.view.c
    public View b() {
        return this.e;
    }

    @Override // androidx.camera.view.c
    public Bitmap c() {
        TextureView textureView = this.e;
        if (textureView == null || !textureView.isAvailable()) {
            return null;
        }
        return this.e.getBitmap();
    }

    @Override // androidx.camera.view.c
    public void d() {
        t();
    }

    @Override // androidx.camera.view.c
    public void e() {
        this.i = true;
    }

    @Override // androidx.camera.view.c
    public void g(final q qVar, c.a aVar) {
        this.a = qVar.l();
        this.l = aVar;
        n();
        q qVar2 = this.h;
        if (qVar2 != null) {
            qVar2.y();
        }
        this.h = qVar;
        qVar.i(yw.g(this.e.getContext()), new Runnable() { // from class: hd2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.o(qVar);
            }
        });
        u();
    }

    @Override // androidx.camera.view.c
    public ListenableFuture i() {
        return nh.a(new nh.c() { // from class: ld2
            @Override // nh.c
            public final Object a(nh.a aVar) {
                return this.a.r(aVar);
            }
        });
    }

    public void n() {
        rn1.g(this.b);
        rn1.g(this.a);
        TextureView textureView = new TextureView(this.b.getContext());
        this.e = textureView;
        textureView.setLayoutParams(new FrameLayout.LayoutParams(this.a.getWidth(), this.a.getHeight()));
        this.e.setSurfaceTextureListener(new a());
        this.b.removeAllViews();
        this.b.addView(this.e);
    }

    public final /* synthetic */ Object p(Surface surface, final nh.a aVar) throws ExecutionException, InterruptedException {
        b41.a("TextureViewImpl", "Surface set on Preview.");
        q qVar = this.h;
        Executor executorA = go.a();
        Objects.requireNonNull(aVar);
        qVar.v(surface, executorA, new dw() { // from class: kd2
            @Override // defpackage.dw
            public final void accept(Object obj) {
                aVar.c((q.f) obj);
            }
        });
        return "provideSurface[request=" + this.h + " surface=" + surface + "]";
    }

    public final /* synthetic */ void q(Surface surface, ListenableFuture listenableFuture, q qVar) {
        b41.a("TextureViewImpl", "Safe to release surface.");
        s();
        surface.release();
        if (this.g == listenableFuture) {
            this.g = null;
        }
        if (this.h == qVar) {
            this.h = null;
        }
    }

    public final /* synthetic */ Object r(nh.a aVar) {
        this.k.set(aVar);
        return "textureViewImpl_waitForNextFrame";
    }

    public final void t() {
        if (!this.i || this.j == null) {
            return;
        }
        SurfaceTexture surfaceTexture = this.e.getSurfaceTexture();
        SurfaceTexture surfaceTexture2 = this.j;
        if (surfaceTexture != surfaceTexture2) {
            this.e.setSurfaceTexture(surfaceTexture2);
            this.j = null;
            this.i = false;
        }
    }

    public void u() {
        SurfaceTexture surfaceTexture;
        Size size = this.a;
        if (size == null || (surfaceTexture = this.f) == null || this.h == null) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(size.getWidth(), this.a.getHeight());
        final Surface surface = new Surface(this.f);
        final q qVar = this.h;
        final ListenableFuture listenableFutureA = nh.a(new nh.c() { // from class: id2
            @Override // nh.c
            public final Object a(nh.a aVar) {
                return this.a.p(surface, aVar);
            }
        });
        this.g = listenableFutureA;
        listenableFutureA.addListener(new Runnable() { // from class: jd2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.q(surface, listenableFutureA, qVar);
            }
        }, yw.g(this.e.getContext()));
        f();
    }
}
