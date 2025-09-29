package defpackage;

import defpackage.ht0;

/* loaded from: classes2.dex */
public abstract class xr1 extends wr1 {
    public static float b(float f, float f2) {
        return f < f2 ? f2 : f;
    }

    public static int c(int i, int i2) {
        return i < i2 ? i2 : i;
    }

    public static long d(long j, long j2) {
        return j < j2 ? j2 : j;
    }

    public static int e(int i, int i2) {
        return i > i2 ? i2 : i;
    }

    public static long f(long j, long j2) {
        return j > j2 ? j2 : j;
    }

    public static int g(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static ht0 h(int i, int i2) {
        return ht0.d.a(i, i2, -1);
    }

    public static ht0 i(ht0 ht0Var, int i) {
        rt0.f(ht0Var, "<this>");
        wr1.a(i > 0, Integer.valueOf(i));
        ht0.a aVar = ht0.d;
        int iD = ht0Var.d();
        int iE = ht0Var.e();
        if (ht0Var.g() <= 0) {
            i = -i;
        }
        return aVar.a(iD, iE, i);
    }

    public static jt0 j(int i, int i2) {
        return i2 <= Integer.MIN_VALUE ? jt0.e.a() : new jt0(i, i2 - 1);
    }
}
