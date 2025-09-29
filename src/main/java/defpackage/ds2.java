package defpackage;

/* loaded from: classes.dex */
public final class ds2 extends dt2 {
    public final synchronized void e(it2 it2Var) {
        remove(it2Var);
    }

    public final synchronized boolean g(it2 it2Var) {
        if (contains(it2Var)) {
            return false;
        }
        d(it2Var);
        return true;
    }
}
