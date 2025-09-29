package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public final class me0 implements n12 {
    public final n12 a;
    public final boolean b;
    public final Function1 c;

    public static final class a implements Iterator, jz0 {
        public final Iterator a;
        public int b = -1;
        public Object c;

        public a() {
            this.a = me0.this.a.iterator();
        }

        public final void a() {
            while (this.a.hasNext()) {
                Object next = this.a.next();
                if (((Boolean) me0.this.c.invoke(next)).booleanValue() == me0.this.b) {
                    this.c = next;
                    this.b = 1;
                    return;
                }
            }
            this.b = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b == -1) {
                a();
            }
            return this.b == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.b == -1) {
                a();
            }
            if (this.b == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.c;
            this.c = null;
            this.b = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public me0(n12 n12Var, boolean z, Function1 function1) {
        rt0.f(n12Var, "sequence");
        rt0.f(function1, "predicate");
        this.a = n12Var;
        this.b = z;
        this.c = function1;
    }

    @Override // defpackage.n12
    public Iterator iterator() {
        return new a();
    }
}
