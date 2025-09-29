package defpackage;

/* loaded from: classes2.dex */
public final class n10 extends e02 {
    public static final n10 g = new n10();

    public n10() {
        super(jc2.b, jc2.c, jc2.d, "DefaultDispatcher");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // defpackage.yx
    public String toString() {
        return "Dispatchers.Default";
    }
}
