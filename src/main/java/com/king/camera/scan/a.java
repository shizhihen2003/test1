package com.king.camera.scan;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import androidx.camera.core.f;
import androidx.camera.core.j;
import androidx.camera.core.m;
import androidx.camera.view.PreviewView;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.google.common.util.concurrent.ListenableFuture;
import com.king.camera.scan.b;
import defpackage.a4;
import defpackage.er2;
import defpackage.gf0;
import defpackage.hd;
import defpackage.lk;
import defpackage.ln;
import defpackage.ul;
import defpackage.w31;
import defpackage.wl;
import defpackage.y3;
import defpackage.yw;
import defpackage.z3;
import java.util.concurrent.Executors;

/* loaded from: classes2.dex */
public class a extends com.king.camera.scan.b {
    public Context b;
    public LifecycleOwner c;
    public PreviewView d;
    public ListenableFuture e;
    public lk f;
    public ul g;
    public a4 h;
    public volatile boolean i;
    public volatile boolean j;
    public View k;
    public MutableLiveData l;
    public b.a m;
    public a4.a n;
    public hd o;
    public y3 p;
    public long q;
    public boolean r;
    public float s;
    public float t;
    public final ScaleGestureDetector.OnScaleGestureListener u;

    /* renamed from: com.king.camera.scan.a$a, reason: collision with other inner class name */
    public class C0086a extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public C0086a() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            er2 er2VarP = a.this.p();
            if (er2VarP == null) {
                return false;
            }
            a.this.B(er2VarP.c() * scaleFactor);
            return true;
        }
    }

    public class b implements a4.a {
        public b() {
        }

        @Override // a4.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(z3 z3Var) {
            a.this.l.postValue(z3Var);
        }

        @Override // a4.a
        public void onFailure(Exception exc) {
            a.this.l.postValue(null);
        }
    }

    public a(ComponentActivity componentActivity, PreviewView previewView) {
        this(componentActivity, componentActivity, previewView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A() {
        ListenableFuture listenableFuture = this.e;
        if (listenableFuture != null) {
            try {
                ((androidx.camera.lifecycle.b) listenableFuture.get()).p();
            } catch (Exception e) {
                w31.b(e);
            }
        }
    }

    public void B(float f) {
        er2 er2VarP = p();
        if (er2VarP != null) {
            float fA = er2VarP.a();
            this.f.a().g(Math.max(Math.min(f, fA), er2VarP.b()));
        }
    }

    @Override // defpackage.um0
    public void a() {
        if (this.g == null) {
            this.g = wl.a(this.b, -1);
        }
        w31.a("CameraConfig: " + this.g.getClass().getSimpleName());
        ListenableFuture listenableFutureH = androidx.camera.lifecycle.b.h(this.b);
        this.e = listenableFutureH;
        listenableFutureH.addListener(new Runnable() { // from class: cc
            @Override // java.lang.Runnable
            public final void run() {
                this.a.y();
            }
        }, yw.g(this.b));
    }

    @Override // defpackage.vm0
    public void b(boolean z) {
        if (this.f == null || !s()) {
            return;
        }
        this.f.a().b(z);
    }

    @Override // defpackage.vm0
    public boolean c() {
        Integer num;
        lk lkVar = this.f;
        return (lkVar == null || (num = (Integer) lkVar.b().b().getValue()) == null || num.intValue() != 1) ? false : true;
    }

    @Override // com.king.camera.scan.b
    public com.king.camera.scan.b d(View view) {
        this.k = view;
        y3 y3Var = this.p;
        if (y3Var != null) {
            y3Var.b(view != null);
        }
        return this;
    }

    @Override // com.king.camera.scan.b
    public com.king.camera.scan.b f(a4 a4Var) {
        this.h = a4Var;
        return this;
    }

    @Override // com.king.camera.scan.b
    public com.king.camera.scan.b g(b.a aVar) {
        this.m = aVar;
        return this;
    }

    public final float o(float f, float f2, float f3, float f4) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        return (float) Math.sqrt((f5 * f5) + (f6 * f6));
    }

    public final er2 p() {
        lk lkVar = this.f;
        if (lkVar != null) {
            return (er2) lkVar.b().i().getValue();
        }
        return null;
    }

    public final synchronized void q(z3 z3Var) {
        try {
            if (!this.j && this.i) {
                this.j = true;
                hd hdVar = this.o;
                if (hdVar != null) {
                    hdVar.b();
                }
                b.a aVar = this.m;
                if (aVar != null) {
                    aVar.l(z3Var);
                }
                this.j = false;
            }
        } finally {
        }
    }

    public final void r(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() == 1) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.r = true;
                this.s = motionEvent.getX();
                this.t = motionEvent.getY();
                this.q = System.currentTimeMillis();
                return;
            }
            if (action != 1) {
                if (action != 2) {
                    return;
                }
                this.r = o(this.s, this.t, motionEvent.getX(), motionEvent.getY()) < 20.0f;
            } else {
                if (!this.r || this.q + 150 <= System.currentTimeMillis()) {
                    return;
                }
                z(motionEvent.getX(), motionEvent.getY());
            }
        }
    }

    @Override // defpackage.um0
    public void release() {
        this.i = false;
        this.k = null;
        y3 y3Var = this.p;
        if (y3Var != null) {
            y3Var.c();
        }
        hd hdVar = this.o;
        if (hdVar != null) {
            hdVar.close();
        }
        A();
    }

    public boolean s() {
        lk lkVar = this.f;
        return lkVar != null ? lkVar.b().g() : this.b.getPackageManager().hasSystemFeature("android.hardware.camera.flash");
    }

    public final void t() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.l = mutableLiveData;
        mutableLiveData.observe(this.c, new Observer() { // from class: zb
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.a.u((z3) obj);
            }
        });
        this.n = new b();
        final ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(this.b, this.u);
        this.d.setOnTouchListener(new View.OnTouchListener() { // from class: ac
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.a.v(scaleGestureDetector, view, motionEvent);
            }
        });
        this.o = new hd(this.b);
        y3 y3Var = new y3(this.b);
        this.p = y3Var;
        y3Var.a();
        this.p.setOnLightSensorEventListener(new y3.a() { // from class: bc
            @Override // y3.a
            public final void b(boolean z, float f) {
                this.a.w(z, f);
            }
        });
    }

    public final /* synthetic */ void u(z3 z3Var) {
        if (z3Var != null) {
            q(z3Var);
            return;
        }
        b.a aVar = this.m;
        if (aVar != null) {
            aVar.h();
        }
    }

    public final /* synthetic */ boolean v(ScaleGestureDetector scaleGestureDetector, View view, MotionEvent motionEvent) {
        r(motionEvent);
        if (e()) {
            return scaleGestureDetector.onTouchEvent(motionEvent);
        }
        return false;
    }

    public final /* synthetic */ void w(boolean z, float f) {
        View view = this.k;
        if (view != null) {
            if (z) {
                if (view.getVisibility() != 0) {
                    this.k.setVisibility(0);
                    this.k.setSelected(c());
                    return;
                }
                return;
            }
            if (view.getVisibility() != 0 || c()) {
                return;
            }
            this.k.setVisibility(4);
            this.k.setSelected(false);
        }
    }

    public final /* synthetic */ void x(j jVar) {
        a4 a4Var;
        if (this.i && !this.j && (a4Var = this.h) != null) {
            a4Var.a(jVar, this.n);
        }
        jVar.close();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void y() {
        try {
            ln lnVarA = this.g.a(new ln.a());
            m mVarC = this.g.c(new m.a());
            mVarC.Y(this.d.getSurfaceProvider());
            f fVarB = this.g.b(new f.c().j(1).h(0));
            fVarB.a0(Executors.newSingleThreadExecutor(), new f.a() { // from class: dc
                @Override // androidx.camera.core.f.a
                public final void b(j jVar) {
                    this.a.x(jVar);
                }
            });
            if (this.f != null) {
                ((androidx.camera.lifecycle.b) this.e.get()).p();
            }
            this.f = ((androidx.camera.lifecycle.b) this.e.get()).f(this.c, lnVarA, mVarC, fVarB);
        } catch (Exception e) {
            w31.b(e);
        }
    }

    public final void z(float f, float f2) {
        if (this.f != null) {
            gf0 gf0VarB = new gf0.a(this.d.getMeteringPointFactory().b(f, f2)).b();
            if (this.f.b().j(gf0VarB)) {
                this.f.a().k(gf0VarB);
                w31.a("startFocusAndMetering: " + f + "," + f2);
            }
        }
    }

    public a(Context context, LifecycleOwner lifecycleOwner, PreviewView previewView) {
        this.i = true;
        this.u = new C0086a();
        this.b = context;
        this.c = lifecycleOwner;
        this.d = previewView;
        t();
    }
}
