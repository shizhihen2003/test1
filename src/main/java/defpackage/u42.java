package defpackage;

/* loaded from: classes3.dex */
public class u42 {
    public double a;
    public double b;

    public u42(double d, double d2) {
        this.a = d;
        this.b = d2;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public u42 clone() {
        return new u42(this.a, this.b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u42)) {
            return false;
        }
        u42 u42Var = (u42) obj;
        return this.a == u42Var.a && this.b == u42Var.b;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.b);
        int i = ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.a);
        return (i * 31) + ((int) ((jDoubleToLongBits2 >>> 32) ^ jDoubleToLongBits2));
    }

    public String toString() {
        return ((int) this.a) + "x" + ((int) this.b);
    }
}
