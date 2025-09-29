package defpackage;

import android.os.SystemClock;

/* loaded from: classes2.dex */
public abstract class m50 {
    public static long a;

    public static boolean a() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - a < 800) {
            return true;
        }
        a = jElapsedRealtime;
        return false;
    }
}
