package defpackage;

import java.util.HashMap;

/* loaded from: classes.dex */
public class mu2 {
    public static volatile mu2 b;
    public HashMap a = new HashMap();

    public static class a {
        public boolean a = true;
        public long b = 86400;
        public int c = 10;
        public double d = 0.0d;

        public final void a(double d) {
            this.d = d;
        }

        public final void b(int i) {
            this.c = i;
        }

        public final void c(long j) {
            this.b = j;
        }

        public final void d(boolean z) {
            this.a = z;
        }

        public final boolean e() {
            return this.a;
        }

        public final long f() {
            return this.b;
        }

        public final int g() {
            return this.c;
        }

        public final double h() {
            return this.d;
        }
    }

    public static class b {
        public String a;
        public Object b;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                String str = this.a;
                if (str == null) {
                    return bVar.a == null && this.b == bVar.b;
                }
                if (str.equals(bVar.a) && this.b == bVar.b) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            String str = this.a;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            Object obj = this.b;
            return iHashCode + (obj != null ? obj.hashCode() : 0);
        }
    }

    public static class c {
        public Object a;
        public boolean b;

        public c(Object obj, boolean z) {
            this.a = obj;
            this.b = z;
        }
    }

    public static mu2 b() {
        if (b == null) {
            synchronized (mu2.class) {
                try {
                    if (b == null) {
                        b = new mu2();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public final c a(b bVar) {
        c cVarA;
        if (bVar == null) {
            return null;
        }
        for (nu2 nu2Var : this.a.values()) {
            if (nu2Var != null && (cVarA = nu2Var.a(bVar)) != null) {
                return cVarA;
            }
        }
        return null;
    }

    public final synchronized nu2 c(String str) {
        return (nu2) this.a.get(str);
    }

    public final void d(a aVar) {
        if (aVar == null) {
            return;
        }
        for (nu2 nu2Var : this.a.values()) {
            if (nu2Var != null) {
                nu2Var.c(aVar);
            }
        }
    }

    public final void e(b bVar, Object obj) {
        for (nu2 nu2Var : this.a.values()) {
            if (nu2Var != null) {
                nu2Var.d(bVar, obj);
            }
        }
    }

    public final void f(String str, a aVar) {
        nu2 nu2Var;
        if (str == null || aVar == null || (nu2Var = (nu2) this.a.get(str)) == null) {
            return;
        }
        nu2Var.c(aVar);
    }

    public final synchronized void g(String str, nu2 nu2Var) {
        this.a.put(str, nu2Var);
    }

    public final boolean h(b bVar) {
        if (bVar == null) {
            return false;
        }
        for (nu2 nu2Var : this.a.values()) {
            if (nu2Var != null && nu2Var.j(bVar)) {
                return true;
            }
        }
        return false;
    }
}
