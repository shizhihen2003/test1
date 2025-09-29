package defpackage;

import com.facebook.imageutils.JfifUtil;
import defpackage.na0;
import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class ta0 extends FilterOutputStream {
    public static final byte[] g = "Exif\u0000\u0000".getBytes(ma0.e);
    public final na0 a;
    public final byte[] b;
    public final ByteBuffer c;
    public int d;
    public int e;
    public int f;

    public static final class a {
        public static boolean a(short s) {
            return (s < -64 || s > -49 || s == -60 || s == -56 || s == -52) ? false : true;
        }
    }

    public ta0(OutputStream outputStream, na0 na0Var) {
        super(new BufferedOutputStream(outputStream, 65536));
        this.b = new byte[1];
        this.c = ByteBuffer.allocate(4);
        this.d = 0;
        this.a = na0Var;
    }

    public final int a(int i, byte[] bArr, int i2, int i3) {
        int iMin = Math.min(i3, i - this.c.position());
        this.c.put(bArr, i2, iMin);
        return iMin;
    }

    public final void b(ch chVar) throws IOException {
        va0[][] va0VarArr = na0.i;
        int[] iArr = new int[va0VarArr.length];
        int[] iArr2 = new int[va0VarArr.length];
        for (va0 va0Var : na0.g) {
            for (int i = 0; i < na0.i.length; i++) {
                this.a.c(i).remove(va0Var.b);
            }
        }
        if (!this.a.c(1).isEmpty()) {
            this.a.c(0).put(na0.g[1].b, ma0.f(0L, this.a.d()));
        }
        if (!this.a.c(2).isEmpty()) {
            this.a.c(0).put(na0.g[2].b, ma0.f(0L, this.a.d()));
        }
        if (!this.a.c(3).isEmpty()) {
            this.a.c(1).put(na0.g[3].b, ma0.f(0L, this.a.d()));
        }
        for (int i2 = 0; i2 < na0.i.length; i2++) {
            Iterator it = this.a.c(i2).entrySet().iterator();
            int i3 = 0;
            while (it.hasNext()) {
                int iJ = ((ma0) ((Map.Entry) it.next()).getValue()).j();
                if (iJ > 4) {
                    i3 += iJ;
                }
            }
            iArr2[i2] = iArr2[i2] + i3;
        }
        int size = 8;
        for (int i4 = 0; i4 < na0.i.length; i4++) {
            if (!this.a.c(i4).isEmpty()) {
                iArr[i4] = size;
                size += (this.a.c(i4).size() * 12) + 6 + iArr2[i4];
            }
        }
        int i5 = size + 8;
        if (!this.a.c(1).isEmpty()) {
            this.a.c(0).put(na0.g[1].b, ma0.f(iArr[1], this.a.d()));
        }
        if (!this.a.c(2).isEmpty()) {
            this.a.c(0).put(na0.g[2].b, ma0.f(iArr[2], this.a.d()));
        }
        if (!this.a.c(3).isEmpty()) {
            this.a.c(1).put(na0.g[3].b, ma0.f(iArr[3], this.a.d()));
        }
        chVar.g(i5);
        chVar.write(g);
        chVar.e(this.a.d() == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        chVar.a(this.a.d());
        chVar.g(42);
        chVar.f(8L);
        for (int i6 = 0; i6 < na0.i.length; i6++) {
            if (!this.a.c(i6).isEmpty()) {
                chVar.g(this.a.c(i6).size());
                int size2 = iArr[i6] + 2 + (this.a.c(i6).size() * 12) + 4;
                for (Map.Entry entry : this.a.c(i6).entrySet()) {
                    int i7 = ((va0) rn1.h((va0) ((HashMap) na0.b.f.get(i6)).get(entry.getKey()), "Tag not supported: " + ((String) entry.getKey()) + ". Tag needs to be ported from ExifInterface to ExifData.")).a;
                    ma0 ma0Var = (ma0) entry.getValue();
                    int iJ2 = ma0Var.j();
                    chVar.g(i7);
                    chVar.g(ma0Var.a);
                    chVar.d(ma0Var.b);
                    if (iJ2 > 4) {
                        chVar.f(size2);
                        size2 += iJ2;
                    } else {
                        chVar.write(ma0Var.d);
                        if (iJ2 < 4) {
                            while (iJ2 < 4) {
                                chVar.b(0);
                                iJ2++;
                            }
                        }
                    }
                }
                chVar.f(0L);
                Iterator it2 = this.a.c(i6).entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = ((ma0) ((Map.Entry) it2.next()).getValue()).d;
                    if (bArr.length > 4) {
                        chVar.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        chVar.a(ByteOrder.BIG_ENDIAN);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0106, code lost:
    
        if (r9 <= 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0108, code lost:
    
        ((java.io.FilterOutputStream) r6).out.write(r7, r8, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x010d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return;
     */
    @Override // java.io.FilterOutputStream, java.io.OutputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void write(byte[] r7, int r8, int r9) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta0.write(byte[], int, int):void");
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.b;
        bArr[0] = (byte) (i & JfifUtil.MARKER_FIRST_BYTE);
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }
}
