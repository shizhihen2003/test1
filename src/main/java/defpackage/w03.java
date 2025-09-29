package defpackage;

/* loaded from: classes.dex */
public final class w03 {
    public int l;
    public boolean n;
    public int a = 0;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public long e = 0;
    public int f = 0;
    public int g = 0;
    public int h = 0;
    public int i = 0;
    public int j = 0;
    public int k = -113;
    public short m = 0;
    public int o = 32767;
    public int p = Integer.MAX_VALUE;
    public int q = Integer.MAX_VALUE;
    public boolean r = true;
    public int s = 99;
    public long t = 0;

    public w03(int i, boolean z) {
        this.l = i;
        this.n = z;
    }

    public final long a() {
        return this.l == 5 ? this.e : this.d;
    }

    public final String b() {
        int i = this.l;
        if (i != 1) {
            if (i == 2) {
                return f();
            }
            if (i != 3 && i != 4 && i != 5) {
                return null;
            }
        }
        return e();
    }

    public final String c() {
        String strB = b();
        if (strB == null || strB.length() <= 0) {
            return "";
        }
        return (this.r ? 1 : 0) + "#" + strB;
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final w03 clone() {
        w03 w03Var = new w03(this.l, this.n);
        w03Var.a = this.a;
        w03Var.b = this.b;
        w03Var.c = this.c;
        w03Var.d = this.d;
        w03Var.e = this.e;
        w03Var.f = this.f;
        w03Var.g = this.g;
        w03Var.h = this.h;
        w03Var.i = this.i;
        w03Var.j = this.j;
        w03Var.k = this.k;
        w03Var.m = this.m;
        w03Var.o = this.o;
        w03Var.p = this.p;
        w03Var.q = this.q;
        w03Var.r = this.r;
        w03Var.s = this.s;
        w03Var.t = this.t;
        return w03Var;
    }

    public final String e() {
        return this.l + "#" + this.a + "#" + this.b + "#0#" + a();
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof w03)) {
            w03 w03Var = (w03) obj;
            int i = w03Var.l;
            if (i != 1) {
                return i != 2 ? i != 3 ? i != 4 ? i == 5 && this.l == 5 && w03Var.c == this.c && w03Var.e == this.e && w03Var.q == this.q : this.l == 4 && w03Var.c == this.c && w03Var.d == this.d && w03Var.b == this.b : this.l == 3 && w03Var.c == this.c && w03Var.d == this.d && w03Var.b == this.b : this.l == 2 && w03Var.j == this.j && w03Var.i == this.i && w03Var.h == this.h;
            }
            if (this.l == 1 && w03Var.c == this.c && w03Var.d == this.d && w03Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final String f() {
        return this.l + "#" + this.h + "#" + this.i + "#" + this.j;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3 = String.valueOf(this.l).hashCode();
        if (this.l == 2) {
            iHashCode = String.valueOf(this.j).hashCode() + String.valueOf(this.i).hashCode();
            iHashCode2 = String.valueOf(this.h).hashCode();
        } else {
            iHashCode = String.valueOf(this.c).hashCode() + String.valueOf(this.d).hashCode();
            iHashCode2 = String.valueOf(this.b).hashCode();
        }
        return iHashCode3 + iHashCode + iHashCode2;
    }
}
