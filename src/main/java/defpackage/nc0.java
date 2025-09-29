package defpackage;

import android.os.SystemClock;
import java.io.IOException;

/* loaded from: classes2.dex */
public class nc0 {
    public final so1 a;
    public final int b;
    public final int c;
    public final t50 d;
    public final yc0 e;
    public final boolean f;
    public final long g;
    public final long h;
    public final long i;
    public final String j;
    public long k;
    public jd0 l;
    public volatile boolean m;
    public final zc0 n;
    public volatile long o;
    public volatile long p;

    public static class b {
        public t50 a;
        public yc0 b;
        public tv c;
        public so1 d;
        public String e;
        public Boolean f;
        public Integer g;
        public Integer h;

        public nc0 a() {
            yc0 yc0Var;
            tv tvVar;
            Integer num;
            if (this.f == null || (yc0Var = this.b) == null || (tvVar = this.c) == null || this.d == null || this.e == null || (num = this.h) == null || this.g == null) {
                throw new IllegalArgumentException();
            }
            return new nc0(yc0Var, tvVar, this.a, num.intValue(), this.g.intValue(), this.f.booleanValue(), this.d, this.e);
        }

        public b b(so1 so1Var) {
            this.d = so1Var;
            return this;
        }

        public b c(yc0 yc0Var) {
            this.b = yc0Var;
            return this;
        }

        public b d(int i) {
            this.g = Integer.valueOf(i);
            return this;
        }

        public b e(tv tvVar) {
            this.c = tvVar;
            return this;
        }

        public b f(int i) {
            this.h = Integer.valueOf(i);
            return this;
        }

        public b g(t50 t50Var) {
            this.a = t50Var;
            return this;
        }

        public b h(String str) {
            this.e = str;
            return this;
        }

        public b i(boolean z) {
            this.f = Boolean.valueOf(z);
            return this;
        }
    }

    public final void a() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (td0.H(this.k - this.o, jElapsedRealtime - this.p)) {
            d();
            this.o = this.k;
            this.p = jElapsedRealtime;
        }
    }

    public void b() {
        this.m = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x01c3, code lost:
    
        throw new defpackage.hd0();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 517
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nc0.c():void");
    }

    public final void d() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            this.l.b();
            int i = this.c;
            if (i >= 0) {
                this.n.g(this.b, i, this.k);
            } else {
                this.a.f();
            }
            if (fd0.a) {
                fd0.a(this, "require flushAndSync id[%d] index[%d] offset[%d], consume[%d]", Integer.valueOf(this.b), Integer.valueOf(this.c), Long.valueOf(this.k), Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
            }
        } catch (IOException e) {
            if (fd0.a) {
                fd0.a(this, "Because of the system cannot guarantee that all the buffers have been synchronized with physical media, or write to filefailed, we just not flushAndSync process to database too %s", e);
            }
        }
    }

    public nc0(yc0 yc0Var, tv tvVar, t50 t50Var, int i, int i2, boolean z, so1 so1Var, String str) {
        this.o = 0L;
        this.p = 0L;
        this.a = so1Var;
        this.j = str;
        this.e = yc0Var;
        this.f = z;
        this.d = t50Var;
        this.c = i2;
        this.b = i;
        this.n = yy.i().f();
        this.g = tvVar.a;
        this.h = tvVar.c;
        this.k = tvVar.b;
        this.i = tvVar.d;
    }
}
