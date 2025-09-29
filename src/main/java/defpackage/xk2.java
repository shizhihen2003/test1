package defpackage;

import defpackage.aw;
import defpackage.l20;
import defpackage.qo2;
import defpackage.yv;

/* loaded from: classes.dex */
public class xk2 extends qo2 {
    public l20 k;
    public w30 l;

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

    public xk2(aw awVar) {
        super(awVar);
        l20 l20Var = new l20(this);
        this.k = l20Var;
        this.l = null;
        this.h.e = l20.a.TOP;
        this.i.e = l20.a.BOTTOM;
        l20Var.e = l20.a.BASELINE;
        this.f = 1;
    }

    @Override // defpackage.qo2, defpackage.j20
    public void a(j20 j20Var) {
        float f;
        float fX;
        float fX2;
        int i;
        int i2 = a.a[this.j.ordinal()];
        if (i2 == 1) {
            p(j20Var);
        } else if (i2 == 2) {
            o(j20Var);
        } else if (i2 == 3) {
            aw awVar = this.b;
            n(j20Var, awVar.R, awVar.T, 1);
            return;
        }
        w30 w30Var = this.e;
        if (w30Var.c && !w30Var.j && this.d == aw.b.MATCH_CONSTRAINT) {
            aw awVar2 = this.b;
            int i3 = awVar2.x;
            if (i3 == 2) {
                aw awVarM = awVar2.M();
                if (awVarM != null) {
                    if (awVarM.f.e.j) {
                        this.e.d((int) ((r7.g * this.b.E) + 0.5f));
                    }
                }
            } else if (i3 == 3 && awVar2.e.e.j) {
                int iY = awVar2.y();
                if (iY == -1) {
                    aw awVar3 = this.b;
                    f = awVar3.e.e.g;
                    fX = awVar3.x();
                } else if (iY == 0) {
                    fX2 = r7.e.e.g * this.b.x();
                    i = (int) (fX2 + 0.5f);
                    this.e.d(i);
                } else if (iY != 1) {
                    i = 0;
                    this.e.d(i);
                } else {
                    aw awVar4 = this.b;
                    f = awVar4.e.e.g;
                    fX = awVar4.x();
                }
                fX2 = f / fX;
                i = (int) (fX2 + 0.5f);
                this.e.d(i);
            }
        }
        l20 l20Var = this.h;
        if (l20Var.c) {
            l20 l20Var2 = this.i;
            if (l20Var2.c) {
                if (l20Var.j && l20Var2.j && this.e.j) {
                    return;
                }
                if (!this.e.j && this.d == aw.b.MATCH_CONSTRAINT) {
                    aw awVar5 = this.b;
                    if (awVar5.w == 0 && !awVar5.m0()) {
                        l20 l20Var3 = (l20) this.h.l.get(0);
                        l20 l20Var4 = (l20) this.i.l.get(0);
                        int i4 = l20Var3.g;
                        l20 l20Var5 = this.h;
                        int i5 = i4 + l20Var5.f;
                        int i6 = l20Var4.g + this.i.f;
                        l20Var5.d(i5);
                        this.i.d(i6);
                        this.e.d(i6 - i5);
                        return;
                    }
                }
                if (!this.e.j && this.d == aw.b.MATCH_CONSTRAINT && this.a == 1 && this.h.l.size() > 0 && this.i.l.size() > 0) {
                    l20 l20Var6 = (l20) this.h.l.get(0);
                    int i7 = (((l20) this.i.l.get(0)).g + this.i.f) - (l20Var6.g + this.h.f);
                    w30 w30Var2 = this.e;
                    int i8 = w30Var2.m;
                    if (i7 < i8) {
                        w30Var2.d(i7);
                    } else {
                        w30Var2.d(i8);
                    }
                }
                if (this.e.j && this.h.l.size() > 0 && this.i.l.size() > 0) {
                    l20 l20Var7 = (l20) this.h.l.get(0);
                    l20 l20Var8 = (l20) this.i.l.get(0);
                    int i9 = l20Var7.g + this.h.f;
                    int i10 = l20Var8.g + this.i.f;
                    float fT = this.b.T();
                    if (l20Var7 == l20Var8) {
                        i9 = l20Var7.g;
                        i10 = l20Var8.g;
                        fT = 0.5f;
                    }
                    this.h.d((int) (i9 + 0.5f + (((i10 - i9) - this.e.g) * fT)));
                    this.i.d(this.h.g + this.e.g);
                }
            }
        }
    }

    @Override // defpackage.qo2
    public void d() {
        aw awVarM;
        aw awVarM2;
        aw awVar = this.b;
        if (awVar.a) {
            this.e.d(awVar.z());
        }
        if (!this.e.j) {
            this.d = this.b.V();
            if (this.b.b0()) {
                this.l = new ed(this);
            }
            aw.b bVar = this.d;
            if (bVar != aw.b.MATCH_CONSTRAINT) {
                if (bVar == aw.b.MATCH_PARENT && (awVarM2 = this.b.M()) != null && awVarM2.V() == aw.b.FIXED) {
                    int iZ = (awVarM2.z() - this.b.R.f()) - this.b.T.f();
                    b(this.h, awVarM2.f.h, this.b.R.f());
                    b(this.i, awVarM2.f.i, -this.b.T.f());
                    this.e.d(iZ);
                    return;
                }
                if (this.d == aw.b.FIXED) {
                    this.e.d(this.b.z());
                }
            }
        } else if (this.d == aw.b.MATCH_PARENT && (awVarM = this.b.M()) != null && awVarM.V() == aw.b.FIXED) {
            b(this.h, awVarM.f.h, this.b.R.f());
            b(this.i, awVarM.f.i, -this.b.T.f());
            return;
        }
        w30 w30Var = this.e;
        boolean z = w30Var.j;
        if (z) {
            aw awVar2 = this.b;
            if (awVar2.a) {
                yv[] yvVarArr = awVar2.Y;
                yv yvVar = yvVarArr[2];
                yv yvVar2 = yvVar.f;
                if (yvVar2 != null && yvVarArr[3].f != null) {
                    if (awVar2.m0()) {
                        this.h.f = this.b.Y[2].f();
                        this.i.f = -this.b.Y[3].f();
                    } else {
                        l20 l20VarH = h(this.b.Y[2]);
                        if (l20VarH != null) {
                            b(this.h, l20VarH, this.b.Y[2].f());
                        }
                        l20 l20VarH2 = h(this.b.Y[3]);
                        if (l20VarH2 != null) {
                            b(this.i, l20VarH2, -this.b.Y[3].f());
                        }
                        this.h.b = true;
                        this.i.b = true;
                    }
                    if (this.b.b0()) {
                        b(this.k, this.h, this.b.r());
                        return;
                    }
                    return;
                }
                if (yvVar2 != null) {
                    l20 l20VarH3 = h(yvVar);
                    if (l20VarH3 != null) {
                        b(this.h, l20VarH3, this.b.Y[2].f());
                        b(this.i, this.h, this.e.g);
                        if (this.b.b0()) {
                            b(this.k, this.h, this.b.r());
                            return;
                        }
                        return;
                    }
                    return;
                }
                yv yvVar3 = yvVarArr[3];
                if (yvVar3.f != null) {
                    l20 l20VarH4 = h(yvVar3);
                    if (l20VarH4 != null) {
                        b(this.i, l20VarH4, -this.b.Y[3].f());
                        b(this.h, this.i, -this.e.g);
                    }
                    if (this.b.b0()) {
                        b(this.k, this.h, this.b.r());
                        return;
                    }
                    return;
                }
                yv yvVar4 = yvVarArr[4];
                if (yvVar4.f != null) {
                    l20 l20VarH5 = h(yvVar4);
                    if (l20VarH5 != null) {
                        b(this.k, l20VarH5, 0);
                        b(this.h, this.k, -this.b.r());
                        b(this.i, this.h, this.e.g);
                        return;
                    }
                    return;
                }
                if ((awVar2 instanceof ol0) || awVar2.M() == null || this.b.q(yv.b.CENTER).f != null) {
                    return;
                }
                b(this.h, this.b.M().f.h, this.b.a0());
                b(this.i, this.h, this.e.g);
                if (this.b.b0()) {
                    b(this.k, this.h, this.b.r());
                    return;
                }
                return;
            }
        }
        if (z || this.d != aw.b.MATCH_CONSTRAINT) {
            w30Var.b(this);
        } else {
            aw awVar3 = this.b;
            int i = awVar3.x;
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
            } else if (i == 3 && !awVar3.m0()) {
                aw awVar4 = this.b;
                if (awVar4.w != 3) {
                    w30 w30Var4 = awVar4.e.e;
                    this.e.l.add(w30Var4);
                    w30Var4.k.add(this.e);
                    w30 w30Var5 = this.e;
                    w30Var5.b = true;
                    w30Var5.k.add(this.h);
                    this.e.k.add(this.i);
                }
            }
        }
        aw awVar5 = this.b;
        yv[] yvVarArr2 = awVar5.Y;
        yv yvVar5 = yvVarArr2[2];
        yv yvVar6 = yvVar5.f;
        if (yvVar6 != null && yvVarArr2[3].f != null) {
            if (awVar5.m0()) {
                this.h.f = this.b.Y[2].f();
                this.i.f = -this.b.Y[3].f();
            } else {
                l20 l20VarH6 = h(this.b.Y[2]);
                l20 l20VarH7 = h(this.b.Y[3]);
                if (l20VarH6 != null) {
                    l20VarH6.b(this);
                }
                if (l20VarH7 != null) {
                    l20VarH7.b(this);
                }
                this.j = qo2.b.CENTER;
            }
            if (this.b.b0()) {
                c(this.k, this.h, 1, this.l);
            }
        } else if (yvVar6 != null) {
            l20 l20VarH8 = h(yvVar5);
            if (l20VarH8 != null) {
                b(this.h, l20VarH8, this.b.Y[2].f());
                c(this.i, this.h, 1, this.e);
                if (this.b.b0()) {
                    c(this.k, this.h, 1, this.l);
                }
                aw.b bVar2 = this.d;
                aw.b bVar3 = aw.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3 && this.b.x() > 0.0f) {
                    gm0 gm0Var = this.b.e;
                    if (gm0Var.d == bVar3) {
                        gm0Var.e.k.add(this.e);
                        this.e.l.add(this.b.e.e);
                        this.e.a = this;
                    }
                }
            }
        } else {
            yv yvVar7 = yvVarArr2[3];
            if (yvVar7.f != null) {
                l20 l20VarH9 = h(yvVar7);
                if (l20VarH9 != null) {
                    b(this.i, l20VarH9, -this.b.Y[3].f());
                    c(this.h, this.i, -1, this.e);
                    if (this.b.b0()) {
                        c(this.k, this.h, 1, this.l);
                    }
                }
            } else {
                yv yvVar8 = yvVarArr2[4];
                if (yvVar8.f != null) {
                    l20 l20VarH10 = h(yvVar8);
                    if (l20VarH10 != null) {
                        b(this.k, l20VarH10, 0);
                        c(this.h, this.k, -1, this.l);
                        c(this.i, this.h, 1, this.e);
                    }
                } else if (!(awVar5 instanceof ol0) && awVar5.M() != null) {
                    b(this.h, this.b.M().f.h, this.b.a0());
                    c(this.i, this.h, 1, this.e);
                    if (this.b.b0()) {
                        c(this.k, this.h, 1, this.l);
                    }
                    aw.b bVar4 = this.d;
                    aw.b bVar5 = aw.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5 && this.b.x() > 0.0f) {
                        gm0 gm0Var2 = this.b.e;
                        if (gm0Var2.d == bVar5) {
                            gm0Var2.e.k.add(this.e);
                            this.e.l.add(this.b.e.e);
                            this.e.a = this;
                        }
                    }
                }
            }
        }
        if (this.e.l.size() == 0) {
            this.e.c = true;
        }
    }

    @Override // defpackage.qo2
    public void e() {
        l20 l20Var = this.h;
        if (l20Var.j) {
            this.b.r1(l20Var.g);
        }
    }

    @Override // defpackage.qo2
    public void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.k.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.qo2
    public boolean m() {
        return this.d != aw.b.MATCH_CONSTRAINT || this.b.x == 0;
    }

    public void q() {
        this.g = false;
        this.h.c();
        this.h.j = false;
        this.i.c();
        this.i.j = false;
        this.k.c();
        this.k.j = false;
        this.e.j = false;
    }

    public String toString() {
        return "VerticalRun " + this.b.v();
    }
}
