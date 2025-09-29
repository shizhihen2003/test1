package defpackage;

import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public class w21 {
    public static final v21 c = new v21(Object.class, Object.class, Object.class, Collections.singletonList(new e00(Object.class, Object.class, Object.class, Collections.emptyList(), new ti2(), null)), null);
    public final q8 a = new q8();
    public final AtomicReference b = new AtomicReference();

    public v21 a(Class cls, Class cls2, Class cls3) {
        v21 v21Var;
        fc1 fc1VarB = b(cls, cls2, cls3);
        synchronized (this.a) {
            v21Var = (v21) this.a.get(fc1VarB);
        }
        this.b.set(fc1VarB);
        return v21Var;
    }

    public final fc1 b(Class cls, Class cls2, Class cls3) {
        fc1 fc1Var = (fc1) this.b.getAndSet(null);
        if (fc1Var == null) {
            fc1Var = new fc1();
        }
        fc1Var.a(cls, cls2, cls3);
        return fc1Var;
    }

    public boolean c(v21 v21Var) {
        return c.equals(v21Var);
    }

    public void d(Class cls, Class cls2, Class cls3, v21 v21Var) {
        synchronized (this.a) {
            q8 q8Var = this.a;
            fc1 fc1Var = new fc1(cls, cls2, cls3);
            if (v21Var == null) {
                v21Var = c;
            }
            q8Var.put(fc1Var, v21Var);
        }
    }
}
