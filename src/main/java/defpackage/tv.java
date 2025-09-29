package defpackage;

/* loaded from: classes2.dex */
public class tv {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final boolean f;

    public static class b {
        public static tv a(long j) {
            return new tv(0L, 0L, -1L, j);
        }

        public static tv b(long j, long j2, long j3, long j4) {
            return new tv(j, j2, j3, j4);
        }

        public static tv c(long j, long j2, long j3) {
            return new tv(j, j2, -1L, j3);
        }

        public static tv d() {
            return new tv();
        }

        public static tv e() {
            return new tv(0L, 0L, 0L, 0L, true);
        }
    }

    public void a(yc0 yc0Var) {
        if (this.e) {
            return;
        }
        if (this.f && kd0.a().h) {
            yc0Var.h("HEAD");
        }
        yc0Var.e("Range", this.c == -1 ? td0.n("bytes=%d-", Long.valueOf(this.b)) : td0.n("bytes=%d-%d", Long.valueOf(this.b), Long.valueOf(this.c)));
    }

    public String toString() {
        return td0.n("range[%d, %d) current offset[%d]", Long.valueOf(this.a), Long.valueOf(this.c), Long.valueOf(this.b));
    }

    public tv() {
        this.a = 0L;
        this.b = 0L;
        this.c = 0L;
        this.d = 0L;
        this.e = false;
        this.f = true;
    }

    public tv(long j, long j2, long j3, long j4) {
        this(j, j2, j3, j4, false);
    }

    public tv(long j, long j2, long j3, long j4, boolean z) {
        if (!(j == 0 && j3 == 0) && z) {
            throw new IllegalArgumentException();
        }
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = z;
        this.f = false;
    }
}
