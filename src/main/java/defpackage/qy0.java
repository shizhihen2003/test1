package defpackage;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class qy0 {
    public final Map a = new HashMap();
    public final Map b = new HashMap();

    public d90 a(oz0 oz0Var, boolean z) {
        return (d90) b(z).get(oz0Var);
    }

    public final Map b(boolean z) {
        return z ? this.b : this.a;
    }

    public void c(oz0 oz0Var, d90 d90Var) {
        b(d90Var.p()).put(oz0Var, d90Var);
    }

    public void d(oz0 oz0Var, d90 d90Var) {
        Map mapB = b(d90Var.p());
        if (d90Var.equals(mapB.get(oz0Var))) {
            mapB.remove(oz0Var);
        }
    }
}
