package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class gf0 {
    public final List a;
    public final List b;
    public final List c;
    public final long d;

    public static class a {
        public final List a;
        public final List b;
        public final List c;
        public long d;

        public a(db1 db1Var) {
            this(db1Var, 7);
        }

        public a a(db1 db1Var, int i) {
            boolean z = false;
            rn1.b(db1Var != null, "Point cannot be null.");
            if (i >= 1 && i <= 7) {
                z = true;
            }
            rn1.b(z, "Invalid metering mode " + i);
            if ((i & 1) != 0) {
                this.a.add(db1Var);
            }
            if ((i & 2) != 0) {
                this.b.add(db1Var);
            }
            if ((i & 4) != 0) {
                this.c.add(db1Var);
            }
            return this;
        }

        public gf0 b() {
            return new gf0(this);
        }

        public a c(long j, TimeUnit timeUnit) {
            rn1.b(j >= 1, "autoCancelDuration must be at least 1");
            this.d = timeUnit.toMillis(j);
            return this;
        }

        public a(db1 db1Var, int i) {
            this.a = new ArrayList();
            this.b = new ArrayList();
            this.c = new ArrayList();
            this.d = 5000L;
            a(db1Var, i);
        }
    }

    public gf0(a aVar) {
        this.a = Collections.unmodifiableList(aVar.a);
        this.b = Collections.unmodifiableList(aVar.b);
        this.c = Collections.unmodifiableList(aVar.c);
        this.d = aVar.d;
    }

    public long a() {
        return this.d;
    }

    public List b() {
        return this.b;
    }

    public List c() {
        return this.a;
    }

    public List d() {
        return this.c;
    }

    public boolean e() {
        return this.d > 0;
    }
}
