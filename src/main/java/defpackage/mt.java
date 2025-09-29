package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class mt {
    public static final Object[] a(Object[] objArr, boolean z) {
        rt0.f(objArr, "<this>");
        if (z && rt0.a(objArr.getClass(), Object[].class)) {
            return objArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length, Object[].class);
        rt0.e(objArrCopyOf, "copyOf(...)");
        return objArrCopyOf;
    }

    public static List b(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        rt0.e(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static final Object[] c(int i, Object[] objArr) {
        rt0.f(objArr, "array");
        if (i < objArr.length) {
            objArr[i] = null;
        }
        return objArr;
    }
}
