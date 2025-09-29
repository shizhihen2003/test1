package defpackage;

import java.util.ArrayDeque;

/* loaded from: classes.dex */
public abstract class u8 {
    public final int a;
    public final ArrayDeque b;
    public final Object c = new Object();
    public final ry1 d;

    public u8(int i, ry1 ry1Var) {
        this.a = i;
        this.b = new ArrayDeque(i);
        this.d = ry1Var;
    }

    public Object a() {
        Object objRemoveLast;
        synchronized (this.c) {
            objRemoveLast = this.b.removeLast();
        }
        return objRemoveLast;
    }

    public void b(Object obj) {
        Object objA;
        synchronized (this.c) {
            try {
                objA = this.b.size() >= this.a ? a() : null;
                this.b.addFirst(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        ry1 ry1Var = this.d;
        if (ry1Var == null || objA == null) {
            return;
        }
        ry1Var.a(objA);
    }

    public boolean c() {
        boolean zIsEmpty;
        synchronized (this.c) {
            zIsEmpty = this.b.isEmpty();
        }
        return zIsEmpty;
    }
}
