package defpackage;

/* loaded from: classes2.dex */
public abstract class cy {
    public static final void a(wx wxVar, Throwable th) {
        try {
            zx zxVar = (zx) wxVar.get(zx.l);
            if (zxVar != null) {
                zxVar.e(wxVar, th);
            } else {
                ay.a(wxVar, th);
            }
        } catch (Throwable th2) {
            ay.a(wxVar, b(th, th2));
        }
    }

    public static final Throwable b(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        ea0.a(runtimeException, th);
        return runtimeException;
    }
}
