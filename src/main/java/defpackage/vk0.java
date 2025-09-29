package defpackage;

/* loaded from: classes.dex */
public class vk0 extends qo2 {
    public vk0(aw awVar) {
        super(awVar);
        awVar.e.f();
        awVar.f.f();
        this.f = ((uk0) awVar).w1();
    }

    @Override // defpackage.qo2, defpackage.j20
    public void a(j20 j20Var) {
        l20 l20Var = this.h;
        if (l20Var.c && !l20Var.j) {
            this.h.d((int) ((((l20) l20Var.l.get(0)).g * ((uk0) this.b).z1()) + 0.5f));
        }
    }

    @Override // defpackage.qo2
    public void d() {
        uk0 uk0Var = (uk0) this.b;
        int iX1 = uk0Var.x1();
        int iY1 = uk0Var.y1();
        uk0Var.z1();
        if (uk0Var.w1() == 1) {
            if (iX1 != -1) {
                this.h.l.add(this.b.c0.e.h);
                this.b.c0.e.h.k.add(this.h);
                this.h.f = iX1;
            } else if (iY1 != -1) {
                this.h.l.add(this.b.c0.e.i);
                this.b.c0.e.i.k.add(this.h);
                this.h.f = -iY1;
            } else {
                l20 l20Var = this.h;
                l20Var.b = true;
                l20Var.l.add(this.b.c0.e.i);
                this.b.c0.e.i.k.add(this.h);
            }
            q(this.b.e.h);
            q(this.b.e.i);
            return;
        }
        if (iX1 != -1) {
            this.h.l.add(this.b.c0.f.h);
            this.b.c0.f.h.k.add(this.h);
            this.h.f = iX1;
        } else if (iY1 != -1) {
            this.h.l.add(this.b.c0.f.i);
            this.b.c0.f.i.k.add(this.h);
            this.h.f = -iY1;
        } else {
            l20 l20Var2 = this.h;
            l20Var2.b = true;
            l20Var2.l.add(this.b.c0.f.i);
            this.b.c0.f.i.k.add(this.h);
        }
        q(this.b.f.h);
        q(this.b.f.i);
    }

    @Override // defpackage.qo2
    public void e() {
        if (((uk0) this.b).w1() == 1) {
            this.b.q1(this.h.g);
        } else {
            this.b.r1(this.h.g);
        }
    }

    @Override // defpackage.qo2
    public void f() {
        this.h.c();
    }

    @Override // defpackage.qo2
    public boolean m() {
        return false;
    }

    public final void q(l20 l20Var) {
        this.h.k.add(l20Var);
        l20Var.l.add(this.h);
    }
}
