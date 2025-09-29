package defpackage;

import com.facebook.soloader.MinElf;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import okhttp3.internal.ws.WebSocketProtocol;

/* loaded from: classes2.dex */
public class w70 implements Closeable {
    public final int a = MinElf.ELF_MAGIC;
    public final FileChannel b;

    public w70(File file) {
        if (file == null || !file.exists()) {
            throw new IllegalArgumentException("File is null or does not exist");
        }
        this.b = new FileInputStream(file).getChannel();
    }

    public final long a(r70 r70Var, long j, long j2) {
        for (long j3 = 0; j3 < j; j3++) {
            s70 s70VarB = r70Var.b(j3);
            if (s70VarB.a == 1) {
                long j4 = s70VarB.c;
                if (j4 <= j2 && j2 <= s70VarB.d + j4) {
                    return (j2 - j4) + s70VarB.b;
                }
            }
        }
        throw new IllegalStateException("Could not map vma to file offset!");
    }

    public r70 b() throws IOException {
        this.b.position(0L);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        if (k(byteBufferAllocate, 0L) != 1179403647) {
            throw new IllegalArgumentException("Invalid ELF Magic!");
        }
        short sF = f(byteBufferAllocate, 4L);
        boolean z = f(byteBufferAllocate, 5L) == 2;
        if (sF == 1) {
            return new u70(z, this);
        }
        if (sF == 2) {
            return new v70(z, this);
        }
        throw new IllegalStateException("Invalid class type!");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.b.close();
    }

    public List d() throws IOException {
        long j;
        q70 q70VarA;
        this.b.position(0L);
        ArrayList arrayList = new ArrayList();
        r70 r70VarB = b();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(r70VarB.a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j2 = r70VarB.f;
        int i = 0;
        if (j2 == WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            j2 = r70VarB.c(0).a;
        }
        long j3 = 0;
        while (true) {
            if (j3 >= j2) {
                j = 0;
                break;
            }
            s70 s70VarB = r70VarB.b(j3);
            if (s70VarB.a == 2) {
                j = s70VarB.b;
                break;
            }
            j3++;
        }
        if (j == 0) {
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        long j4 = 0;
        do {
            q70VarA = r70VarB.a(j, i);
            long j5 = q70VarA.a;
            if (j5 == 1) {
                arrayList2.add(Long.valueOf(q70VarA.b));
            } else if (j5 == 5) {
                j4 = q70VarA.b;
            }
            i++;
        } while (q70VarA.a != 0);
        if (j4 == 0) {
            throw new IllegalStateException("String table offset not found!");
        }
        long jA = a(r70VarB, j2, j4);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(i(byteBufferAllocate, ((Long) it.next()).longValue() + jA));
        }
        return arrayList;
    }

    public void e(ByteBuffer byteBuffer, long j, int i) throws IOException {
        byteBuffer.position(0);
        byteBuffer.limit(i);
        long j2 = 0;
        while (j2 < i) {
            int i2 = this.b.read(byteBuffer, j + j2);
            if (i2 == -1) {
                throw new EOFException();
            }
            j2 += i2;
        }
        byteBuffer.position(0);
    }

    public short f(ByteBuffer byteBuffer, long j) throws IOException {
        e(byteBuffer, j, 1);
        return (short) (byteBuffer.get() & 255);
    }

    public int g(ByteBuffer byteBuffer, long j) throws IOException {
        e(byteBuffer, j, 2);
        return byteBuffer.getShort() & 65535;
    }

    public long h(ByteBuffer byteBuffer, long j) throws IOException {
        e(byteBuffer, j, 8);
        return byteBuffer.getLong();
    }

    public String i(ByteBuffer byteBuffer, long j) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            long j2 = 1 + j;
            short sF = f(byteBuffer, j);
            if (sF == 0) {
                return sb.toString();
            }
            sb.append((char) sF);
            j = j2;
        }
    }

    public long k(ByteBuffer byteBuffer, long j) throws IOException {
        e(byteBuffer, j, 4);
        return byteBuffer.getInt() & 4294967295L;
    }
}
