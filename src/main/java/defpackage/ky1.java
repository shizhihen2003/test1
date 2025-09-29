package defpackage;

/* loaded from: classes2.dex */
public abstract class ky1 extends fc {
    public ky1(fx fxVar) {
        super(fxVar);
        if (fxVar != null && fxVar.getContext() != p80.a) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext".toString());
        }
    }

    @Override // defpackage.fx
    public wx getContext() {
        return p80.a;
    }
}
