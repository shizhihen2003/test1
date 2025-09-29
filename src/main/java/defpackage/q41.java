package defpackage;

/* loaded from: classes.dex */
public class q41 implements Cloneable {
    public static final Object e = new Object();
    public boolean a;
    public long[] b;
    public Object[] c;
    public int d;

    public q41() {
        this(10);
    }

    public void a() {
        int i = this.d;
        Object[] objArr = this.c;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.d = 0;
        this.a = false;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public q41 clone() {
        try {
            q41 q41Var = (q41) super.clone();
            q41Var.b = (long[]) this.b.clone();
            q41Var.c = (Object[]) this.c.clone();
            return q41Var;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public boolean c(long j) {
        return g(j) >= 0;
    }

    public final void d() {
        int i = this.d;
        long[] jArr = this.b;
        Object[] objArr = this.c;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != e) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.a = false;
        this.d = i2;
    }

    public Object e(long j) {
        return f(j, null);
    }

    public Object f(long j, Object obj) {
        Object obj2;
        int iB = ew.b(this.b, this.d, j);
        return (iB < 0 || (obj2 = this.c[iB]) == e) ? obj : obj2;
    }

    public int g(long j) {
        if (this.a) {
            d();
        }
        return ew.b(this.b, this.d, j);
    }

    public boolean h() {
        return m() == 0;
    }

    public long i(int i) {
        if (this.a) {
            d();
        }
        return this.b[i];
    }

    public void j(long j, Object obj) {
        int iB = ew.b(this.b, this.d, j);
        if (iB >= 0) {
            this.c[iB] = obj;
            return;
        }
        int i = ~iB;
        int i2 = this.d;
        if (i < i2) {
            Object[] objArr = this.c;
            if (objArr[i] == e) {
                this.b[i] = j;
                objArr[i] = obj;
                return;
            }
        }
        if (this.a && i2 >= this.b.length) {
            d();
            i = ~ew.b(this.b, this.d, j);
        }
        int i3 = this.d;
        if (i3 >= this.b.length) {
            int iF = ew.f(i3 + 1);
            long[] jArr = new long[iF];
            Object[] objArr2 = new Object[iF];
            long[] jArr2 = this.b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.b = jArr;
            this.c = objArr2;
        }
        int i4 = this.d;
        if (i4 - i != 0) {
            long[] jArr3 = this.b;
            int i5 = i + 1;
            System.arraycopy(jArr3, i, jArr3, i5, i4 - i);
            Object[] objArr4 = this.c;
            System.arraycopy(objArr4, i, objArr4, i5, this.d - i);
        }
        this.b[i] = j;
        this.c[i] = obj;
        this.d++;
    }

    public void k(long j) {
        int iB = ew.b(this.b, this.d, j);
        if (iB >= 0) {
            Object[] objArr = this.c;
            Object obj = objArr[iB];
            Object obj2 = e;
            if (obj != obj2) {
                objArr[iB] = obj2;
                this.a = true;
            }
        }
    }

    public void l(int i) {
        Object[] objArr = this.c;
        Object obj = objArr[i];
        Object obj2 = e;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.a = true;
        }
    }

    public int m() {
        if (this.a) {
            d();
        }
        return this.d;
    }

    public Object n(int i) {
        if (this.a) {
            d();
        }
        return this.c[i];
    }

    public String toString() {
        if (m() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.d * 28);
        sb.append('{');
        for (int i = 0; i < this.d; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(i(i));
            sb.append('=');
            Object objN = n(i);
            if (objN != this) {
                sb.append(objN);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public q41(int i) {
        this.a = false;
        if (i == 0) {
            this.b = ew.b;
            this.c = ew.c;
        } else {
            int iF = ew.f(i);
            this.b = new long[iF];
            this.c = new Object[iF];
        }
    }
}
