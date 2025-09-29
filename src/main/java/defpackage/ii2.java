package defpackage;

/* loaded from: classes2.dex */
public final class ii2 extends yx {
    public static final ii2 a = new ii2();

    @Override // defpackage.yx
    public void dispatch(wx wxVar, Runnable runnable) {
        df2.a(wxVar.get(sq2.a));
        throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
    }

    @Override // defpackage.yx
    public boolean isDispatchNeeded(wx wxVar) {
        return false;
    }

    @Override // defpackage.yx
    public yx limitedParallelism(int i) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // defpackage.yx
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
