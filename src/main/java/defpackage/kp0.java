package defpackage;

import defpackage.ov;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class kp0 implements nj2, fq0, cu0 {
    public static final ov.a B;
    public static final ov.a C;
    public static final ov.a D;
    public static final ov.a E;
    public static final ov.a F;
    public static final ov.a G;
    public static final ov.a H;
    public static final ov.a I;
    public static final ov.a J;
    public static final ov.a K;
    public final si1 A;

    static {
        Class cls = Integer.TYPE;
        B = ov.a.a("camerax.core.imageCapture.captureMode", cls);
        C = ov.a.a("camerax.core.imageCapture.flashMode", cls);
        D = ov.a.a("camerax.core.imageCapture.captureBundle", wo.class);
        E = ov.a.a("camerax.core.imageCapture.captureProcessor", jp.class);
        F = ov.a.a("camerax.core.imageCapture.bufferFormat", Integer.class);
        G = ov.a.a("camerax.core.imageCapture.maxCaptureStages", Integer.class);
        H = ov.a.a("camerax.core.imageCapture.imageReaderProxyProvider", sq0.class);
        I = ov.a.a("camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE);
        J = ov.a.a("camerax.core.imageCapture.flashType", cls);
        K = ov.a.a("camerax.core.imageCapture.jpegCompressionQuality", cls);
    }

    public kp0(si1 si1Var) {
        this.A = si1Var;
    }

    public wo L(wo woVar) {
        return (wo) c(D, woVar);
    }

    public int M() {
        return ((Integer) f(B)).intValue();
    }

    public jp N(jp jpVar) {
        return (jp) c(E, jpVar);
    }

    public int O(int i) {
        return ((Integer) c(C, Integer.valueOf(i))).intValue();
    }

    public int P(int i) {
        return ((Integer) c(J, Integer.valueOf(i))).intValue();
    }

    public sq0 Q() {
        df2.a(c(H, null));
        return null;
    }

    public Executor R(Executor executor) {
        return (Executor) c(cu0.n, executor);
    }

    public int S() {
        return ((Integer) f(K)).intValue();
    }

    public int T(int i) {
        return ((Integer) c(G, Integer.valueOf(i))).intValue();
    }

    public boolean U() {
        return g(B);
    }

    public boolean V() {
        return ((Boolean) c(I, Boolean.FALSE)).booleanValue();
    }

    @Override // defpackage.bv1
    public ov n() {
        return this.A;
    }

    @Override // defpackage.dq0
    public int p() {
        return ((Integer) f(dq0.f)).intValue();
    }
}
