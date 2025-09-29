package defpackage;

import com.cofbro.hymvvmutils.base.RetrofitCreator;

/* loaded from: classes.dex */
public final class p41 {
    public final long a;
    public final long b;

    public p41(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public long a() {
        return this.b;
    }

    public long b() {
        return this.a;
    }

    public String toString() {
        return this.a + "/" + this.b;
    }

    public p41(double d) {
        this((long) (d * 10000.0d), RetrofitCreator.Config.DEFAULT_TIMEOUT);
    }
}
