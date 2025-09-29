package defpackage;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class u4 extends xb {
    public u4(List list) {
        super(e(list));
    }

    public static h01 d(h01 h01Var) {
        zj0 zj0Var = (zj0) h01Var.b;
        zj0 zj0Var2 = (zj0) h01Var.c;
        if (zj0Var == null || zj0Var2 == null || zj0Var.d().length == zj0Var2.d().length) {
            return h01Var;
        }
        float[] fArrF = f(zj0Var.d(), zj0Var2.d());
        return h01Var.b(zj0Var.a(fArrF), zj0Var2.a(fArrF));
    }

    public static List e(List list) {
        for (int i = 0; i < list.size(); i++) {
            list.set(i, d((h01) list.get(i)));
        }
        return list;
    }

    public static float[] f(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f = Float.NaN;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            float f2 = fArr3[i2];
            if (f2 != f) {
                fArr3[i] = f2;
                i++;
                f = fArr3[i2];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i);
    }

    @Override // defpackage.h5
    public mc a() {
        return new bk0(this.a);
    }

    @Override // defpackage.xb, defpackage.h5
    public /* bridge */ /* synthetic */ List b() {
        return super.b();
    }

    @Override // defpackage.xb, defpackage.h5
    public /* bridge */ /* synthetic */ boolean c() {
        return super.c();
    }

    @Override // defpackage.xb
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
