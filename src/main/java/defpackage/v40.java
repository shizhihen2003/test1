package defpackage;

/* loaded from: classes2.dex */
public final class v40 extends jo {
    public final u40 a;

    public v40(u40 u40Var) {
        this.a = u40Var;
    }

    @Override // defpackage.ko
    public void a(Throwable th) {
        this.a.dispose();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return pi2.a;
    }

    public String toString() {
        return "DisposeOnCancel[" + this.a + ']';
    }
}
