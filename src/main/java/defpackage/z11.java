package defpackage;

import defpackage.m52;
import defpackage.yv;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public class z11 {
    public static boolean r = false;
    public static boolean s = true;
    public static boolean t = true;
    public static boolean u = true;
    public static boolean v = false;
    public static int w = 1000;
    public static long x;
    public static long y;
    public a d;
    public v8[] g;
    public final gh n;
    public a q;
    public boolean a = false;
    public int b = 0;
    public HashMap c = null;
    public int e = 32;
    public int f = 32;
    public boolean h = false;
    public boolean i = false;
    public boolean[] j = new boolean[32];
    public int k = 1;
    public int l = 0;
    public int m = 32;
    public m52[] o = new m52[w];
    public int p = 0;

    public interface a {
        m52 a(z11 z11Var, boolean[] zArr);

        void b(a aVar);

        void c(m52 m52Var);

        void clear();

        m52 getKey();

        boolean isEmpty();
    }

    public class b extends v8 {
        public b(gh ghVar) {
            this.e = new n52(this, ghVar);
        }
    }

    public z11() {
        this.g = null;
        this.g = new v8[32];
        D();
        gh ghVar = new gh();
        this.n = ghVar;
        this.d = new qo1(ghVar);
        if (v) {
            this.q = new b(ghVar);
        } else {
            this.q = new v8(ghVar);
        }
    }

    public static v8 s(z11 z11Var, m52 m52Var, m52 m52Var2, float f) {
        return z11Var.r().j(m52Var, m52Var2, f);
    }

    public static lb1 x() {
        return null;
    }

    public void A() {
        if (this.d.isEmpty()) {
            n();
            return;
        }
        if (!this.h && !this.i) {
            B(this.d);
            return;
        }
        for (int i = 0; i < this.l; i++) {
            if (!this.g[i].f) {
                B(this.d);
                return;
            }
        }
        n();
    }

    public void B(a aVar) {
        u(aVar);
        C(aVar, false);
        n();
    }

    public final int C(a aVar, boolean z) {
        for (int i = 0; i < this.k; i++) {
            this.j[i] = false;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            i2++;
            if (i2 >= this.k * 2) {
                return i2;
            }
            if (aVar.getKey() != null) {
                this.j[aVar.getKey().c] = true;
            }
            m52 m52VarA = aVar.a(this, this.j);
            if (m52VarA != null) {
                boolean[] zArr = this.j;
                int i3 = m52VarA.c;
                if (zArr[i3]) {
                    return i2;
                }
                zArr[i3] = true;
            }
            if (m52VarA != null) {
                float f = Float.MAX_VALUE;
                int i4 = -1;
                for (int i5 = 0; i5 < this.l; i5++) {
                    v8 v8Var = this.g[i5];
                    if (v8Var.a.m != m52.a.UNRESTRICTED && !v8Var.f && v8Var.t(m52VarA)) {
                        float fA = v8Var.e.a(m52VarA);
                        if (fA < 0.0f) {
                            float f2 = (-v8Var.b) / fA;
                            if (f2 < f) {
                                i4 = i5;
                                f = f2;
                            }
                        }
                    }
                }
                if (i4 > -1) {
                    v8 v8Var2 = this.g[i4];
                    v8Var2.a.d = -1;
                    v8Var2.x(m52VarA);
                    m52 m52Var = v8Var2.a;
                    m52Var.d = i4;
                    m52Var.h(this, v8Var2);
                }
            } else {
                z2 = true;
            }
        }
        return i2;
    }

    public final void D() {
        int i = 0;
        if (v) {
            while (i < this.l) {
                v8 v8Var = this.g[i];
                if (v8Var != null) {
                    this.n.a.release(v8Var);
                }
                this.g[i] = null;
                i++;
            }
            return;
        }
        while (i < this.l) {
            v8 v8Var2 = this.g[i];
            if (v8Var2 != null) {
                this.n.b.release(v8Var2);
            }
            this.g[i] = null;
            i++;
        }
    }

    public void E() {
        gh ghVar;
        int i = 0;
        while (true) {
            ghVar = this.n;
            m52[] m52VarArr = ghVar.d;
            if (i >= m52VarArr.length) {
                break;
            }
            m52 m52Var = m52VarArr[i];
            if (m52Var != null) {
                m52Var.e();
            }
            i++;
        }
        ghVar.c.a(this.o, this.p);
        this.p = 0;
        Arrays.fill(this.n.d, (Object) null);
        HashMap map = this.c;
        if (map != null) {
            map.clear();
        }
        this.b = 0;
        this.d.clear();
        this.k = 1;
        for (int i2 = 0; i2 < this.l; i2++) {
            v8 v8Var = this.g[i2];
            if (v8Var != null) {
                v8Var.c = false;
            }
        }
        D();
        this.l = 0;
        if (v) {
            this.q = new b(this.n);
        } else {
            this.q = new v8(this.n);
        }
    }

    public final m52 a(m52.a aVar, String str) {
        m52 m52Var = (m52) this.n.c.acquire();
        if (m52Var == null) {
            m52Var = new m52(aVar, str);
            m52Var.g(aVar, str);
        } else {
            m52Var.e();
            m52Var.g(aVar, str);
        }
        int i = this.p;
        int i2 = w;
        if (i >= i2) {
            int i3 = i2 * 2;
            w = i3;
            this.o = (m52[]) Arrays.copyOf(this.o, i3);
        }
        m52[] m52VarArr = this.o;
        int i4 = this.p;
        this.p = i4 + 1;
        m52VarArr[i4] = m52Var;
        return m52Var;
    }

    public void b(aw awVar, aw awVar2, float f, int i) {
        yv.b bVar = yv.b.LEFT;
        m52 m52VarQ = q(awVar.q(bVar));
        yv.b bVar2 = yv.b.TOP;
        m52 m52VarQ2 = q(awVar.q(bVar2));
        yv.b bVar3 = yv.b.RIGHT;
        m52 m52VarQ3 = q(awVar.q(bVar3));
        yv.b bVar4 = yv.b.BOTTOM;
        m52 m52VarQ4 = q(awVar.q(bVar4));
        m52 m52VarQ5 = q(awVar2.q(bVar));
        m52 m52VarQ6 = q(awVar2.q(bVar2));
        m52 m52VarQ7 = q(awVar2.q(bVar3));
        m52 m52VarQ8 = q(awVar2.q(bVar4));
        v8 v8VarR = r();
        double d = f;
        double d2 = i;
        v8VarR.q(m52VarQ2, m52VarQ4, m52VarQ6, m52VarQ8, (float) (Math.sin(d) * d2));
        d(v8VarR);
        v8 v8VarR2 = r();
        v8VarR2.q(m52VarQ, m52VarQ3, m52VarQ5, m52VarQ7, (float) (Math.cos(d) * d2));
        d(v8VarR2);
    }

    public void c(m52 m52Var, m52 m52Var2, int i, float f, m52 m52Var3, m52 m52Var4, int i2, int i3) {
        v8 v8VarR = r();
        v8VarR.h(m52Var, m52Var2, i, f, m52Var3, m52Var4, i2);
        if (i3 != 8) {
            v8VarR.d(this, i3);
        }
        d(v8VarR);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(defpackage.v8 r5) {
        /*
            r4 = this;
            if (r5 != 0) goto L3
            return
        L3:
            int r0 = r4.l
            r1 = 1
            int r0 = r0 + r1
            int r2 = r4.m
            if (r0 >= r2) goto L12
            int r0 = r4.k
            int r0 = r0 + r1
            int r2 = r4.f
            if (r0 < r2) goto L15
        L12:
            r4.z()
        L15:
            boolean r0 = r5.f
            if (r0 != 0) goto L84
            r5.D(r4)
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L23
            return
        L23:
            r5.r()
            boolean r0 = r5.f(r4)
            if (r0 == 0) goto L7a
            m52 r0 = r4.p()
            r5.a = r0
            int r2 = r4.l
            r4.l(r5)
            int r3 = r4.l
            int r2 = r2 + r1
            if (r3 != r2) goto L7a
            z11$a r2 = r4.q
            r2.b(r5)
            z11$a r2 = r4.q
            r4.C(r2, r1)
            int r2 = r0.d
            r3 = -1
            if (r2 != r3) goto L7b
            m52 r2 = r5.a
            if (r2 != r0) goto L58
            m52 r0 = r5.v(r0)
            if (r0 == 0) goto L58
            r5.x(r0)
        L58:
            boolean r0 = r5.f
            if (r0 != 0) goto L61
            m52 r0 = r5.a
            r0.h(r4, r5)
        L61:
            boolean r0 = defpackage.z11.v
            if (r0 == 0) goto L6d
            gh r0 = r4.n
            zm1 r0 = r0.a
            r0.release(r5)
            goto L74
        L6d:
            gh r0 = r4.n
            zm1 r0 = r0.b
            r0.release(r5)
        L74:
            int r0 = r4.l
            int r0 = r0 - r1
            r4.l = r0
            goto L7b
        L7a:
            r1 = 0
        L7b:
            boolean r0 = r5.s()
            if (r0 != 0) goto L82
            return
        L82:
            if (r1 != 0) goto L87
        L84:
            r4.l(r5)
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z11.d(v8):void");
    }

    public v8 e(m52 m52Var, m52 m52Var2, int i, int i2) {
        if (s && i2 == 8 && m52Var2.g && m52Var.d == -1) {
            m52Var.f(this, m52Var2.f + i);
            return null;
        }
        v8 v8VarR = r();
        v8VarR.n(m52Var, m52Var2, i);
        if (i2 != 8) {
            v8VarR.d(this, i2);
        }
        d(v8VarR);
        return v8VarR;
    }

    public void f(m52 m52Var, int i) {
        if (s && m52Var.d == -1) {
            float f = i;
            m52Var.f(this, f);
            for (int i2 = 0; i2 < this.b + 1; i2++) {
                m52 m52Var2 = this.n.d[i2];
                if (m52Var2 != null && m52Var2.r && m52Var2.s == m52Var.c) {
                    m52Var2.f(this, m52Var2.t + f);
                }
            }
            return;
        }
        int i3 = m52Var.d;
        if (i3 == -1) {
            v8 v8VarR = r();
            v8VarR.i(m52Var, i);
            d(v8VarR);
            return;
        }
        v8 v8Var = this.g[i3];
        if (v8Var.f) {
            v8Var.b = i;
            return;
        }
        if (v8Var.e.c() == 0) {
            v8Var.f = true;
            v8Var.b = i;
        } else {
            v8 v8VarR2 = r();
            v8VarR2.m(m52Var, i);
            d(v8VarR2);
        }
    }

    public void g(m52 m52Var, m52 m52Var2, int i, boolean z) {
        v8 v8VarR = r();
        m52 m52VarT = t();
        m52VarT.e = 0;
        v8VarR.o(m52Var, m52Var2, m52VarT, i);
        d(v8VarR);
    }

    public void h(m52 m52Var, m52 m52Var2, int i, int i2) {
        v8 v8VarR = r();
        m52 m52VarT = t();
        m52VarT.e = 0;
        v8VarR.o(m52Var, m52Var2, m52VarT, i);
        if (i2 != 8) {
            m(v8VarR, (int) (v8VarR.e.a(m52VarT) * (-1.0f)), i2);
        }
        d(v8VarR);
    }

    public void i(m52 m52Var, m52 m52Var2, int i, boolean z) {
        v8 v8VarR = r();
        m52 m52VarT = t();
        m52VarT.e = 0;
        v8VarR.p(m52Var, m52Var2, m52VarT, i);
        d(v8VarR);
    }

    public void j(m52 m52Var, m52 m52Var2, int i, int i2) {
        v8 v8VarR = r();
        m52 m52VarT = t();
        m52VarT.e = 0;
        v8VarR.p(m52Var, m52Var2, m52VarT, i);
        if (i2 != 8) {
            m(v8VarR, (int) (v8VarR.e.a(m52VarT) * (-1.0f)), i2);
        }
        d(v8VarR);
    }

    public void k(m52 m52Var, m52 m52Var2, m52 m52Var3, m52 m52Var4, float f, int i) {
        v8 v8VarR = r();
        v8VarR.k(m52Var, m52Var2, m52Var3, m52Var4, f);
        if (i != 8) {
            v8VarR.d(this, i);
        }
        d(v8VarR);
    }

    public final void l(v8 v8Var) {
        int i;
        if (t && v8Var.f) {
            v8Var.a.f(this, v8Var.b);
        } else {
            v8[] v8VarArr = this.g;
            int i2 = this.l;
            v8VarArr[i2] = v8Var;
            m52 m52Var = v8Var.a;
            m52Var.d = i2;
            this.l = i2 + 1;
            m52Var.h(this, v8Var);
        }
        if (t && this.a) {
            int i3 = 0;
            while (i3 < this.l) {
                if (this.g[i3] == null) {
                    System.out.println("WTF");
                }
                v8 v8Var2 = this.g[i3];
                if (v8Var2 != null && v8Var2.f) {
                    v8Var2.a.f(this, v8Var2.b);
                    if (v) {
                        this.n.a.release(v8Var2);
                    } else {
                        this.n.b.release(v8Var2);
                    }
                    this.g[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.l;
                        if (i4 >= i) {
                            break;
                        }
                        v8[] v8VarArr2 = this.g;
                        int i6 = i4 - 1;
                        v8 v8Var3 = v8VarArr2[i4];
                        v8VarArr2[i6] = v8Var3;
                        m52 m52Var2 = v8Var3.a;
                        if (m52Var2.d == i4) {
                            m52Var2.d = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.g[i5] = null;
                    }
                    this.l = i - 1;
                    i3--;
                }
                i3++;
            }
            this.a = false;
        }
    }

    public void m(v8 v8Var, int i, int i2) {
        v8Var.e(o(i2, null), i);
    }

    public final void n() {
        for (int i = 0; i < this.l; i++) {
            v8 v8Var = this.g[i];
            v8Var.a.f = v8Var.b;
        }
    }

    public m52 o(int i, String str) {
        if (this.k + 1 >= this.f) {
            z();
        }
        m52 m52VarA = a(m52.a.ERROR, str);
        int i2 = this.b + 1;
        this.b = i2;
        this.k++;
        m52VarA.c = i2;
        m52VarA.e = i;
        this.n.d[i2] = m52VarA;
        this.d.c(m52VarA);
        return m52VarA;
    }

    public m52 p() {
        if (this.k + 1 >= this.f) {
            z();
        }
        m52 m52VarA = a(m52.a.SLACK, null);
        int i = this.b + 1;
        this.b = i;
        this.k++;
        m52VarA.c = i;
        this.n.d[i] = m52VarA;
        return m52VarA;
    }

    public m52 q(Object obj) {
        m52 m52VarI = null;
        if (obj == null) {
            return null;
        }
        if (this.k + 1 >= this.f) {
            z();
        }
        if (obj instanceof yv) {
            yv yvVar = (yv) obj;
            m52VarI = yvVar.i();
            if (m52VarI == null) {
                yvVar.s(this.n);
                m52VarI = yvVar.i();
            }
            int i = m52VarI.c;
            if (i == -1 || i > this.b || this.n.d[i] == null) {
                if (i != -1) {
                    m52VarI.e();
                }
                int i2 = this.b + 1;
                this.b = i2;
                this.k++;
                m52VarI.c = i2;
                m52VarI.m = m52.a.UNRESTRICTED;
                this.n.d[i2] = m52VarI;
            }
        }
        return m52VarI;
    }

    public v8 r() {
        v8 v8Var;
        if (v) {
            v8Var = (v8) this.n.a.acquire();
            if (v8Var == null) {
                v8Var = new b(this.n);
                y++;
            } else {
                v8Var.y();
            }
        } else {
            v8Var = (v8) this.n.b.acquire();
            if (v8Var == null) {
                v8Var = new v8(this.n);
                x++;
            } else {
                v8Var.y();
            }
        }
        m52.c();
        return v8Var;
    }

    public m52 t() {
        if (this.k + 1 >= this.f) {
            z();
        }
        m52 m52VarA = a(m52.a.SLACK, null);
        int i = this.b + 1;
        this.b = i;
        this.k++;
        m52VarA.c = i;
        this.n.d[i] = m52VarA;
        return m52VarA;
    }

    public final int u(a aVar) {
        for (int i = 0; i < this.l; i++) {
            v8 v8Var = this.g[i];
            if (v8Var.a.m != m52.a.UNRESTRICTED && v8Var.b < 0.0f) {
                boolean z = false;
                int i2 = 0;
                while (!z) {
                    i2++;
                    float f = Float.MAX_VALUE;
                    int i3 = 0;
                    int i4 = -1;
                    int i5 = -1;
                    int i6 = 0;
                    while (true) {
                        if (i3 >= this.l) {
                            break;
                        }
                        v8 v8Var2 = this.g[i3];
                        if (v8Var2.a.m != m52.a.UNRESTRICTED && !v8Var2.f && v8Var2.b < 0.0f) {
                            int i7 = 9;
                            if (u) {
                                int iC = v8Var2.e.c();
                                int i8 = 0;
                                while (i8 < iC) {
                                    m52 m52VarD = v8Var2.e.d(i8);
                                    float fA = v8Var2.e.a(m52VarD);
                                    if (fA > 0.0f) {
                                        int i9 = 0;
                                        while (i9 < i7) {
                                            float f2 = m52VarD.i[i9] / fA;
                                            if ((f2 < f && i9 == i6) || i9 > i6) {
                                                i6 = i9;
                                                i5 = m52VarD.c;
                                                i4 = i3;
                                                f = f2;
                                            }
                                            i9++;
                                            i7 = 9;
                                        }
                                    }
                                    i8++;
                                    i7 = 9;
                                }
                            } else {
                                for (int i10 = 1; i10 < this.k; i10++) {
                                    m52 m52Var = this.n.d[i10];
                                    float fA2 = v8Var2.e.a(m52Var);
                                    if (fA2 > 0.0f) {
                                        for (int i11 = 0; i11 < 9; i11++) {
                                            float f3 = m52Var.i[i11] / fA2;
                                            if ((f3 < f && i11 == i6) || i11 > i6) {
                                                i4 = i3;
                                                i5 = i10;
                                                i6 = i11;
                                                f = f3;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        i3++;
                    }
                    if (i4 != -1) {
                        v8 v8Var3 = this.g[i4];
                        v8Var3.a.d = -1;
                        v8Var3.x(this.n.d[i5]);
                        m52 m52Var2 = v8Var3.a;
                        m52Var2.d = i4;
                        m52Var2.h(this, v8Var3);
                    } else {
                        z = true;
                    }
                    if (i2 > this.k / 2) {
                        z = true;
                    }
                }
                return i2;
            }
        }
        return 0;
    }

    public void v(lb1 lb1Var) {
    }

    public gh w() {
        return this.n;
    }

    public int y(Object obj) {
        m52 m52VarI = ((yv) obj).i();
        if (m52VarI != null) {
            return (int) (m52VarI.f + 0.5f);
        }
        return 0;
    }

    public final void z() {
        int i = this.e * 2;
        this.e = i;
        this.g = (v8[]) Arrays.copyOf(this.g, i);
        gh ghVar = this.n;
        ghVar.d = (m52[]) Arrays.copyOf(ghVar.d, this.e);
        int i2 = this.e;
        this.j = new boolean[i2];
        this.f = i2;
        this.m = i2;
    }
}
