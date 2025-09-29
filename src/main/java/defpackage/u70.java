package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes2.dex */
public class u70 extends r70 {
    public final w70 j;

    public u70(boolean z, w70 w70Var) {
        this.a = z;
        this.j = w70Var;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(z ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.b = w70Var.g(byteBufferAllocate, 16L);
        this.c = w70Var.k(byteBufferAllocate, 28L);
        this.d = w70Var.k(byteBufferAllocate, 32L);
        this.e = w70Var.g(byteBufferAllocate, 42L);
        this.f = w70Var.g(byteBufferAllocate, 44L);
        this.g = w70Var.g(byteBufferAllocate, 46L);
        this.h = w70Var.g(byteBufferAllocate, 48L);
        this.i = w70Var.g(byteBufferAllocate, 50L);
    }

    @Override // defpackage.r70
    public q70 a(long j, int i) {
        return new d70(this.j, this, j, i);
    }

    @Override // defpackage.r70
    public s70 b(long j) {
        return new kq1(this.j, this, j);
    }

    @Override // defpackage.r70
    public t70 c(int i) {
        return new c12(this.j, this, i);
    }
}
