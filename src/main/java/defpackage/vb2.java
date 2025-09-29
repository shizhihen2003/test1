package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class vb2 implements p11 {
    public final Set a = Collections.newSetFromMap(new WeakHashMap());

    @Override // defpackage.p11
    public void a() {
        Iterator it = ck2.j(this.a).iterator();
        while (it.hasNext()) {
            ((rb2) it.next()).a();
        }
    }

    public void c() {
        this.a.clear();
    }

    public List g() {
        return ck2.j(this.a);
    }

    @Override // defpackage.p11
    public void i() {
        Iterator it = ck2.j(this.a).iterator();
        while (it.hasNext()) {
            ((rb2) it.next()).i();
        }
    }

    public void m(rb2 rb2Var) {
        this.a.add(rb2Var);
    }

    public void n(rb2 rb2Var) {
        this.a.remove(rb2Var);
    }

    @Override // defpackage.p11
    public void onStart() {
        Iterator it = ck2.j(this.a).iterator();
        while (it.hasNext()) {
            ((rb2) it.next()).onStart();
        }
    }
}
