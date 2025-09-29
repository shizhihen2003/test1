package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class xv implements n12 {
    public final AtomicReference a;

    public xv(n12 n12Var) {
        rt0.f(n12Var, "sequence");
        this.a = new AtomicReference(n12Var);
    }

    @Override // defpackage.n12
    public Iterator iterator() {
        n12 n12Var = (n12) this.a.getAndSet(null);
        if (n12Var != null) {
            return n12Var.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
