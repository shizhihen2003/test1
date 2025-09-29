package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public abstract class d71 {
    public static final boolean a = false;

    public static final pb1 a(Throwable th, String str) throws Throwable {
        if (a) {
            return new pb1(th, str);
        }
        if (th != null) {
            throw th;
        }
        d();
        throw new l01();
    }

    public static /* synthetic */ pb1 b(Throwable th, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return a(th, str);
    }

    public static final boolean c(a71 a71Var) {
        return a71Var.g() instanceof pb1;
    }

    public static final Void d() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    public static final a71 e(b71 b71Var, List list) {
        try {
            return b71Var.b(list);
        } catch (Throwable th) {
            return a(th, b71Var.a());
        }
    }
}
