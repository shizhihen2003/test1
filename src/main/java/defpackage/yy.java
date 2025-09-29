package defpackage;

import defpackage.dd0;
import java.io.File;

/* loaded from: classes2.dex */
public class yy {
    public s50 a;
    public dd0.a b;
    public dd0.b c;
    public dd0.d d;
    public zc0 e;
    public dd0.c f;

    public static final class a {
        public static final yy a = new yy();
    }

    public static yy i() {
        return a.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0181  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m(zc0.a r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 415
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yy.m(zc0$a):void");
    }

    public yc0 a(String str) {
        return e().a(str);
    }

    public jd0 b(File file) {
        return k().a(file);
    }

    public int c(int i, String str, String str2, long j) {
        return d().a(i, str, str2, j);
    }

    public final dd0.a d() {
        dd0.a aVar = this.b;
        if (aVar != null) {
            return aVar;
        }
        synchronized (this) {
            try {
                if (this.b == null) {
                    this.b = g().a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.b;
    }

    public final dd0.b e() {
        dd0.b bVar = this.c;
        if (bVar != null) {
            return bVar;
        }
        synchronized (this) {
            try {
                if (this.c == null) {
                    this.c = g().b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.c;
    }

    public zc0 f() {
        zc0 zc0Var = this.e;
        if (zc0Var != null) {
            return zc0Var;
        }
        synchronized (this) {
            try {
                if (this.e == null) {
                    zc0 zc0VarC = g().c();
                    this.e = zc0VarC;
                    m(zc0VarC.b());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.e;
    }

    public final s50 g() {
        s50 s50Var = this.a;
        if (s50Var != null) {
            return s50Var;
        }
        synchronized (this) {
            try {
                if (this.a == null) {
                    this.a = new s50();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.a;
    }

    public dd0.c h() {
        dd0.c cVar = this.f;
        if (cVar != null) {
            return cVar;
        }
        synchronized (this) {
            try {
                if (this.f == null) {
                    this.f = g().i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f;
    }

    public int j() {
        return g().l();
    }

    public final dd0.d k() {
        dd0.d dVar = this.d;
        if (dVar != null) {
            return dVar;
        }
        synchronized (this) {
            try {
                if (this.d == null) {
                    this.d = g().j();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.d;
    }

    public boolean l() {
        return k().b();
    }
}
