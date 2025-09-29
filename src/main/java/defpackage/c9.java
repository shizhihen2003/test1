package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public abstract class c9 extends b9 {
    public static final boolean o(Object[] objArr, Object obj) {
        rt0.f(objArr, "<this>");
        return v(objArr, obj) >= 0;
    }

    public static List p(Object[] objArr) {
        rt0.f(objArr, "<this>");
        return (List) q(objArr, new ArrayList());
    }

    public static Collection q(Object[] objArr, Collection collection) {
        rt0.f(objArr, "<this>");
        rt0.f(collection, "destination");
        for (Object obj : objArr) {
            if (obj != null) {
                collection.add(obj);
            }
        }
        return collection;
    }

    public static jt0 r(byte[] bArr) {
        rt0.f(bArr, "<this>");
        return new jt0(0, s(bArr));
    }

    public static final int s(byte[] bArr) {
        rt0.f(bArr, "<this>");
        return bArr.length - 1;
    }

    public static int t(Object[] objArr) {
        rt0.f(objArr, "<this>");
        return objArr.length - 1;
    }

    public static Object u(Object[] objArr, int i) {
        rt0.f(objArr, "<this>");
        if (i < 0 || i > t(objArr)) {
            return null;
        }
        return objArr[i];
    }

    public static final int v(Object[] objArr, Object obj) {
        rt0.f(objArr, "<this>");
        int i = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i < length2) {
            if (rt0.a(obj, objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static char w(char[] cArr) {
        rt0.f(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static Object x(Object[] objArr) {
        rt0.f(objArr, "<this>");
        if (objArr.length == 1) {
            return objArr[0];
        }
        return null;
    }

    public static List y(Object[] objArr) {
        rt0.f(objArr, "<this>");
        int length = objArr.length;
        return length != 0 ? length != 1 ? z(objArr) : mt.b(objArr[0]) : nt.g();
    }

    public static List z(Object[] objArr) {
        rt0.f(objArr, "<this>");
        return new ArrayList(nt.d(objArr));
    }
}
