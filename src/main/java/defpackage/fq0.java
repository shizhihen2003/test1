package defpackage;

import android.util.Size;
import defpackage.ov;
import java.util.List;

/* loaded from: classes.dex */
public interface fq0 extends bv1 {
    public static final ov.a g = ov.a.a("camerax.core.imageOutput.targetAspectRatio", k9.class);
    public static final ov.a h;
    public static final ov.a i;
    public static final ov.a j;
    public static final ov.a k;
    public static final ov.a l;
    public static final ov.a m;

    public interface a {
        Object a(Size size);

        Object d(int i);
    }

    static {
        Class cls = Integer.TYPE;
        h = ov.a.a("camerax.core.imageOutput.targetRotation", cls);
        i = ov.a.a("camerax.core.imageOutput.appTargetRotation", cls);
        j = ov.a.a("camerax.core.imageOutput.targetResolution", Size.class);
        k = ov.a.a("camerax.core.imageOutput.defaultResolution", Size.class);
        l = ov.a.a("camerax.core.imageOutput.maxResolution", Size.class);
        m = ov.a.a("camerax.core.imageOutput.supportedResolutions", List.class);
    }

    default int B() {
        return ((Integer) f(g)).intValue();
    }

    default int I(int i2) {
        return ((Integer) c(h, Integer.valueOf(i2))).intValue();
    }

    default Size i(Size size) {
        return (Size) c(l, size);
    }

    default List l(List list) {
        return (List) c(m, list);
    }

    default Size q(Size size) {
        return (Size) c(k, size);
    }

    default Size s(Size size) {
        return (Size) c(j, size);
    }

    default int t(int i2) {
        return ((Integer) c(i, Integer.valueOf(i2))).intValue();
    }

    default boolean z() {
        return g(g);
    }
}
