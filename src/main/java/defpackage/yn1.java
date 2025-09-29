package defpackage;

import defpackage.ov;

/* loaded from: classes.dex */
public final class yn1 implements nj2, fq0, sd2 {
    public static final ov.a B = ov.a.a("camerax.core.preview.imageInfoProcessor", cq0.class);
    public static final ov.a C = ov.a.a("camerax.core.preview.captureProcessor", jp.class);
    public static final ov.a D = ov.a.a("camerax.core.preview.isRgba8888SurfaceRequired", Boolean.class);
    public final si1 A;

    public yn1(si1 si1Var) {
        this.A = si1Var;
    }

    public jp L(jp jpVar) {
        return (jp) c(C, jpVar);
    }

    public cq0 M(cq0 cq0Var) {
        df2.a(c(B, cq0Var));
        return null;
    }

    public boolean N(boolean z) {
        return ((Boolean) c(D, Boolean.valueOf(z))).booleanValue();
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
