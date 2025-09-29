package defpackage;

import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes2.dex */
public final class xa2 implements a11, Serializable {
    public Function0 a;
    public volatile Object b;
    public final Object c;

    public xa2(Function0 function0, Object obj) {
        rt0.f(function0, "initializer");
        this.a = function0;
        this.b = ci2.a;
        this.c = obj == null ? this : obj;
    }

    private final Object writeReplace() {
        return new cs0(getValue());
    }

    public boolean a() {
        return this.b != ci2.a;
    }

    @Override // defpackage.a11
    public Object getValue() {
        Object objInvoke;
        Object obj = this.b;
        ci2 ci2Var = ci2.a;
        if (obj != ci2Var) {
            return obj;
        }
        synchronized (this.c) {
            objInvoke = this.b;
            if (objInvoke == ci2Var) {
                Function0 function0 = this.a;
                rt0.c(function0);
                objInvoke = function0.invoke();
                this.b = objInvoke;
                this.a = null;
            }
        }
        return objInvoke;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ xa2(Function0 function0, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, (i & 2) != 0 ? null : obj);
    }
}
