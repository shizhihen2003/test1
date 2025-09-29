package defpackage;

import android.content.Context;
import android.os.Handler;

/* loaded from: classes.dex */
public final class p13 extends t03 {
    public p13(Context context, String str, Handler handler) {
        super(context, str, handler);
    }

    public static String w(c03 c03Var) {
        return c03Var == null ? "" : c03Var.b();
    }

    public static void x(c03 c03Var, long j) {
        if (c03Var != null) {
            c03Var.f = j;
        }
    }

    public static int y(c03 c03Var) {
        if (c03Var == null) {
            return -113;
        }
        return c03Var.c;
    }

    public static long z(c03 c03Var) {
        if (c03Var == null) {
            return 0L;
        }
        return c03Var.f;
    }

    @Override // defpackage.t03
    public final /* bridge */ /* synthetic */ void e(Object obj, long j) {
        x((c03) obj, j);
    }

    @Override // defpackage.t03
    public final long h() {
        return r03.a;
    }

    @Override // defpackage.t03
    public final /* synthetic */ String i(Object obj) {
        return w((c03) obj);
    }

    @Override // defpackage.t03
    public final /* synthetic */ int l(Object obj) {
        return y((c03) obj);
    }

    @Override // defpackage.t03
    public final long m() {
        return r03.b;
    }

    @Override // defpackage.t03
    public final /* synthetic */ long o(Object obj) {
        return z((c03) obj);
    }
}
