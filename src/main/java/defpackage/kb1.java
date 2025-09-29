package defpackage;

import cn.leancloud.Messages;

/* loaded from: classes.dex */
public class kb1 implements jb1 {
    public kb1 a;
    public final ls b;
    public int c;
    public final int d;
    public final int e;
    public int f;
    public int[] g;
    public eh h = new eh();
    public int i;
    public int j;

    public kb1(ls lsVar, int i, String str, String str2, String str3, String[] strArr) {
        if (lsVar.q == null) {
            lsVar.q = this;
        } else {
            lsVar.r.a = this;
        }
        lsVar.r = this;
        this.b = lsVar;
        this.c = i;
        this.d = lsVar.h(str);
        this.e = lsVar.h(str2);
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        int length = strArr.length;
        this.f = length;
        this.g = new int[length];
        for (int i2 = 0; i2 < this.f; i2++) {
            this.g[i2] = lsVar.b(strArr[i2]).a;
        }
    }

    @Override // defpackage.jb1
    public void a(int i, int i2) {
        this.h.d(132).b(i, i2);
    }

    @Override // defpackage.jb1
    public void b(int i, String str) {
        this.h.c(i, this.b.b(str).a);
    }

    @Override // defpackage.jb1
    public void c(int i, String str, String str2, String str3) {
        this.h.c(i, this.b.d(str, str2, str3).a);
    }

    @Override // defpackage.jb1
    public void d(int i, int i2) {
        this.h.b(i, i2);
    }

    @Override // defpackage.jb1
    public void e(int i) {
        this.h.d(i);
    }

    @Override // defpackage.jb1
    public void f(int i, int i2) {
        this.i = i;
        this.j = i2;
    }

    @Override // defpackage.jb1
    public void g(int i, r01 r01Var) {
        if ((r01Var.a & 2) != 0 && r01Var.b - this.h.b < -32768) {
            throw new UnsupportedOperationException();
        }
        this.h.d(i);
        eh ehVar = this.h;
        r01Var.b(this, ehVar, ehVar.b - 1, i == 200);
    }

    @Override // defpackage.jb1
    public void h(int i, int i2) {
        if (i2 < 4 && i != 169) {
            this.h.d((i < 54 ? ((i - 21) << 2) + 26 : ((i - 54) << 2) + 59) + i2);
        } else if (i2 >= 256) {
            this.h.d(196).c(i, i2);
        } else {
            this.h.b(i, i2);
        }
    }

    @Override // defpackage.jb1
    public void i(int i, String str, String str2, String str3) {
        boolean z = i == 185;
        eu0 eu0VarE = this.b.e(str, str2, str3, z);
        int iB = eu0VarE.c;
        if (!z) {
            this.h.c(i, eu0VarE.a);
            return;
        }
        if (iB == 0) {
            iB = wg2.b(str3);
            eu0VarE.c = iB;
        }
        this.h.c(Messages.OpType.shutup_result_VALUE, eu0VarE.a).b(iB >> 2, 0);
    }

    @Override // defpackage.jb1
    public void j() {
    }

    @Override // defpackage.jb1
    public void k(r01 r01Var) {
        eh ehVar = this.h;
        r01Var.c(this, ehVar.b, ehVar.a);
    }

    @Override // defpackage.jb1
    public void l(Object obj) {
        eu0 eu0VarC = this.b.c(obj);
        int i = eu0VarC.a;
        int i2 = eu0VarC.b;
        if (i2 == 5 || i2 == 6) {
            this.h.c(20, i);
        } else if (i >= 256) {
            this.h.c(19, i);
        } else {
            this.h.b(18, i);
        }
    }

    public final int m() {
        int i;
        if (this.h.b > 0) {
            this.b.h("Code");
            i = this.h.b + 26;
        } else {
            i = 8;
        }
        if (this.f <= 0) {
            return i;
        }
        this.b.h("Exceptions");
        return i + (this.f * 2) + 8;
    }

    public final void n(eh ehVar) {
        ehVar.g(this.c & (-393217)).g(this.d).g(this.e);
        int i = this.h.b > 0 ? 1 : 0;
        if (this.f > 0) {
            i++;
        }
        ehVar.g(i);
        int i2 = this.h.b;
        if (i2 > 0) {
            ehVar.g(this.b.h("Code")).f(i2 + 12);
            ehVar.g(this.i).g(this.j);
            eh ehVarF = ehVar.f(this.h.b);
            eh ehVar2 = this.h;
            ehVarF.e(ehVar2.a, 0, ehVar2.b);
            ehVar.g(0);
            ehVar.g(0);
        }
        if (this.f > 0) {
            ehVar.g(this.b.h("Exceptions")).f((this.f * 2) + 2);
            ehVar.g(this.f);
            for (int i3 = 0; i3 < this.f; i3++) {
                ehVar.g(this.g[i3]);
            }
        }
    }
}
