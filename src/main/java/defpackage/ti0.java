package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public final class ti0 implements n12 {
    public final Function0 a;
    public final Function1 b;

    public static final class a implements Iterator, jz0 {
        public Object a;
        public int b = -2;

        public a() {
        }

        private final void a() {
            Object objInvoke;
            if (this.b == -2) {
                objInvoke = ti0.this.a.invoke();
            } else {
                Function1 function1 = ti0.this.b;
                Object obj = this.a;
                rt0.c(obj);
                objInvoke = function1.invoke(obj);
            }
            this.a = objInvoke;
            this.b = objInvoke == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b < 0) {
                a();
            }
            return this.b == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.b < 0) {
                a();
            }
            if (this.b == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.a;
            rt0.d(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.b = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public ti0(Function0 function0, Function1 function1) {
        rt0.f(function0, "getInitialValue");
        rt0.f(function1, "getNextValue");
        this.a = function0;
        this.b = function1;
    }

    @Override // defpackage.n12
    public Iterator iterator() {
        return new a();
    }
}
