package defpackage;

import kotlin.jvm.internal.FunctionBase;

/* loaded from: classes2.dex */
public abstract class ly1 extends ky1 implements FunctionBase {
    private final int arity;

    public ly1(int i, fx fxVar) {
        super(fxVar);
        this.arity = i;
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return this.arity;
    }

    @Override // defpackage.fc
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strF = vv1.f(this);
        rt0.e(strF, "renderLambdaToString(...)");
        return strF;
    }
}
