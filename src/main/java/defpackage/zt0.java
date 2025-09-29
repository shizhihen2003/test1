package defpackage;

import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public final class zt0 extends jo {
    public final Function1 a;

    public zt0(Function1 function1) {
        this.a = function1;
    }

    @Override // defpackage.ko
    public void a(Throwable th) {
        this.a.invoke(th);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return pi2.a;
    }

    public String toString() {
        return "InvokeOnCancel[" + yz.a(this.a) + '@' + yz.b(this) + ']';
    }
}
