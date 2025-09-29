package defpackage;

import android.util.Size;

/* loaded from: classes.dex */
public abstract class z82 {

    public enum a {
        VGA(0),
        PREVIEW(1),
        RECORD(2),
        MAXIMUM(3),
        NOT_SUPPORT(4);

        public final int a;

        a(int i) {
            this.a = i;
        }

        public int a() {
            return this.a;
        }
    }

    public enum b {
        PRIV,
        YUV,
        JPEG,
        RAW
    }

    public static z82 a(b bVar, a aVar) {
        return new jb(bVar, aVar);
    }

    public static b d(int i) {
        return i == 35 ? b.YUV : i == 256 ? b.JPEG : i == 32 ? b.RAW : b.PRIV;
    }

    public static z82 f(int i, Size size, w92 w92Var) {
        b bVarD = d(i);
        a aVar = a.VGA;
        int iA = y42.a(size);
        return a(bVarD, iA <= y42.a(w92Var.b()) ? a.VGA : iA <= y42.a(w92Var.c()) ? a.PREVIEW : iA <= y42.a(w92Var.d()) ? a.RECORD : a.MAXIMUM);
    }

    public abstract a b();

    public abstract b c();

    public final boolean e(z82 z82Var) {
        return z82Var.b().a() <= b().a() && z82Var.c() == c();
    }
}
