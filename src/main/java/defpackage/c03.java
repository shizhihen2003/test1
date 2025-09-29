package defpackage;

/* loaded from: classes.dex */
public final class c03 {
    public long a;
    public String b;
    public int d;
    public long e;
    public short g;
    public boolean h;
    public int c = -113;
    public long f = 0;

    public c03(boolean z) {
        this.h = z;
    }

    public static long a(String str) {
        if (str == null || str.length() == 0) {
            return 0L;
        }
        int i = 0;
        long j = 0;
        for (int length = str.length() - 1; length >= 0; length--) {
            long jCharAt = str.charAt(length);
            long j2 = 48;
            if (jCharAt < 48 || jCharAt > 57) {
                if (jCharAt >= 97 && jCharAt <= 102) {
                    j2 = 87;
                } else if (jCharAt >= 65 && jCharAt <= 70) {
                    j2 = 55;
                } else if (jCharAt != 58 && jCharAt != 124) {
                    return 0L;
                }
                j += (jCharAt - j2) << i;
                i += 4;
            } else {
                j += (jCharAt - j2) << i;
                i += 4;
            }
        }
        if (i != 48) {
            return 0L;
        }
        return j;
    }

    public static String c(long j) {
        if (j < 0 || j > 281474976710655L) {
            return null;
        }
        return k03.a(k03.b(j), ":");
    }

    public final String b() {
        return this.h + "#" + this.a;
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final c03 clone() {
        c03 c03Var = new c03(this.h);
        c03Var.a = this.a;
        c03Var.b = this.b;
        c03Var.c = this.c;
        c03Var.d = this.d;
        c03Var.e = this.e;
        c03Var.f = this.f;
        c03Var.g = this.g;
        c03Var.h = this.h;
        return c03Var;
    }

    public final String toString() {
        return "AmapWifi{mac=" + this.a + ", ssid='" + this.b + "', rssi=" + this.c + ", frequency=" + this.d + ", timestamp=" + this.e + ", lastUpdateUtcMills=" + this.f + ", freshness=" + ((int) this.g) + ", connected=" + this.h + '}';
    }
}
