package defpackage;

/* loaded from: classes.dex */
public class bc2 {
    public final wb2 a = new wb2();

    public wb2 a() {
        return this.a;
    }

    public void b() {
        if (!e()) {
            throw new IllegalStateException("Cannot cancel a completed task.");
        }
    }

    public void c(Exception exc) {
        if (!f(exc)) {
            throw new IllegalStateException("Cannot set the error on a completed task.");
        }
    }

    public void d(Object obj) {
        if (!g(obj)) {
            throw new IllegalStateException("Cannot set the result of a completed task.");
        }
    }

    public boolean e() {
        return this.a.t();
    }

    public boolean f(Exception exc) {
        return this.a.u(exc);
    }

    public boolean g(Object obj) {
        return this.a.v(obj);
    }
}
