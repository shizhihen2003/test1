package defpackage;

import androidx.camera.core.f;
import defpackage.ov;

/* loaded from: classes.dex */
public final class no0 implements nj2, fq0, sd2 {
    public static final ov.a B = ov.a.a("camerax.core.imageAnalysis.backpressureStrategy", f.b.class);
    public static final ov.a C = ov.a.a("camerax.core.imageAnalysis.imageQueueDepth", Integer.TYPE);
    public static final ov.a D = ov.a.a("camerax.core.imageAnalysis.imageReaderProxyProvider", sq0.class);
    public static final ov.a E = ov.a.a("camerax.core.imageAnalysis.outputImageFormat", f.e.class);
    public static final ov.a F = ov.a.a("camerax.core.imageAnalysis.onePixelShiftEnabled", Boolean.class);
    public static final ov.a G = ov.a.a("camerax.core.imageAnalysis.outputImageRotationEnabled", Boolean.class);
    public final si1 A;

    public no0(si1 si1Var) {
        this.A = si1Var;
    }

    public int L(int i) {
        return ((Integer) c(B, Integer.valueOf(i))).intValue();
    }

    public int M(int i) {
        return ((Integer) c(C, Integer.valueOf(i))).intValue();
    }

    public sq0 N() {
        df2.a(c(D, null));
        return null;
    }

    public Boolean O(Boolean bool) {
        return (Boolean) c(F, bool);
    }

    public int P(int i) {
        return ((Integer) c(E, Integer.valueOf(i))).intValue();
    }

    public Boolean Q(Boolean bool) {
        return (Boolean) c(G, bool);
    }

    @Override // defpackage.bv1
    public ov n() {
        return this.A;
    }

    @Override // defpackage.dq0
    public int p() {
        return 35;
    }
}
