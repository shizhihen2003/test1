package defpackage;

import defpackage.my1;
import java.io.Serializable;

/* loaded from: classes2.dex */
public abstract class fc implements fx, hy, Serializable {
    private final fx completion;

    public fc(fx fxVar) {
        this.completion = fxVar;
    }

    public fx create(fx fxVar) {
        rt0.f(fxVar, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // defpackage.hy
    public hy getCallerFrame() {
        fx fxVar = this.completion;
        if (fxVar instanceof hy) {
            return (hy) fxVar;
        }
        return null;
    }

    public final fx getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        return wz.d(this);
    }

    public abstract Object invokeSuspend(Object obj);

    public void releaseIntercepted() {
    }

    @Override // defpackage.fx
    public final void resumeWith(Object obj) {
        Object objInvokeSuspend;
        fx fxVar = this;
        while (true) {
            xz.b(fxVar);
            fc fcVar = (fc) fxVar;
            fx fxVar2 = fcVar.completion;
            rt0.c(fxVar2);
            try {
                objInvokeSuspend = fcVar.invokeSuspend(obj);
            } catch (Throwable th) {
                my1.a aVar = my1.a;
                obj = my1.a(oy1.a(th));
            }
            if (objInvokeSuspend == ut0.c()) {
                return;
            }
            obj = my1.a(objInvokeSuspend);
            fcVar.releaseIntercepted();
            if (!(fxVar2 instanceof fc)) {
                fxVar2.resumeWith(obj);
                return;
            }
            fxVar = fxVar2;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public fx create(Object obj, fx fxVar) {
        rt0.f(fxVar, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }
}
