package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class qb0 {
    public static final g a = new a();

    public class a implements g {
        @Override // qb0.g
        public void a(Object obj) {
        }
    }

    public class b implements d {
        @Override // qb0.d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List create() {
            return new ArrayList();
        }
    }

    public class c implements g {
        @Override // qb0.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            list.clear();
        }
    }

    public interface d {
        Object create();
    }

    public static final class e implements ym1 {
        public final d a;
        public final g b;
        public final ym1 c;

        public e(ym1 ym1Var, d dVar, g gVar) {
            this.c = ym1Var;
            this.a = dVar;
            this.b = gVar;
        }

        @Override // defpackage.ym1
        public Object acquire() {
            Object objAcquire = this.c.acquire();
            if (objAcquire == null) {
                objAcquire = this.a.create();
                if (Log.isLoggable("FactoryPools", 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Created new ");
                    sb.append(objAcquire.getClass());
                }
            }
            if (objAcquire instanceof f) {
                ((f) objAcquire).e().b(false);
            }
            return objAcquire;
        }

        @Override // defpackage.ym1
        public boolean release(Object obj) {
            if (obj instanceof f) {
                ((f) obj).e().b(true);
            }
            this.b.a(obj);
            return this.c.release(obj);
        }
    }

    public interface f {
        w62 e();
    }

    public interface g {
        void a(Object obj);
    }

    public static ym1 a(ym1 ym1Var, d dVar) {
        return b(ym1Var, dVar, c());
    }

    public static ym1 b(ym1 ym1Var, d dVar, g gVar) {
        return new e(ym1Var, dVar, gVar);
    }

    public static g c() {
        return a;
    }

    public static ym1 d(int i, d dVar) {
        return a(new bn1(i), dVar);
    }

    public static ym1 e() {
        return f(20);
    }

    public static ym1 f(int i) {
        return b(new bn1(i), new b(), new c());
    }
}
