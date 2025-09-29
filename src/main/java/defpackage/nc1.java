package defpackage;

import android.util.ArrayMap;
import defpackage.ov;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class nc1 extends si1 implements mc1 {
    public static final ov.c D = ov.c.OPTIONAL;

    public nc1(TreeMap treeMap) {
        super(treeMap);
    }

    public static nc1 P() {
        return new nc1(new TreeMap(si1.B));
    }

    public static nc1 Q(ov ovVar) {
        TreeMap treeMap = new TreeMap(si1.B);
        for (ov.a aVar : ovVar.d()) {
            Set<ov.c> setB = ovVar.b(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (ov.c cVar : setB) {
                arrayMap.put(cVar, ovVar.a(aVar, cVar));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new nc1(treeMap);
    }

    @Override // defpackage.mc1
    public void C(ov.a aVar, ov.c cVar, Object obj) {
        Map map = (Map) this.A.get(aVar);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            this.A.put(aVar, arrayMap);
            arrayMap.put(cVar, obj);
            return;
        }
        ov.c cVar2 = (ov.c) Collections.min(map.keySet());
        if (Objects.equals(map.get(cVar2), obj) || !ov.x(cVar2, cVar)) {
            map.put(cVar, obj);
            return;
        }
        throw new IllegalArgumentException("Option values conflicts: " + aVar.c() + ", existing value (" + cVar2 + ")=" + map.get(cVar2) + ", conflicting (" + cVar + ")=" + obj);
    }

    public Object R(ov.a aVar) {
        return this.A.remove(aVar);
    }

    @Override // defpackage.mc1
    public void o(ov.a aVar, Object obj) {
        C(aVar, D, obj);
    }
}
