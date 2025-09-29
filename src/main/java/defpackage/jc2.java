package defpackage;

import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public abstract class jc2 {
    public static final long a = db2.e("kotlinx.coroutines.scheduler.resolution.ns", 100000, 0, 0, 12, null);
    public static final int b = db2.d("kotlinx.coroutines.scheduler.core.pool.size", xr1.c(bb2.a(), 2), 1, 0, 8, null);
    public static final int c = db2.d("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);
    public static final long d = TimeUnit.SECONDS.toNanos(db2.e("kotlinx.coroutines.scheduler.keep.alive.sec", 60, 0, 0, 12, null));
    public static f02 e = ad1.a;
    public static final cc2 f = new dc2(0);
    public static final cc2 g = new dc2(1);
}
