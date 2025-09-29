package defpackage;

import java.util.Collection;

/* loaded from: classes2.dex */
public abstract class ot extends nt {
    public static int p(Iterable iterable, int i) {
        rt0.f(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i;
    }

    public static final Integer q(Iterable iterable) {
        rt0.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return Integer.valueOf(((Collection) iterable).size());
        }
        return null;
    }
}
