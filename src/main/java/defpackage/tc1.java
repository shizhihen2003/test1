package defpackage;

/* loaded from: classes2.dex */
public abstract class tc1 {
    public static final ha2 a = new ha2("LOCK_FAIL");
    public static final ha2 b = new ha2("UNLOCK_FAIL");
    public static final ha2 c;
    public static final ha2 d;
    public static final n80 e;
    public static final n80 f;

    static {
        ha2 ha2Var = new ha2("LOCKED");
        c = ha2Var;
        ha2 ha2Var2 = new ha2("UNLOCKED");
        d = ha2Var2;
        e = new n80(ha2Var);
        f = new n80(ha2Var2);
    }

    public static final rc1 a(boolean z) {
        return new sc1(z);
    }

    public static /* synthetic */ rc1 b(boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return a(z);
    }
}
