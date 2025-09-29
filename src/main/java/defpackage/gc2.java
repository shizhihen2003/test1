package defpackage;

/* loaded from: classes2.dex */
public final class gc2 extends yb2 {
    public final Runnable c;

    public gc2(Runnable runnable, long j, cc2 cc2Var) {
        super(j, cc2Var);
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.c.run();
        } finally {
            this.b.a();
        }
    }

    public String toString() {
        return "Task[" + yz.a(this.c) + '@' + yz.b(this.c) + ", " + this.a + ", " + this.b + ']';
    }
}
