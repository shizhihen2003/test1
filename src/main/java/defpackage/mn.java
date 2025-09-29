package defpackage;

/* loaded from: classes.dex */
public abstract class mn {

    public static abstract class a {
        public static a a(int i) {
            return b(i, null);
        }

        public static a b(int i, Throwable th) {
            return new va(i, th);
        }

        public abstract Throwable c();

        public abstract int d();
    }

    public enum b {
        PENDING_OPEN,
        OPENING,
        OPEN,
        CLOSING,
        CLOSED
    }

    public static mn a(b bVar) {
        return b(bVar, null);
    }

    public static mn b(b bVar, a aVar) {
        return new ua(bVar, aVar);
    }

    public abstract a c();

    public abstract b d();
}
