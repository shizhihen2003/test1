package defpackage;

import defpackage.ov;

/* loaded from: classes.dex */
public interface tb2 extends bv1 {
    public static final ov.a o = ov.a.a("camerax.core.target.name", String.class);
    public static final ov.a p = ov.a.a("camerax.core.target.class", Class.class);

    default String u(String str) {
        return (String) c(o, str);
    }
}
