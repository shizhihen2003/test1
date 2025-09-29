package com.facebook.fresco.ui.common;

import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class VitoUtils {
    public static final VitoUtils INSTANCE = new VitoUtils();
    private static final AtomicLong idCounter = new AtomicLong();

    private VitoUtils() {
    }

    public static final long generateIdentifier() {
        return idCounter.incrementAndGet();
    }

    public static final String getStringId(long j) {
        StringBuilder sb = new StringBuilder();
        sb.append('v');
        sb.append(j);
        return sb.toString();
    }
}
