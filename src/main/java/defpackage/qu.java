package defpackage;

/* loaded from: classes2.dex */
public final class qu implements fx {
    public static final qu a = new qu();

    @Override // defpackage.fx
    public wx getContext() {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    @Override // defpackage.fx
    public void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
