package defpackage;

import kotlin.jvm.internal.FunctionBase;

/* loaded from: classes2.dex */
public class wv1 {
    public iz0 a(li0 li0Var) {
        return li0Var;
    }

    public fz0 b(Class cls) {
        return new ks(cls);
    }

    public hz0 c(Class cls, String str) {
        return new hj1(cls, str);
    }

    public mz0 d(vq1 vq1Var) {
        return vq1Var;
    }

    public String e(u01 u01Var) {
        return f(u01Var);
    }

    public String f(FunctionBase functionBase) {
        String string = functionBase.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }
}
