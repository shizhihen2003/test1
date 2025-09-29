package defpackage;

import java.io.ByteArrayOutputStream;

/* loaded from: classes2.dex */
public final class ya0 extends ByteArrayOutputStream {
    public ya0(int i) {
        super(i);
    }

    public final byte[] a() {
        byte[] bArr = ((ByteArrayOutputStream) this).buf;
        rt0.e(bArr, "buf");
        return bArr;
    }
}
