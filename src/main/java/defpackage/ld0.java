package defpackage;

import defpackage.dd0;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes2.dex */
public class ld0 implements jd0 {
    public final BufferedOutputStream a;
    public final FileDescriptor b;
    public final RandomAccessFile c;

    public static class a implements dd0.d {
        @Override // dd0.d
        public jd0 a(File file) {
            return new ld0(file);
        }

        @Override // dd0.d
        public boolean b() {
            return true;
        }
    }

    public ld0(File file) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        this.c = randomAccessFile;
        this.b = randomAccessFile.getFD();
        this.a = new BufferedOutputStream(new FileOutputStream(randomAccessFile.getFD()));
    }

    @Override // defpackage.jd0
    public void a(long j) throws IOException {
        this.c.setLength(j);
    }

    @Override // defpackage.jd0
    public void b() throws IOException {
        this.a.flush();
        this.b.sync();
    }

    @Override // defpackage.jd0
    public void c(long j) throws IOException {
        this.c.seek(j);
    }

    @Override // defpackage.jd0
    public void close() throws IOException {
        this.a.close();
        this.c.close();
    }

    @Override // defpackage.jd0
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.a.write(bArr, i, i2);
    }
}
