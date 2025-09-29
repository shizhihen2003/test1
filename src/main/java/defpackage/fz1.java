package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public class fz1 {
    public static int h;
    public qo2 c;
    public qo2 d;
    public int f;
    public int g;
    public int a = 0;
    public boolean b = false;
    public ArrayList e = new ArrayList();

    public fz1(qo2 qo2Var, int i) {
        this.c = null;
        this.d = null;
        int i2 = h;
        this.f = i2;
        h = i2 + 1;
        this.c = qo2Var;
        this.d = qo2Var;
        this.g = i;
    }

    public void a(qo2 qo2Var) {
        this.e.add(qo2Var);
        this.d = qo2Var;
    }

    public long b(bw bwVar, int i) {
        long j;
        int i2;
        qo2 qo2Var = this.c;
        if (qo2Var instanceof sq) {
            if (((sq) qo2Var).f != i) {
                return 0L;
            }
        } else if (i == 0) {
            if (!(qo2Var instanceof gm0)) {
                return 0L;
            }
        } else if (!(qo2Var instanceof xk2)) {
            return 0L;
        }
        l20 l20Var = (i == 0 ? bwVar.e : bwVar.f).h;
        l20 l20Var2 = (i == 0 ? bwVar.e : bwVar.f).i;
        boolean zContains = qo2Var.h.l.contains(l20Var);
        boolean zContains2 = this.c.i.l.contains(l20Var2);
        long j2 = this.c.j();
        if (zContains && zContains2) {
            long jD = d(this.c.h, 0L);
            long jC = c(this.c.i, 0L);
            long j3 = jD - j2;
            qo2 qo2Var2 = this.c;
            int i3 = qo2Var2.i.f;
            if (j3 >= (-i3)) {
                j3 += i3;
            }
            int i4 = qo2Var2.h.f;
            long j4 = ((-jC) - j2) - i4;
            if (j4 >= i4) {
                j4 -= i4;
            }
            float fS = qo2Var2.b.s(i);
            float f = fS > 0.0f ? (long) ((j4 / fS) + (j3 / (1.0f - fS))) : 0L;
            long j5 = ((long) ((f * fS) + 0.5f)) + j2 + ((long) ((f * (1.0f - fS)) + 0.5f));
            j = r12.h.f + j5;
            i2 = this.c.i.f;
        } else {
            if (zContains) {
                return Math.max(d(this.c.h, r12.f), this.c.h.f + j2);
            }
            if (zContains2) {
                return Math.max(-c(this.c.i, r12.f), (-this.c.i.f) + j2);
            }
            j = r12.h.f + this.c.j();
            i2 = this.c.i.f;
        }
        return j - i2;
    }

    public final long c(l20 l20Var, long j) {
        qo2 qo2Var = l20Var.d;
        if (qo2Var instanceof pl0) {
            return j;
        }
        int size = l20Var.k.size();
        long jMin = j;
        for (int i = 0; i < size; i++) {
            j20 j20Var = (j20) l20Var.k.get(i);
            if (j20Var instanceof l20) {
                l20 l20Var2 = (l20) j20Var;
                if (l20Var2.d != qo2Var) {
                    jMin = Math.min(jMin, c(l20Var2, l20Var2.f + j));
                }
            }
        }
        if (l20Var != qo2Var.i) {
            return jMin;
        }
        long j2 = j - qo2Var.j();
        return Math.min(Math.min(jMin, c(qo2Var.h, j2)), j2 - qo2Var.h.f);
    }

    public final long d(l20 l20Var, long j) {
        qo2 qo2Var = l20Var.d;
        if (qo2Var instanceof pl0) {
            return j;
        }
        int size = l20Var.k.size();
        long jMax = j;
        for (int i = 0; i < size; i++) {
            j20 j20Var = (j20) l20Var.k.get(i);
            if (j20Var instanceof l20) {
                l20 l20Var2 = (l20) j20Var;
                if (l20Var2.d != qo2Var) {
                    jMax = Math.max(jMax, d(l20Var2, l20Var2.f + j));
                }
            }
        }
        if (l20Var != qo2Var.h) {
            return jMax;
        }
        long j2 = j + qo2Var.j();
        return Math.max(Math.max(jMax, d(qo2Var.i, j2)), j2 - qo2Var.i.f);
    }
}
