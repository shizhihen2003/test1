package defpackage;

import defpackage.aw;
import defpackage.l20;
import defpackage.qo2;
import defpackage.yv;

/* loaded from: classes.dex */
public class gm0 extends qo2 {
    public static int[] k = new int[2];

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[qo2.b.values().length];
            a = iArr;
            try {
                iArr[qo2.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[qo2.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[qo2.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public gm0(aw awVar) {
        super(awVar);
        this.h.e = l20.a.LEFT;
        this.i.e = l20.a.RIGHT;
        this.f = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x02df  */
    @Override // defpackage.qo2, defpackage.j20
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(defpackage.j20 r17) {
        /*
            Method dump skipped, instructions count: 1088
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gm0.a(j20):void");
    }

    @Override // defpackage.qo2
    public void d() {
        aw awVarM;
        aw awVarM2;
        aw awVar = this.b;
        if (awVar.a) {
            this.e.d(awVar.Y());
        }
        if (this.e.j) {
            aw.b bVar = this.d;
            aw.b bVar2 = aw.b.MATCH_PARENT;
            if (bVar == bVar2 && (awVarM = this.b.M()) != null && (awVarM.C() == aw.b.FIXED || awVarM.C() == bVar2)) {
                b(this.h, awVarM.e.h, this.b.Q.f());
                b(this.i, awVarM.e.i, -this.b.S.f());
                return;
            }
        } else {
            aw.b bVarC = this.b.C();
            this.d = bVarC;
            if (bVarC != aw.b.MATCH_CONSTRAINT) {
                aw.b bVar3 = aw.b.MATCH_PARENT;
                if (bVarC == bVar3 && (awVarM2 = this.b.M()) != null && (awVarM2.C() == aw.b.FIXED || awVarM2.C() == bVar3)) {
                    int iY = (awVarM2.Y() - this.b.Q.f()) - this.b.S.f();
                    b(this.h, awVarM2.e.h, this.b.Q.f());
                    b(this.i, awVarM2.e.i, -this.b.S.f());
                    this.e.d(iY);
                    return;
                }
                if (this.d == aw.b.FIXED) {
                    this.e.d(this.b.Y());
                }
            }
        }
        w30 w30Var = this.e;
        if (w30Var.j) {
            aw awVar2 = this.b;
            if (awVar2.a) {
                yv[] yvVarArr = awVar2.Y;
                yv yvVar = yvVarArr[0];
                yv yvVar2 = yvVar.f;
                if (yvVar2 != null && yvVarArr[1].f != null) {
                    if (awVar2.k0()) {
                        this.h.f = this.b.Y[0].f();
                        this.i.f = -this.b.Y[1].f();
                        return;
                    }
                    l20 l20VarH = h(this.b.Y[0]);
                    if (l20VarH != null) {
                        b(this.h, l20VarH, this.b.Y[0].f());
                    }
                    l20 l20VarH2 = h(this.b.Y[1]);
                    if (l20VarH2 != null) {
                        b(this.i, l20VarH2, -this.b.Y[1].f());
                    }
                    this.h.b = true;
                    this.i.b = true;
                    return;
                }
                if (yvVar2 != null) {
                    l20 l20VarH3 = h(yvVar);
                    if (l20VarH3 != null) {
                        b(this.h, l20VarH3, this.b.Y[0].f());
                        b(this.i, this.h, this.e.g);
                        return;
                    }
                    return;
                }
                yv yvVar3 = yvVarArr[1];
                if (yvVar3.f != null) {
                    l20 l20VarH4 = h(yvVar3);
                    if (l20VarH4 != null) {
                        b(this.i, l20VarH4, -this.b.Y[1].f());
                        b(this.h, this.i, -this.e.g);
                        return;
                    }
                    return;
                }
                if ((awVar2 instanceof ol0) || awVar2.M() == null || this.b.q(yv.b.CENTER).f != null) {
                    return;
                }
                b(this.h, this.b.M().e.h, this.b.Z());
                b(this.i, this.h, this.e.g);
                return;
            }
        }
        if (this.d == aw.b.MATCH_CONSTRAINT) {
            aw awVar3 = this.b;
            int i = awVar3.w;
            if (i == 2) {
                aw awVarM3 = awVar3.M();
                if (awVarM3 != null) {
                    w30 w30Var2 = awVarM3.f.e;
                    this.e.l.add(w30Var2);
                    w30Var2.k.add(this.e);
                    w30 w30Var3 = this.e;
                    w30Var3.b = true;
                    w30Var3.k.add(this.h);
                    this.e.k.add(this.i);
                }
            } else if (i == 3) {
                if (awVar3.x == 3) {
                    this.h.a = this;
                    this.i.a = this;
                    xk2 xk2Var = awVar3.f;
                    xk2Var.h.a = this;
                    xk2Var.i.a = this;
                    w30Var.a = this;
                    if (awVar3.m0()) {
                        this.e.l.add(this.b.f.e);
                        this.b.f.e.k.add(this.e);
                        xk2 xk2Var2 = this.b.f;
                        xk2Var2.e.a = this;
                        this.e.l.add(xk2Var2.h);
                        this.e.l.add(this.b.f.i);
                        this.b.f.h.k.add(this.e);
                        this.b.f.i.k.add(this.e);
                    } else if (this.b.k0()) {
                        this.b.f.e.l.add(this.e);
                        this.e.k.add(this.b.f.e);
                    } else {
                        this.b.f.e.l.add(this.e);
                    }
                } else {
                    w30 w30Var4 = awVar3.f.e;
                    w30Var.l.add(w30Var4);
                    w30Var4.k.add(this.e);
                    this.b.f.h.k.add(this.e);
                    this.b.f.i.k.add(this.e);
                    w30 w30Var5 = this.e;
                    w30Var5.b = true;
                    w30Var5.k.add(this.h);
                    this.e.k.add(this.i);
                    this.h.l.add(this.e);
                    this.i.l.add(this.e);
                }
            }
        }
        aw awVar4 = this.b;
        yv[] yvVarArr2 = awVar4.Y;
        yv yvVar4 = yvVarArr2[0];
        yv yvVar5 = yvVar4.f;
        if (yvVar5 != null && yvVarArr2[1].f != null) {
            if (awVar4.k0()) {
                this.h.f = this.b.Y[0].f();
                this.i.f = -this.b.Y[1].f();
                return;
            }
            l20 l20VarH5 = h(this.b.Y[0]);
            l20 l20VarH6 = h(this.b.Y[1]);
            if (l20VarH5 != null) {
                l20VarH5.b(this);
            }
            if (l20VarH6 != null) {
                l20VarH6.b(this);
            }
            this.j = qo2.b.CENTER;
            return;
        }
        if (yvVar5 != null) {
            l20 l20VarH7 = h(yvVar4);
            if (l20VarH7 != null) {
                b(this.h, l20VarH7, this.b.Y[0].f());
                c(this.i, this.h, 1, this.e);
                return;
            }
            return;
        }
        yv yvVar6 = yvVarArr2[1];
        if (yvVar6.f != null) {
            l20 l20VarH8 = h(yvVar6);
            if (l20VarH8 != null) {
                b(this.i, l20VarH8, -this.b.Y[1].f());
                c(this.h, this.i, -1, this.e);
                return;
            }
            return;
        }
        if ((awVar4 instanceof ol0) || awVar4.M() == null) {
            return;
        }
        b(this.h, this.b.M().e.h, this.b.Z());
        c(this.i, this.h, 1, this.e);
    }

    @Override // defpackage.qo2
    public void e() {
        l20 l20Var = this.h;
        if (l20Var.j) {
            this.b.q1(l20Var.g);
        }
    }

    @Override // defpackage.qo2
    public void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.qo2
    public boolean m() {
        return this.d != aw.b.MATCH_CONSTRAINT || this.b.w == 0;
    }

    public final void q(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    public void r() {
        this.g = false;
        this.h.c();
        this.h.j = false;
        this.i.c();
        this.i.j = false;
        this.e.j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.b.v();
    }
}
