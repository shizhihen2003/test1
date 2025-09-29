package defpackage;

/* loaded from: classes.dex */
public final class lh extends RuntimeException {
    private static final long serialVersionUID = -7530898992688511851L;

    public lh(Throwable th) {
        super("Unexpected exception thrown by non-Glide code", th);
    }
}
