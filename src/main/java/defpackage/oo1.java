package defpackage;

import java.io.IOException;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class oo1 implements zf1 {
    public static oo1 a = new oo1();

    @Override // defpackage.zf1
    public final void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) throws IOException {
        c22 c22Var = ev0Var.k;
        if (obj == null) {
            c22Var.F(d22.WriteNullListAsEmpty);
            return;
        }
        int i2 = 0;
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            c22Var.write(91);
            while (i2 < iArr.length) {
                if (i2 != 0) {
                    c22Var.write(44);
                }
                c22Var.A(iArr[i2]);
                i2++;
            }
            c22Var.write(93);
            return;
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            c22Var.write(91);
            while (i2 < sArr.length) {
                if (i2 != 0) {
                    c22Var.write(44);
                }
                c22Var.A(sArr[i2]);
                i2++;
            }
            c22Var.write(93);
            return;
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            c22Var.write(91);
            while (i2 < jArr.length) {
                if (i2 != 0) {
                    c22Var.write(44);
                }
                c22Var.C(jArr[i2]);
                i2++;
            }
            c22Var.write(93);
            return;
        }
        if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            c22Var.write(91);
            while (i2 < zArr.length) {
                if (i2 != 0) {
                    c22Var.write(44);
                }
                c22Var.k(zArr[i2]);
                i2++;
            }
            c22Var.write(93);
            return;
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            c22Var.write(91);
            while (i2 < fArr.length) {
                if (i2 != 0) {
                    c22Var.write(44);
                }
                float f = fArr[i2];
                if (Float.isNaN(f)) {
                    c22Var.D();
                } else {
                    c22Var.append(Float.toString(f));
                }
                i2++;
            }
            c22Var.write(93);
            return;
        }
        if (!(obj instanceof double[])) {
            if (obj instanceof byte[]) {
                c22Var.l((byte[]) obj);
                return;
            } else {
                c22Var.I((char[]) obj);
                return;
            }
        }
        double[] dArr = (double[]) obj;
        c22Var.write(91);
        while (i2 < dArr.length) {
            if (i2 != 0) {
                c22Var.write(44);
            }
            double d = dArr[i2];
            if (Double.isNaN(d)) {
                c22Var.D();
            } else {
                c22Var.append(Double.toString(d));
            }
            i2++;
        }
        c22Var.write(93);
    }
}
