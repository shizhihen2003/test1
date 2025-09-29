package defpackage;

import java.util.Iterator;

/* loaded from: classes2.dex */
public final class y60 implements n12, c70 {
    public final n12 a;
    public final int b;

    public static final class a implements Iterator, jz0 {
        public final Iterator a;
        public int b;

        public a(y60 y60Var) {
            this.a = y60Var.a.iterator();
            this.b = y60Var.b;
        }

        public final void a() {
            while (this.b > 0 && this.a.hasNext()) {
                this.a.next();
                this.b--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            a();
            return this.a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public y60(n12 n12Var, int i) {
        rt0.f(n12Var, "sequence");
        this.a = n12Var;
        this.b = i;
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
    }

    @Override // defpackage.c70
    public n12 a(int i) {
        int i2 = this.b + i;
        return i2 < 0 ? new y60(this, i) : new y60(this.a, i2);
    }

    @Override // defpackage.n12
    public Iterator iterator() {
        return new a(this);
    }
}
