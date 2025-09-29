package defpackage;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import defpackage.uv;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class bx1 implements ComponentCallbacks2, p11 {
    public static final gx1 p = (gx1) gx1.f0(Bitmap.class).K();
    public static final gx1 q = (gx1) gx1.f0(fj0.class).K();
    public static final gx1 r = (gx1) ((gx1) gx1.g0(e40.c).R(po1.LOW)).Y(true);
    public final com.bumptech.glide.a a;
    public final Context b;
    public final n11 c;
    public final hx1 d;
    public final fx1 e;
    public final vb2 f;
    public final Runnable g;
    public final uv i;
    public final CopyOnWriteArrayList j;
    public gx1 m;
    public boolean n;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            bx1 bx1Var = bx1.this;
            bx1Var.c.b(bx1Var);
        }
    }

    public class b implements uv.a {
        public final hx1 a;

        public b(hx1 hx1Var) {
            this.a = hx1Var;
        }

        @Override // uv.a
        public void a(boolean z) {
            if (z) {
                synchronized (bx1.this) {
                    this.a.e();
                }
            }
        }
    }

    public bx1(com.bumptech.glide.a aVar, n11 n11Var, fx1 fx1Var, Context context) {
        this(aVar, n11Var, fx1Var, new hx1(), aVar.g(), context);
    }

    public synchronized boolean A(rb2 rb2Var) {
        vw1 vw1VarK = rb2Var.k();
        if (vw1VarK == null) {
            return true;
        }
        if (!this.d.a(vw1VarK)) {
            return false;
        }
        this.f.n(rb2Var);
        rb2Var.e(null);
        return true;
    }

    public final void B(rb2 rb2Var) {
        boolean zA = A(rb2Var);
        vw1 vw1VarK = rb2Var.k();
        if (zA || this.a.p(rb2Var) || vw1VarK == null) {
            return;
        }
        rb2Var.e(null);
        vw1VarK.clear();
    }

    @Override // defpackage.p11
    public synchronized void a() {
        try {
            this.f.a();
            Iterator it = this.f.g().iterator();
            while (it.hasNext()) {
                n((rb2) it.next());
            }
            this.f.c();
            this.d.b();
            this.c.a(this);
            this.c.a(this.i);
            ck2.w(this.g);
            this.a.s(this);
        } catch (Throwable th) {
            throw th;
        }
    }

    public ww1 c(Class cls) {
        return new ww1(this.a, this, cls, this.b);
    }

    public ww1 g() {
        return c(Bitmap.class).a(p);
    }

    @Override // defpackage.p11
    public synchronized void i() {
        w();
        this.f.i();
    }

    public ww1 m() {
        return c(Drawable.class);
    }

    public void n(rb2 rb2Var) {
        if (rb2Var == null) {
            return;
        }
        B(rb2Var);
    }

    public ww1 o() {
        return c(File.class).a(r);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // defpackage.p11
    public synchronized void onStart() {
        x();
        this.f.onStart();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i == 60 && this.n) {
            v();
        }
    }

    public List p() {
        return this.j;
    }

    public synchronized gx1 q() {
        return this.m;
    }

    public ig2 r(Class cls) {
        return this.a.i().e(cls);
    }

    public ww1 s(Integer num) {
        return m().s0(num);
    }

    public ww1 t(String str) {
        return m().u0(str);
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.d + ", treeNode=" + this.e + "}";
    }

    public synchronized void u() {
        this.d.c();
    }

    public synchronized void v() {
        u();
        Iterator it = this.e.a().iterator();
        while (it.hasNext()) {
            ((bx1) it.next()).u();
        }
    }

    public synchronized void w() {
        this.d.d();
    }

    public synchronized void x() {
        this.d.f();
    }

    public synchronized void y(gx1 gx1Var) {
        this.m = (gx1) ((gx1) gx1Var.clone()).b();
    }

    public synchronized void z(rb2 rb2Var, vw1 vw1Var) {
        this.f.m(rb2Var);
        this.d.g(vw1Var);
    }

    public bx1(com.bumptech.glide.a aVar, n11 n11Var, fx1 fx1Var, hx1 hx1Var, vv vvVar, Context context) {
        this.f = new vb2();
        a aVar2 = new a();
        this.g = aVar2;
        this.a = aVar;
        this.c = n11Var;
        this.e = fx1Var;
        this.d = hx1Var;
        this.b = context;
        uv uvVarA = vvVar.a(context.getApplicationContext(), new b(hx1Var));
        this.i = uvVarA;
        if (ck2.r()) {
            ck2.v(aVar2);
        } else {
            n11Var.b(this);
        }
        n11Var.b(uvVarA);
        this.j = new CopyOnWriteArrayList(aVar.i().c());
        y(aVar.i().d());
        aVar.o(this);
    }
}
