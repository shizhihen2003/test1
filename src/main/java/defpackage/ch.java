package defpackage;

import com.facebook.imageutils.JfifUtil;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public class ch extends FilterOutputStream {
    public final OutputStream a;
    public ByteOrder b;

    public ch(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.a = outputStream;
        this.b = byteOrder;
    }

    public void a(ByteOrder byteOrder) {
        this.b = byteOrder;
    }

    public void b(int i) throws IOException {
        this.a.write(i);
    }

    public void d(int i) throws IOException {
        ByteOrder byteOrder = this.b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.a.write(i & JfifUtil.MARKER_FIRST_BYTE);
            this.a.write((i >>> 8) & JfifUtil.MARKER_FIRST_BYTE);
            this.a.write((i >>> 16) & JfifUtil.MARKER_FIRST_BYTE);
            this.a.write((i >>> 24) & JfifUtil.MARKER_FIRST_BYTE);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.a.write((i >>> 24) & JfifUtil.MARKER_FIRST_BYTE);
            this.a.write((i >>> 16) & JfifUtil.MARKER_FIRST_BYTE);
            this.a.write((i >>> 8) & JfifUtil.MARKER_FIRST_BYTE);
            this.a.write(i & JfifUtil.MARKER_FIRST_BYTE);
        }
    }

    public void e(short s) throws IOException {
        ByteOrder byteOrder = this.b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.a.write(s & 255);
            this.a.write((s >>> 8) & JfifUtil.MARKER_FIRST_BYTE);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.a.write((s >>> 8) & JfifUtil.MARKER_FIRST_BYTE);
            this.a.write(s & 255);
        }
    }

    public void f(long j) throws IOException {
        d((int) j);
    }

    public void g(int i) throws IOException {
        e((short) i);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.a.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.a.write(bArr, i, i2);
    }
}
