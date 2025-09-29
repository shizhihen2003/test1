package defpackage;

import defpackage.my1;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class o12 extends p12 implements Iterator, fx, jz0 {
    public int a;
    public Object b;
    public Iterator c;
    public fx d;

    @Override // defpackage.p12
    public Object a(Object obj, fx fxVar) {
        this.b = obj;
        this.a = 3;
        this.d = fxVar;
        Object objC = ut0.c();
        if (objC == ut0.c()) {
            xz.c(fxVar);
        }
        return objC == ut0.c() ? objC : pi2.a;
    }

    public final Throwable b() {
        int i = this.a;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.a);
    }

    public final Object d() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    public final void e(fx fxVar) {
        this.d = fxVar;
    }

    @Override // defpackage.fx
    public wx getContext() {
        return p80.a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i = this.a;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw b();
                }
                Iterator it = this.c;
                rt0.c(it);
                if (it.hasNext()) {
                    this.a = 2;
                    return true;
                }
                this.c = null;
            }
            this.a = 5;
            fx fxVar = this.d;
            rt0.c(fxVar);
            this.d = null;
            my1.a aVar = my1.a;
            fxVar.resumeWith(my1.a(pi2.a));
        }
    }

    @Override // java.util.Iterator
    public Object next() throws Throwable {
        int i = this.a;
        if (i == 0 || i == 1) {
            return d();
        }
        if (i == 2) {
            this.a = 1;
            Iterator it = this.c;
            rt0.c(it);
            return it.next();
        }
        if (i != 3) {
            throw b();
        }
        this.a = 0;
        Object obj = this.b;
        this.b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // defpackage.fx
    public void resumeWith(Object obj) throws Throwable {
        oy1.b(obj);
        this.a = 4;
    }
}
