package defpackage;

import defpackage.l20;
import java.util.Iterator;

/* loaded from: classes.dex */
public class pl0 extends qo2 {
    public pl0(aw awVar) {
        super(awVar);
    }

    private void q(l20 l20Var) {
        this.h.k.add(l20Var);
        l20Var.l.add(this.h);
    }

    @Override // defpackage.qo2, defpackage.j20
    public void a(j20 j20Var) {
        rb rbVar = (rb) this.b;
        int iZ1 = rbVar.z1();
        Iterator it = this.h.l.iterator();
        int i = 0;
        int i2 = -1;
        while (it.hasNext()) {
            int i3 = ((l20) it.next()).g;
            if (i2 == -1 || i3 < i2) {
                i2 = i3;
            }
            if (i < i3) {
                i = i3;
            }
        }
        if (iZ1 == 0 || iZ1 == 2) {
            this.h.d(i2 + rbVar.A1());
        } else {
            this.h.d(i + rbVar.A1());
        }
    }

    @Override // defpackage.qo2
    public void d() {
        aw awVar = this.b;
        if (awVar instanceof rb) {
            this.h.b = true;
            rb rbVar = (rb) awVar;
            int iZ1 = rbVar.z1();
            boolean zY1 = rbVar.y1();
            int i = 0;
            if (iZ1 == 0) {
                this.h.e = l20.a.LEFT;
                while (i < rbVar.W0) {
                    aw awVar2 = rbVar.V0[i];
                    if (zY1 || awVar2.X() != 8) {
                        l20 l20Var = awVar2.e.h;
                        l20Var.k.add(this.h);
                        this.h.l.add(l20Var);
                    }
                    i++;
                }
                q(this.b.e.h);
                q(this.b.e.i);
                return;
            }
            if (iZ1 == 1) {
                this.h.e = l20.a.RIGHT;
                while (i < rbVar.W0) {
                    aw awVar3 = rbVar.V0[i];
                    if (zY1 || awVar3.X() != 8) {
                        l20 l20Var2 = awVar3.e.i;
                        l20Var2.k.add(this.h);
                        this.h.l.add(l20Var2);
                    }
                    i++;
                }
                q(this.b.e.h);
                q(this.b.e.i);
                return;
            }
            if (iZ1 == 2) {
                this.h.e = l20.a.TOP;
                while (i < rbVar.W0) {
                    aw awVar4 = rbVar.V0[i];
                    if (zY1 || awVar4.X() != 8) {
                        l20 l20Var3 = awVar4.f.h;
                        l20Var3.k.add(this.h);
                        this.h.l.add(l20Var3);
                    }
                    i++;
                }
                q(this.b.f.h);
                q(this.b.f.i);
                return;
            }
            if (iZ1 != 3) {
                return;
            }
            this.h.e = l20.a.BOTTOM;
            while (i < rbVar.W0) {
                aw awVar5 = rbVar.V0[i];
                if (zY1 || awVar5.X() != 8) {
                    l20 l20Var4 = awVar5.f.i;
                    l20Var4.k.add(this.h);
                    this.h.l.add(l20Var4);
                }
                i++;
            }
            q(this.b.f.h);
            q(this.b.f.i);
        }
    }

    @Override // defpackage.qo2
    public void e() {
        aw awVar = this.b;
        if (awVar instanceof rb) {
            int iZ1 = ((rb) awVar).z1();
            if (iZ1 == 0 || iZ1 == 1) {
                this.b.q1(this.h.g);
            } else {
                this.b.r1(this.h.g);
            }
        }
    }

    @Override // defpackage.qo2
    public void f() {
        this.c = null;
        this.h.c();
    }

    @Override // defpackage.qo2
    public boolean m() {
        return false;
    }
}
