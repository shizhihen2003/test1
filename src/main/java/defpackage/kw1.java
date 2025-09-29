package defpackage;

/* loaded from: classes2.dex */
public final class kw1 extends jd {
    public final q31 a;

    public kw1(q31 q31Var) {
        this.a = q31Var;
    }

    @Override // defpackage.ko
    public void a(Throwable th) {
        this.a.t();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return pi2.a;
    }

    public String toString() {
        return "RemoveOnCancel[" + this.a + ']';
    }
}
