package defpackage;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class su2 {
    public static volatile su2 c;
    public BlockingQueue a = new LinkedBlockingQueue();
    public ExecutorService b;

    public su2() {
        this.b = null;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        this.b = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors * 2, 1L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) this.a, new ThreadPoolExecutor.AbortPolicy());
    }

    public static su2 a() {
        if (c == null) {
            synchronized (su2.class) {
                try {
                    if (c == null) {
                        c = new su2();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public final void b(Runnable runnable) {
        ExecutorService executorService = this.b;
        if (executorService != null) {
            executorService.execute(runnable);
        }
    }
}
