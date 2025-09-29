package defpackage;

/* loaded from: classes2.dex */
public final class bx implements ey {
    public final wx a;

    public bx(wx wxVar) {
        this.a = wxVar;
    }

    @Override // defpackage.ey
    public wx getCoroutineContext() {
        return this.a;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + getCoroutineContext() + ')';
    }
}
