package defpackage;

import java.util.ArrayDeque;
import java.util.Queue;

/* loaded from: classes3.dex */
public abstract class kc {
    public final Queue a = b(20);

    public static Queue b(int i) {
        return new ArrayDeque(i);
    }

    public abstract wm1 a();

    public wm1 c() {
        wm1 wm1Var = (wm1) this.a.poll();
        return wm1Var == null ? a() : wm1Var;
    }

    public void d(wm1 wm1Var) {
        if (this.a.size() < 20) {
            this.a.offer(wm1Var);
        }
    }
}
