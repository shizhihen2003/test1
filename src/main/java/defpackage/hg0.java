package defpackage;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public class hg0 {
    public final xp a;

    public interface a {
        void a(ja2 ja2Var);
    }

    public hg0(rr1 rr1Var) {
        this.a = (xp) rr1Var.b(xp.class);
    }

    public final void a(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ja2 ja2Var = (ja2) it.next();
            ja2Var.c().p(ja2Var);
        }
    }

    public final void b(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ja2 ja2Var = (ja2) it.next();
            ja2Var.c().q(ja2Var);
        }
    }

    public void c(ja2 ja2Var, List list, List list2, a aVar) {
        ja2 ja2Var2;
        ja2 ja2Var3;
        if (d()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = list.iterator();
            while (it.hasNext() && (ja2Var3 = (ja2) it.next()) != ja2Var) {
                linkedHashSet.add(ja2Var3);
            }
            b(linkedHashSet);
        }
        aVar.a(ja2Var);
        if (d()) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Iterator it2 = list2.iterator();
            while (it2.hasNext() && (ja2Var2 = (ja2) it2.next()) != ja2Var) {
                linkedHashSet2.add(ja2Var2);
            }
            a(linkedHashSet2);
        }
    }

    public boolean d() {
        return this.a != null;
    }
}
