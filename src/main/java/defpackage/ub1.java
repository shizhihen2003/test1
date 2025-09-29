package defpackage;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public class ub1 {
    public final AtomicReference a = new AtomicReference();
    public final q8 b = new q8();

    public List a(Class cls, Class cls2, Class cls3) {
        List list;
        fc1 fc1Var = (fc1) this.a.getAndSet(null);
        if (fc1Var == null) {
            fc1Var = new fc1(cls, cls2, cls3);
        } else {
            fc1Var.a(cls, cls2, cls3);
        }
        synchronized (this.b) {
            list = (List) this.b.get(fc1Var);
        }
        this.a.set(fc1Var);
        return list;
    }

    public void b(Class cls, Class cls2, Class cls3, List list) {
        synchronized (this.b) {
            this.b.put(new fc1(cls, cls2, cls3), list);
        }
    }
}
