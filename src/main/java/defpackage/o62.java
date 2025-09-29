package defpackage;

import android.graphics.Bitmap;
import android.util.Log;
import com.facebook.imageutils.JfifUtil;
import defpackage.ej0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public class o62 implements ej0 {
    public static final String u = "o62";
    public int[] a;
    public final int[] b;
    public final ej0.a c;
    public ByteBuffer d;
    public byte[] e;
    public short[] f;
    public byte[] g;
    public byte[] h;
    public byte[] i;
    public int[] j;
    public int k;
    public nj0 l;
    public Bitmap m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public Boolean s;
    public Bitmap.Config t;

    public o62(ej0.a aVar, nj0 nj0Var, ByteBuffer byteBuffer, int i) {
        this(aVar);
        q(nj0Var, byteBuffer, i);
    }

    @Override // defpackage.ej0
    public synchronized Bitmap a() {
        try {
            if (this.l.c <= 0 || this.k < 0) {
                if (Log.isLoggable(u, 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Unable to decode frame, frameCount=");
                    sb.append(this.l.c);
                    sb.append(", framePointer=");
                    sb.append(this.k);
                }
                this.o = 1;
            }
            int i = this.o;
            if (i != 1 && i != 2) {
                this.o = 0;
                if (this.e == null) {
                    this.e = this.c.e(JfifUtil.MARKER_FIRST_BYTE);
                }
                kj0 kj0Var = (kj0) this.l.e.get(this.k);
                int i2 = this.k - 1;
                kj0 kj0Var2 = i2 >= 0 ? (kj0) this.l.e.get(i2) : null;
                int[] iArr = kj0Var.k;
                if (iArr == null) {
                    iArr = this.l.a;
                }
                this.a = iArr;
                if (iArr == null) {
                    if (Log.isLoggable(u, 3)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("No valid color table found for frame #");
                        sb2.append(this.k);
                    }
                    this.o = 1;
                    return null;
                }
                if (kj0Var.f) {
                    System.arraycopy(iArr, 0, this.b, 0, iArr.length);
                    int[] iArr2 = this.b;
                    this.a = iArr2;
                    iArr2[kj0Var.h] = 0;
                    if (kj0Var.g == 2 && this.k == 0) {
                        this.s = Boolean.TRUE;
                    }
                }
                return r(kj0Var, kj0Var2);
            }
            if (Log.isLoggable(u, 3)) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Unable to decode frame, status=");
                sb3.append(this.o);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.ej0
    public void b() {
        this.k = (this.k + 1) % this.l.c;
    }

    @Override // defpackage.ej0
    public int c() {
        return this.l.c;
    }

    @Override // defpackage.ej0
    public void clear() {
        this.l = null;
        byte[] bArr = this.i;
        if (bArr != null) {
            this.c.d(bArr);
        }
        int[] iArr = this.j;
        if (iArr != null) {
            this.c.f(iArr);
        }
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            this.c.c(bitmap);
        }
        this.m = null;
        this.d = null;
        this.s = null;
        byte[] bArr2 = this.e;
        if (bArr2 != null) {
            this.c.d(bArr2);
        }
    }

    @Override // defpackage.ej0
    public int d() {
        int i;
        if (this.l.c <= 0 || (i = this.k) < 0) {
            return 0;
        }
        return m(i);
    }

    @Override // defpackage.ej0
    public void e(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    @Override // defpackage.ej0
    public void f() {
        this.k = -1;
    }

    @Override // defpackage.ej0
    public int g() {
        return this.k;
    }

    @Override // defpackage.ej0
    public ByteBuffer getData() {
        return this.d;
    }

    @Override // defpackage.ej0
    public int h() {
        return this.d.limit() + this.i.length + (this.j.length * 4);
    }

    public final int i(int i, int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = i; i9 < this.p + i; i9++) {
            byte[] bArr = this.i;
            if (i9 >= bArr.length || i9 >= i2) {
                break;
            }
            int i10 = this.a[bArr[i9] & 255];
            if (i10 != 0) {
                i4 += (i10 >> 24) & JfifUtil.MARKER_FIRST_BYTE;
                i5 += (i10 >> 16) & JfifUtil.MARKER_FIRST_BYTE;
                i6 += (i10 >> 8) & JfifUtil.MARKER_FIRST_BYTE;
                i7 += i10 & JfifUtil.MARKER_FIRST_BYTE;
                i8++;
            }
        }
        int i11 = i + i3;
        for (int i12 = i11; i12 < this.p + i11; i12++) {
            byte[] bArr2 = this.i;
            if (i12 >= bArr2.length || i12 >= i2) {
                break;
            }
            int i13 = this.a[bArr2[i12] & 255];
            if (i13 != 0) {
                i4 += (i13 >> 24) & JfifUtil.MARKER_FIRST_BYTE;
                i5 += (i13 >> 16) & JfifUtil.MARKER_FIRST_BYTE;
                i6 += (i13 >> 8) & JfifUtil.MARKER_FIRST_BYTE;
                i7 += i13 & JfifUtil.MARKER_FIRST_BYTE;
                i8++;
            }
        }
        if (i8 == 0) {
            return 0;
        }
        return ((i4 / i8) << 24) | ((i5 / i8) << 16) | ((i6 / i8) << 8) | (i7 / i8);
    }

    public final void j(kj0 kj0Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int[] iArr = this.j;
        int i6 = kj0Var.d;
        int i7 = this.p;
        int i8 = i6 / i7;
        int i9 = kj0Var.b / i7;
        int i10 = kj0Var.c / i7;
        int i11 = kj0Var.a / i7;
        boolean z = this.k == 0;
        int i12 = this.r;
        int i13 = this.q;
        byte[] bArr = this.i;
        int[] iArr2 = this.a;
        Boolean bool = this.s;
        int i14 = 8;
        int i15 = 0;
        int i16 = 0;
        int i17 = 1;
        while (i16 < i8) {
            Boolean bool2 = bool;
            if (kj0Var.e) {
                if (i15 >= i8) {
                    int i18 = i17 + 1;
                    i = i8;
                    if (i18 == 2) {
                        i15 = 4;
                    } else if (i18 == 3) {
                        i14 = 4;
                        i17 = i18;
                        i15 = 2;
                    } else if (i18 == 4) {
                        i17 = i18;
                        i15 = 1;
                        i14 = 2;
                    }
                    i17 = i18;
                } else {
                    i = i8;
                }
                i2 = i15 + i14;
            } else {
                i = i8;
                i2 = i15;
                i15 = i16;
            }
            int i19 = i15 + i9;
            boolean z2 = i7 == 1;
            if (i19 < i13) {
                int i20 = i19 * i12;
                int i21 = i20 + i11;
                int i22 = i21 + i10;
                int i23 = i20 + i12;
                if (i23 < i22) {
                    i22 = i23;
                }
                i3 = i2;
                int i24 = i16 * i7 * kj0Var.c;
                if (z2) {
                    int i25 = i21;
                    while (i25 < i22) {
                        int i26 = i9;
                        int i27 = iArr2[bArr[i24] & 255];
                        if (i27 != 0) {
                            iArr[i25] = i27;
                        } else if (z && bool2 == null) {
                            bool2 = Boolean.TRUE;
                        }
                        i24 += i7;
                        i25++;
                        i9 = i26;
                    }
                } else {
                    i5 = i9;
                    int i28 = ((i22 - i21) * i7) + i24;
                    int i29 = i21;
                    while (true) {
                        i4 = i10;
                        if (i29 >= i22) {
                            break;
                        }
                        int i30 = i(i24, i28, kj0Var.c);
                        if (i30 != 0) {
                            iArr[i29] = i30;
                        } else if (z && bool2 == null) {
                            bool2 = Boolean.TRUE;
                        }
                        i24 += i7;
                        i29++;
                        i10 = i4;
                    }
                    bool = bool2;
                    i16++;
                    i9 = i5;
                    i8 = i;
                    i10 = i4;
                    i15 = i3;
                }
            } else {
                i3 = i2;
            }
            i5 = i9;
            i4 = i10;
            bool = bool2;
            i16++;
            i9 = i5;
            i8 = i;
            i10 = i4;
            i15 = i3;
        }
        Boolean bool3 = bool;
        if (this.s == null) {
            this.s = Boolean.valueOf(bool3 == null ? false : bool3.booleanValue());
        }
    }

    public final void k(kj0 kj0Var) {
        kj0 kj0Var2 = kj0Var;
        int[] iArr = this.j;
        int i = kj0Var2.d;
        int i2 = kj0Var2.b;
        int i3 = kj0Var2.c;
        int i4 = kj0Var2.a;
        boolean z = this.k == 0;
        int i5 = this.r;
        byte[] bArr = this.i;
        int[] iArr2 = this.a;
        int i6 = 0;
        byte b = -1;
        while (i6 < i) {
            int i7 = (i6 + i2) * i5;
            int i8 = i7 + i4;
            int i9 = i8 + i3;
            int i10 = i7 + i5;
            if (i10 < i9) {
                i9 = i10;
            }
            int i11 = kj0Var2.c * i6;
            int i12 = i8;
            while (i12 < i9) {
                byte b2 = bArr[i11];
                int i13 = i;
                int i14 = b2 & 255;
                if (i14 != b) {
                    int i15 = iArr2[i14];
                    if (i15 != 0) {
                        iArr[i12] = i15;
                    } else {
                        b = b2;
                    }
                }
                i11++;
                i12++;
                i = i13;
            }
            i6++;
            kj0Var2 = kj0Var;
        }
        Boolean bool = this.s;
        this.s = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.s == null && z && b != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v15, types: [short] */
    /* JADX WARN: Type inference failed for: r7v17 */
    public final void l(kj0 kj0Var) {
        int i;
        int i2;
        short s;
        o62 o62Var = this;
        if (kj0Var != null) {
            o62Var.d.position(kj0Var.j);
        }
        if (kj0Var == null) {
            nj0 nj0Var = o62Var.l;
            i = nj0Var.f;
            i2 = nj0Var.g;
        } else {
            i = kj0Var.c;
            i2 = kj0Var.d;
        }
        int i3 = i * i2;
        byte[] bArr = o62Var.i;
        if (bArr == null || bArr.length < i3) {
            o62Var.i = o62Var.c.e(i3);
        }
        byte[] bArr2 = o62Var.i;
        if (o62Var.f == null) {
            o62Var.f = new short[4096];
        }
        short[] sArr = o62Var.f;
        if (o62Var.g == null) {
            o62Var.g = new byte[4096];
        }
        byte[] bArr3 = o62Var.g;
        if (o62Var.h == null) {
            o62Var.h = new byte[4097];
        }
        byte[] bArr4 = o62Var.h;
        int iP = p();
        int i4 = 1 << iP;
        int i5 = i4 + 1;
        int i6 = i4 + 2;
        int i7 = iP + 1;
        int i8 = (1 << i7) - 1;
        int i9 = 0;
        for (int i10 = 0; i10 < i4; i10++) {
            sArr[i10] = 0;
            bArr3[i10] = (byte) i10;
        }
        byte[] bArr5 = o62Var.e;
        int i11 = i7;
        int i12 = i6;
        int i13 = i8;
        int iO = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = -1;
        while (true) {
            if (i9 >= i3) {
                break;
            }
            if (iO == 0) {
                iO = o();
                if (iO <= 0) {
                    o62Var.o = 3;
                    break;
                }
                i14 = 0;
            }
            i16 += (bArr5[i14] & 255) << i15;
            i14++;
            iO--;
            int i21 = i15 + 8;
            int i22 = i12;
            int i23 = i11;
            int i24 = i20;
            int i25 = i7;
            int i26 = i18;
            while (true) {
                if (i21 < i23) {
                    i20 = i24;
                    i12 = i22;
                    i15 = i21;
                    o62Var = this;
                    i18 = i26;
                    i7 = i25;
                    i11 = i23;
                    break;
                }
                int i27 = i6;
                int i28 = i16 & i13;
                i16 >>= i23;
                i21 -= i23;
                if (i28 == i4) {
                    i13 = i8;
                    i23 = i25;
                    i22 = i27;
                    i6 = i22;
                    i24 = -1;
                } else {
                    if (i28 == i5) {
                        i15 = i21;
                        i18 = i26;
                        i12 = i22;
                        i7 = i25;
                        i6 = i27;
                        i20 = i24;
                        i11 = i23;
                        o62Var = this;
                        break;
                    }
                    if (i24 == -1) {
                        bArr2[i17] = bArr3[i28];
                        i17++;
                        i9++;
                        i24 = i28;
                        i26 = i24;
                        i6 = i27;
                        i21 = i21;
                    } else {
                        if (i28 >= i22) {
                            bArr4[i19] = (byte) i26;
                            i19++;
                            s = i24;
                        } else {
                            s = i28;
                        }
                        while (s >= i4) {
                            bArr4[i19] = bArr3[s];
                            i19++;
                            s = sArr[s];
                        }
                        i26 = bArr3[s] & 255;
                        byte b = (byte) i26;
                        bArr2[i17] = b;
                        while (true) {
                            i17++;
                            i9++;
                            if (i19 <= 0) {
                                break;
                            }
                            i19--;
                            bArr2[i17] = bArr4[i19];
                        }
                        byte[] bArr6 = bArr4;
                        if (i22 < 4096) {
                            sArr[i22] = (short) i24;
                            bArr3[i22] = b;
                            i22++;
                            if ((i22 & i13) == 0 && i22 < 4096) {
                                i23++;
                                i13 += i22;
                            }
                        }
                        i24 = i28;
                        i6 = i27;
                        i21 = i21;
                        bArr4 = bArr6;
                    }
                }
            }
        }
        Arrays.fill(bArr2, i17, i3, (byte) 0);
    }

    public int m(int i) {
        if (i >= 0) {
            nj0 nj0Var = this.l;
            if (i < nj0Var.c) {
                return ((kj0) nj0Var.e.get(i)).i;
            }
        }
        return -1;
    }

    public final Bitmap n() {
        Boolean bool = this.s;
        Bitmap bitmapA = this.c.a(this.r, this.q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.t);
        bitmapA.setHasAlpha(true);
        return bitmapA;
    }

    public final int o() {
        int iP = p();
        if (iP <= 0) {
            return iP;
        }
        ByteBuffer byteBuffer = this.d;
        byteBuffer.get(this.e, 0, Math.min(iP, byteBuffer.remaining()));
        return iP;
    }

    public final int p() {
        return this.d.get() & 255;
    }

    public synchronized void q(nj0 nj0Var, ByteBuffer byteBuffer, int i) {
        try {
            if (i <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
            }
            int iHighestOneBit = Integer.highestOneBit(i);
            this.o = 0;
            this.l = nj0Var;
            this.k = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.d = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.d.order(ByteOrder.LITTLE_ENDIAN);
            this.n = false;
            Iterator it = nj0Var.e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((kj0) it.next()).g == 3) {
                    this.n = true;
                    break;
                }
            }
            this.p = iHighestOneBit;
            int i2 = nj0Var.f;
            this.r = i2 / iHighestOneBit;
            int i3 = nj0Var.g;
            this.q = i3 / iHighestOneBit;
            this.i = this.c.e(i2 * i3);
            this.j = this.c.b(this.r * this.q);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Bitmap r(kj0 kj0Var, kj0 kj0Var2) {
        int i;
        int i2;
        Bitmap bitmap;
        int[] iArr = this.j;
        int i3 = 0;
        if (kj0Var2 == null) {
            Bitmap bitmap2 = this.m;
            if (bitmap2 != null) {
                this.c.c(bitmap2);
            }
            this.m = null;
            Arrays.fill(iArr, 0);
        }
        if (kj0Var2 != null && kj0Var2.g == 3 && this.m == null) {
            Arrays.fill(iArr, 0);
        }
        if (kj0Var2 != null && (i2 = kj0Var2.g) > 0) {
            if (i2 == 2) {
                if (!kj0Var.f) {
                    nj0 nj0Var = this.l;
                    int i4 = nj0Var.l;
                    if (kj0Var.k == null || nj0Var.j != kj0Var.h) {
                        i3 = i4;
                    }
                }
                int i5 = kj0Var2.d;
                int i6 = this.p;
                int i7 = i5 / i6;
                int i8 = kj0Var2.b / i6;
                int i9 = kj0Var2.c / i6;
                int i10 = kj0Var2.a / i6;
                int i11 = this.r;
                int i12 = (i8 * i11) + i10;
                int i13 = (i7 * i11) + i12;
                while (i12 < i13) {
                    int i14 = i12 + i9;
                    for (int i15 = i12; i15 < i14; i15++) {
                        iArr[i15] = i3;
                    }
                    i12 += this.r;
                }
            } else if (i2 == 3 && (bitmap = this.m) != null) {
                int i16 = this.r;
                bitmap.getPixels(iArr, 0, i16, 0, 0, i16, this.q);
            }
        }
        l(kj0Var);
        if (kj0Var.e || this.p != 1) {
            j(kj0Var);
        } else {
            k(kj0Var);
        }
        if (this.n && ((i = kj0Var.g) == 0 || i == 1)) {
            if (this.m == null) {
                this.m = n();
            }
            Bitmap bitmap3 = this.m;
            int i17 = this.r;
            bitmap3.setPixels(iArr, 0, i17, 0, 0, i17, this.q);
        }
        Bitmap bitmapN = n();
        int i18 = this.r;
        bitmapN.setPixels(iArr, 0, i18, 0, 0, i18, this.q);
        return bitmapN;
    }

    public o62(ej0.a aVar) {
        this.b = new int[256];
        this.t = Bitmap.Config.ARGB_8888;
        this.c = aVar;
        this.l = new nj0();
    }
}
