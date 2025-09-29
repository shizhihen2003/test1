package defpackage;

import com.hyphenate.util.HanziToPinyin;
import defpackage.v8;
import java.util.Arrays;
import java.util.Comparator;

/* loaded from: classes.dex */
public class qo1 extends v8 {
    public int g;
    public m52[] h;
    public m52[] i;
    public int j;
    public b k;
    public gh l;

    public class a implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(m52 m52Var, m52 m52Var2) {
            return m52Var.c - m52Var2.c;
        }
    }

    public class b {
        public m52 a;
        public qo1 b;

        public b(qo1 qo1Var) {
            this.b = qo1Var;
        }

        public boolean a(m52 m52Var, float f) {
            boolean z = true;
            if (!this.a.a) {
                for (int i = 0; i < 9; i++) {
                    float f2 = m52Var.j[i];
                    if (f2 != 0.0f) {
                        float f3 = f2 * f;
                        if (Math.abs(f3) < 1.0E-4f) {
                            f3 = 0.0f;
                        }
                        this.a.j[i] = f3;
                    } else {
                        this.a.j[i] = 0.0f;
                    }
                }
                return true;
            }
            for (int i2 = 0; i2 < 9; i2++) {
                float[] fArr = this.a.j;
                float f4 = fArr[i2] + (m52Var.j[i2] * f);
                fArr[i2] = f4;
                if (Math.abs(f4) < 1.0E-4f) {
                    this.a.j[i2] = 0.0f;
                } else {
                    z = false;
                }
            }
            if (z) {
                qo1.this.G(this.a);
            }
            return false;
        }

        public void b(m52 m52Var) {
            this.a = m52Var;
        }

        public final boolean c() {
            for (int i = 8; i >= 0; i--) {
                float f = this.a.j[i];
                if (f > 0.0f) {
                    return false;
                }
                if (f < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean d(m52 m52Var) {
            int i = 8;
            while (true) {
                if (i < 0) {
                    break;
                }
                float f = m52Var.j[i];
                float f2 = this.a.j[i];
                if (f2 == f) {
                    i--;
                } else if (f2 < f) {
                    return true;
                }
            }
            return false;
        }

        public void e() {
            Arrays.fill(this.a.j, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.a != null) {
                for (int i = 0; i < 9; i++) {
                    str = str + this.a.j[i] + HanziToPinyin.Token.SEPARATOR;
                }
            }
            return str + "] " + this.a;
        }
    }

    public qo1(gh ghVar) {
        super(ghVar);
        this.g = 128;
        this.h = new m52[128];
        this.i = new m52[128];
        this.j = 0;
        this.k = new b(this);
        this.l = ghVar;
    }

    @Override // defpackage.v8
    public void B(z11 z11Var, v8 v8Var, boolean z) {
        m52 m52Var = v8Var.a;
        if (m52Var == null) {
            return;
        }
        v8.a aVar = v8Var.e;
        int iC = aVar.c();
        for (int i = 0; i < iC; i++) {
            m52 m52VarD = aVar.d(i);
            float fG = aVar.g(i);
            this.k.b(m52VarD);
            if (this.k.a(m52Var, fG)) {
                F(m52VarD);
            }
            this.b += v8Var.b * fG;
        }
        G(m52Var);
    }

    public final void F(m52 m52Var) {
        int i;
        int i2 = this.j + 1;
        m52[] m52VarArr = this.h;
        if (i2 > m52VarArr.length) {
            m52[] m52VarArr2 = (m52[]) Arrays.copyOf(m52VarArr, m52VarArr.length * 2);
            this.h = m52VarArr2;
            this.i = (m52[]) Arrays.copyOf(m52VarArr2, m52VarArr2.length * 2);
        }
        m52[] m52VarArr3 = this.h;
        int i3 = this.j;
        m52VarArr3[i3] = m52Var;
        int i4 = i3 + 1;
        this.j = i4;
        if (i4 > 1 && m52VarArr3[i3].c > m52Var.c) {
            int i5 = 0;
            while (true) {
                i = this.j;
                if (i5 >= i) {
                    break;
                }
                this.i[i5] = this.h[i5];
                i5++;
            }
            Arrays.sort(this.i, 0, i, new a());
            for (int i6 = 0; i6 < this.j; i6++) {
                this.h[i6] = this.i[i6];
            }
        }
        m52Var.a = true;
        m52Var.a(this);
    }

    public final void G(m52 m52Var) {
        int i = 0;
        while (i < this.j) {
            if (this.h[i] == m52Var) {
                while (true) {
                    int i2 = this.j;
                    if (i >= i2 - 1) {
                        this.j = i2 - 1;
                        m52Var.a = false;
                        return;
                    } else {
                        m52[] m52VarArr = this.h;
                        int i3 = i + 1;
                        m52VarArr[i] = m52VarArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    @Override // defpackage.v8, z11.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.m52 a(defpackage.z11 r5, boolean[] r6) {
        /*
            r4 = this;
            r5 = -1
            r0 = 0
            r1 = r5
        L3:
            int r2 = r4.j
            if (r0 >= r2) goto L32
            m52[] r2 = r4.h
            r2 = r2[r0]
            int r3 = r2.c
            boolean r3 = r6[r3]
            if (r3 == 0) goto L12
            goto L2f
        L12:
            qo1$b r3 = r4.k
            r3.b(r2)
            if (r1 != r5) goto L22
            qo1$b r2 = r4.k
            boolean r2 = r2.c()
            if (r2 == 0) goto L2f
            goto L2e
        L22:
            qo1$b r2 = r4.k
            m52[] r3 = r4.h
            r3 = r3[r1]
            boolean r2 = r2.d(r3)
            if (r2 == 0) goto L2f
        L2e:
            r1 = r0
        L2f:
            int r0 = r0 + 1
            goto L3
        L32:
            if (r1 != r5) goto L36
            r5 = 0
            return r5
        L36:
            m52[] r5 = r4.h
            r5 = r5[r1]
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qo1.a(z11, boolean[]):m52");
    }

    @Override // defpackage.v8, z11.a
    public void c(m52 m52Var) {
        this.k.b(m52Var);
        this.k.e();
        m52Var.j[m52Var.e] = 1.0f;
        F(m52Var);
    }

    @Override // defpackage.v8, z11.a
    public void clear() {
        this.j = 0;
        this.b = 0.0f;
    }

    @Override // defpackage.v8, z11.a
    public boolean isEmpty() {
        return this.j == 0;
    }

    @Override // defpackage.v8
    public String toString() {
        String str = " goal -> (" + this.b + ") : ";
        for (int i = 0; i < this.j; i++) {
            this.k.b(this.h[i]);
            str = str + this.k + HanziToPinyin.Token.SEPARATOR;
        }
        return str;
    }
}
