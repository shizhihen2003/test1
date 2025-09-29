package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes2.dex */
public class v70 extends r70 {
    public final w70 j;

    public v70(boolean z, w70 w70Var) {
        this.a = z;
        this.j = w70Var;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(z ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.b = w70Var.g(byteBufferAllocate, 16L);
        this.c = w70Var.h(byteBufferAllocate, 32L);
        this.d = w70Var.h(byteBufferAllocate, 40L);
        this.e = w70Var.g(byteBufferAllocate, 54L);
        this.f = w70Var.g(byteBufferAllocate, 56L);
        this.g = w70Var.g(byteBufferAllocate, 58L);
        this.h = w70Var.g(byteBufferAllocate, 60L);
        this.i = w70Var.g(byteBufferAllocate, 62L);
    }

    @Override // defpackage.r70
    public q70 a(long j, int i) {
        return new e70(this.j, this, j, i);
    }

    @Override // defpackage.r70
    public s70 b(long j) {
        return new lq1(this.j, this, j);
    }

    @Override // defpackage.r70
    public t70 c(int i) {
        return new d12(this.j, this, i);
    }
}
