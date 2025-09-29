package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public abstract class go {
    public static Executor a() {
        return a40.a();
    }

    public static Executor b() {
        return rl0.a();
    }

    public static Executor c() {
        return du0.a();
    }

    public static ScheduledExecutorService d() {
        return x71.a();
    }

    public static ScheduledExecutorService e(Handler handler) {
        return new al0(handler);
    }

    public static Executor f(Executor executor) {
        return new w12(executor);
    }
}
