package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public final class bb1 extends gb2 {
    public static bb1 h(ByteBuffer byteBuffer) {
        return i(byteBuffer, new bb1());
    }

    public static bb1 i(ByteBuffer byteBuffer, bb1 bb1Var) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return bb1Var.f(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public bb1 f(int i, ByteBuffer byteBuffer) {
        g(i, byteBuffer);
        return this;
    }

    public void g(int i, ByteBuffer byteBuffer) {
        c(i, byteBuffer);
    }

    public ab1 j(ab1 ab1Var, int i) {
        int iB = b(6);
        if (iB != 0) {
            return ab1Var.f(a(d(iB) + (i * 4)), this.b);
        }
        return null;
    }

    public int k() {
        int iB = b(6);
        if (iB != 0) {
            return e(iB);
        }
        return 0;
    }

    public int l() {
        int iB = b(4);
        if (iB != 0) {
            return this.b.getInt(iB + this.a);
        }
        return 0;
    }
}
