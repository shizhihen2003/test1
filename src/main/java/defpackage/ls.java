package defpackage;

/* loaded from: classes.dex */
public class ls {
    public int a;
    public int b;
    public final eh c;
    public eu0[] d;
    public int e;
    public final eu0 f;
    public final eu0 g;
    public final eu0 h;
    public int i;
    public int j;
    public String k;
    public int l;
    public int m;
    public int[] n;
    public sc0 o;
    public sc0 p;
    public kb1 q;
    public kb1 r;

    public ls() {
        this(0);
    }

    public final eu0 a(eu0 eu0Var) {
        eu0[] eu0VarArr = this.d;
        eu0 eu0Var2 = eu0VarArr[eu0Var.h % eu0VarArr.length];
        while (eu0Var2 != null && (eu0Var2.b != eu0Var.b || !eu0Var.a(eu0Var2))) {
            eu0Var2 = eu0Var2.i;
        }
        return eu0Var2;
    }

    public eu0 b(String str) {
        this.g.c(7, str, null, null);
        eu0 eu0VarA = a(this.g);
        if (eu0VarA != null) {
            return eu0VarA;
        }
        this.c.c(7, h(str));
        int i = this.b;
        this.b = i + 1;
        eu0 eu0Var = new eu0(i, this.g);
        i(eu0Var);
        return eu0Var;
    }

    public eu0 c(Object obj) {
        if (!(obj instanceof Integer)) {
            if (obj instanceof String) {
                return g((String) obj);
            }
            if (obj instanceof wg2) {
                wg2 wg2Var = (wg2) obj;
                return b(wg2Var.a == 10 ? wg2Var.f() : wg2Var.d());
            }
            throw new IllegalArgumentException("value " + obj);
        }
        int iIntValue = ((Integer) obj).intValue();
        this.f.b(iIntValue);
        eu0 eu0VarA = a(this.f);
        if (eu0VarA != null) {
            return eu0VarA;
        }
        this.c.d(3).f(iIntValue);
        int i = this.b;
        this.b = i + 1;
        eu0 eu0Var = new eu0(i, this.f);
        i(eu0Var);
        return eu0Var;
    }

    public eu0 d(String str, String str2, String str3) {
        this.h.c(9, str, str2, str3);
        eu0 eu0VarA = a(this.h);
        if (eu0VarA != null) {
            return eu0VarA;
        }
        int i = b(str).a;
        this.c.c(9, i).g(f(str2, str3).a);
        int i2 = this.b;
        this.b = i2 + 1;
        eu0 eu0Var = new eu0(i2, this.h);
        i(eu0Var);
        return eu0Var;
    }

    public eu0 e(String str, String str2, String str3, boolean z) {
        int i = z ? 11 : 10;
        this.h.c(i, str, str2, str3);
        eu0 eu0VarA = a(this.h);
        if (eu0VarA != null) {
            return eu0VarA;
        }
        this.c.c(i, b(str).a).g(f(str2, str3).a);
        int i2 = this.b;
        this.b = i2 + 1;
        eu0 eu0Var = new eu0(i2, this.h);
        i(eu0Var);
        return eu0Var;
    }

    public eu0 f(String str, String str2) {
        this.g.c(12, str, str2, null);
        eu0 eu0VarA = a(this.g);
        if (eu0VarA != null) {
            return eu0VarA;
        }
        int iH = h(str);
        this.c.c(12, iH).g(h(str2));
        int i = this.b;
        this.b = i + 1;
        eu0 eu0Var = new eu0(i, this.g);
        i(eu0Var);
        return eu0Var;
    }

    public final eu0 g(String str) {
        this.g.c(8, str, null, null);
        eu0 eu0VarA = a(this.g);
        if (eu0VarA != null) {
            return eu0VarA;
        }
        this.c.c(8, h(str));
        int i = this.b;
        this.b = i + 1;
        eu0 eu0Var = new eu0(i, this.g);
        i(eu0Var);
        return eu0Var;
    }

    public int h(String str) {
        this.f.c(1, str, null, null);
        eu0 eu0VarA = a(this.f);
        if (eu0VarA == null) {
            this.c.d(1).h(str);
            int i = this.b;
            this.b = i + 1;
            eu0VarA = new eu0(i, this.f);
            i(eu0VarA);
        }
        return eu0VarA.a;
    }

    public final void i(eu0 eu0Var) {
        if (this.b > this.e) {
            int length = this.d.length;
            int i = (length * 2) + 1;
            eu0[] eu0VarArr = new eu0[i];
            for (int i2 = length - 1; i2 >= 0; i2--) {
                eu0 eu0Var2 = this.d[i2];
                while (eu0Var2 != null) {
                    int i3 = eu0Var2.h % i;
                    eu0 eu0Var3 = eu0Var2.i;
                    eu0Var2.i = eu0VarArr[i3];
                    eu0VarArr[i3] = eu0Var2;
                    eu0Var2 = eu0Var3;
                }
            }
            this.d = eu0VarArr;
            this.e = (int) (i * 0.75d);
        }
        int i4 = eu0Var.h;
        eu0[] eu0VarArr2 = this.d;
        int length2 = i4 % eu0VarArr2.length;
        eu0Var.i = eu0VarArr2[length2];
        eu0VarArr2[length2] = eu0Var;
    }

    public byte[] j() {
        int iM = (this.m * 2) + 24;
        int i = 0;
        for (sc0 sc0Var = this.o; sc0Var != null; sc0Var = sc0Var.a) {
            i++;
            iM += sc0Var.a();
        }
        int i2 = 0;
        for (kb1 kb1Var = this.q; kb1Var != null; kb1Var = kb1Var.a) {
            i2++;
            iM += kb1Var.m();
        }
        eh ehVar = new eh(iM + this.c.b);
        ehVar.f(-889275714).f(this.a);
        eh ehVarG = ehVar.g(this.b);
        eh ehVar2 = this.c;
        ehVarG.e(ehVar2.a, 0, ehVar2.b);
        ehVar.g(this.i & (-393217)).g(this.j).g(this.l);
        ehVar.g(this.m);
        for (int i3 = 0; i3 < this.m; i3++) {
            ehVar.g(this.n[i3]);
        }
        ehVar.g(i);
        for (sc0 sc0Var2 = this.o; sc0Var2 != null; sc0Var2 = sc0Var2.a) {
            sc0Var2.b(ehVar);
        }
        ehVar.g(i2);
        for (kb1 kb1Var2 = this.q; kb1Var2 != null; kb1Var2 = kb1Var2.a) {
            kb1Var2.n(ehVar);
        }
        ehVar.g(0);
        return ehVar.a;
    }

    public void k(int i, int i2, String str, String str2, String[] strArr) {
        this.a = i;
        this.i = i2;
        this.j = b(str).a;
        this.k = str;
        this.l = str2 == null ? 0 : b(str2).a;
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        int length = strArr.length;
        this.m = length;
        this.n = new int[length];
        for (int i3 = 0; i3 < this.m; i3++) {
            this.n[i3] = b(strArr[i3]).a;
        }
    }

    public ls(int i) {
        this.b = 1;
        this.c = new eh();
        this.d = new eu0[256];
        this.e = (int) (r5.length * 0.75d);
        this.f = new eu0();
        this.g = new eu0();
        this.h = new eu0();
    }
}
