package defpackage;

import android.os.Handler;
import defpackage.nm;
import defpackage.oj2;
import defpackage.ov;
import defpackage.sm;
import java.util.UUID;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class fo implements tb2 {
    public static final ov.a B = ov.a.a("camerax.core.appConfig.cameraFactoryProvider", sm.a.class);
    public static final ov.a C = ov.a.a("camerax.core.appConfig.deviceSurfaceManagerProvider", nm.a.class);
    public static final ov.a D = ov.a.a("camerax.core.appConfig.useCaseConfigFactoryProvider", oj2.c.class);
    public static final ov.a E = ov.a.a("camerax.core.appConfig.cameraExecutor", Executor.class);
    public static final ov.a F = ov.a.a("camerax.core.appConfig.schedulerHandler", Handler.class);
    public static final ov.a G = ov.a.a("camerax.core.appConfig.minimumLoggingLevel", Integer.TYPE);
    public static final ov.a H = ov.a.a("camerax.core.appConfig.availableCamerasLimiter", ln.class);
    public final si1 A;

    public static final class a {
        public final nc1 a;

        public a() {
            this(nc1.P());
        }

        public fo a() {
            return new fo(si1.N(this.a));
        }

        public final mc1 b() {
            return this.a;
        }

        public a c(sm.a aVar) {
            b().o(fo.B, aVar);
            return this;
        }

        public a d(nm.a aVar) {
            b().o(fo.C, aVar);
            return this;
        }

        public a e(Class cls) {
            b().o(tb2.p, cls);
            if (b().c(tb2.o, null) == null) {
                f(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public a f(String str) {
            b().o(tb2.o, str);
            return this;
        }

        public a g(oj2.c cVar) {
            b().o(fo.D, cVar);
            return this;
        }

        public a(nc1 nc1Var) {
            this.a = nc1Var;
            Class cls = (Class) nc1Var.c(tb2.p, null);
            if (cls == null || cls.equals(eo.class)) {
                e(eo.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    public interface b {
        fo getCameraXConfig();
    }

    public fo(si1 si1Var) {
        this.A = si1Var;
    }

    public ln L(ln lnVar) {
        return (ln) this.A.c(H, lnVar);
    }

    public Executor M(Executor executor) {
        return (Executor) this.A.c(E, executor);
    }

    public sm.a N(sm.a aVar) {
        return (sm.a) this.A.c(B, aVar);
    }

    public nm.a O(nm.a aVar) {
        return (nm.a) this.A.c(C, aVar);
    }

    public Handler P(Handler handler) {
        return (Handler) this.A.c(F, handler);
    }

    public oj2.c Q(oj2.c cVar) {
        return (oj2.c) this.A.c(D, cVar);
    }

    @Override // defpackage.bv1
    public ov n() {
        return this.A;
    }
}
