package defpackage;

import defpackage.y81;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public class hw1 implements y81.a {
    public final List a;
    public final List b;
    public final Set c = new HashSet(3);

    public hw1(List list) {
        this.a = list;
        this.b = new ArrayList(list.size());
    }

    public final void a(y81 y81Var) {
        if (this.b.contains(y81Var)) {
            return;
        }
        if (this.c.contains(y81Var)) {
            throw new IllegalStateException("Cyclic dependency chain found: " + this.c);
        }
        this.c.add(y81Var);
        y81Var.d(this);
        this.c.remove(y81Var);
        if (this.b.contains(y81Var)) {
            return;
        }
        if (ux.class.isAssignableFrom(y81Var.getClass())) {
            this.b.add(0, y81Var);
        } else {
            this.b.add(y81Var);
        }
    }

    public List b() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            a((y81) it.next());
        }
        return this.b;
    }
}
