package defpackage;

import com.facebook.imageutils.JfifUtil;

/* loaded from: classes.dex */
public abstract class si0 {
    public static float a(float f) {
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static float b(float f) {
        return f <= 0.0031308f ? f * 12.92f : (float) ((Math.pow(f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static int c(float f, int i, int i2) {
        if (i == i2) {
            return i;
        }
        float f2 = ((i >> 24) & JfifUtil.MARKER_FIRST_BYTE) / 255.0f;
        float f3 = ((i >> 16) & JfifUtil.MARKER_FIRST_BYTE) / 255.0f;
        float f4 = ((i >> 8) & JfifUtil.MARKER_FIRST_BYTE) / 255.0f;
        float f5 = ((i2 >> 24) & JfifUtil.MARKER_FIRST_BYTE) / 255.0f;
        float f6 = ((i2 >> 16) & JfifUtil.MARKER_FIRST_BYTE) / 255.0f;
        float f7 = ((i2 >> 8) & JfifUtil.MARKER_FIRST_BYTE) / 255.0f;
        float fA = a(f3);
        float fA2 = a(f4);
        float fA3 = a((i & JfifUtil.MARKER_FIRST_BYTE) / 255.0f);
        float fA4 = a(f6);
        float f8 = f2 + ((f5 - f2) * f);
        float fA5 = fA2 + ((a(f7) - fA2) * f);
        float fA6 = fA3 + (f * (a((i2 & JfifUtil.MARKER_FIRST_BYTE) / 255.0f) - fA3));
        return (Math.round(b(fA + ((fA4 - fA) * f)) * 255.0f) << 16) | (Math.round(f8 * 255.0f) << 24) | (Math.round(b(fA5) * 255.0f) << 8) | Math.round(b(fA6) * 255.0f);
    }
}
