package com.facebook.imagepipeline.memory;

import com.facebook.infer.annotation.ThreadSafe;
import defpackage.pi2;
import defpackage.rt0;

/* loaded from: classes.dex */
public final class BitmapCounterProvider {
    public static final BitmapCounterProvider INSTANCE;
    private static final long KB = 1024;
    public static final int MAX_BITMAP_TOTAL_SIZE;
    private static final long MB = 1048576;
    private static volatile BitmapCounter bitmapCounter;
    private static int maxBitmapCount;

    static {
        BitmapCounterProvider bitmapCounterProvider = new BitmapCounterProvider();
        INSTANCE = bitmapCounterProvider;
        MAX_BITMAP_TOTAL_SIZE = bitmapCounterProvider.getMaxSizeHardCap();
        maxBitmapCount = BitmapCounterConfig.DEFAULT_MAX_BITMAP_COUNT;
    }

    private BitmapCounterProvider() {
    }

    @ThreadSafe
    public static final BitmapCounter get() {
        if (bitmapCounter == null) {
            synchronized (BitmapCounterProvider.class) {
                try {
                    if (bitmapCounter == null) {
                        bitmapCounter = new BitmapCounter(maxBitmapCount, MAX_BITMAP_TOTAL_SIZE);
                    }
                    pi2 pi2Var = pi2.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        BitmapCounter bitmapCounter2 = bitmapCounter;
        rt0.c(bitmapCounter2);
        return bitmapCounter2;
    }

    private final int getMaxSizeHardCap() {
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        return ((long) iMin) > 16777216 ? (iMin / 4) * 3 : iMin / 2;
    }

    public static final void initialize(BitmapCounterConfig bitmapCounterConfig) {
        rt0.f(bitmapCounterConfig, "bitmapCounterConfig");
        if (bitmapCounter != null) {
            throw new IllegalStateException("BitmapCounter has already been created! `BitmapCounterProvider.initialize(...)` should only be called before `BitmapCounterProvider.get()` or not at all!".toString());
        }
        maxBitmapCount = bitmapCounterConfig.getMaxBitmapCount();
    }
}
