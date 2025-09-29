package defpackage;

import defpackage.iy2;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class ly2 extends ny2 {
    public static ly2 d = new ly2(new iy2.b().a("amap-global-threadPool").b());

    public ly2(iy2 iy2Var) {
        try {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iy2Var.a(), iy2Var.b(), iy2Var.d(), TimeUnit.SECONDS, (BlockingQueue<Runnable>) iy2Var.c(), iy2Var);
            this.a = threadPoolExecutor;
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Throwable th) {
            mw2.o(th, "TPool", "ThreadPool");
            th.printStackTrace();
        }
    }

    public static ly2 f() {
        return d;
    }
}
