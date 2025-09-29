package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class nt extends mt {
    public static final Collection d(Object[] objArr) {
        rt0.f(objArr, "<this>");
        return new j8(objArr, false);
    }

    public static final int e(List list, Comparable comparable, int i, int i2) {
        rt0.f(list, "<this>");
        m(list.size(), i, i2);
        int i3 = i2 - 1;
        while (i <= i3) {
            int i4 = (i + i3) >>> 1;
            int iA = ju.a((Comparable) list.get(i4), comparable);
            if (iA < 0) {
                i = i4 + 1;
            } else {
                if (iA <= 0) {
                    return i4;
                }
                i3 = i4 - 1;
            }
        }
        return -(i + 1);
    }

    public static /* synthetic */ int f(List list, Comparable comparable, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = list.size();
        }
        return e(list, comparable, i, i2);
    }

    public static List g() {
        return r80.a;
    }

    public static int h(List list) {
        rt0.f(list, "<this>");
        return list.size() - 1;
    }

    public static List i(Object... objArr) {
        rt0.f(objArr, "elements");
        return objArr.length > 0 ? b9.c(objArr) : g();
    }

    public static List j(Object... objArr) {
        rt0.f(objArr, "elements");
        return c9.p(objArr);
    }

    public static List k(Object... objArr) {
        rt0.f(objArr, "elements");
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new j8(objArr, true));
    }

    public static final List l(List list) {
        rt0.f(list, "<this>");
        int size = list.size();
        return size != 0 ? size != 1 ? list : mt.b(list.get(0)) : g();
    }

    public static final void m(int i, int i2, int i3) {
        if (i2 > i3) {
            throw new IllegalArgumentException("fromIndex (" + i2 + ") is greater than toIndex (" + i3 + ").");
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i2 + ") is less than zero.");
        }
        if (i3 <= i) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i3 + ") is greater than size (" + i + ").");
    }

    public static void n() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void o() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
