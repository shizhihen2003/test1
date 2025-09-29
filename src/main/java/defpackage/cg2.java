package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public final class cg2 implements n12 {
    public final n12 a;
    public final Function1 b;

    public static final class a implements Iterator, jz0 {
        public final Iterator a;

        public a() {
            this.a = cg2.this.a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return cg2.this.b.invoke(this.a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public cg2(n12 n12Var, Function1 function1) {
        rt0.f(n12Var, "sequence");
        rt0.f(function1, "transformer");
        this.a = n12Var;
        this.b = function1;
    }

    @Override // defpackage.n12
    public Iterator iterator() {
        return new a();
    }
}
