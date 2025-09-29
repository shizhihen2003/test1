package defpackage;

/* loaded from: classes2.dex */
public interface k12 {

    public static final class a {
        public static /* synthetic */ boolean a(k12 k12Var, Throwable th, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
            }
            if ((i & 1) != 0) {
                th = null;
            }
            return k12Var.l(th);
        }
    }

    Object g(Object obj, fx fxVar);

    boolean l(Throwable th);

    boolean s();
}
