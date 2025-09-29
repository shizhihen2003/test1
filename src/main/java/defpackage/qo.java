package defpackage;

import defpackage.my1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public abstract class qo {
    public static final void a(fx fxVar, Throwable th) throws Throwable {
        my1.a aVar = my1.a;
        fxVar.resumeWith(my1.a(oy1.a(th)));
        throw th;
    }

    public static final void b(fx fxVar, fx fxVar2) throws Throwable {
        try {
            fx fxVarB = tt0.b(fxVar);
            my1.a aVar = my1.a;
            m40.c(fxVarB, my1.a(pi2.a), null, 2, null);
        } catch (Throwable th) {
            a(fxVar2, th);
        }
    }

    public static final void c(Function2 function2, Object obj, fx fxVar, Function1 function1) throws Throwable {
        try {
            fx fxVarB = tt0.b(tt0.a(function2, obj, fxVar));
            my1.a aVar = my1.a;
            m40.b(fxVarB, my1.a(pi2.a), function1);
        } catch (Throwable th) {
            a(fxVar, th);
        }
    }

    public static /* synthetic */ void d(Function2 function2, Object obj, fx fxVar, Function1 function1, int i, Object obj2) throws Throwable {
        if ((i & 4) != 0) {
            function1 = null;
        }
        c(function2, obj, fxVar, function1);
    }
}
