package defpackage;

import androidx.camera.core.i;
import androidx.camera.core.j;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.nh;

/* loaded from: classes.dex */
public class jx1 implements ib2 {
    public final qb2 a;
    public nh.a c;
    public boolean d = false;
    public boolean e = false;
    public final ListenableFuture b = nh.a(new nh.c() { // from class: ix1
        @Override // nh.c
        public final Object a(nh.a aVar) {
            return this.a.k(aVar);
        }
    });

    public jx1(qb2 qb2Var) {
        this.a = qb2Var;
    }

    @Override // defpackage.ib2
    public boolean a() {
        return this.e;
    }

    @Override // defpackage.ib2
    public void b(mp0 mp0Var) {
        zd2.a();
        if (this.e) {
            return;
        }
        l();
        this.c.c(null);
        m(mp0Var);
    }

    @Override // defpackage.ib2
    public void c() {
        zd2.a();
        if (this.e) {
            return;
        }
        this.c.c(null);
    }

    @Override // defpackage.ib2
    public void d(i.o oVar) {
        zd2.a();
        if (this.e) {
            return;
        }
        i();
        l();
        this.a.s(oVar);
    }

    @Override // defpackage.ib2
    public void e(j jVar) {
        zd2.a();
        if (this.e) {
            return;
        }
        i();
        l();
        this.a.t(jVar);
    }

    @Override // defpackage.ib2
    public void f(mp0 mp0Var) {
        zd2.a();
        if (this.e) {
            return;
        }
        i();
        l();
        m(mp0Var);
    }

    public void h(mp0 mp0Var) {
        zd2.a();
        this.e = true;
        this.c.c(null);
        m(mp0Var);
    }

    public final void i() {
        rn1.j(this.b.isDone(), "onImageCaptured() must be called before onFinalResult()");
    }

    public ListenableFuture j() {
        zd2.a();
        return this.b;
    }

    public final /* synthetic */ Object k(nh.a aVar) {
        this.c = aVar;
        return "CaptureCompleteFuture";
    }

    public final void l() {
        rn1.j(!this.d, "The callback can only complete once.");
        this.d = true;
    }

    public final void m(mp0 mp0Var) {
        zd2.a();
        this.a.r(mp0Var);
    }
}
