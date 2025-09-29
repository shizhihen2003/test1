package defpackage;

import defpackage.mc;
import defpackage.o32;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class sg2 implements fw, mc.b {
    public final String a;
    public final boolean b;
    public final List c = new ArrayList();
    public final o32.a d;
    public final mc e;
    public final mc f;
    public final mc g;

    public sg2(oc ocVar, o32 o32Var) {
        this.a = o32Var.c();
        this.b = o32Var.g();
        this.d = o32Var.f();
        mc mcVarA = o32Var.e().a();
        this.e = mcVarA;
        mc mcVarA2 = o32Var.b().a();
        this.f = mcVarA2;
        mc mcVarA3 = o32Var.d().a();
        this.g = mcVarA3;
        ocVar.j(mcVarA);
        ocVar.j(mcVarA2);
        ocVar.j(mcVarA3);
        mcVarA.a(this);
        mcVarA2.a(this);
        mcVarA3.a(this);
    }

    @Override // mc.b
    public void a() {
        for (int i = 0; i < this.c.size(); i++) {
            ((mc.b) this.c.get(i)).a();
        }
    }

    @Override // defpackage.fw
    public void c(List list, List list2) {
    }

    public void f(mc.b bVar) {
        this.c.add(bVar);
    }

    public mc g() {
        return this.f;
    }

    public mc h() {
        return this.g;
    }

    public mc j() {
        return this.e;
    }

    public o32.a k() {
        return this.d;
    }

    public boolean l() {
        return this.b;
    }
}
