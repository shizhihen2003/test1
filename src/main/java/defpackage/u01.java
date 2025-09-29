package defpackage;

import java.io.Serializable;
import kotlin.jvm.internal.FunctionBase;

/* loaded from: classes2.dex */
public abstract class u01 implements FunctionBase, Serializable {
    private final int arity;

    public u01(int i) {
        this.arity = i;
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        String strE = vv1.e(this);
        rt0.e(strE, "renderLambdaToString(...)");
        return strE;
    }
}
