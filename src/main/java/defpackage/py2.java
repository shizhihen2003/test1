package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public abstract class py2 {
    public ry2 a;
    public ByteBuffer b;

    public py2(int i) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
        this.b = byteBufferAllocate;
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        this.a = new ry2(this.b);
    }

    public final py2 a() {
        this.a.c(this.b);
        return this;
    }
}
