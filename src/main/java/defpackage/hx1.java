package defpackage;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class hx1 {
    public final Set a = Collections.newSetFromMap(new WeakHashMap());
    public final Set b = new HashSet();
    public boolean c;

    public boolean a(vw1 vw1Var) {
        boolean z = true;
        if (vw1Var == null) {
            return true;
        }
        boolean zRemove = this.a.remove(vw1Var);
        if (!this.b.remove(vw1Var) && !zRemove) {
            z = false;
        }
        if (z) {
            vw1Var.clear();
        }
        return z;
    }

    public void b() {
        Iterator it = ck2.j(this.a).iterator();
        while (it.hasNext()) {
            a((vw1) it.next());
        }
        this.b.clear();
    }

    public void c() {
        this.c = true;
        for (vw1 vw1Var : ck2.j(this.a)) {
            if (vw1Var.isRunning() || vw1Var.k()) {
                vw1Var.clear();
                this.b.add(vw1Var);
            }
        }
    }

    public void d() {
        this.c = true;
        for (vw1 vw1Var : ck2.j(this.a)) {
            if (vw1Var.isRunning()) {
                vw1Var.e();
                this.b.add(vw1Var);
            }
        }
    }

    public void e() {
        for (vw1 vw1Var : ck2.j(this.a)) {
            if (!vw1Var.k() && !vw1Var.i()) {
                vw1Var.clear();
                if (this.c) {
                    this.b.add(vw1Var);
                } else {
                    vw1Var.j();
                }
            }
        }
    }

    public void f() {
        this.c = false;
        for (vw1 vw1Var : ck2.j(this.a)) {
            if (!vw1Var.k() && !vw1Var.isRunning()) {
                vw1Var.j();
            }
        }
        this.b.clear();
    }

    public void g(vw1 vw1Var) {
        this.a.add(vw1Var);
        if (!this.c) {
            vw1Var.j();
        } else {
            vw1Var.clear();
            this.b.add(vw1Var);
        }
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.a.size() + ", isPaused=" + this.c + "}";
    }
}
