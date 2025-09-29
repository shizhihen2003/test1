package defpackage;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class ig0 {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public ig0(rr1 rr1Var, rr1 rr1Var2) {
        this.a = rr1Var2.a(md2.class);
        this.b = rr1Var.a(bo1.class);
        this.c = rr1Var.a(pv.class);
    }

    public void a(List list) {
        if (!b() || list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((r10) it.next()).c();
        }
        b41.a("ForceCloseDeferrableSurface", "deferrableSurface closed");
    }

    public boolean b() {
        return this.a || this.b || this.c;
    }
}
