package defpackage;

import android.opengl.Matrix;

/* loaded from: classes.dex */
public abstract class p91 {
    public static final float[] a = new float[16];

    public static void a(float[] fArr, float f, float f2) {
        Matrix.translateM(fArr, 0, -f, -f2, 0.0f);
    }

    public static void b(float[] fArr, float f, float f2) {
        Matrix.translateM(fArr, 0, f, f2, 0.0f);
    }

    public static void c(float[] fArr, float f, float f2, float f3) {
        b(fArr, f2, f3);
        Matrix.rotateM(fArr, 0, f, 0.0f, 0.0f, 1.0f);
        a(fArr, f2, f3);
    }
}
