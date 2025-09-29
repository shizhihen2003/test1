package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* loaded from: classes2.dex */
public final class yr0 implements Iterable, jz0 {
    public final Function0 a;

    public yr0(Function0 function0) {
        rt0.f(function0, "iteratorFactory");
        this.a = function0;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new zr0((Iterator) this.a.invoke());
    }
}
