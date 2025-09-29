package defpackage;

/* loaded from: classes2.dex */
public abstract class py0 {
    public static final ha2 a = new ha2("COMPLETING_ALREADY");
    public static final ha2 b = new ha2("COMPLETING_WAITING_CHILDREN");
    public static final ha2 c = new ha2("COMPLETING_RETRY");
    public static final ha2 d = new ha2("TOO_LATE_TO_CANCEL");
    public static final ha2 e = new ha2("SEALED");
    public static final o80 f = new o80(false);
    public static final o80 g = new o80(true);

    public static final Object g(Object obj) {
        return obj instanceof rr0 ? new ur0((rr0) obj) : obj;
    }

    public static final Object h(Object obj) {
        rr0 rr0Var;
        ur0 ur0Var = obj instanceof ur0 ? (ur0) obj : null;
        return (ur0Var == null || (rr0Var = ur0Var.a) == null) ? obj : rr0Var;
    }
}
