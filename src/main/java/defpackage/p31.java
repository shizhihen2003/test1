package defpackage;

/* loaded from: classes2.dex */
public abstract class p31 {
    public static final Object a = new ha2("CONDITION_FALSE");
    public static final Object b = new ha2("LIST_EMPTY");

    public static final Object a() {
        return a;
    }

    public static final q31 b(Object obj) {
        q31 q31Var;
        lw1 lw1Var = obj instanceof lw1 ? (lw1) obj : null;
        return (lw1Var == null || (q31Var = lw1Var.a) == null) ? (q31) obj : q31Var;
    }
}
