package defpackage;

import androidx.camera.core.i;
import androidx.camera.core.j;
import defpackage.fo0;
import defpackage.ip1;
import defpackage.od;
import defpackage.ty0;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class ip1 {
    public final Executor a;
    public ei1 b;
    public ei1 c;
    public ei1 d;
    public ei1 e;
    public ei1 f;
    public ei1 g;
    public ei1 h;

    public static abstract class a {
        public static a c(int i) {
            return new gb(new j70(), i);
        }

        public abstract j70 a();

        public abstract int b();
    }

    public static abstract class b {
        public static b c(jp1 jp1Var, j jVar) {
            return new hb(jp1Var, jVar);
        }

        public abstract j a();

        public abstract jp1 b();
    }

    public ip1(Executor executor) {
        this.a = executor;
    }

    public static void o(final jp1 jp1Var, final mp0 mp0Var) {
        go.d().execute(new Runnable() { // from class: hp1
            @Override // java.lang.Runnable
            public final void run() {
                jp1Var.m(mp0Var);
            }
        });
    }

    public final /* synthetic */ void j(final b bVar) {
        if (bVar.b().h()) {
            return;
        }
        this.a.execute(new Runnable() { // from class: ep1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.i(bVar);
            }
        });
    }

    public j k(b bVar) {
        jp1 jp1VarB = bVar.b();
        ij1 ij1Var = (ij1) this.b.apply(bVar);
        if (ij1Var.e() == 35) {
            ij1Var = (ij1) this.h.apply((ij1) this.c.apply(fo0.a.c(ij1Var, jp1VarB.b())));
        }
        return (j) this.g.apply(ij1Var);
    }

    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public void i(b bVar) {
        final jp1 jp1VarB = bVar.b();
        try {
            if (bVar.b().i()) {
                final j jVarK = k(bVar);
                go.d().execute(new Runnable() { // from class: fp1
                    @Override // java.lang.Runnable
                    public final void run() {
                        jp1VarB.k(jVarK);
                    }
                });
            } else {
                final i.o oVarM = m(bVar);
                go.d().execute(new Runnable() { // from class: gp1
                    @Override // java.lang.Runnable
                    public final void run() {
                        jp1VarB.j(oVarM);
                    }
                });
            }
        } catch (RuntimeException e) {
            o(jp1VarB, new mp0(0, "Processing failed.", e));
        } catch (mp0 e2) {
            o(jp1VarB, e2);
        }
    }

    public i.o m(b bVar) {
        jp1 jp1VarB = bVar.b();
        ij1 ij1Var = (ij1) this.c.apply(fo0.a.c((ij1) this.b.apply(bVar), jp1VarB.b()));
        if (ij1Var.i()) {
            ij1Var = (ij1) this.d.apply(od.a.c((ij1) this.f.apply(ij1Var), jp1VarB.b()));
        }
        ei1 ei1Var = this.e;
        i.n nVarC = jp1VarB.c();
        Objects.requireNonNull(nVarC);
        return (i.o) ei1Var.apply(ty0.a.c(ij1Var, nVarC));
    }

    public void n() {
    }

    public Void p(a aVar) {
        aVar.a().a(new dw() { // from class: dp1
            @Override // defpackage.dw
            public final void accept(Object obj) {
                this.a.j((ip1.b) obj);
            }
        });
        this.b = new cp1();
        this.c = new fo0();
        this.f = new sy0();
        this.d = new od();
        this.e = new ty0();
        this.g = new wy0();
        if (aVar.b() != 35) {
            return null;
        }
        this.h = new uy0();
        return null;
    }
}
