package defpackage;

/* loaded from: classes.dex */
public interface xw1 {

    public enum a {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);

        public final boolean a;

        a(boolean z) {
            this.a = z;
        }

        public boolean a() {
            return this.a;
        }
    }

    boolean a();

    void b(vw1 vw1Var);

    void c(vw1 vw1Var);

    boolean f(vw1 vw1Var);

    boolean g(vw1 vw1Var);

    xw1 getRoot();

    boolean h(vw1 vw1Var);
}
