package defpackage;

import android.os.SystemClock;
import defpackage.ty2;
import java.util.List;

/* loaded from: classes.dex */
public final class uy2 {
    public static volatile uy2 g;
    public static Object h = new Object();
    public long c;
    public b03 d;
    public b03 f = new b03();
    public ty2 a = new ty2();
    public vy2 b = new vy2();
    public qy2 e = new qy2();

    public static class a {
        public b03 a;
        public List b;
        public long c;
        public long d;
        public boolean e;
        public long f;
        public byte g;
        public String h;
        public List i;
        public boolean j;
    }

    public static uy2 a() {
        if (g == null) {
            synchronized (h) {
                try {
                    if (g == null) {
                        g = new uy2();
                    }
                } finally {
                }
            }
        }
        return g;
    }

    public final wy2 b(a aVar) {
        wy2 wy2Var = null;
        if (aVar == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        b03 b03Var = this.d;
        if (b03Var == null || aVar.a.a(b03Var) >= 10.0d) {
            ty2.a aVarA = this.a.a(aVar.a, aVar.j, aVar.g, aVar.h, aVar.i);
            List listB = this.b.b(aVar.a, aVar.b, aVar.e, aVar.d, jCurrentTimeMillis);
            if (aVarA != null || listB != null) {
                tz2.a(this.f, aVar.a, aVar.f, jCurrentTimeMillis);
                wy2Var = new wy2(0, this.e.f(this.f, aVarA, aVar.c, listB));
            }
            this.d = aVar.a;
            this.c = jElapsedRealtime;
        }
        return wy2Var;
    }
}
