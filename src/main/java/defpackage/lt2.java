package defpackage;

/* loaded from: classes.dex */
public final class lt2 extends p33 {
    public sr2 h;
    public sr2 i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public mt2 q;
    public long r;
    public int s;

    public lt2(int i, sr2 sr2Var, sr2 sr2Var2, mt2 mt2Var) {
        super(i, 10);
        this.h = sr2Var;
        this.i = sr2Var2;
        this.j = (int) sr2Var.g();
        this.k = (int) this.h.h();
        this.q = mt2Var;
        this.n = (int) Math.abs(sr2Var2.g() - this.h.g());
        this.o = (int) Math.abs(sr2Var2.h() - this.h.h());
        this.r = System.currentTimeMillis();
        this.s = i;
    }

    public static void n() {
        ct2.a().c();
    }

    @Override // defpackage.p33
    public final void a() {
        r(this.s);
        int iG = (int) this.i.g();
        int iH = (int) this.i.h();
        if (!l()) {
            this.j = iG;
            this.k = iH;
            this.q.a(new sr2(iH, iG, false));
            return;
        }
        this.p++;
        this.j = q(this.j, iG, this.l);
        int iQ = q(this.k, iH, this.m);
        this.k = iQ;
        this.q.a(new sr2(iQ, this.j, false));
        if (this.j == iG && this.k == iH) {
            k();
            m();
            n();
        }
    }

    @Override // defpackage.p33
    public final void d() {
        this.q.c();
        w33.a().c();
    }

    @Override // defpackage.p33
    public final void f() {
        this.q.c();
        u33.a().c();
    }

    public final int q(int i, int i2, int i3) {
        int i4;
        if (i2 > i) {
            i4 = i + i3;
            if (i4 >= i2) {
                this.p = 0;
                return i2;
            }
        } else {
            i4 = i - i3;
            if (i4 <= i2) {
                this.p = 0;
                return i2;
            }
        }
        return i4;
    }

    public final void r(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i2 = (int) (jCurrentTimeMillis - this.r);
        this.r = jCurrentTimeMillis;
        float f = i2 / i;
        this.l = (int) (this.n * f);
        this.m = (int) (this.o * f);
    }
}
