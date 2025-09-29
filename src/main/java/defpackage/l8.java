package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes2.dex */
public final class l8 extends x {
    public static final a d = new a(null);
    public static final Object[] e = new Object[0];
    public int a;
    public Object[] b;
    public int c;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public l8(int i) {
        Object[] objArr;
        if (i == 0) {
            objArr = e;
        } else {
            if (i <= 0) {
                throw new IllegalArgumentException("Illegal Capacity: " + i);
            }
            objArr = new Object[i];
        }
        this.b = objArr;
    }

    private final void j(int i) {
        if (i < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.b;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == e) {
            this.b = new Object[xr1.c(i, 10)];
        } else {
            h(v.Companion.e(objArr.length, i));
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        rt0.f(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        j(size() + collection.size());
        g(m(this.a + size()), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        j(size() + 1);
        int i = i(this.a);
        this.a = i;
        this.b[i] = obj;
        this.c = size() + 1;
    }

    public final void addLast(Object obj) {
        j(size() + 1);
        this.b[m(this.a + size())] = obj;
        this.c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        int iM = m(this.a + size());
        int i = this.a;
        if (i < iM) {
            b9.k(this.b, null, i, iM);
        } else if (!isEmpty()) {
            Object[] objArr = this.b;
            b9.k(objArr, null, this.a, objArr.length);
            b9.k(this.b, null, 0, iM);
        }
        this.a = 0;
        this.c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.x
    public int d() {
        return this.c;
    }

    @Override // defpackage.x
    public Object e(int i) {
        v.Companion.b(i, size());
        if (i == nt.h(this)) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        int iM = m(this.a + i);
        Object obj = this.b[iM];
        if (i < (size() >> 1)) {
            int i2 = this.a;
            if (iM >= i2) {
                Object[] objArr = this.b;
                b9.e(objArr, objArr, i2 + 1, i2, iM);
            } else {
                Object[] objArr2 = this.b;
                b9.e(objArr2, objArr2, 1, 0, iM);
                Object[] objArr3 = this.b;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i3 = this.a;
                b9.e(objArr3, objArr3, i3 + 1, i3, objArr3.length - 1);
            }
            Object[] objArr4 = this.b;
            int i4 = this.a;
            objArr4[i4] = null;
            this.a = k(i4);
        } else {
            int iM2 = m(this.a + nt.h(this));
            if (iM <= iM2) {
                Object[] objArr5 = this.b;
                b9.e(objArr5, objArr5, iM, iM + 1, iM2 + 1);
            } else {
                Object[] objArr6 = this.b;
                b9.e(objArr6, objArr6, iM, iM + 1, objArr6.length);
                Object[] objArr7 = this.b;
                objArr7[objArr7.length - 1] = objArr7[0];
                b9.e(objArr7, objArr7, 0, 1, iM2 + 1);
            }
            this.b[iM2] = null;
        }
        this.c = size() - 1;
        return obj;
    }

    public final void g(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.b.length;
        while (i < length && it.hasNext()) {
            this.b[i] = it.next();
            i++;
        }
        int i2 = this.a;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.b[i3] = it.next();
        }
        this.c = size() + collection.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        v.Companion.b(i, size());
        return this.b[m(this.a + i)];
    }

    public final void h(int i) {
        Object[] objArr = new Object[i];
        Object[] objArr2 = this.b;
        b9.e(objArr2, objArr, 0, this.a, objArr2.length);
        Object[] objArr3 = this.b;
        int length = objArr3.length;
        int i2 = this.a;
        b9.e(objArr3, objArr, length - i2, 0, i2);
        this.a = 0;
        this.b = objArr;
    }

    public final int i(int i) {
        return i == 0 ? c9.t(this.b) : i - 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i;
        int iM = m(this.a + size());
        int length = this.a;
        if (length < iM) {
            while (length < iM) {
                if (rt0.a(obj, this.b[length])) {
                    i = this.a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iM) {
            return -1;
        }
        int length2 = this.b.length;
        while (true) {
            if (length >= length2) {
                for (int i2 = 0; i2 < iM; i2++) {
                    if (rt0.a(obj, this.b[i2])) {
                        length = i2 + this.b.length;
                        i = this.a;
                    }
                }
                return -1;
            }
            if (rt0.a(obj, this.b[length])) {
                i = this.a;
                break;
            }
            length++;
        }
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    public final int k(int i) {
        if (i == c9.t(this.b)) {
            return 0;
        }
        return i + 1;
    }

    public final int l(int i) {
        return i < 0 ? i + this.b.length : i;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int iT;
        int i;
        int iM = m(this.a + size());
        int i2 = this.a;
        if (i2 < iM) {
            iT = iM - 1;
            if (i2 <= iT) {
                while (!rt0.a(obj, this.b[iT])) {
                    if (iT != i2) {
                        iT--;
                    }
                }
                i = this.a;
                return iT - i;
            }
            return -1;
        }
        if (i2 > iM) {
            int i3 = iM - 1;
            while (true) {
                if (-1 >= i3) {
                    iT = c9.t(this.b);
                    int i4 = this.a;
                    if (i4 <= iT) {
                        while (!rt0.a(obj, this.b[iT])) {
                            if (iT != i4) {
                                iT--;
                            }
                        }
                        i = this.a;
                    }
                } else {
                    if (rt0.a(obj, this.b[i3])) {
                        iT = i3 + this.b.length;
                        i = this.a;
                        break;
                    }
                    i3--;
                }
            }
        }
        return -1;
    }

    public final int m(int i) {
        Object[] objArr = this.b;
        return i >= objArr.length ? i - objArr.length : i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        int iM;
        rt0.f(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.b.length != 0) {
            int iM2 = m(this.a + size());
            int i = this.a;
            if (i < iM2) {
                iM = i;
                while (i < iM2) {
                    Object obj = this.b[i];
                    if (!collection.contains(obj)) {
                        this.b[iM] = obj;
                        iM++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                b9.k(this.b, null, iM, iM2);
            } else {
                int length = this.b.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr = this.b;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (!collection.contains(obj2)) {
                        this.b[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iM = m(i2);
                for (int i3 = 0; i3 < iM2; i3++) {
                    Object[] objArr2 = this.b;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (!collection.contains(obj3)) {
                        this.b[iM] = obj3;
                        iM = k(iM);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                this.c = l(iM - this.a);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] objArr = this.b;
        int i = this.a;
        Object obj = objArr[i];
        objArr[i] = null;
        this.a = k(i);
        this.c = size() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        int iM = m(this.a + nt.h(this));
        Object[] objArr = this.b;
        Object obj = objArr[iM];
        objArr[iM] = null;
        this.c = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        int iM;
        rt0.f(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.b.length != 0) {
            int iM2 = m(this.a + size());
            int i = this.a;
            if (i < iM2) {
                iM = i;
                while (i < iM2) {
                    Object obj = this.b[i];
                    if (collection.contains(obj)) {
                        this.b[iM] = obj;
                        iM++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                b9.k(this.b, null, iM, iM2);
            } else {
                int length = this.b.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr = this.b;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (collection.contains(obj2)) {
                        this.b[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iM = m(i2);
                for (int i3 = 0; i3 < iM2; i3++) {
                    Object[] objArr2 = this.b;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj3)) {
                        this.b[iM] = obj3;
                        iM = k(iM);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                this.c = l(iM - this.a);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        v.Companion.b(i, size());
        int iM = m(this.a + i);
        Object[] objArr = this.b;
        Object obj2 = objArr[iM];
        objArr[iM] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) throws NegativeArraySizeException {
        rt0.f(objArr, "array");
        if (objArr.length < size()) {
            objArr = z8.a(objArr, size());
        }
        int iM = m(this.a + size());
        int i = this.a;
        if (i < iM) {
            b9.g(this.b, objArr, 0, i, iM, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.b;
            b9.e(objArr2, objArr, 0, this.a, objArr2.length);
            Object[] objArr3 = this.b;
            b9.e(objArr3, objArr, objArr3.length - this.a, 0, iM);
        }
        return mt.c(size(), objArr);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        v.Companion.c(i, size());
        if (i == size()) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        j(size() + 1);
        int iM = m(this.a + i);
        if (i < ((size() + 1) >> 1)) {
            int i2 = i(iM);
            int i3 = i(this.a);
            int i4 = this.a;
            if (i2 >= i4) {
                Object[] objArr = this.b;
                objArr[i3] = objArr[i4];
                b9.e(objArr, objArr, i4, i4 + 1, i2 + 1);
            } else {
                Object[] objArr2 = this.b;
                b9.e(objArr2, objArr2, i4 - 1, i4, objArr2.length);
                Object[] objArr3 = this.b;
                objArr3[objArr3.length - 1] = objArr3[0];
                b9.e(objArr3, objArr3, 0, 1, i2 + 1);
            }
            this.b[i2] = obj;
            this.a = i3;
        } else {
            int iM2 = m(this.a + size());
            if (iM < iM2) {
                Object[] objArr4 = this.b;
                b9.e(objArr4, objArr4, iM + 1, iM, iM2);
            } else {
                Object[] objArr5 = this.b;
                b9.e(objArr5, objArr5, 1, 0, iM2);
                Object[] objArr6 = this.b;
                objArr6[0] = objArr6[objArr6.length - 1];
                b9.e(objArr6, objArr6, iM + 1, iM, objArr6.length - 1);
            }
            this.b[iM] = obj;
        }
        this.c = size() + 1;
    }

    public l8() {
        this.b = e;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection collection) {
        rt0.f(collection, "elements");
        v.Companion.c(i, size());
        if (collection.isEmpty()) {
            return false;
        }
        if (i == size()) {
            return addAll(collection);
        }
        j(size() + collection.size());
        int iM = m(this.a + size());
        int iM2 = m(this.a + i);
        int size = collection.size();
        if (i < ((size() + 1) >> 1)) {
            int i2 = this.a;
            int length = i2 - size;
            if (iM2 < i2) {
                Object[] objArr = this.b;
                b9.e(objArr, objArr, length, i2, objArr.length);
                if (size >= iM2) {
                    Object[] objArr2 = this.b;
                    b9.e(objArr2, objArr2, objArr2.length - size, 0, iM2);
                } else {
                    Object[] objArr3 = this.b;
                    b9.e(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.b;
                    b9.e(objArr4, objArr4, 0, size, iM2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.b;
                b9.e(objArr5, objArr5, length, i2, iM2);
            } else {
                Object[] objArr6 = this.b;
                length += objArr6.length;
                int i3 = iM2 - i2;
                int length2 = objArr6.length - length;
                if (length2 >= i3) {
                    b9.e(objArr6, objArr6, length, i2, iM2);
                } else {
                    b9.e(objArr6, objArr6, length, i2, i2 + length2);
                    Object[] objArr7 = this.b;
                    b9.e(objArr7, objArr7, 0, this.a + length2, iM2);
                }
            }
            this.a = length;
            g(l(iM2 - size), collection);
        } else {
            int i4 = iM2 + size;
            if (iM2 < iM) {
                int i5 = size + iM;
                Object[] objArr8 = this.b;
                if (i5 <= objArr8.length) {
                    b9.e(objArr8, objArr8, i4, iM2, iM);
                } else if (i4 >= objArr8.length) {
                    b9.e(objArr8, objArr8, i4 - objArr8.length, iM2, iM);
                } else {
                    int length3 = iM - (i5 - objArr8.length);
                    b9.e(objArr8, objArr8, 0, length3, iM);
                    Object[] objArr9 = this.b;
                    b9.e(objArr9, objArr9, i4, iM2, length3);
                }
            } else {
                Object[] objArr10 = this.b;
                b9.e(objArr10, objArr10, size, 0, iM);
                Object[] objArr11 = this.b;
                if (i4 >= objArr11.length) {
                    b9.e(objArr11, objArr11, i4 - objArr11.length, iM2, objArr11.length);
                } else {
                    b9.e(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.b;
                    b9.e(objArr12, objArr12, i4, iM2, objArr12.length - size);
                }
            }
            g(iM2, collection);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
