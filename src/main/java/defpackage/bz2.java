package defpackage;

/* loaded from: classes.dex */
public abstract class bz2 extends o23 {
    private static int a(n23 n23Var) {
        return n23Var.n();
    }

    public static int b(n23 n23Var, int i, byte b, int i2, int i3) {
        n23Var.q(4);
        h(n23Var, i3);
        g(n23Var, i2);
        e(n23Var, i);
        d(n23Var, b);
        return a(n23Var);
    }

    public static int c(n23 n23Var, int[] iArr) {
        n23Var.h(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            n23Var.e(iArr[length]);
        }
        return n23Var.a();
    }

    public static void d(n23 n23Var, byte b) {
        n23Var.f(1, b);
    }

    private static void e(n23 n23Var, int i) {
        n23Var.r(0, i);
    }

    public static int f(n23 n23Var, int[] iArr) {
        n23Var.h(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            n23Var.e(iArr[length]);
        }
        return n23Var.a();
    }

    private static void g(n23 n23Var, int i) {
        n23Var.r(2, i);
    }

    private static void h(n23 n23Var, int i) {
        n23Var.r(3, i);
    }
}
