package defpackage;

/* loaded from: classes.dex */
public final class sr2 {
    public long a;
    public long b;
    public double c;
    public double d;

    public sr2(int i, int i2) {
        this.c = Double.MIN_VALUE;
        this.d = Double.MIN_VALUE;
        this.a = i;
        this.b = i2;
    }

    public final int a() {
        return (int) this.b;
    }

    public final void b(double d) {
        this.d = d;
    }

    public final int c() {
        return (int) this.a;
    }

    public final void d(double d) {
        this.c = d;
    }

    public final long e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sr2.class != obj.getClass()) {
            return false;
        }
        sr2 sr2Var = (sr2) obj;
        return this.a == sr2Var.a && this.b == sr2Var.b && Double.doubleToLongBits(this.c) == Double.doubleToLongBits(sr2Var.c) && Double.doubleToLongBits(this.d) == Double.doubleToLongBits(sr2Var.d);
    }

    public final long f() {
        return this.a;
    }

    public final double g() {
        if (Double.doubleToLongBits(this.d) == Double.doubleToLongBits(Double.MIN_VALUE)) {
            this.d = (a43.a(this.b) * 2.003750834E7d) / 180.0d;
        }
        return this.d;
    }

    public final double h() {
        if (Double.doubleToLongBits(this.c) == Double.doubleToLongBits(Double.MIN_VALUE)) {
            this.c = ((Math.log(Math.tan(((a43.a(this.a) + 90.0d) * 3.141592653589793d) / 360.0d)) / 0.017453292519943295d) * 2.003750834E7d) / 180.0d;
        }
        return this.c;
    }

    public final int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int i = ((((int) (j ^ (j >>> 32))) + 31) * 31) + ((int) (j2 ^ (j2 >>> 32)));
        long jDoubleToLongBits = Double.doubleToLongBits(this.c);
        int i2 = (i * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.d);
        return (i2 * 31) + ((int) ((jDoubleToLongBits2 >>> 32) ^ jDoubleToLongBits2));
    }

    public final sr2 i() {
        return new sr2(this.c, this.d, this.a, this.b);
    }

    public sr2(double d, double d2, boolean z) {
        this.a = Long.MIN_VALUE;
        this.b = Long.MIN_VALUE;
        this.c = Double.MIN_VALUE;
        this.d = Double.MIN_VALUE;
        if (z) {
            this.a = (long) (d * 1000000.0d);
            this.b = (long) (d2 * 1000000.0d);
        } else {
            this.c = d;
            this.d = d2;
        }
    }

    public sr2(double d, double d2, long j, long j2) {
        this.c = d;
        this.d = d2;
        this.a = j;
        this.b = j2;
    }
}
