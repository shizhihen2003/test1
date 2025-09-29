package defpackage;

import java.util.Iterator;

/* loaded from: classes2.dex */
public final class zr0 implements Iterator, jz0 {
    public final Iterator a;
    public int b;

    public zr0(Iterator it) {
        rt0.f(it, "iterator");
        this.a = it;
    }

    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final xr0 next() {
        int i = this.b;
        this.b = i + 1;
        if (i < 0) {
            nt.o();
        }
        return new xr0(i, this.a.next());
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
