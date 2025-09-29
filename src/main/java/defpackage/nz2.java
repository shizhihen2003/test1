package defpackage;

/* loaded from: classes.dex */
public abstract class nz2 extends o23 {
    private static int a(n23 n23Var) {
        return n23Var.n();
    }

    public static int b(n23 n23Var, int i) {
        n23Var.q(1);
        d(n23Var, i);
        return a(n23Var);
    }

    public static int c(n23 n23Var, int[] iArr) {
        n23Var.h(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            n23Var.e(iArr[length]);
        }
        return n23Var.a();
    }

    private static void d(n23 n23Var, int i) {
        n23Var.r(0, i);
    }
}
