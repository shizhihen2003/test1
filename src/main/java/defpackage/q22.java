package defpackage;

import java.util.Set;

/* loaded from: classes2.dex */
public abstract class q22 extends p22 {
    public static Set b() {
        return v80.a;
    }

    public static final Set c(Set set) {
        rt0.f(set, "<this>");
        int size = set.size();
        return size != 0 ? size != 1 ? set : p22.a(set.iterator().next()) : b();
    }
}
