package defpackage;

import defpackage.my1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public abstract class mi2 {
    public static final void a(Function2 function2, Object obj, fx fxVar) {
        fx fxVarA = xz.a(fxVar);
        try {
            wx context = fxVar.getContext();
            Object objC = ud2.c(context, null);
            try {
                Object objInvoke = ((Function2) yg2.b(function2, 2)).invoke(obj, fxVarA);
                if (objInvoke != ut0.c()) {
                    fxVarA.resumeWith(my1.a(objInvoke));
                }
            } finally {
                ud2.a(context, objC);
            }
        } catch (Throwable th) {
            my1.a aVar = my1.a;
            fxVarA.resumeWith(my1.a(oy1.a(th)));
        }
    }

    public static final Object b(h02 h02Var, Object obj, Function2 function2) {
        Object ruVar;
        Object objA0;
        try {
            ruVar = ((Function2) yg2.b(function2, 2)).invoke(obj, h02Var);
        } catch (Throwable th) {
            ruVar = new ru(th, false, 2, null);
        }
        if (ruVar != ut0.c() && (objA0 = h02Var.a0(ruVar)) != py0.b) {
            if (objA0 instanceof ru) {
                throw ((ru) objA0).a;
            }
            return py0.h(objA0);
        }
        return ut0.c();
    }
}
