package defpackage;

/* loaded from: classes2.dex */
public final class v30 extends RuntimeException {
    public final wx a;

    public v30(wx wxVar) {
        this.a = wxVar;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return this.a.toString();
    }
}
