package defpackage;

/* loaded from: classes.dex */
public class r01 {
    public int a;
    public int b;
    public int c;
    public int[] d;

    public final void a(int i, int i2, int i3) {
        if (this.d == null) {
            this.d = new int[6];
        }
        int i4 = this.c;
        int[] iArr = this.d;
        if (i4 >= iArr.length) {
            int[] iArr2 = new int[iArr.length + 6];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.d = iArr2;
        }
        int[] iArr3 = this.d;
        int i5 = this.c;
        iArr3[i5] = i;
        this.c = i5 + 2;
        iArr3[i5 + 1] = i2 | i3;
    }

    public void b(kb1 kb1Var, eh ehVar, int i, boolean z) {
        if ((this.a & 2) != 0) {
            if (z) {
                ehVar.f(this.b - i);
                return;
            } else {
                ehVar.g(this.b - i);
                return;
            }
        }
        if (z) {
            a(i, ehVar.b, 536870912);
            ehVar.f(-1);
        } else {
            a(i, ehVar.b, 268435456);
            ehVar.g(-1);
        }
    }

    public void c(kb1 kb1Var, int i, byte[] bArr) {
        this.a |= 2;
        this.b = i;
        int i2 = 0;
        while (i2 < this.c) {
            int[] iArr = this.d;
            int i3 = i2 + 1;
            int i4 = iArr[i2];
            i2 += 2;
            int i5 = iArr[i3];
            int i6 = 268435455 & i5;
            int i7 = i - i4;
            if ((i5 & (-268435456)) == 268435456) {
                bArr[i6] = (byte) (i7 >>> 8);
                bArr[i6 + 1] = (byte) i7;
            } else {
                bArr[i6] = (byte) (i7 >>> 24);
                bArr[i6 + 1] = (byte) (i7 >>> 16);
                bArr[i6 + 2] = (byte) (i7 >>> 8);
                bArr[i6 + 3] = (byte) i7;
            }
        }
    }
}
