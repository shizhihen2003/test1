package defpackage;

import android.util.Log;
import cn.leancloud.Messages;
import defpackage.ba1;
import defpackage.c40;
import defpackage.d00;
import defpackage.h90;
import defpackage.qb0;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class b90 implements e90, ba1.a, h90.a {
    public static final boolean i = Log.isLoggable("Engine", 2);
    public final qy0 a;
    public final g90 b;
    public final ba1 c;
    public final b d;
    public final cy1 e;
    public final c f;
    public final a g;
    public final i2 h;

    public static class a {
        public final d00.e a;
        public final ym1 b = qb0.d(Messages.OpType.modify_VALUE, new C0035a());
        public int c;

        /* renamed from: b90$a$a, reason: collision with other inner class name */
        public class C0035a implements qb0.d {
            public C0035a() {
            }

            @Override // qb0.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public d00 create() {
                a aVar = a.this;
                return new d00(aVar.a, aVar.b);
            }
        }

        public a(d00.e eVar) {
            this.a = eVar;
        }

        public d00 a(com.bumptech.glide.c cVar, Object obj, f90 f90Var, oz0 oz0Var, int i, int i2, Class cls, Class cls2, po1 po1Var, e40 e40Var, Map map, boolean z, boolean z2, boolean z3, ji1 ji1Var, d00.b bVar) {
            d00 d00Var = (d00) qn1.d((d00) this.b.acquire());
            int i3 = this.c;
            this.c = i3 + 1;
            return d00Var.n(cVar, obj, f90Var, oz0Var, i, i2, cls, cls2, po1Var, e40Var, map, z, z2, z3, ji1Var, bVar, i3);
        }
    }

    public static class b {
        public final sj0 a;
        public final sj0 b;
        public final sj0 c;
        public final sj0 d;
        public final e90 e;
        public final h90.a f;
        public final ym1 g = qb0.d(Messages.OpType.modify_VALUE, new a());

        public class a implements qb0.d {
            public a() {
            }

            @Override // qb0.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public d90 create() {
                b bVar = b.this;
                return new d90(bVar.a, bVar.b, bVar.c, bVar.d, bVar.e, bVar.f, bVar.g);
            }
        }

        public b(sj0 sj0Var, sj0 sj0Var2, sj0 sj0Var3, sj0 sj0Var4, e90 e90Var, h90.a aVar) {
            this.a = sj0Var;
            this.b = sj0Var2;
            this.c = sj0Var3;
            this.d = sj0Var4;
            this.e = e90Var;
            this.f = aVar;
        }

        public d90 a(oz0 oz0Var, boolean z, boolean z2, boolean z3, boolean z4) {
            return ((d90) qn1.d((d90) this.g.acquire())).l(oz0Var, z, z2, z3, z4);
        }
    }

    public static class c implements d00.e {
        public final c40.a a;
        public volatile c40 b;

        public c(c40.a aVar) {
            this.a = aVar;
        }

        @Override // d00.e
        public c40 a() {
            if (this.b == null) {
                synchronized (this) {
                    try {
                        if (this.b == null) {
                            this.b = this.a.build();
                        }
                        if (this.b == null) {
                            this.b = new d40();
                        }
                    } finally {
                    }
                }
            }
            return this.b;
        }
    }

    public class d {
        public final d90 a;
        public final tx1 b;

        public d(tx1 tx1Var, d90 d90Var) {
            this.b = tx1Var;
            this.a = d90Var;
        }

        public void a() {
            synchronized (b90.this) {
                this.a.r(this.b);
            }
        }
    }

    public b90(ba1 ba1Var, c40.a aVar, sj0 sj0Var, sj0 sj0Var2, sj0 sj0Var3, sj0 sj0Var4, boolean z) {
        this(ba1Var, aVar, sj0Var, sj0Var2, sj0Var3, sj0Var4, null, null, null, null, null, null, z);
    }

    public static void j(String str, long j, oz0 oz0Var) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(v31.a(j));
        sb.append("ms, key: ");
        sb.append(oz0Var);
    }

    @Override // h90.a
    public void a(oz0 oz0Var, h90 h90Var) {
        this.h.d(oz0Var);
        if (h90Var.d()) {
            this.c.e(oz0Var, h90Var);
        } else {
            this.e.a(h90Var, false);
        }
    }

    @Override // defpackage.e90
    public synchronized void b(d90 d90Var, oz0 oz0Var, h90 h90Var) {
        if (h90Var != null) {
            try {
                if (h90Var.d()) {
                    this.h.a(oz0Var, h90Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a.d(oz0Var, d90Var);
    }

    @Override // defpackage.e90
    public synchronized void c(d90 d90Var, oz0 oz0Var) {
        this.a.d(oz0Var, d90Var);
    }

    @Override // ba1.a
    public void d(px1 px1Var) {
        this.e.a(px1Var, true);
    }

    public final h90 e(oz0 oz0Var) {
        px1 px1VarC = this.c.c(oz0Var);
        if (px1VarC == null) {
            return null;
        }
        return px1VarC instanceof h90 ? (h90) px1VarC : new h90(px1VarC, true, true, oz0Var, this);
    }

    public d f(com.bumptech.glide.c cVar, Object obj, oz0 oz0Var, int i2, int i3, Class cls, Class cls2, po1 po1Var, e40 e40Var, Map map, boolean z, boolean z2, ji1 ji1Var, boolean z3, boolean z4, boolean z5, boolean z6, tx1 tx1Var, Executor executor) {
        long jB = i ? v31.b() : 0L;
        f90 f90VarA = this.b.a(obj, oz0Var, i2, i3, map, cls, cls2, ji1Var);
        synchronized (this) {
            try {
                h90 h90VarI = i(f90VarA, z3, jB);
                if (h90VarI == null) {
                    return l(cVar, obj, oz0Var, i2, i3, cls, cls2, po1Var, e40Var, map, z, z2, ji1Var, z3, z4, z5, z6, tx1Var, executor, f90VarA, jB);
                }
                tx1Var.c(h90VarI, mz.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final h90 g(oz0 oz0Var) {
        h90 h90VarE = this.h.e(oz0Var);
        if (h90VarE != null) {
            h90VarE.b();
        }
        return h90VarE;
    }

    public final h90 h(oz0 oz0Var) {
        h90 h90VarE = e(oz0Var);
        if (h90VarE != null) {
            h90VarE.b();
            this.h.a(oz0Var, h90VarE);
        }
        return h90VarE;
    }

    public final h90 i(f90 f90Var, boolean z, long j) {
        if (!z) {
            return null;
        }
        h90 h90VarG = g(f90Var);
        if (h90VarG != null) {
            if (i) {
                j("Loaded resource from active resources", j, f90Var);
            }
            return h90VarG;
        }
        h90 h90VarH = h(f90Var);
        if (h90VarH == null) {
            return null;
        }
        if (i) {
            j("Loaded resource from cache", j, f90Var);
        }
        return h90VarH;
    }

    public void k(px1 px1Var) {
        if (!(px1Var instanceof h90)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((h90) px1Var).e();
    }

    public final d l(com.bumptech.glide.c cVar, Object obj, oz0 oz0Var, int i2, int i3, Class cls, Class cls2, po1 po1Var, e40 e40Var, Map map, boolean z, boolean z2, ji1 ji1Var, boolean z3, boolean z4, boolean z5, boolean z6, tx1 tx1Var, Executor executor, f90 f90Var, long j) {
        d90 d90VarA = this.a.a(f90Var, z6);
        if (d90VarA != null) {
            d90VarA.a(tx1Var, executor);
            if (i) {
                j("Added to existing load", j, f90Var);
            }
            return new d(tx1Var, d90VarA);
        }
        d90 d90VarA2 = this.d.a(f90Var, z3, z4, z5, z6);
        d00 d00VarA = this.g.a(cVar, obj, f90Var, oz0Var, i2, i3, cls, cls2, po1Var, e40Var, map, z, z2, z6, ji1Var, d90VarA2);
        this.a.c(f90Var, d90VarA2);
        d90VarA2.a(tx1Var, executor);
        d90VarA2.s(d00VarA);
        if (i) {
            j("Started new load", j, f90Var);
        }
        return new d(tx1Var, d90VarA2);
    }

    public b90(ba1 ba1Var, c40.a aVar, sj0 sj0Var, sj0 sj0Var2, sj0 sj0Var3, sj0 sj0Var4, qy0 qy0Var, g90 g90Var, i2 i2Var, b bVar, a aVar2, cy1 cy1Var, boolean z) {
        this.c = ba1Var;
        c cVar = new c(aVar);
        this.f = cVar;
        i2 i2Var2 = i2Var == null ? new i2(z) : i2Var;
        this.h = i2Var2;
        i2Var2.f(this);
        this.b = g90Var == null ? new g90() : g90Var;
        this.a = qy0Var == null ? new qy0() : qy0Var;
        this.d = bVar == null ? new b(sj0Var, sj0Var2, sj0Var3, sj0Var4, this, this) : bVar;
        this.g = aVar2 == null ? new a(cVar) : aVar2;
        this.e = cy1Var == null ? new cy1() : cy1Var;
        ba1Var.d(this);
    }
}
