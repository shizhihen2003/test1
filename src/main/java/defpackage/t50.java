package defpackage;

import com.liulishuo.filedownloader.model.FileDownloadHeader;
import defpackage.rv;

/* loaded from: classes2.dex */
public class t50 implements Runnable {
    public final rv a;
    public final so1 b;
    public final String c;
    public final boolean d;
    public nc0 e;
    public volatile boolean f;
    public final int g;
    public final int i;

    public static class b {
        public final rv.b a = new rv.b();
        public so1 b;
        public String c;
        public Boolean d;
        public Integer e;

        public t50 a() {
            if (this.b == null || this.c == null || this.d == null || this.e == null) {
                throw new IllegalArgumentException(td0.n("%s %s %B", this.b, this.c, this.d));
            }
            rv rvVarA = this.a.a();
            return new t50(rvVarA.a, this.e.intValue(), rvVarA, this.b, this.d.booleanValue(), this.c);
        }

        public b b(so1 so1Var) {
            this.b = so1Var;
            return this;
        }

        public b c(Integer num) {
            this.e = num;
            return this;
        }

        public b d(tv tvVar) {
            this.a.b(tvVar);
            return this;
        }

        public b e(String str) {
            this.a.d(str);
            return this;
        }

        public b f(FileDownloadHeader fileDownloadHeader) {
            this.a.e(fileDownloadHeader);
            return this;
        }

        public b g(int i) {
            this.a.c(i);
            return this;
        }

        public b h(String str) {
            this.c = str;
            return this;
        }

        public b i(String str) {
            this.a.f(str);
            return this;
        }

        public b j(boolean z) {
            this.d = Boolean.valueOf(z);
            return this;
        }
    }

    public void a() {
        c();
    }

    public final long b() {
        zc0 zc0VarF = yy.i().f();
        if (this.i < 0) {
            return zc0VarF.o(this.g).h();
        }
        for (sv svVar : zc0VarF.n(this.g)) {
            if (svVar.d() == this.i) {
                return svVar.a();
            }
        }
        return 0L;
    }

    public void c() {
        this.f = true;
        nc0 nc0Var = this.e;
        if (nc0Var != null) {
            nc0Var.b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0140 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t50.run():void");
    }

    public t50(int i, int i2, rv rvVar, so1 so1Var, boolean z, String str) {
        this.g = i;
        this.i = i2;
        this.f = false;
        this.b = so1Var;
        this.c = str;
        this.a = rvVar;
        this.d = z;
    }
}
