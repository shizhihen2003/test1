package defpackage;

import android.util.Size;
import defpackage.z82;

/* loaded from: classes.dex */
public class q91 {
    public final eb0 a;

    public q91() {
        this((eb0) q30.a(eb0.class));
    }

    public Size a(Size size) {
        Size sizeA;
        eb0 eb0Var = this.a;
        return (eb0Var == null || (sizeA = eb0Var.a(z82.b.PRIV)) == null || sizeA.getWidth() * sizeA.getHeight() <= size.getWidth() * size.getHeight()) ? size : sizeA;
    }

    public q91(eb0 eb0Var) {
        this.a = eb0Var;
    }
}
