package defpackage;

/* loaded from: classes.dex */
public abstract class my2 implements Runnable {
    public a a;

    public interface a {
        void a(my2 my2Var);
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        a aVar;
        try {
            if (Thread.interrupted()) {
                return;
            }
            a();
            if (Thread.interrupted() || (aVar = this.a) == null) {
                return;
            }
            aVar.a(this);
        } catch (Throwable th) {
            mw2.o(th, "ThreadTask", "run");
            th.printStackTrace();
        }
    }
}
