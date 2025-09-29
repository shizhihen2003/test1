package defpackage;

import android.util.Size;
import androidx.camera.core.e;
import defpackage.ep;
import defpackage.i22;
import defpackage.ip;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class lq0 {
    public static final ua0 g = new ua0();
    public final kp0 a;
    public final ep b;
    public final ip c;
    public final o42 d;
    public final ip1 e;
    public final ip.a f;

    public lq0(kp0 kp0Var, Size size) {
        zd2.a();
        this.a = kp0Var;
        this.b = ep.a.j(kp0Var).h();
        ip ipVar = new ip();
        this.c = ipVar;
        o42 o42Var = new o42();
        this.d = o42Var;
        Executor executorR = kp0Var.R(go.c());
        Objects.requireNonNull(executorR);
        ip1 ip1Var = new ip1(executorR);
        this.e = ip1Var;
        ip.a aVarG = ip.a.g(size, kp0Var.p());
        this.f = aVarG;
        ip1Var.p(o42Var.f(ipVar.h(aVarG)));
    }

    public void a() {
        zd2.a();
        this.c.g();
        this.d.d();
        this.e.n();
    }

    public final jn b(wo woVar, qb2 qb2Var, ib2 ib2Var) {
        ArrayList arrayList = new ArrayList();
        String strValueOf = String.valueOf(woVar.hashCode());
        List<bq> listA = woVar.a();
        Objects.requireNonNull(listA);
        for (bq bqVar : listA) {
            ep.a aVar = new ep.a();
            aVar.p(this.b.g());
            aVar.e(this.b.d());
            aVar.a(qb2Var.m());
            aVar.f(this.f.f());
            if (this.f.c() == 256) {
                if (g.a()) {
                    aVar.d(ep.h, Integer.valueOf(qb2Var.k()));
                }
                aVar.d(ep.i, Integer.valueOf(g(qb2Var)));
            }
            aVar.e(bqVar.a().d());
            aVar.g(strValueOf, Integer.valueOf(bqVar.getId()));
            aVar.c(this.f.b());
            arrayList.add(aVar.h());
        }
        return new jn(arrayList, ib2Var);
    }

    public final wo c() {
        wo woVarL = this.a.L(xo.c());
        Objects.requireNonNull(woVarL);
        return woVarL;
    }

    public final jp1 d(wo woVar, qb2 qb2Var, ib2 ib2Var) {
        return new jp1(woVar, qb2Var.j(), qb2Var.f(), qb2Var.k(), qb2Var.h(), qb2Var.l(), ib2Var);
    }

    public nj1 e(qb2 qb2Var, ib2 ib2Var) {
        zd2.a();
        wo woVarC = c();
        return new nj1(b(woVarC, qb2Var, ib2Var), d(woVarC, qb2Var, ib2Var));
    }

    public i22.b f() {
        i22.b bVarO = i22.b.o(this.a);
        bVarO.h(this.f.f());
        return bVarO;
    }

    public int g(qb2 qb2Var) {
        return ((qb2Var.i() != null) && zf2.e(qb2Var.f(), this.f.e())) ? qb2Var.e() == 0 ? 100 : 95 : qb2Var.h();
    }

    public int h() {
        zd2.a();
        return this.c.b();
    }

    public void i(jp1 jp1Var) {
        zd2.a();
        this.f.d().accept(jp1Var);
    }

    public void setOnImageCloseListener(e.a aVar) {
        zd2.a();
        this.c.setOnImageCloseListener(aVar);
    }
}
