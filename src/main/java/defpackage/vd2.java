package defpackage;

/* loaded from: classes2.dex */
public final class vd2 {
    public static final vd2 a = new vd2();
    public static final ThreadLocal b = new ThreadLocal();

    public final u90 a() {
        return (u90) b.get();
    }

    public final u90 b() {
        ThreadLocal threadLocal = b;
        u90 u90Var = (u90) threadLocal.get();
        if (u90Var != null) {
            return u90Var;
        }
        u90 u90VarA = x90.a();
        threadLocal.set(u90VarA);
        return u90VarA;
    }

    public final void c() {
        b.set(null);
    }

    public final void d(u90 u90Var) {
        b.set(u90Var);
    }
}
