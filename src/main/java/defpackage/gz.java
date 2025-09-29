package defpackage;

import defpackage.jz;
import defpackage.kz;
import defpackage.rb1;
import java.io.File;
import java.util.List;

/* loaded from: classes.dex */
public class gz implements kz, jz.a {
    public final List a;
    public final c00 b;
    public final kz.a c;
    public int d;
    public oz0 e;
    public List f;
    public int g;
    public volatile rb1.a i;
    public File j;

    public gz(c00 c00Var, kz.a aVar) {
        this(c00Var.c(), c00Var, aVar);
    }

    private boolean a() {
        return this.g < this.f.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
    
        if (a() == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
    
        r0 = r7.f;
        r3 = r7.g;
        r7.g = r3 + 1;
        r7.i = ((defpackage.rb1) r0.get(r3)).b(r7.j, r7.b.t(), r7.b.f(), r7.b.k());
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0047, code lost:
    
        if (r7.i == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0057, code lost:
    
        if (r7.b.u(r7.i.c.a()) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        r7.i.c.c(r7.b.l(), r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0066, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
    
        r7.i = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0015, code lost:
    
        if (r2 != false) goto L40;
     */
    @Override // defpackage.kz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b() {
        /*
            r7 = this;
            java.lang.String r0 = "DataCacheGenerator.startNext"
            defpackage.vj0.a(r0)
        L5:
            java.util.List r0 = r7.f     // Catch: java.lang.Throwable -> L68
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L6e
            boolean r0 = r7.a()     // Catch: java.lang.Throwable -> L68
            if (r0 != 0) goto L12
            goto L6e
        L12:
            r0 = 0
            r7.i = r0     // Catch: java.lang.Throwable -> L68
        L15:
            if (r2 != 0) goto L6a
            boolean r0 = r7.a()     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L6a
            java.util.List r0 = r7.f     // Catch: java.lang.Throwable -> L68
            int r3 = r7.g     // Catch: java.lang.Throwable -> L68
            int r4 = r3 + 1
            r7.g = r4     // Catch: java.lang.Throwable -> L68
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Throwable -> L68
            rb1 r0 = (defpackage.rb1) r0     // Catch: java.lang.Throwable -> L68
            java.io.File r3 = r7.j     // Catch: java.lang.Throwable -> L68
            c00 r4 = r7.b     // Catch: java.lang.Throwable -> L68
            int r4 = r4.t()     // Catch: java.lang.Throwable -> L68
            c00 r5 = r7.b     // Catch: java.lang.Throwable -> L68
            int r5 = r5.f()     // Catch: java.lang.Throwable -> L68
            c00 r6 = r7.b     // Catch: java.lang.Throwable -> L68
            ji1 r6 = r6.k()     // Catch: java.lang.Throwable -> L68
            rb1$a r0 = r0.b(r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L68
            r7.i = r0     // Catch: java.lang.Throwable -> L68
            rb1$a r0 = r7.i     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L15
            c00 r0 = r7.b     // Catch: java.lang.Throwable -> L68
            rb1$a r3 = r7.i     // Catch: java.lang.Throwable -> L68
            jz r3 = r3.c     // Catch: java.lang.Throwable -> L68
            java.lang.Class r3 = r3.a()     // Catch: java.lang.Throwable -> L68
            boolean r0 = r0.u(r3)     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L15
            rb1$a r0 = r7.i     // Catch: java.lang.Throwable -> L68
            jz r0 = r0.c     // Catch: java.lang.Throwable -> L68
            c00 r2 = r7.b     // Catch: java.lang.Throwable -> L68
            po1 r2 = r2.l()     // Catch: java.lang.Throwable -> L68
            r0.c(r2, r7)     // Catch: java.lang.Throwable -> L68
            r2 = r1
            goto L15
        L68:
            r0 = move-exception
            goto Lb0
        L6a:
            defpackage.vj0.e()
            return r2
        L6e:
            int r0 = r7.d     // Catch: java.lang.Throwable -> L68
            int r0 = r0 + r1
            r7.d = r0     // Catch: java.lang.Throwable -> L68
            java.util.List r1 = r7.a     // Catch: java.lang.Throwable -> L68
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L68
            if (r0 < r1) goto L7f
            defpackage.vj0.e()
            return r2
        L7f:
            java.util.List r0 = r7.a     // Catch: java.lang.Throwable -> L68
            int r1 = r7.d     // Catch: java.lang.Throwable -> L68
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> L68
            oz0 r0 = (defpackage.oz0) r0     // Catch: java.lang.Throwable -> L68
            hz r1 = new hz     // Catch: java.lang.Throwable -> L68
            c00 r3 = r7.b     // Catch: java.lang.Throwable -> L68
            oz0 r3 = r3.p()     // Catch: java.lang.Throwable -> L68
            r1.<init>(r0, r3)     // Catch: java.lang.Throwable -> L68
            c00 r3 = r7.b     // Catch: java.lang.Throwable -> L68
            c40 r3 = r3.d()     // Catch: java.lang.Throwable -> L68
            java.io.File r1 = r3.a(r1)     // Catch: java.lang.Throwable -> L68
            r7.j = r1     // Catch: java.lang.Throwable -> L68
            if (r1 == 0) goto L5
            r7.e = r0     // Catch: java.lang.Throwable -> L68
            c00 r0 = r7.b     // Catch: java.lang.Throwable -> L68
            java.util.List r0 = r0.j(r1)     // Catch: java.lang.Throwable -> L68
            r7.f = r0     // Catch: java.lang.Throwable -> L68
            r7.g = r2     // Catch: java.lang.Throwable -> L68
            goto L5
        Lb0:
            defpackage.vj0.e()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gz.b():boolean");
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
        this.c.c(this.e, exc, this.i.c, mz.DATA_DISK_CACHE);
    }

    @Override // jz.a
    public void f(Object obj) {
        this.c.a(this.e, obj, this.i.c, mz.DATA_DISK_CACHE, this.e);
    }

    public gz(List list, c00 c00Var, kz.a aVar) {
        this.d = -1;
        this.a = list;
        this.b = c00Var;
        this.c = aVar;
    }
}
