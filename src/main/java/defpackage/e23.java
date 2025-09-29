package defpackage;

import java.util.Calendar;
import java.util.Date;

/* loaded from: classes.dex */
public abstract class e23 {
    public static long a(long j) {
        return j - d(j);
    }

    public static long b(long j, long j2) {
        long jD = d(j2) + a(j);
        long jAbs = Math.abs(jD - j2);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(jD));
        int i = calendar.get(11);
        if (i == 23 && jAbs >= 82800000) {
            jD -= 86400000;
        }
        return (i != 0 || jAbs < 82800000) ? jD : jD + 86400000;
    }

    public static long c(long j, long j2, int i) {
        if (i <= 0) {
            return j;
        }
        try {
            return Math.abs(j - j2) > ((long) i) * 31536000000L ? b(j, j2) : j;
        } catch (Throwable unused) {
            return j;
        }
    }

    public static long d(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j));
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }
}
