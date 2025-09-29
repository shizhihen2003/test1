package defpackage;

import android.util.Log;
import defpackage.jz;
import defpackage.kz;
import defpackage.rb1;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class r52 implements kz, kz.a {
    public final c00 a;
    public final kz.a b;
    public volatile int c;
    public volatile gz d;
    public volatile Object e;
    public volatile rb1.a f;
    public volatile hz g;

    public class a implements jz.a {
        public final /* synthetic */ rb1.a a;

        public a(rb1.a aVar) {
            this.a = aVar;
        }

        @Override // jz.a
        public void d(Exception exc) {
            if (r52.this.g(this.a)) {
                r52.this.i(this.a, exc);
            }
        }

        @Override // jz.a
        public void f(Object obj) {
            if (r52.this.g(this.a)) {
                r52.this.h(this.a, obj);
            }
        }
    }

    public r52(c00 c00Var, kz.a aVar) {
        this.a = c00Var;
        this.b = aVar;
    }

    @Override // kz.a
    public void a(oz0 oz0Var, Object obj, jz jzVar, mz mzVar, oz0 oz0Var2) {
        this.b.a(oz0Var, obj, jzVar, this.f.c.e(), oz0Var);
    }

    @Override // defpackage.kz
    public boolean b() {
        if (this.e != null) {
            Object obj = this.e;
            this.e = null;
            try {
                if (!e(obj)) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        if (this.d != null && this.d.b()) {
            return true;
        }
        this.d = null;
        this.f = null;
        boolean z = false;
        while (!z && f()) {
            List listG = this.a.g();
            int i = this.c;
            this.c = i + 1;
            this.f = (rb1.a) listG.get(i);
            if (this.f != null && (this.a.e().c(this.f.c.e()) || this.a.u(this.f.c.a()))) {
                j(this.f);
                z = true;
            }
        }
        return z;
    }

    @Override // kz.a
    public void c(oz0 oz0Var, Exception exc, jz jzVar, mz mzVar) {
        this.b.c(oz0Var, exc, jzVar, this.f.c.e());
    }

    @Override // defpackage.kz
    public void cancel() {
        rb1.a aVar = this.f;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    @Override // kz.a
    public void d() {
        throw new UnsupportedOperationException();
    }

    public final boolean e(Object obj) throws Throwable {
        long jB = v31.b();
        boolean z = false;
        try {
            com.bumptech.glide.load.data.a aVarO = this.a.o(obj);
            Object objA = aVarO.a();
            y80 y80VarQ = this.a.q(objA);
            iz izVar = new iz(y80VarQ, objA, this.a.k());
            hz hzVar = new hz(this.f.a, this.a.p());
            c40 c40VarD = this.a.d();
            c40VarD.b(hzVar, izVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Finished encoding source to cache, key: ");
                sb.append(hzVar);
                sb.append(", data: ");
                sb.append(obj);
                sb.append(", encoder: ");
                sb.append(y80VarQ);
                sb.append(", duration: ");
                sb.append(v31.a(jB));
            }
            if (c40VarD.a(hzVar) != null) {
                this.g = hzVar;
                this.d = new gz(Collections.singletonList(this.f.a), this.a, this);
                this.f.c.b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Attempt to write: ");
                sb2.append(this.g);
                sb2.append(", data: ");
                sb2.append(obj);
                sb2.append(" to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.b.a(this.f.a, aVarO.a(), this.f.c, this.f.c.e(), this.f.a);
                return false;
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    this.f.c.b();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean f() {
        return this.c < this.a.g().size();
    }

    public boolean g(rb1.a aVar) {
        rb1.a aVar2 = this.f;
        return aVar2 != null && aVar2 == aVar;
    }

    public void h(rb1.a aVar, Object obj) {
        e40 e40VarE = this.a.e();
        if (obj != null && e40VarE.c(aVar.c.e())) {
            this.e = obj;
            this.b.d();
        } else {
            kz.a aVar2 = this.b;
            oz0 oz0Var = aVar.a;
            jz jzVar = aVar.c;
            aVar2.a(oz0Var, obj, jzVar, jzVar.e(), this.g);
        }
    }

    public void i(rb1.a aVar, Exception exc) {
        kz.a aVar2 = this.b;
        hz hzVar = this.g;
        jz jzVar = aVar.c;
        aVar2.c(hzVar, exc, jzVar, jzVar.e());
    }

    public final void j(rb1.a aVar) {
        this.f.c.c(this.a.l(), new a(aVar));
    }
}
