package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes2.dex */
public class d12 extends t70 {
    public d12(w70 w70Var, r70 r70Var, int i) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(r70Var.a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.a = w70Var.k(byteBufferAllocate, r70Var.d + (i * r70Var.g) + 44);
    }
}
