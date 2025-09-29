package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public abstract class kg1 {
    public boolean a;
    public CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public dw c;

    public kg1(boolean z) {
        this.a = z;
    }

    public void a(lo loVar) {
        this.b.add(loVar);
    }

    public abstract void b();

    public final boolean c() {
        return this.a;
    }

    public final void d() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((lo) it.next()).cancel();
        }
    }

    public void e(lo loVar) {
        this.b.remove(loVar);
    }

    public final void f(boolean z) {
        this.a = z;
        dw dwVar = this.c;
        if (dwVar != null) {
            dwVar.accept(Boolean.valueOf(z));
        }
    }

    public void g(dw dwVar) {
        this.c = dwVar;
    }
}
