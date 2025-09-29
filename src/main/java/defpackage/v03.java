package defpackage;

import android.content.Context;
import android.os.Handler;

/* loaded from: classes.dex */
public final class v03 extends t03 {
    public v03(Context context, String str, Handler handler) {
        super(context, str, handler);
    }

    public static String w(w03 w03Var) {
        return w03Var == null ? "" : w03Var.b();
    }

    public static void x(w03 w03Var, long j) {
        if (w03Var != null) {
            w03Var.t = j;
        }
    }

    public static int y(w03 w03Var) {
        if (w03Var == null) {
            return 99;
        }
        return w03Var.s;
    }

    public static long z(w03 w03Var) {
        if (w03Var == null) {
            return 0L;
        }
        return w03Var.t;
    }

    @Override // defpackage.t03
    public final /* bridge */ /* synthetic */ void e(Object obj, long j) {
        x((w03) obj, j);
    }

    @Override // defpackage.t03
    public final long h() {
        return r03.c;
    }

    @Override // defpackage.t03
    public final /* synthetic */ String i(Object obj) {
        return w((w03) obj);
    }

    @Override // defpackage.t03
    public final /* synthetic */ int l(Object obj) {
        return y((w03) obj);
    }

    @Override // defpackage.t03
    public final long m() {
        return r03.d;
    }

    @Override // defpackage.t03
    public final /* synthetic */ long o(Object obj) {
        return z((w03) obj);
    }
}
