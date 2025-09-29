package defpackage;

import android.util.Range;
import defpackage.ep;
import defpackage.i22;
import defpackage.ov;

/* loaded from: classes.dex */
public interface nj2 extends tb2, qj2, dq0 {
    public static final ov.a r = ov.a.a("camerax.core.useCase.defaultSessionConfig", i22.class);
    public static final ov.a s = ov.a.a("camerax.core.useCase.defaultCaptureConfig", ep.class);
    public static final ov.a t = ov.a.a("camerax.core.useCase.sessionConfigUnpacker", i22.d.class);
    public static final ov.a u = ov.a.a("camerax.core.useCase.captureConfigUnpacker", ep.b.class);
    public static final ov.a v = ov.a.a("camerax.core.useCase.surfaceOccupancyPriority", Integer.TYPE);
    public static final ov.a w = ov.a.a("camerax.core.useCase.cameraSelector", ln.class);
    public static final ov.a x = ov.a.a("camerax.core.useCase.targetFrameRate", ln.class);
    public static final ov.a y = ov.a.a("camerax.core.useCase.zslDisabled", Boolean.TYPE);

    public interface a extends cb0 {
        nj2 c();
    }

    default int A(int i) {
        return ((Integer) c(v, Integer.valueOf(i))).intValue();
    }

    default ln E(ln lnVar) {
        return (ln) c(w, lnVar);
    }

    default i22 F(i22 i22Var) {
        return (i22) c(r, i22Var);
    }

    default ep K(ep epVar) {
        return (ep) c(s, epVar);
    }

    default ep.b k(ep.b bVar) {
        return (ep.b) c(u, bVar);
    }

    default i22.d m(i22.d dVar) {
        return (i22.d) c(t, dVar);
    }

    default boolean r(boolean z) {
        return ((Boolean) c(y, Boolean.valueOf(z))).booleanValue();
    }

    default Range y(Range range) {
        return (Range) c(x, range);
    }
}
