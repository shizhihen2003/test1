package defpackage;

import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public final class bu0 extends ny0 {
    public final Function1 e;

    public bu0(Function1 function1) {
        this.e = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        y((Throwable) obj);
        return pi2.a;
    }

    @Override // defpackage.tu
    public void y(Throwable th) {
        this.e.invoke(th);
    }
}
