package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes2.dex */
public class lq1 extends s70 {
    public lq1(w70 w70Var, r70 r70Var, long j) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(r70Var.a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j2 = r70Var.c + (j * r70Var.e);
        this.a = w70Var.k(byteBufferAllocate, j2);
        this.b = w70Var.h(byteBufferAllocate, 8 + j2);
        this.c = w70Var.h(byteBufferAllocate, 16 + j2);
        this.d = w70Var.h(byteBufferAllocate, j2 + 40);
    }
}
