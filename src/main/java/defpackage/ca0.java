package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes2.dex */
public abstract class ca0 {
    public static final CancellationException a(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }
}
