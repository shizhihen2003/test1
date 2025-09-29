package defpackage;

import com.hyphenate.chat.MessageEncoder;

/* loaded from: classes2.dex */
public abstract class ur1 {
    public static final tr1 a(long j) {
        return new rq2((int) j, (int) (j >> 32));
    }

    public static final String b(Object obj, Object obj2) {
        rt0.f(obj, MessageEncoder.ATTR_FROM);
        rt0.f(obj2, "until");
        return "Random range is empty: [" + obj + ", " + obj2 + ").";
    }

    public static final void c(int i, int i2) {
        if (i2 <= i) {
            throw new IllegalArgumentException(b(Integer.valueOf(i), Integer.valueOf(i2)).toString());
        }
    }

    public static final int d(int i) {
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    public static final int e(int i, int i2) {
        return (i >>> (32 - i2)) & ((-i2) >> 31);
    }
}
