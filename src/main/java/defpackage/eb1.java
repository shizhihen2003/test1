package defpackage;

import android.graphics.PointF;
import android.util.Rational;

/* loaded from: classes.dex */
public abstract class eb1 {
    public Rational a;

    public eb1() {
        this(null);
    }

    public static float d() {
        return 0.15f;
    }

    public abstract PointF a(float f, float f2);

    public final db1 b(float f, float f2) {
        return c(f, f2, d());
    }

    public final db1 c(float f, float f2, float f3) {
        PointF pointFA = a(f, f2);
        return new db1(pointFA.x, pointFA.y, f3, this.a);
    }

    public eb1(Rational rational) {
        this.a = rational;
    }
}
