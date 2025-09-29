package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class l81 extends k81 {
    public static Map d() {
        s80 s80Var = s80.a;
        rt0.d(s80Var, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return s80Var;
    }

    public static Map e(mj1... mj1VarArr) {
        rt0.f(mj1VarArr, "pairs");
        return mj1VarArr.length > 0 ? m(mj1VarArr, new LinkedHashMap(k81.a(mj1VarArr.length))) : d();
    }

    public static Map f(mj1... mj1VarArr) {
        rt0.f(mj1VarArr, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(k81.a(mj1VarArr.length));
        i(linkedHashMap, mj1VarArr);
        return linkedHashMap;
    }

    public static final Map g(Map map) {
        rt0.f(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? map : k81.c(map) : d();
    }

    public static final void h(Map map, Iterable iterable) {
        rt0.f(map, "<this>");
        rt0.f(iterable, "pairs");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            mj1 mj1Var = (mj1) it.next();
            map.put(mj1Var.a(), mj1Var.b());
        }
    }

    public static final void i(Map map, mj1[] mj1VarArr) {
        rt0.f(map, "<this>");
        rt0.f(mj1VarArr, "pairs");
        for (mj1 mj1Var : mj1VarArr) {
            map.put(mj1Var.a(), mj1Var.b());
        }
    }

    public static Map j(Iterable iterable) {
        rt0.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return g(k(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return d();
        }
        if (size != 1) {
            return k(iterable, new LinkedHashMap(k81.a(collection.size())));
        }
        return k81.b((mj1) (iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next()));
    }

    public static final Map k(Iterable iterable, Map map) {
        rt0.f(iterable, "<this>");
        rt0.f(map, "destination");
        h(map, iterable);
        return map;
    }

    public static Map l(Map map) {
        rt0.f(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? n(map) : k81.c(map) : d();
    }

    public static final Map m(mj1[] mj1VarArr, Map map) {
        rt0.f(mj1VarArr, "<this>");
        rt0.f(map, "destination");
        i(map, mj1VarArr);
        return map;
    }

    public static Map n(Map map) {
        rt0.f(map, "<this>");
        return new LinkedHashMap(map);
    }
}
