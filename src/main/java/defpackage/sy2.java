package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class sy2 extends py2 {
    public static sy2 c = new sy2();

    public sy2() {
        super(5120);
    }

    public static String b(String str) {
        return str == null ? "" : str;
    }

    public static sy2 d() {
        return c;
    }

    public final byte[] c(byte[] bArr, byte[] bArr2, List list) {
        if (list == null) {
            return null;
        }
        try {
            int size = list.size();
            if (size <= 0 || bArr == null) {
                return null;
            }
            a();
            int iC = zy2.c(this.a, bArr);
            int[] iArr = new int[size];
            for (int i = 0; i < size; i++) {
                wy2 wy2Var = (wy2) list.get(i);
                iArr[i] = ez2.b(this.a, (byte) wy2Var.a(), ez2.c(this.a, wy2Var.b()));
            }
            this.a.w(zy2.b(this.a, iC, bArr2 != null ? zy2.f(this.a, bArr2) : 0, zy2.d(this.a, iArr)));
            return this.a.z();
        } catch (Throwable th) {
            f03.a(th);
            return null;
        }
    }

    public final byte[] e() {
        super.a();
        try {
            this.a.w(e03.b(this.a, d03.a(), this.a.b(d03.m()), this.a.b(d03.g()), (byte) d03.A(), this.a.b(d03.s()), this.a.b(d03.q()), this.a.b(b(d03.o())), this.a.b(b(d03.u())), c03.a(d03.C()), this.a.b(d03.y()), this.a.b(d03.w()), this.a.b(d03.i()), this.a.b(d03.k())));
            return this.a.z();
        } catch (Exception e) {
            f03.a(e);
            return null;
        }
    }
}
