package defpackage;

import java.util.Queue;

/* loaded from: classes.dex */
public abstract class lc {
    public final Queue a = ck2.f(20);

    public abstract xm1 a();

    public xm1 b() {
        xm1 xm1Var = (xm1) this.a.poll();
        return xm1Var == null ? a() : xm1Var;
    }

    public void c(xm1 xm1Var) {
        if (this.a.size() < 20) {
            this.a.offer(xm1Var);
        }
    }
}
