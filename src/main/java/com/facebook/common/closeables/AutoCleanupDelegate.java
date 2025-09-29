package com.facebook.common.closeables;

import defpackage.nz0;
import defpackage.pi2;
import defpackage.rt0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes.dex */
public class AutoCleanupDelegate<T> {
    private final Function1<T, pi2> cleanupFunction;
    private T currentValue;

    /* JADX WARN: Multi-variable type inference failed */
    public AutoCleanupDelegate(T t, Function1<? super T, pi2> function1) {
        rt0.f(function1, "cleanupFunction");
        this.currentValue = t;
        this.cleanupFunction = function1;
    }

    public T getValue(Object obj, nz0 nz0Var) {
        rt0.f(nz0Var, "property");
        return this.currentValue;
    }

    public void setValue(Object obj, nz0 nz0Var, T t) {
        rt0.f(nz0Var, "property");
        T t2 = this.currentValue;
        if (t2 != null && t2 != t) {
            this.cleanupFunction.invoke(t2);
        }
        this.currentValue = t;
    }

    public /* synthetic */ AutoCleanupDelegate(Object obj, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : obj, function1);
    }
}
