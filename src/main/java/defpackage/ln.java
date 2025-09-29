package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class ln {
    public static final ln b = new a().d(0).b();
    public static final ln c = new a().d(1).b();
    public LinkedHashSet a;

    public ln(LinkedHashSet linkedHashSet) {
        this.a = linkedHashSet;
    }

    public LinkedHashSet a(LinkedHashSet linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((wm) it.next()).b());
        }
        List listB = b(arrayList);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            wm wmVar = (wm) it2.next();
            if (listB.contains(wmVar.b())) {
                linkedHashSet2.add(wmVar);
            }
        }
        return linkedHashSet2;
    }

    public List b(List list) {
        List arrayList = new ArrayList(list);
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            arrayList = ((tm) it.next()).a(Collections.unmodifiableList(arrayList));
        }
        arrayList.retainAll(list);
        return arrayList;
    }

    public LinkedHashSet c() {
        return this.a;
    }

    public Integer d() {
        Iterator it = this.a.iterator();
        Integer num = null;
        while (it.hasNext()) {
            tm tmVar = (tm) it.next();
            if (tmVar instanceof k11) {
                Integer numValueOf = Integer.valueOf(((k11) tmVar).b());
                if (num == null) {
                    num = numValueOf;
                } else if (!num.equals(numValueOf)) {
                    throw new IllegalStateException("Multiple conflicting lens facing requirements exist.");
                }
            }
        }
        return num;
    }

    public wm e(LinkedHashSet linkedHashSet) {
        Iterator it = a(linkedHashSet).iterator();
        if (it.hasNext()) {
            return (wm) it.next();
        }
        throw new IllegalArgumentException("No available camera can be found");
    }

    public static final class a {
        public final LinkedHashSet a;

        public a() {
            this.a = new LinkedHashSet();
        }

        public static a c(ln lnVar) {
            return new a(lnVar.c());
        }

        public a a(tm tmVar) {
            this.a.add(tmVar);
            return this;
        }

        public ln b() {
            return new ln(this.a);
        }

        public a d(int i) {
            this.a.add(new k11(i));
            return this;
        }

        public a(LinkedHashSet linkedHashSet) {
            this.a = new LinkedHashSet(linkedHashSet);
        }
    }
}
