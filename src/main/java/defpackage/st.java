package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class st extends rt {
    public static boolean t(Collection collection, Iterable iterable) {
        rt0.f(collection, "<this>");
        rt0.f(iterable, "elements");
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        Iterator it = iterable.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z = true;
            }
        }
        return z;
    }

    public static boolean u(Collection collection, Object[] objArr) {
        rt0.f(collection, "<this>");
        rt0.f(objArr, "elements");
        return collection.addAll(b9.c(objArr));
    }

    public static Object v(List list) {
        rt0.f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(nt.h(list));
    }
}
