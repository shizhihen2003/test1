package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* loaded from: classes.dex */
public final class ma0 {
    public static final Charset e = StandardCharsets.US_ASCII;
    public static final String[] f = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    public static final int[] g = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    public static final byte[] h = {65, 83, 67, 73, 73, 0, 0, 0};
    public final int a;
    public final int b;
    public final long c;
    public final byte[] d;

    public ma0(int i, int i2, byte[] bArr) {
        this(i, i2, -1L, bArr);
    }

    public static ma0 a(String str) {
        if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
            return new ma0(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
        }
        byte[] bytes = str.getBytes(e);
        return new ma0(1, bytes.length, bytes);
    }

    public static ma0 b(double[] dArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[g[12] * dArr.length]);
        byteBufferWrap.order(byteOrder);
        for (double d : dArr) {
            byteBufferWrap.putDouble(d);
        }
        return new ma0(12, dArr.length, byteBufferWrap.array());
    }

    public static ma0 c(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[g[9] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i : iArr) {
            byteBufferWrap.putInt(i);
        }
        return new ma0(9, iArr.length, byteBufferWrap.array());
    }

    public static ma0 d(p41[] p41VarArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[g[10] * p41VarArr.length]);
        byteBufferWrap.order(byteOrder);
        for (p41 p41Var : p41VarArr) {
            byteBufferWrap.putInt((int) p41Var.b());
            byteBufferWrap.putInt((int) p41Var.a());
        }
        return new ma0(10, p41VarArr.length, byteBufferWrap.array());
    }

    public static ma0 e(String str) {
        byte[] bytes = (str + (char) 0).getBytes(e);
        return new ma0(2, bytes.length, bytes);
    }

    public static ma0 f(long j, ByteOrder byteOrder) {
        return g(new long[]{j}, byteOrder);
    }

    public static ma0 g(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[g[4] * jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (long j : jArr) {
            byteBufferWrap.putInt((int) j);
        }
        return new ma0(4, jArr.length, byteBufferWrap.array());
    }

    public static ma0 h(p41[] p41VarArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[g[5] * p41VarArr.length]);
        byteBufferWrap.order(byteOrder);
        for (p41 p41Var : p41VarArr) {
            byteBufferWrap.putInt((int) p41Var.b());
            byteBufferWrap.putInt((int) p41Var.a());
        }
        return new ma0(5, p41VarArr.length, byteBufferWrap.array());
    }

    public static ma0 i(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[g[3] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i : iArr) {
            byteBufferWrap.putShort((short) i);
        }
        return new ma0(3, iArr.length, byteBufferWrap.array());
    }

    public int j() {
        return g[this.a] * this.b;
    }

    public String toString() {
        return "(" + f[this.a] + ", data length:" + this.d.length + ")";
    }

    public ma0(int i, int i2, long j, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = bArr;
    }
}
