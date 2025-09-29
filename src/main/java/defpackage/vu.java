package defpackage;

import defpackage.my1;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public abstract class vu {
    public static final Object a(Object obj, fx fxVar) {
        if (!(obj instanceof ru)) {
            return my1.a(obj);
        }
        my1.a aVar = my1.a;
        return my1.a(oy1.a(((ru) obj).a));
    }

    public static final Object b(Object obj, mo moVar) {
        Throwable thB = my1.b(obj);
        return thB == null ? obj : new ru(thB, false, 2, null);
    }

    public static final Object c(Object obj, Function1 function1) {
        Throwable thB = my1.b(obj);
        return thB == null ? function1 != null ? new su(obj, function1) : obj : new ru(thB, false, 2, null);
    }

    public static /* synthetic */ Object d(Object obj, Function1 function1, int i, Object obj2) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        return c(obj, function1);
    }
}
