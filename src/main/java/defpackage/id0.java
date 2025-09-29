package defpackage;

import java.io.IOException;

/* loaded from: classes2.dex */
public class id0 extends IOException {
    public long a;
    public long b;
    public long c;

    public id0(long j, long j2, long j3, Throwable th) {
        super(td0.n("The file is too large to store, breakpoint in bytes:  %d, required space in bytes: %d, but free space in bytes: %d", Long.valueOf(j3), Long.valueOf(j2), Long.valueOf(j)), th);
        a(j, j2, j3);
    }

    public final void a(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public id0(long j, long j2, long j3) {
        super(td0.n("The file is too large to store, breakpoint in bytes:  %d, required space in bytes: %d, but free space in bytes: %d", Long.valueOf(j3), Long.valueOf(j2), Long.valueOf(j)));
        a(j, j2, j3);
    }
}
