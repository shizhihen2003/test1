package androidx.lifecycle;

import defpackage.ey;
import defpackage.my0;
import defpackage.rt0;
import defpackage.wx;
import java.io.Closeable;

/* loaded from: classes.dex */
public final class CloseableCoroutineScope implements Closeable, ey {
    private final wx coroutineContext;

    public CloseableCoroutineScope(wx wxVar) {
        rt0.f(wxVar, "context");
        this.coroutineContext = wxVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        my0.b(getCoroutineContext(), null, 1, null);
    }

    @Override // defpackage.ey
    public wx getCoroutineContext() {
        return this.coroutineContext;
    }
}
