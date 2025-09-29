package com.hyphenate.a;

import android.annotation.SuppressLint;
import android.net.TrafficStats;
import android.os.Process;
import com.hyphenate.util.EMLog;

@SuppressLint({"NewApi"})
/* loaded from: classes2.dex */
public class a {
    static final String a = "net";
    protected static a b = null;
    static long c = 0;
    static long d = 0;
    static long e = 0;
    static long f = 0;
    static long g = 0;
    static long h = 0;
    static long i = 0;
    static long j = 0;
    static long k = 0;
    static long l = 0;
    static long m = 0;
    static long n = 0;
    static long o = 0;
    static long p = 0;
    static long q = 0;
    static long r = 0;
    static int s = 0;
    static long t = 0;
    static long u = 0;
    static boolean v = false;

    public static void a() {
        s = Process.myUid();
        b();
        v = true;
    }

    public static void b() {
        c = TrafficStats.getUidRxBytes(s);
        d = TrafficStats.getUidTxBytes(s);
        e = TrafficStats.getUidRxPackets(s);
        f = TrafficStats.getUidTxPackets(s);
        k = 0L;
        l = 0L;
        m = 0L;
        n = 0L;
        o = 0L;
        p = 0L;
        q = 0L;
        r = 0L;
        u = System.currentTimeMillis();
        t = System.currentTimeMillis();
    }

    public static void c() {
        v = false;
        b();
    }

    public static void d() {
        if (v) {
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            long jLongValue = (lValueOf.longValue() - t) / 1000;
            if (jLongValue == 0) {
                jLongValue = 1;
            }
            o = TrafficStats.getUidRxBytes(s);
            long uidTxBytes = TrafficStats.getUidTxBytes(s);
            p = uidTxBytes;
            long j2 = o - c;
            k = j2;
            long j3 = uidTxBytes - d;
            l = j3;
            g += j2;
            h += j3;
            q = TrafficStats.getUidRxPackets(s);
            long uidTxPackets = TrafficStats.getUidTxPackets(s);
            r = uidTxPackets;
            long j4 = q - e;
            m = j4;
            long j5 = uidTxPackets - f;
            n = j5;
            i += j4;
            j += j5;
            if (k == 0 && l == 0) {
                EMLog.d(a, "no network traffice");
                return;
            }
            EMLog.d(a, l + " bytes send; " + k + " bytes received in " + jLongValue + " sec");
            if (n > 0) {
                EMLog.d(a, n + " packets send; " + m + " packets received in " + jLongValue + " sec");
            }
            EMLog.d(a, "total:" + h + " bytes send; " + g + " bytes received");
            if (j > 0) {
                EMLog.d(a, "total:" + j + " packets send; " + i + " packets received in " + ((System.currentTimeMillis() - u) / 1000));
            }
            c = o;
            d = p;
            e = q;
            f = r;
            t = lValueOf.longValue();
        }
    }
}
