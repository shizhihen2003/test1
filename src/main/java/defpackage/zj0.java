package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public class zj0 {
    public final float[] a;
    public final int[] b;

    public zj0(float[] fArr, int[] iArr) {
        this.a = fArr;
        this.b = iArr;
    }

    public zj0 a(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            iArr[i] = b(fArr[i]);
        }
        return new zj0(fArr, iArr);
    }

    public final int b(float f) {
        int iBinarySearch = Arrays.binarySearch(this.a, f);
        if (iBinarySearch >= 0) {
            return this.b[iBinarySearch];
        }
        int i = -(iBinarySearch + 1);
        if (i == 0) {
            return this.b[0];
        }
        int[] iArr = this.b;
        if (i == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.a;
        int i2 = i - 1;
        float f2 = fArr[i2];
        return si0.c((f - f2) / (fArr[i] - f2), iArr[i2], iArr[i]);
    }

    public int[] c() {
        return this.b;
    }

    public float[] d() {
        return this.a;
    }

    public int e() {
        return this.b.length;
    }

    public void f(zj0 zj0Var, zj0 zj0Var2, float f) {
        if (zj0Var.b.length == zj0Var2.b.length) {
            for (int i = 0; i < zj0Var.b.length; i++) {
                this.a[i] = nb1.i(zj0Var.a[i], zj0Var2.a[i], f);
                this.b[i] = si0.c(f, zj0Var.b[i], zj0Var2.b[i]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + zj0Var.b.length + " vs " + zj0Var2.b.length + ")");
    }
}
