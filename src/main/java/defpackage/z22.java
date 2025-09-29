package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.p;
import androidx.camera.core.q;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.nh;
import defpackage.r10;

/* loaded from: classes.dex */
public class z22 extends r10 {
    public final ListenableFuture m;
    public nh.a n;
    public final Matrix o;
    public final boolean p;
    public final Rect q;
    public final boolean r;
    public final int s;
    public int t;
    public i92 u;
    public boolean v;
    public boolean w;
    public q x;

    public z22(int i, final Size size, int i2, Matrix matrix, boolean z, Rect rect, int i3, boolean z2) {
        super(size, i2);
        this.v = false;
        this.w = false;
        this.s = i;
        this.o = matrix;
        this.p = z;
        this.q = rect;
        this.t = i3;
        this.r = z2;
        this.m = nh.a(new nh.c() { // from class: u22
            @Override // nh.c
            public final Object a(nh.a aVar) {
                return this.a.F(size, aVar);
            }
        });
    }

    public static /* synthetic */ void G(r10 r10Var) {
        r10Var.d();
        r10Var.c();
    }

    public Matrix A() {
        return this.o;
    }

    public Size B() {
        return f();
    }

    public int C() {
        return this.s;
    }

    public final /* synthetic */ void D() {
        i92 i92Var = this.u;
        if (i92Var != null) {
            i92Var.h();
            this.u = null;
        }
    }

    public final /* synthetic */ ListenableFuture E(p.b bVar, Size size, Rect rect, int i, boolean z, Surface surface) {
        rn1.g(surface);
        try {
            j();
            i92 i92Var = new i92(surface, C(), x(), B(), bVar, size, rect, i, z);
            i92Var.e().addListener(new Runnable() { // from class: y22
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d();
                }
            }, go.a());
            this.u = i92Var;
            return ri0.h(i92Var);
        } catch (r10.a e) {
            return ri0.f(e);
        }
    }

    public final /* synthetic */ Object F(Size size, nh.a aVar) {
        this.n = aVar;
        return "SettableFuture size: " + size + " hashCode: " + hashCode();
    }

    public final void H() {
        q qVar = this.x;
        if (qVar != null) {
            qVar.x(q.g.d(this.q, this.t, -1));
        }
    }

    public void I(final r10 r10Var) {
        zd2.a();
        J(r10Var.h());
        r10Var.j();
        i().addListener(new Runnable() { // from class: w22
            @Override // java.lang.Runnable
            public final void run() {
                z22.G(r10Var);
            }
        }, go.a());
    }

    public void J(ListenableFuture listenableFuture) {
        zd2.a();
        rn1.j(!this.v, "Provider can only be linked once.");
        this.v = true;
        ri0.k(listenableFuture, this.n);
    }

    public void K(int i) {
        zd2.a();
        if (this.t == i) {
            return;
        }
        this.t = i;
        H();
    }

    @Override // defpackage.r10
    public final void c() {
        super.c();
        go.d().execute(new Runnable() { // from class: v22
            @Override // java.lang.Runnable
            public final void run() {
                this.a.D();
            }
        });
    }

    @Override // defpackage.r10
    public ListenableFuture n() {
        return this.m;
    }

    public ListenableFuture t(final p.b bVar, final Size size, final Rect rect, final int i, final boolean z) {
        zd2.a();
        rn1.j(!this.w, "Consumer can only be linked once.");
        this.w = true;
        return ri0.p(h(), new u9() { // from class: x22
            @Override // defpackage.u9
            public final ListenableFuture apply(Object obj) {
                return this.a.E(bVar, size, rect, i, z, (Surface) obj);
            }
        }, go.d());
    }

    public q u(wm wmVar) {
        return v(wmVar, null);
    }

    public q v(wm wmVar, Range range) {
        zd2.a();
        q qVar = new q(B(), wmVar, true, range);
        try {
            I(qVar.k());
            this.x = qVar;
            H();
            return qVar;
        } catch (r10.a e) {
            throw new AssertionError("Surface is somehow already closed", e);
        }
    }

    public Rect w() {
        return this.q;
    }

    public int x() {
        return g();
    }

    public boolean y() {
        return this.r;
    }

    public int z() {
        return this.t;
    }
}
