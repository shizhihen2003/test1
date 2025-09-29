package defpackage;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class ry2 extends n23 {
    public ry2(ByteBuffer byteBuffer) {
        super(byteBuffer);
    }

    @Override // defpackage.n23
    public final int b(CharSequence charSequence) {
        try {
            return super.b(charSequence);
        } catch (Throwable th) {
            f03.a(th);
            return super.b("");
        }
    }
}
