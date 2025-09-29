package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public abstract class u implements Iterator, jz0 {
    public q62 a = q62.b;
    public Object b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[q62.values().length];
            try {
                iArr[q62.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[q62.a.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public abstract void a();

    public final void b() {
        this.a = q62.c;
    }

    public final void c(Object obj) {
        this.b = obj;
        this.a = q62.a;
    }

    public final boolean d() {
        this.a = q62.d;
        a();
        return this.a == q62.a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        q62 q62Var = this.a;
        if (q62Var == q62.d) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i = a.a[q62Var.ordinal()];
        if (i == 1) {
            return false;
        }
        if (i != 2) {
            return d();
        }
        return true;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.a = q62.b;
        return this.b;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
