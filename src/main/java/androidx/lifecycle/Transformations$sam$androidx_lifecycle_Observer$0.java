package androidx.lifecycle;

import defpackage.ji0;
import defpackage.ki0;
import defpackage.rt0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class Transformations$sam$androidx_lifecycle_Observer$0 implements Observer, ki0 {
    private final /* synthetic */ Function1 function;

    public Transformations$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        rt0.f(function1, "function");
        this.function = function1;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof ki0)) {
            return rt0.a(getFunctionDelegate(), ((ki0) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // defpackage.ki0
    public final ji0 getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        this.function.invoke(obj);
    }
}
