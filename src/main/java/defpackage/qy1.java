package defpackage;

import java.util.Comparator;

/* loaded from: classes2.dex */
public final class qy1 implements Comparator {
    public static final qy1 a = new qy1();

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        rt0.f(comparable, "a");
        rt0.f(comparable2, "b");
        return comparable2.compareTo(comparable);
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        return ed1.a;
    }
}
