package defpackage;

import defpackage.m52;
import defpackage.z11;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class v8 implements z11.a {
    public a e;
    public m52 a = null;
    public float b = 0.0f;
    public boolean c = false;
    public ArrayList d = new ArrayList();
    public boolean f = false;

    public interface a {
        float a(m52 m52Var);

        boolean b(m52 m52Var);

        int c();

        void clear();

        m52 d(int i);

        void e(m52 m52Var, float f, boolean z);

        void f();

        float g(int i);

        float h(m52 m52Var, boolean z);

        float i(v8 v8Var, boolean z);

        void j(float f);

        void k(m52 m52Var, float f);
    }

    public v8() {
    }

    public void A(z11 z11Var, m52 m52Var, boolean z) {
        if (m52Var == null || !m52Var.g) {
            return;
        }
        this.b += m52Var.f * this.e.a(m52Var);
        this.e.h(m52Var, z);
        if (z) {
            m52Var.d(this);
        }
        if (z11.t && this.e.c() == 0) {
            this.f = true;
            z11Var.a = true;
        }
    }

    public void B(z11 z11Var, v8 v8Var, boolean z) {
        this.b += v8Var.b * this.e.i(v8Var, z);
        if (z) {
            v8Var.a.d(this);
        }
        if (z11.t && this.a != null && this.e.c() == 0) {
            this.f = true;
            z11Var.a = true;
        }
    }

    public void C(z11 z11Var, m52 m52Var, boolean z) {
        if (m52Var == null || !m52Var.r) {
            return;
        }
        float fA = this.e.a(m52Var);
        this.b += m52Var.t * fA;
        this.e.h(m52Var, z);
        if (z) {
            m52Var.d(this);
        }
        this.e.e(z11Var.n.d[m52Var.s], fA, z);
        if (z11.t && this.e.c() == 0) {
            this.f = true;
            z11Var.a = true;
        }
    }

    public void D(z11 z11Var) {
        if (z11Var.g.length == 0) {
            return;
        }
        boolean z = false;
        while (!z) {
            int iC = this.e.c();
            for (int i = 0; i < iC; i++) {
                m52 m52VarD = this.e.d(i);
                if (m52VarD.d != -1 || m52VarD.g || m52VarD.r) {
                    this.d.add(m52VarD);
                }
            }
            int size = this.d.size();
            if (size > 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    m52 m52Var = (m52) this.d.get(i2);
                    if (m52Var.g) {
                        A(z11Var, m52Var, true);
                    } else if (m52Var.r) {
                        C(z11Var, m52Var, true);
                    } else {
                        B(z11Var, z11Var.g[m52Var.d], true);
                    }
                }
                this.d.clear();
            } else {
                z = true;
            }
        }
        if (z11.t && this.a != null && this.e.c() == 0) {
            this.f = true;
            z11Var.a = true;
        }
    }

    @Override // z11.a
    public m52 a(z11 z11Var, boolean[] zArr) {
        return w(zArr, null);
    }

    @Override // z11.a
    public void b(z11.a aVar) {
        if (aVar instanceof v8) {
            v8 v8Var = (v8) aVar;
            this.a = null;
            this.e.clear();
            for (int i = 0; i < v8Var.e.c(); i++) {
                this.e.e(v8Var.e.d(i), v8Var.e.g(i), true);
            }
        }
    }

    @Override // z11.a
    public void c(m52 m52Var) {
        int i = m52Var.e;
        float f = 1.0f;
        if (i != 1) {
            if (i == 2) {
                f = 1000.0f;
            } else if (i == 3) {
                f = 1000000.0f;
            } else if (i == 4) {
                f = 1.0E9f;
            } else if (i == 5) {
                f = 1.0E12f;
            }
        }
        this.e.k(m52Var, f);
    }

    @Override // z11.a
    public void clear() {
        this.e.clear();
        this.a = null;
        this.b = 0.0f;
    }

    public v8 d(z11 z11Var, int i) {
        this.e.k(z11Var.o(i, "ep"), 1.0f);
        this.e.k(z11Var.o(i, "em"), -1.0f);
        return this;
    }

    public v8 e(m52 m52Var, int i) {
        this.e.k(m52Var, i);
        return this;
    }

    public boolean f(z11 z11Var) {
        boolean z;
        m52 m52VarG = g(z11Var);
        if (m52VarG == null) {
            z = true;
        } else {
            x(m52VarG);
            z = false;
        }
        if (this.e.c() == 0) {
            this.f = true;
        }
        return z;
    }

    public m52 g(z11 z11Var) {
        int iC = this.e.c();
        m52 m52Var = null;
        float f = 0.0f;
        float f2 = 0.0f;
        boolean z = false;
        boolean z2 = false;
        m52 m52Var2 = null;
        for (int i = 0; i < iC; i++) {
            float fG = this.e.g(i);
            m52 m52VarD = this.e.d(i);
            if (m52VarD.m == m52.a.UNRESTRICTED) {
                if (m52Var == null || f > fG) {
                    boolean zU = u(m52VarD, z11Var);
                    z = zU;
                    f = fG;
                    m52Var = m52VarD;
                } else if (!z && u(m52VarD, z11Var)) {
                    f = fG;
                    m52Var = m52VarD;
                    z = true;
                }
            } else if (m52Var == null && fG < 0.0f) {
                if (m52Var2 == null || f2 > fG) {
                    boolean zU2 = u(m52VarD, z11Var);
                    z2 = zU2;
                    f2 = fG;
                    m52Var2 = m52VarD;
                } else if (!z2 && u(m52VarD, z11Var)) {
                    f2 = fG;
                    m52Var2 = m52VarD;
                    z2 = true;
                }
            }
        }
        return m52Var != null ? m52Var : m52Var2;
    }

    @Override // z11.a
    public m52 getKey() {
        return this.a;
    }

    public v8 h(m52 m52Var, m52 m52Var2, int i, float f, m52 m52Var3, m52 m52Var4, int i2) {
        if (m52Var2 == m52Var3) {
            this.e.k(m52Var, 1.0f);
            this.e.k(m52Var4, 1.0f);
            this.e.k(m52Var2, -2.0f);
            return this;
        }
        if (f == 0.5f) {
            this.e.k(m52Var, 1.0f);
            this.e.k(m52Var2, -1.0f);
            this.e.k(m52Var3, -1.0f);
            this.e.k(m52Var4, 1.0f);
            if (i > 0 || i2 > 0) {
                this.b = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            this.e.k(m52Var, -1.0f);
            this.e.k(m52Var2, 1.0f);
            this.b = i;
        } else if (f >= 1.0f) {
            this.e.k(m52Var4, -1.0f);
            this.e.k(m52Var3, 1.0f);
            this.b = -i2;
        } else {
            float f2 = 1.0f - f;
            this.e.k(m52Var, f2 * 1.0f);
            this.e.k(m52Var2, f2 * (-1.0f));
            this.e.k(m52Var3, (-1.0f) * f);
            this.e.k(m52Var4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                this.b = ((-i) * f2) + (i2 * f);
            }
        }
        return this;
    }

    public v8 i(m52 m52Var, int i) {
        this.a = m52Var;
        float f = i;
        m52Var.f = f;
        this.b = f;
        this.f = true;
        return this;
    }

    @Override // z11.a
    public boolean isEmpty() {
        return this.a == null && this.b == 0.0f && this.e.c() == 0;
    }

    public v8 j(m52 m52Var, m52 m52Var2, float f) {
        this.e.k(m52Var, -1.0f);
        this.e.k(m52Var2, f);
        return this;
    }

    public v8 k(m52 m52Var, m52 m52Var2, m52 m52Var3, m52 m52Var4, float f) {
        this.e.k(m52Var, -1.0f);
        this.e.k(m52Var2, 1.0f);
        this.e.k(m52Var3, f);
        this.e.k(m52Var4, -f);
        return this;
    }

    public v8 l(float f, float f2, float f3, m52 m52Var, m52 m52Var2, m52 m52Var3, m52 m52Var4) {
        this.b = 0.0f;
        if (f2 == 0.0f || f == f3) {
            this.e.k(m52Var, 1.0f);
            this.e.k(m52Var2, -1.0f);
            this.e.k(m52Var4, 1.0f);
            this.e.k(m52Var3, -1.0f);
        } else if (f == 0.0f) {
            this.e.k(m52Var, 1.0f);
            this.e.k(m52Var2, -1.0f);
        } else if (f3 == 0.0f) {
            this.e.k(m52Var3, 1.0f);
            this.e.k(m52Var4, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.e.k(m52Var, 1.0f);
            this.e.k(m52Var2, -1.0f);
            this.e.k(m52Var4, f4);
            this.e.k(m52Var3, -f4);
        }
        return this;
    }

    public v8 m(m52 m52Var, int i) {
        if (i < 0) {
            this.b = i * (-1);
            this.e.k(m52Var, 1.0f);
        } else {
            this.b = i;
            this.e.k(m52Var, -1.0f);
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.v8 n(defpackage.m52 r4, defpackage.m52 r5, int r6) {
        /*
            r3 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r6 == 0) goto L1e
            if (r6 >= 0) goto Lc
            int r6 = r6 * (-1)
            r2 = 1
            goto Ld
        Lc:
            r2 = 0
        Ld:
            float r6 = (float) r6
            r3.b = r6
            if (r2 != 0) goto L13
            goto L1e
        L13:
            v8$a r6 = r3.e
            r6.k(r4, r0)
            v8$a r4 = r3.e
            r4.k(r5, r1)
            goto L28
        L1e:
            v8$a r6 = r3.e
            r6.k(r4, r1)
            v8$a r4 = r3.e
            r4.k(r5, r0)
        L28:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v8.n(m52, m52, int):v8");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.v8 o(defpackage.m52 r4, defpackage.m52 r5, defpackage.m52 r6, int r7) {
        /*
            r3 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r7 == 0) goto L23
            if (r7 >= 0) goto Lc
            int r7 = r7 * (-1)
            r2 = 1
            goto Ld
        Lc:
            r2 = 0
        Ld:
            float r7 = (float) r7
            r3.b = r7
            if (r2 != 0) goto L13
            goto L23
        L13:
            v8$a r7 = r3.e
            r7.k(r4, r0)
            v8$a r4 = r3.e
            r4.k(r5, r1)
            v8$a r4 = r3.e
            r4.k(r6, r1)
            goto L32
        L23:
            v8$a r7 = r3.e
            r7.k(r4, r1)
            v8$a r4 = r3.e
            r4.k(r5, r0)
            v8$a r4 = r3.e
            r4.k(r6, r0)
        L32:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v8.o(m52, m52, m52, int):v8");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.v8 p(defpackage.m52 r4, defpackage.m52 r5, defpackage.m52 r6, int r7) {
        /*
            r3 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r7 == 0) goto L23
            if (r7 >= 0) goto Lc
            int r7 = r7 * (-1)
            r2 = 1
            goto Ld
        Lc:
            r2 = 0
        Ld:
            float r7 = (float) r7
            r3.b = r7
            if (r2 != 0) goto L13
            goto L23
        L13:
            v8$a r7 = r3.e
            r7.k(r4, r0)
            v8$a r4 = r3.e
            r4.k(r5, r1)
            v8$a r4 = r3.e
            r4.k(r6, r0)
            goto L32
        L23:
            v8$a r7 = r3.e
            r7.k(r4, r1)
            v8$a r4 = r3.e
            r4.k(r5, r0)
            v8$a r4 = r3.e
            r4.k(r6, r1)
        L32:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v8.p(m52, m52, m52, int):v8");
    }

    public v8 q(m52 m52Var, m52 m52Var2, m52 m52Var3, m52 m52Var4, float f) {
        this.e.k(m52Var3, 0.5f);
        this.e.k(m52Var4, 0.5f);
        this.e.k(m52Var, -0.5f);
        this.e.k(m52Var2, -0.5f);
        this.b = -f;
        return this;
    }

    public void r() {
        float f = this.b;
        if (f < 0.0f) {
            this.b = f * (-1.0f);
            this.e.f();
        }
    }

    public boolean s() {
        m52 m52Var = this.a;
        return m52Var != null && (m52Var.m == m52.a.UNRESTRICTED || this.b >= 0.0f);
    }

    public boolean t(m52 m52Var) {
        return this.e.b(m52Var);
    }

    public String toString() {
        return z();
    }

    public final boolean u(m52 m52Var, z11 z11Var) {
        return m52Var.q <= 1;
    }

    public m52 v(m52 m52Var) {
        return w(null, m52Var);
    }

    public final m52 w(boolean[] zArr, m52 m52Var) {
        m52.a aVar;
        int iC = this.e.c();
        m52 m52Var2 = null;
        float f = 0.0f;
        for (int i = 0; i < iC; i++) {
            float fG = this.e.g(i);
            if (fG < 0.0f) {
                m52 m52VarD = this.e.d(i);
                if ((zArr == null || !zArr[m52VarD.c]) && m52VarD != m52Var && (((aVar = m52VarD.m) == m52.a.SLACK || aVar == m52.a.ERROR) && fG < f)) {
                    f = fG;
                    m52Var2 = m52VarD;
                }
            }
        }
        return m52Var2;
    }

    public void x(m52 m52Var) {
        m52 m52Var2 = this.a;
        if (m52Var2 != null) {
            this.e.k(m52Var2, -1.0f);
            this.a.d = -1;
            this.a = null;
        }
        float fH = this.e.h(m52Var, true) * (-1.0f);
        this.a = m52Var;
        if (fH == 1.0f) {
            return;
        }
        this.b /= fH;
        this.e.j(fH);
    }

    public void y() {
        this.a = null;
        this.e.clear();
        this.b = 0.0f;
        this.f = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String z() {
        /*
            Method dump skipped, instructions count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v8.z():java.lang.String");
    }

    public v8(gh ghVar) {
        this.e = new o8(this, ghVar);
    }
}
