package defpackage;

import defpackage.my1;

/* loaded from: classes2.dex */
public abstract class yz {
    public static final String a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String c(fx fxVar) {
        Object objA;
        if (fxVar instanceof l40) {
            return fxVar.toString();
        }
        try {
            my1.a aVar = my1.a;
            objA = my1.a(fxVar + '@' + b(fxVar));
        } catch (Throwable th) {
            my1.a aVar2 = my1.a;
            objA = my1.a(oy1.a(th));
        }
        if (my1.b(objA) != null) {
            objA = fxVar.getClass().getName() + '@' + b(fxVar);
        }
        return (String) objA;
    }
}
