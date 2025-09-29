package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes2.dex */
public abstract /* synthetic */ class cr {
    public static final void a(fv1 fv1Var, Throwable th) {
        if (th != null) {
            cancellationExceptionA = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionA == null) {
                cancellationExceptionA = ca0.a("Channel was consumed, consumer had failed", th);
            }
        }
        fv1Var.b(cancellationExceptionA);
    }
}
