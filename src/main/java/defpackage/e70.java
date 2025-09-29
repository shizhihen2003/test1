package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes2.dex */
public class e70 extends q70 {
    public e70(w70 w70Var, r70 r70Var, long j, int i) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(r70Var.a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j2 = j + (i * 16);
        this.a = w70Var.h(byteBufferAllocate, j2);
        this.b = w70Var.h(byteBufferAllocate, j2 + 8);
    }
}
