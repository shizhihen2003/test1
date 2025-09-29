package defpackage;

import defpackage.c91;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class e91 implements c91 {
    public final w81 a;
    public final nw1 b;
    public final v52 c;
    public final Map d;
    public final c91.a e;

    public static class a implements c91.b {
        public final Map a = new HashMap();
        public c91.a b;

        @Override // c91.b
        public c91 a(w81 w81Var, nw1 nw1Var) {
            c91.a teVar = this.b;
            if (teVar == null) {
                teVar = new te();
            }
            return new e91(w81Var, nw1Var, new v52(), Collections.unmodifiableMap(this.a), teVar);
        }

        @Override // c91.b
        public c91.b b(Class cls, c91.c cVar) {
            if (cVar == null) {
                this.a.remove(cls);
            } else {
                this.a.put(cls, cVar);
            }
            return this;
        }
    }

    public e91(w81 w81Var, nw1 nw1Var, v52 v52Var, Map map, c91.a aVar) {
        this.a = w81Var;
        this.b = nw1Var;
        this.c = v52Var;
        this.d = map;
        this.e = aVar;
    }

    @Override // defpackage.wn2
    public void A(b21 b21Var) {
        G(b21Var);
    }

    @Override // defpackage.wn2
    public void B(l21 l21Var) {
        G(l21Var);
    }

    @Override // defpackage.c91
    public nw1 C() {
        return this.b;
    }

    @Override // defpackage.c91
    public void D(oe1 oe1Var) {
        oe1 oe1VarC = oe1Var.c();
        while (oe1VarC != null) {
            oe1 oe1VarE = oe1VarC.e();
            oe1VarC.a(this);
            oe1VarC = oe1VarE;
        }
    }

    @Override // defpackage.wn2
    public void E(we weVar) {
        G(weVar);
    }

    public void F(Class cls, int i) {
        t52 t52VarA = this.a.c().a(cls);
        if (t52VarA != null) {
            d(i, t52VarA.a(this.a, this.b));
        }
    }

    public final void G(oe1 oe1Var) {
        c91.c cVar = (c91.c) this.d.get(oe1Var.getClass());
        if (cVar != null) {
            cVar.a(this, oe1Var);
        } else {
            D(oe1Var);
        }
    }

    @Override // defpackage.wn2
    public void a(fg fgVar) {
        G(fgVar);
    }

    @Override // defpackage.wn2
    public void b(lm0 lm0Var) {
        G(lm0Var);
    }

    @Override // defpackage.c91
    public v52 builder() {
        return this.c;
    }

    @Override // defpackage.c91
    public void c(oe1 oe1Var) {
        this.e.b(this, oe1Var);
    }

    @Override // defpackage.c91
    public void d(int i, Object obj) {
        v52 v52Var = this.c;
        v52.j(v52Var, obj, i, v52Var.length());
    }

    @Override // defpackage.c91
    public boolean e(oe1 oe1Var) {
        return oe1Var.e() != null;
    }

    @Override // defpackage.c91
    public void f(oe1 oe1Var, int i) {
        F(oe1Var.getClass(), i);
    }

    @Override // defpackage.wn2
    public void g(ti1 ti1Var) {
        G(ti1Var);
    }

    @Override // defpackage.wn2
    public void h(kl0 kl0Var) {
        G(kl0Var);
    }

    @Override // defpackage.wn2
    public void i(jm0 jm0Var) {
        G(jm0Var);
    }

    @Override // defpackage.c91
    public void j(oe1 oe1Var) {
        this.e.a(this, oe1Var);
    }

    @Override // defpackage.wn2
    public void k(kc2 kc2Var) {
        G(kc2Var);
    }

    @Override // defpackage.wn2
    public void l(e82 e82Var) {
        G(e82Var);
    }

    @Override // defpackage.c91
    public int length() {
        return this.c.length();
    }

    @Override // defpackage.wn2
    public void m(vr0 vr0Var) {
        G(vr0Var);
    }

    @Override // defpackage.wn2
    public void n(nd2 nd2Var) {
        G(nd2Var);
    }

    @Override // defpackage.wn2
    public void o(lc0 lc0Var) {
        G(lc0Var);
    }

    @Override // defpackage.wn2
    public void p(j80 j80Var) {
        G(j80Var);
    }

    @Override // defpackage.wn2
    public void q(hl0 hl0Var) {
        G(hl0Var);
    }

    @Override // defpackage.wn2
    public void r(c50 c50Var) {
        G(c50Var);
    }

    @Override // defpackage.c91
    public w81 s() {
        return this.a;
    }

    @Override // defpackage.wn2
    public void t(oj1 oj1Var) {
        G(oj1Var);
    }

    @Override // defpackage.wn2
    public void u(ys ysVar) {
        G(ysVar);
    }

    @Override // defpackage.c91
    public void v() {
        this.c.append('\n');
    }

    @Override // defpackage.wn2
    public void w(j52 j52Var) {
        G(j52Var);
    }

    @Override // defpackage.wn2
    public void x(a21 a21Var) {
        G(a21Var);
    }

    @Override // defpackage.c91
    public void y() {
        if (this.c.length() <= 0 || '\n' == this.c.h()) {
            return;
        }
        this.c.append('\n');
    }

    @Override // defpackage.wn2
    public void z(go0 go0Var) {
        G(go0Var);
    }
}
