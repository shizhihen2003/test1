package defpackage;

import android.os.Build;
import android.util.Log;
import defpackage.e00;
import defpackage.gw1;
import defpackage.kz;
import defpackage.qb0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class d00 implements kz.a, Runnable, Comparable, qb0.f {
    public Thread A;
    public oz0 B;
    public oz0 C;
    public Object D;
    public mz E;
    public jz F;
    public volatile kz G;
    public volatile boolean H;
    public volatile boolean I;
    public boolean J;
    public final e d;
    public final ym1 e;
    public com.bumptech.glide.c i;
    public oz0 j;
    public po1 m;
    public f90 n;
    public int p;
    public int q;
    public e40 r;
    public ji1 s;
    public b t;
    public int u;
    public h v;
    public g w;
    public long x;
    public boolean y;
    public Object z;
    public final c00 a = new c00();
    public final List b = new ArrayList();
    public final w62 c = w62.a();
    public final d f = new d();
    public final f g = new f();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[x80.values().length];
            c = iArr;
            try {
                iArr[x80.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[x80.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[h.values().length];
            b = iArr2;
            try {
                iArr2[h.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[h.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[h.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[h.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[h.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[g.values().length];
            a = iArr3;
            try {
                iArr3[g.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[g.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[g.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public interface b {
        void b(rj0 rj0Var);

        void c(px1 px1Var, mz mzVar, boolean z);

        void d(d00 d00Var);
    }

    public final class c implements e00.a {
        public final mz a;

        public c(mz mzVar) {
            this.a = mzVar;
        }

        @Override // e00.a
        public px1 a(px1 px1Var) {
            return d00.this.v(this.a, px1Var);
        }
    }

    public static class d {
        public oz0 a;
        public yx1 b;
        public t31 c;

        public void a() {
            this.a = null;
            this.b = null;
            this.c = null;
        }

        public void b(e eVar, ji1 ji1Var) {
            vj0.a("DecodeJob.encode");
            try {
                eVar.a().b(this.a, new iz(this.b, this.c, ji1Var));
            } finally {
                this.c.f();
                vj0.e();
            }
        }

        public boolean c() {
            return this.c != null;
        }

        public void d(oz0 oz0Var, yx1 yx1Var, t31 t31Var) {
            this.a = oz0Var;
            this.b = yx1Var;
            this.c = t31Var;
        }
    }

    public interface e {
        c40 a();
    }

    public static class f {
        public boolean a;
        public boolean b;
        public boolean c;

        public final boolean a(boolean z) {
            return (this.c || z || this.b) && this.a;
        }

        public synchronized boolean b() {
            this.b = true;
            return a(false);
        }

        public synchronized boolean c() {
            this.c = true;
            return a(false);
        }

        public synchronized boolean d(boolean z) {
            this.a = true;
            return a(z);
        }

        public synchronized void e() {
            this.b = false;
            this.a = false;
            this.c = false;
        }
    }

    public enum g {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    public enum h {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    public d00(e eVar, ym1 ym1Var) {
        this.d = eVar;
        this.e = ym1Var;
    }

    public final void A() {
        int i = a.a[this.w.ordinal()];
        if (i == 1) {
            this.v = k(h.INITIALIZE);
            this.G = j();
            y();
        } else if (i == 2) {
            y();
        } else {
            if (i == 3) {
                i();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.w);
        }
    }

    public final void B() {
        Throwable th;
        this.c.c();
        if (!this.H) {
            this.H = true;
            return;
        }
        if (this.b.isEmpty()) {
            th = null;
        } else {
            List list = this.b;
            th = (Throwable) list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    public boolean C() {
        h hVarK = k(h.INITIALIZE);
        return hVarK == h.RESOURCE_CACHE || hVarK == h.DATA_CACHE;
    }

    @Override // kz.a
    public void a(oz0 oz0Var, Object obj, jz jzVar, mz mzVar, oz0 oz0Var2) {
        this.B = oz0Var;
        this.D = obj;
        this.F = jzVar;
        this.E = mzVar;
        this.C = oz0Var2;
        this.J = oz0Var != this.a.c().get(0);
        if (Thread.currentThread() != this.A) {
            this.w = g.DECODE_DATA;
            this.t.d(this);
        } else {
            vj0.a("DecodeJob.decodeFromRetrievedData");
            try {
                i();
            } finally {
                vj0.e();
            }
        }
    }

    public void b() {
        this.I = true;
        kz kzVar = this.G;
        if (kzVar != null) {
            kzVar.cancel();
        }
    }

    @Override // kz.a
    public void c(oz0 oz0Var, Exception exc, jz jzVar, mz mzVar) {
        jzVar.b();
        rj0 rj0Var = new rj0("Fetching data failed", exc);
        rj0Var.j(oz0Var, mzVar, jzVar.a());
        this.b.add(rj0Var);
        if (Thread.currentThread() == this.A) {
            y();
        } else {
            this.w = g.SWITCH_TO_SOURCE_SERVICE;
            this.t.d(this);
        }
    }

    @Override // kz.a
    public void d() {
        this.w = g.SWITCH_TO_SOURCE_SERVICE;
        this.t.d(this);
    }

    @Override // qb0.f
    public w62 e() {
        return this.c;
    }

    @Override // java.lang.Comparable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public int compareTo(d00 d00Var) {
        int iM = m() - d00Var.m();
        return iM == 0 ? this.u - d00Var.u : iM;
    }

    public final px1 g(jz jzVar, Object obj, mz mzVar) {
        if (obj == null) {
            jzVar.b();
            return null;
        }
        try {
            long jB = v31.b();
            px1 px1VarH = h(obj, mzVar);
            if (Log.isLoggable("DecodeJob", 2)) {
                o("Decoded result " + px1VarH, jB);
            }
            return px1VarH;
        } finally {
            jzVar.b();
        }
    }

    public final px1 h(Object obj, mz mzVar) {
        return z(obj, mzVar, this.a.h(obj.getClass()));
    }

    public final void i() {
        px1 px1VarG;
        if (Log.isLoggable("DecodeJob", 2)) {
            p("Retrieved data", this.x, "data: " + this.D + ", cache key: " + this.B + ", fetcher: " + this.F);
        }
        try {
            px1VarG = g(this.F, this.D, this.E);
        } catch (rj0 e2) {
            e2.i(this.C, this.E);
            this.b.add(e2);
            px1VarG = null;
        }
        if (px1VarG != null) {
            r(px1VarG, this.E, this.J);
        } else {
            y();
        }
    }

    public final kz j() {
        int i = a.b[this.v.ordinal()];
        if (i == 1) {
            return new rx1(this.a, this);
        }
        if (i == 2) {
            return new gz(this.a, this);
        }
        if (i == 3) {
            return new r52(this.a, this);
        }
        if (i == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.v);
    }

    public final h k(h hVar) {
        int i = a.b[hVar.ordinal()];
        if (i == 1) {
            return this.r.a() ? h.DATA_CACHE : k(h.DATA_CACHE);
        }
        if (i == 2) {
            return this.y ? h.FINISHED : h.SOURCE;
        }
        if (i == 3 || i == 4) {
            return h.FINISHED;
        }
        if (i == 5) {
            return this.r.b() ? h.RESOURCE_CACHE : k(h.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + hVar);
    }

    public final ji1 l(mz mzVar) {
        ji1 ji1Var = this.s;
        if (Build.VERSION.SDK_INT < 26) {
            return ji1Var;
        }
        boolean z = mzVar == mz.RESOURCE_DISK_CACHE || this.a.x();
        hi1 hi1Var = d60.j;
        Boolean bool = (Boolean) ji1Var.c(hi1Var);
        if (bool != null && (!bool.booleanValue() || z)) {
            return ji1Var;
        }
        ji1 ji1Var2 = new ji1();
        ji1Var2.d(this.s);
        ji1Var2.e(hi1Var, Boolean.valueOf(z));
        return ji1Var2;
    }

    public final int m() {
        return this.m.ordinal();
    }

    public d00 n(com.bumptech.glide.c cVar, Object obj, f90 f90Var, oz0 oz0Var, int i, int i2, Class cls, Class cls2, po1 po1Var, e40 e40Var, Map map, boolean z, boolean z2, boolean z3, ji1 ji1Var, b bVar, int i3) {
        this.a.v(cVar, obj, oz0Var, i, i2, e40Var, cls, cls2, po1Var, ji1Var, map, z, z2, this.d);
        this.i = cVar;
        this.j = oz0Var;
        this.m = po1Var;
        this.n = f90Var;
        this.p = i;
        this.q = i2;
        this.r = e40Var;
        this.y = z3;
        this.s = ji1Var;
        this.t = bVar;
        this.u = i3;
        this.w = g.INITIALIZE;
        this.z = obj;
        return this;
    }

    public final void o(String str, long j) {
        p(str, j, null);
    }

    public final void p(String str, long j, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(v31.a(j));
        sb.append(", load key: ");
        sb.append(this.n);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
    }

    public final void q(px1 px1Var, mz mzVar, boolean z) {
        B();
        this.t.c(px1Var, mzVar, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(px1 px1Var, mz mzVar, boolean z) {
        t31 t31Var;
        vj0.a("DecodeJob.notifyEncodeAndRelease");
        try {
            if (px1Var instanceof as0) {
                ((as0) px1Var).initialize();
            }
            if (this.f.c()) {
                px1Var = t31.c(px1Var);
                t31Var = px1Var;
            } else {
                t31Var = 0;
            }
            q(px1Var, mzVar, z);
            this.v = h.ENCODE;
            try {
                if (this.f.c()) {
                    this.f.b(this.d, this.s);
                }
                t();
                vj0.e();
            } finally {
                if (t31Var != 0) {
                    t31Var.f();
                }
            }
        } catch (Throwable th) {
            vj0.e();
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        vj0.c("DecodeJob#run(reason=%s, model=%s)", this.w, this.z);
        jz jzVar = this.F;
        try {
            try {
                if (this.I) {
                    s();
                    if (jzVar != null) {
                        jzVar.b();
                    }
                    vj0.e();
                    return;
                }
                A();
                if (jzVar != null) {
                    jzVar.b();
                }
                vj0.e();
            } catch (lh e2) {
                throw e2;
            } catch (Throwable th) {
                if (Log.isLoggable("DecodeJob", 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("DecodeJob threw unexpectedly, isCancelled: ");
                    sb.append(this.I);
                    sb.append(", stage: ");
                    sb.append(this.v);
                }
                if (this.v != h.ENCODE) {
                    this.b.add(th);
                    s();
                }
                if (!this.I) {
                    throw th;
                }
                throw th;
            }
        } catch (Throwable th2) {
            if (jzVar != null) {
                jzVar.b();
            }
            vj0.e();
            throw th2;
        }
    }

    public final void s() {
        B();
        this.t.b(new rj0("Failed to load resource", new ArrayList(this.b)));
        u();
    }

    public final void t() {
        if (this.g.b()) {
            x();
        }
    }

    public final void u() {
        if (this.g.c()) {
            x();
        }
    }

    public px1 v(mz mzVar, px1 px1Var) {
        px1 px1VarA;
        ag2 ag2Var;
        x80 x80VarB;
        oz0 hzVar;
        Class<?> cls = px1Var.get().getClass();
        yx1 yx1VarN = null;
        if (mzVar != mz.RESOURCE_DISK_CACHE) {
            ag2 ag2VarS = this.a.s(cls);
            ag2Var = ag2VarS;
            px1VarA = ag2VarS.a(this.i, px1Var, this.p, this.q);
        } else {
            px1VarA = px1Var;
            ag2Var = null;
        }
        if (!px1Var.equals(px1VarA)) {
            px1Var.recycle();
        }
        if (this.a.w(px1VarA)) {
            yx1VarN = this.a.n(px1VarA);
            x80VarB = yx1VarN.b(this.s);
        } else {
            x80VarB = x80.NONE;
        }
        yx1 yx1Var = yx1VarN;
        if (!this.r.d(!this.a.y(this.B), mzVar, x80VarB)) {
            return px1VarA;
        }
        if (yx1Var == null) {
            throw new gw1.d(px1VarA.get().getClass());
        }
        int i = a.c[x80VarB.ordinal()];
        if (i == 1) {
            hzVar = new hz(this.B, this.j);
        } else {
            if (i != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + x80VarB);
            }
            hzVar = new sx1(this.a.b(), this.B, this.j, this.p, this.q, ag2Var, cls, this.s);
        }
        t31 t31VarC = t31.c(px1VarA);
        this.f.d(hzVar, yx1Var, t31VarC);
        return t31VarC;
    }

    public void w(boolean z) {
        if (this.g.d(z)) {
            x();
        }
    }

    public final void x() {
        this.g.e();
        this.f.a();
        this.a.a();
        this.H = false;
        this.i = null;
        this.j = null;
        this.s = null;
        this.m = null;
        this.n = null;
        this.t = null;
        this.v = null;
        this.G = null;
        this.A = null;
        this.B = null;
        this.D = null;
        this.E = null;
        this.F = null;
        this.x = 0L;
        this.I = false;
        this.z = null;
        this.b.clear();
        this.e.release(this);
    }

    public final void y() {
        this.A = Thread.currentThread();
        this.x = v31.b();
        boolean zB = false;
        while (!this.I && this.G != null && !(zB = this.G.b())) {
            this.v = k(this.v);
            this.G = j();
            if (this.v == h.SOURCE) {
                d();
                return;
            }
        }
        if ((this.v == h.FINISHED || this.I) && !zB) {
            s();
        }
    }

    public final px1 z(Object obj, mz mzVar, v21 v21Var) {
        ji1 ji1VarL = l(mzVar);
        com.bumptech.glide.load.data.a aVarL = this.i.i().l(obj);
        try {
            return v21Var.a(aVarL, ji1VarL, this.p, this.q, new c(mzVar));
        } finally {
            aVarL.b();
        }
    }
}
