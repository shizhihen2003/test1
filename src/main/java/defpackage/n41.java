package defpackage;

import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class n41 extends l41 {
    public final long a;
    public final long b;
    public boolean c;
    public long d;

    public n41(long j, long j2, long j3) {
        this.a = j3;
        this.b = j2;
        boolean z = true;
        if (j3 <= 0 ? j < j2 : j > j2) {
            z = false;
        }
        this.c = z;
        this.d = z ? j : j2;
    }

    @Override // defpackage.l41
    public long a() {
        long j = this.d;
        if (j != this.b) {
            this.d = this.a + j;
        } else {
            if (!this.c) {
                throw new NoSuchElementException();
            }
            this.c = false;
        }
        return j;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.c;
    }
}
