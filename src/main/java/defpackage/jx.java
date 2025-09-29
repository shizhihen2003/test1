package defpackage;

import defpackage.my1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public abstract class jx {
    public static final void a(Function2 function2, Object obj, fx fxVar) {
        rt0.f(function2, "<this>");
        rt0.f(fxVar, "completion");
        fx fxVarB = tt0.b(tt0.a(function2, obj, fxVar));
        my1.a aVar = my1.a;
        fxVarB.resumeWith(my1.a(pi2.a));
    }
}
