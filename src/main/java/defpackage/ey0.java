package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes2.dex */
public final class ey0 extends CancellationException {
    public final transient dy0 a;

    public ey0(String str, Throwable th, dy0 dy0Var) {
        super(str);
        this.a = dy0Var;
        if (th != null) {
            initCause(th);
        }
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ey0) {
                ey0 ey0Var = (ey0) obj;
                if (!rt0.a(ey0Var.getMessage(), getMessage()) || !rt0.a(ey0Var.a, this.a) || !rt0.a(ey0Var.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        rt0.c(message);
        int iHashCode = ((message.hashCode() * 31) + this.a.hashCode()) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + this.a;
    }
}
