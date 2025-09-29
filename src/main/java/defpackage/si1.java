package defpackage;

import android.util.ArrayMap;
import defpackage.ov;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* loaded from: classes.dex */
public class si1 implements ov {
    public static final Comparator B;
    public static final si1 C;
    public final TreeMap A;

    static {
        Comparator comparator = new Comparator() { // from class: ri1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return si1.O((ov.a) obj, (ov.a) obj2);
            }
        };
        B = comparator;
        C = new si1(new TreeMap(comparator));
    }

    public si1(TreeMap treeMap) {
        this.A = treeMap;
    }

    public static si1 M() {
        return C;
    }

    public static si1 N(ov ovVar) {
        if (si1.class.equals(ovVar.getClass())) {
            return (si1) ovVar;
        }
        TreeMap treeMap = new TreeMap(B);
        for (ov.a aVar : ovVar.d()) {
            Set<ov.c> setB = ovVar.b(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (ov.c cVar : setB) {
                arrayMap.put(cVar, ovVar.a(aVar, cVar));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new si1(treeMap);
    }

    public static /* synthetic */ int O(ov.a aVar, ov.a aVar2) {
        return aVar.c().compareTo(aVar2.c());
    }

    @Override // defpackage.ov
    public Object a(ov.a aVar, ov.c cVar) {
        Map map = (Map) this.A.get(aVar);
        if (map == null) {
            throw new IllegalArgumentException("Option does not exist: " + aVar);
        }
        if (map.containsKey(cVar)) {
            return map.get(cVar);
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar + " with priority=" + cVar);
    }

    @Override // defpackage.ov
    public Set b(ov.a aVar) {
        Map map = (Map) this.A.get(aVar);
        return map == null ? Collections.emptySet() : Collections.unmodifiableSet(map.keySet());
    }

    @Override // defpackage.ov
    public Object c(ov.a aVar, Object obj) {
        try {
            return f(aVar);
        } catch (IllegalArgumentException unused) {
            return obj;
        }
    }

    @Override // defpackage.ov
    public Set d() {
        return Collections.unmodifiableSet(this.A.keySet());
    }

    @Override // defpackage.ov
    public void e(String str, ov.b bVar) {
        for (Map.Entry entry : this.A.tailMap(ov.a.a(str, Void.class)).entrySet()) {
            if (!((ov.a) entry.getKey()).c().startsWith(str) || !bVar.a((ov.a) entry.getKey())) {
                return;
            }
        }
    }

    @Override // defpackage.ov
    public Object f(ov.a aVar) {
        Map map = (Map) this.A.get(aVar);
        if (map != null) {
            return map.get((ov.c) Collections.min(map.keySet()));
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }

    @Override // defpackage.ov
    public boolean g(ov.a aVar) {
        return this.A.containsKey(aVar);
    }

    @Override // defpackage.ov
    public ov.c h(ov.a aVar) {
        Map map = (Map) this.A.get(aVar);
        if (map != null) {
            return (ov.c) Collections.min(map.keySet());
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }
}
