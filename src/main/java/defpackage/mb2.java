package defpackage;

import androidx.camera.core.e;
import androidx.camera.core.j;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
public class mb2 implements e.a {
    public final lq0 b;
    public final lp0 c;
    public jx1 d;
    public final Deque a = new ArrayDeque();
    public boolean e = false;

    public class a implements ni0 {
        public final /* synthetic */ Runnable a;
        public final /* synthetic */ jn b;

        public a(Runnable runnable, jn jnVar) {
            this.a = runnable;
            this.b = jnVar;
        }

        @Override // defpackage.ni0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r1) {
            this.a.run();
            mb2.this.c.c();
        }

        @Override // defpackage.ni0
        public void onFailure(Throwable th) {
            if (th instanceof mp0) {
                this.b.b((mp0) th);
            } else {
                this.b.b(new mp0(2, "Failed to submit capture request", th));
            }
            mb2.this.c.c();
        }
    }

    public mb2(lp0 lp0Var, lq0 lq0Var) {
        zd2.a();
        this.c = lp0Var;
        this.b = lq0Var;
        lq0Var.setOnImageCloseListener(this);
    }

    @Override // androidx.camera.core.e.a
    public void b(j jVar) {
        go.d().execute(new Runnable() { // from class: kb2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.f();
            }
        });
    }

    public void d() {
        zd2.a();
        mp0 mp0Var = new mp0(3, "Camera is closed.", null);
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((qb2) it.next()).r(mp0Var);
        }
        this.a.clear();
        jx1 jx1Var = this.d;
        if (jx1Var != null) {
            jx1Var.h(mp0Var);
        }
    }

    public boolean e() {
        return this.d != null;
    }

    public void f() {
        qb2 qb2Var;
        zd2.a();
        if (e() || this.e || this.b.h() == 0 || (qb2Var = (qb2) this.a.poll()) == null) {
            return;
        }
        jx1 jx1Var = new jx1(qb2Var);
        m(jx1Var);
        nj1 nj1VarE = this.b.e(qb2Var, jx1Var);
        jn jnVar = (jn) nj1VarE.a;
        Objects.requireNonNull(jnVar);
        final jp1 jp1Var = (jp1) nj1VarE.b;
        Objects.requireNonNull(jp1Var);
        l(jnVar, new Runnable() { // from class: jb2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.g(jp1Var);
            }
        });
    }

    public final /* synthetic */ void g(jp1 jp1Var) {
        this.b.i(jp1Var);
    }

    public final /* synthetic */ void h() {
        this.d = null;
        f();
    }

    public void i(qb2 qb2Var) {
        zd2.a();
        this.a.offer(qb2Var);
        f();
    }

    public void j() {
        zd2.a();
        this.e = true;
    }

    public void k() {
        zd2.a();
        this.e = false;
        f();
    }

    public final void l(jn jnVar, Runnable runnable) {
        zd2.a();
        this.c.b();
        ri0.b(this.c.a(jnVar.a()), new a(runnable, jnVar), go.d());
    }

    public final void m(jx1 jx1Var) {
        rn1.i(!e());
        this.d = jx1Var;
        jx1Var.j().addListener(new Runnable() { // from class: lb2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.h();
            }
        }, go.a());
    }
}
