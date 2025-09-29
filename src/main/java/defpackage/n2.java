package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class n2 implements n11 {
    public final Set a = Collections.newSetFromMap(new WeakHashMap());
    public boolean b;
    public boolean c;

    @Override // defpackage.n11
    public void a(p11 p11Var) {
        this.a.remove(p11Var);
    }

    @Override // defpackage.n11
    public void b(p11 p11Var) {
        this.a.add(p11Var);
        if (this.c) {
            p11Var.a();
        } else if (this.b) {
            p11Var.onStart();
        } else {
            p11Var.i();
        }
    }

    public void c() {
        this.c = true;
        Iterator it = ck2.j(this.a).iterator();
        while (it.hasNext()) {
            ((p11) it.next()).a();
        }
    }

    public void d() {
        this.b = true;
        Iterator it = ck2.j(this.a).iterator();
        while (it.hasNext()) {
            ((p11) it.next()).onStart();
        }
    }

    public void e() {
        this.b = false;
        Iterator it = ck2.j(this.a).iterator();
        while (it.hasNext()) {
            ((p11) it.next()).i();
        }
    }
}
