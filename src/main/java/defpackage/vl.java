package defpackage;

import defpackage.ov;

/* loaded from: classes.dex */
public interface vl extends bv1 {
    public static final ov.a a = ov.a.a("camerax.core.camera.useCaseConfigFactory", oj2.class);
    public static final ov.a b = ov.a.a("camerax.core.camera.compatibilityId", do0.class);
    public static final ov.a c = ov.a.a("camerax.core.camera.useCaseCombinationRequiredRule", Integer.class);
    public static final ov.a d = ov.a.a("camerax.core.camera.SessionProcessor", k22.class);
    public static final ov.a e = ov.a.a("camerax.core.camera.isZslDisabled", Boolean.class);

    do0 D();

    default k22 J(k22 k22Var) {
        df2.a(c(d, k22Var));
        return null;
    }

    default oj2 j() {
        return (oj2) c(a, oj2.a);
    }

    default int v() {
        return ((Integer) c(c, 0)).intValue();
    }
}
