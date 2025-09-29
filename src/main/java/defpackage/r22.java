package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes2.dex */
public abstract class r22 extends q22 {
    public static Set d(Set set, Iterable iterable) {
        int size;
        rt0.f(set, "<this>");
        rt0.f(iterable, "elements");
        Integer numQ = ot.q(iterable);
        if (numQ != null) {
            size = set.size() + numQ.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(k81.a(size));
        linkedHashSet.addAll(set);
        st.t(linkedHashSet, iterable);
        return linkedHashSet;
    }
}
