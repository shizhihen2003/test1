package defpackage;

import defpackage.jz;
import defpackage.kz;
import defpackage.rb1;
import java.io.File;
import java.util.List;

/* loaded from: classes.dex */
public class rx1 implements kz, jz.a {
    public final kz.a a;
    public final c00 b;
    public int c;
    public int d = -1;
    public oz0 e;
    public List f;
    public int g;
    public volatile rb1.a i;
    public File j;
    public sx1 m;

    public rx1(c00 c00Var, kz.a aVar) {
        this.b = c00Var;
        this.a = aVar;
    }

    private boolean a() {
        return this.g < this.f.size();
    }

    @Override // defpackage.kz
    public boolean b() {
        vj0.a("ResourceCacheGenerator.startNext");
        try {
            List listC = this.b.c();
            boolean z = false;
            if (listC.isEmpty()) {
                vj0.e();
                return false;
            }
            List listM = this.b.m();
            if (listM.isEmpty()) {
                if (File.class.equals(this.b.r())) {
                    vj0.e();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.b.i() + " to " + this.b.r());
            }
            while (true) {
                if (this.f != null && a()) {
                    this.i = null;
                    while (!z && a()) {
                        List list = this.f;
                        int i = this.g;
                        this.g = i + 1;
                        this.i = ((rb1) list.get(i)).b(this.j, this.b.t(), this.b.f(), this.b.k());
                        if (this.i != null && this.b.u(this.i.c.a())) {
                            this.i.c.c(this.b.l(), this);
                            z = true;
                        }
                    }
                    vj0.e();
                    return z;
                }
                int i2 = this.d + 1;
                this.d = i2;
                if (i2 >= listM.size()) {
                    int i3 = this.c + 1;
                    this.c = i3;
                    if (i3 >= listC.size()) {
                        vj0.e();
                        return false;
                    }
                    this.d = 0;
                }
                oz0 oz0Var = (oz0) listC.get(this.c);
                Class cls = (Class) listM.get(this.d);
                this.m = new sx1(this.b.b(), oz0Var, this.b.p(), this.b.t(), this.b.f(), this.b.s(cls), cls, this.b.k());
                File fileA = this.b.d().a(this.m);
                this.j = fileA;
                if (fileA != null) {
                    this.e = oz0Var;
                    this.f = this.b.j(fileA);
                    this.g = 0;
                }
            }
        } catch (Throwable th) {
            vj0.e();
            throw th;
        }
    }

    @Override // defpackage.kz
    public void cancel() {
        rb1.a aVar = this.i;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    @Override // jz.a
    public void d(Exception exc) {
        this.a.c(this.m, exc, this.i.c, mz.RESOURCE_DISK_CACHE);
    }

    @Override // jz.a
    public void f(Object obj) {
        this.a.a(this.e, obj, this.i.c, mz.RESOURCE_DISK_CACHE, this.m);
    }
}
