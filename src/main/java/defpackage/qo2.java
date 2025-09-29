package defpackage;

import defpackage.aw;
import defpackage.yv;

/* loaded from: classes.dex */
public abstract class qo2 implements j20 {
    public int a;
    public aw b;
    public fz1 c;
    public aw.b d;
    public w30 e = new w30(this);
    public int f = 0;
    public boolean g = false;
    public l20 h = new l20(this);
    public l20 i = new l20(this);
    public b j = b.NONE;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[yv.b.values().length];
            a = iArr;
            try {
                iArr[yv.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[yv.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[yv.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[yv.b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[yv.b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public qo2(aw awVar) {
        this.b = awVar;
    }

    @Override // defpackage.j20
    public abstract void a(j20 j20Var);

    public final void b(l20 l20Var, l20 l20Var2, int i) {
        l20Var.l.add(l20Var2);
        l20Var.f = i;
        l20Var2.k.add(l20Var);
    }

    public final void c(l20 l20Var, l20 l20Var2, int i, w30 w30Var) {
        l20Var.l.add(l20Var2);
        l20Var.l.add(this.e);
        l20Var.h = i;
        l20Var.i = w30Var;
        l20Var2.k.add(l20Var);
        w30Var.k.add(l20Var);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i, int i2) {
        int iMax;
        if (i2 == 0) {
            aw awVar = this.b;
            int i3 = awVar.A;
            iMax = Math.max(awVar.z, i);
            if (i3 > 0) {
                iMax = Math.min(i3, i);
            }
            if (iMax == i) {
                return i;
            }
        } else {
            aw awVar2 = this.b;
            int i4 = awVar2.D;
            iMax = Math.max(awVar2.C, i);
            if (i4 > 0) {
                iMax = Math.min(i4, i);
            }
            if (iMax == i) {
                return i;
            }
        }
        return iMax;
    }

    public final l20 h(yv yvVar) {
        yv yvVar2 = yvVar.f;
        if (yvVar2 == null) {
            return null;
        }
        aw awVar = yvVar2.d;
        int i = a.a[yvVar2.e.ordinal()];
        if (i == 1) {
            return awVar.e.h;
        }
        if (i == 2) {
            return awVar.e.i;
        }
        if (i == 3) {
            return awVar.f.h;
        }
        if (i == 4) {
            return awVar.f.k;
        }
        if (i != 5) {
            return null;
        }
        return awVar.f.i;
    }

    public final l20 i(yv yvVar, int i) {
        yv yvVar2 = yvVar.f;
        if (yvVar2 == null) {
            return null;
        }
        aw awVar = yvVar2.d;
        qo2 qo2Var = i == 0 ? awVar.e : awVar.f;
        int i2 = a.a[yvVar2.e.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 5) {
                        return null;
                    }
                }
            }
            return qo2Var.i;
        }
        return qo2Var.h;
    }

    public long j() {
        if (this.e.j) {
            return r0.g;
        }
        return 0L;
    }

    public boolean k() {
        return this.g;
    }

    public final void l(int i, int i2) {
        int i3 = this.a;
        if (i3 == 0) {
            this.e.d(g(i2, i));
            return;
        }
        if (i3 == 1) {
            this.e.d(Math.min(g(this.e.m, i), i2));
            return;
        }
        if (i3 == 2) {
            aw awVarM = this.b.M();
            if (awVarM != null) {
                if ((i == 0 ? awVarM.e : awVarM.f).e.j) {
                    aw awVar = this.b;
                    this.e.d(g((int) ((r9.g * (i == 0 ? awVar.B : awVar.E)) + 0.5f), i));
                    return;
                }
                return;
            }
            return;
        }
        if (i3 != 3) {
            return;
        }
        aw awVar2 = this.b;
        qo2 qo2Var = awVar2.e;
        aw.b bVar = qo2Var.d;
        aw.b bVar2 = aw.b.MATCH_CONSTRAINT;
        if (bVar == bVar2 && qo2Var.a == 3) {
            xk2 xk2Var = awVar2.f;
            if (xk2Var.d == bVar2 && xk2Var.a == 3) {
                return;
            }
        }
        if (i == 0) {
            qo2Var = awVar2.f;
        }
        if (qo2Var.e.j) {
            float fX = awVar2.x();
            this.e.d(i == 1 ? (int) ((qo2Var.e.g / fX) + 0.5f) : (int) ((fX * qo2Var.e.g) + 0.5f));
        }
    }

    public abstract boolean m();

    public void n(j20 j20Var, yv yvVar, yv yvVar2, int i) {
        l20 l20VarH = h(yvVar);
        l20 l20VarH2 = h(yvVar2);
        if (l20VarH.j && l20VarH2.j) {
            int iF = l20VarH.g + yvVar.f();
            int iF2 = l20VarH2.g - yvVar2.f();
            int i2 = iF2 - iF;
            if (!this.e.j && this.d == aw.b.MATCH_CONSTRAINT) {
                l(i, i2);
            }
            w30 w30Var = this.e;
            if (w30Var.j) {
                if (w30Var.g == i2) {
                    this.h.d(iF);
                    this.i.d(iF2);
                    return;
                }
                aw awVar = this.b;
                float fA = i == 0 ? awVar.A() : awVar.T();
                if (l20VarH == l20VarH2) {
                    iF = l20VarH.g;
                    iF2 = l20VarH2.g;
                    fA = 0.5f;
                }
                this.h.d((int) (iF + 0.5f + (((iF2 - iF) - this.e.g) * fA)));
                this.i.d(this.h.g + this.e.g);
            }
        }
    }

    public void o(j20 j20Var) {
    }

    public void p(j20 j20Var) {
    }
}
