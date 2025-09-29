package defpackage;

/* loaded from: classes.dex */
public abstract class ez2 extends o23 {
    private static int a(n23 n23Var) {
        return n23Var.n();
    }

    public static int b(n23 n23Var, byte b, int i) {
        n23Var.q(2);
        e(n23Var, i);
        d(n23Var, b);
        return a(n23Var);
    }

    public static int c(n23 n23Var, byte[] bArr) {
        n23Var.h(1, bArr.length, 1);
        for (int length = bArr.length - 1; length >= 0; length--) {
            n23Var.d(bArr[length]);
        }
        return n23Var.a();
    }

    private static void d(n23 n23Var, byte b) {
        n23Var.f(0, b);
    }

    private static void e(n23 n23Var, int i) {
        n23Var.r(1, i);
    }
}
