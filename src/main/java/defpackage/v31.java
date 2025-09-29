package defpackage;

import android.os.SystemClock;

/* loaded from: classes.dex */
public abstract class v31 {
    public static final double a = 1.0d / Math.pow(10.0d, 6.0d);

    public static double a(long j) {
        return (b() - j) * a;
    }

    public static long b() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
