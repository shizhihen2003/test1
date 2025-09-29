package defpackage;

import java.util.Queue;

/* loaded from: classes.dex */
public class qb1 {
    public final r61 a;

    public class a extends r61 {
        public a(long j) {
            super(j);
        }

        @Override // defpackage.r61
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public void j(b bVar, Object obj) {
            bVar.c();
        }
    }

    public static final class b {
        public static final Queue d = ck2.f(0);
        public int a;
        public int b;
        public Object c;

        public static b a(Object obj, int i, int i2) {
            b bVar;
            Queue queue = d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b();
            }
            bVar.b(obj, i, i2);
            return bVar;
        }

        public final void b(Object obj, int i, int i2) {
            this.c = obj;
            this.b = i;
            this.a = i2;
        }

        public void c() {
            Queue queue = d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.b == bVar.b && this.a == bVar.a && this.c.equals(bVar.c);
        }

        public int hashCode() {
            return (((this.a * 31) + this.b) * 31) + this.c.hashCode();
        }
    }

    public qb1(long j) {
        this.a = new a(j);
    }

    public Object a(Object obj, int i, int i2) {
        b bVarA = b.a(obj, i, i2);
        Object objG = this.a.g(bVarA);
        bVarA.c();
        return objG;
    }

    public void b(Object obj, int i, int i2, Object obj2) {
        this.a.k(b.a(obj, i, i2), obj2);
    }
}
