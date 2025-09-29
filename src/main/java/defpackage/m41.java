package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes2.dex */
public abstract class m41 implements Iterable, jz0 {
    public static final a d = new a(null);
    public final long a;
    public final long b;
    public final long c;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public m41(long j, long j2, long j3) {
        if (j3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (j3 == Long.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        this.a = j;
        this.b = nq1.d(j, j2, j3);
        this.c = j3;
    }

    public final long d() {
        return this.a;
    }

    public final long e() {
        return this.b;
    }

    @Override // java.lang.Iterable
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public l41 iterator() {
        return new n41(this.a, this.b, this.c);
    }
}
