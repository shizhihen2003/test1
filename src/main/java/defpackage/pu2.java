package defpackage;

/* loaded from: classes.dex */
public class pu2 {
    public static volatile pu2 r;
    public boolean a = true;
    public boolean b = true;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public boolean f = true;
    public boolean g = true;
    public int h = 25;
    public int i = 100;
    public int j = 100;
    public int k = 100;
    public int l = 6;
    public int m = 100;
    public int n = 5000;
    public int o = 1200;
    public int p = 100000000;
    public int q = 16;

    public static pu2 a() {
        if (r == null) {
            synchronized (pu2.class) {
                try {
                    if (r == null) {
                        r = new pu2();
                    }
                } finally {
                }
            }
        }
        return r;
    }

    public final void b(int i) {
        this.h = i;
    }

    public final void c(String str) throws b {
        if (str != null && this.b && str.length() > this.i) {
            throw new b("关键字过长");
        }
    }

    public final void d(boolean z) {
        this.a = z;
    }

    public final void e(int i) {
        this.i = i;
    }

    public final void f(boolean z) {
        this.c = z;
    }

    public final void g(int i) {
        this.j = i;
    }

    public final void h(boolean z) {
        this.d = z;
    }

    public final void i(int i) {
        this.k = i;
    }

    public final void j(boolean z) {
        this.e = z;
    }

    public final void k(int i) {
        this.l = i;
    }

    public final void l(boolean z) {
        this.f = z;
    }

    public final void m(int i) {
        this.m = i;
    }

    public final void n(boolean z) {
        this.g = z;
    }

    public final void o(int i) {
        this.n = i;
    }

    public final void p(boolean z) {
        this.b = z;
    }

    public final void q(int i) {
        this.o = i;
    }

    public final void r(int i) {
        this.p = i;
    }

    public final void s(int i) {
        this.q = i;
    }

    public final int t(int i) {
        int i2;
        return (this.d && (i2 = this.m) < i) ? i2 : i;
    }

    public final int u(int i) {
        int i2;
        return (this.d && (i2 = this.h) < i) ? i2 : i;
    }
}
