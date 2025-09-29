package com.hyphenate.util;

/* loaded from: classes2.dex */
public class PerfUtils {
    public static int getSpeed(long j, long j2) {
        return (int) (j / (j2 / 1000));
    }

    public static int getTimeSpendSecond(long j) {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - j);
        if (iCurrentTimeMillis == 0) {
            return 1;
        }
        return iCurrentTimeMillis;
    }
}
