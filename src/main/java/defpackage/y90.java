package defpackage;

import com.facebook.common.time.Clock;

/* loaded from: classes2.dex */
public abstract class y90 {
    public static final ha2 a = new ha2("REMOVED_TASK");
    public static final ha2 b = new ha2("CLOSED_EMPTY");

    public static final long c(long j) {
        if (j <= 0) {
            return 0L;
        }
        return j >= 9223372036854L ? Clock.MAX_TIME : 1000000 * j;
    }
}
