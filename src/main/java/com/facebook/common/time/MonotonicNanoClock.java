package com.facebook.common.time;

import com.facebook.common.internal.DoNotStrip;

/* loaded from: classes.dex */
public interface MonotonicNanoClock {
    @DoNotStrip
    long nowNanos();
}
