package defpackage;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.facebook.common.callercontext.ContextChain;
import com.hyphenate.chat.MessageEncoder;
import defpackage.zy0;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public abstract class j01 {
    public static w52 b;
    public static final Interpolator a = new LinearInterpolator();
    public static zy0.a c = zy0.a.a("t", "s", "e", "o", ContextChain.TAG_INFRA, "h", MessageEncoder.ATTR_TO, "ti");
    public static zy0.a d = zy0.a.a("x", "y");

    public static WeakReference a(int i) {
        WeakReference weakReference;
        synchronized (j01.class) {
            weakReference = (WeakReference) g().f(i);
        }
        return weakReference;
    }

    public static Interpolator b(PointF pointF, PointF pointF2) {
        Interpolator interpolatorA;
        pointF.x = nb1.b(pointF.x, -1.0f, 1.0f);
        pointF.y = nb1.b(pointF.y, -100.0f, 100.0f);
        pointF2.x = nb1.b(pointF2.x, -1.0f, 1.0f);
        float fB = nb1.b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fB;
        int i = gk2.i(pointF.x, pointF.y, pointF2.x, fB);
        WeakReference weakReferenceA = p01.d() ? null : a(i);
        Interpolator interpolator = weakReferenceA != null ? (Interpolator) weakReferenceA.get() : null;
        if (weakReferenceA == null || interpolator == null) {
            try {
                interpolatorA = ck1.a(pointF.x, pointF.y, pointF2.x, pointF2.y);
            } catch (IllegalArgumentException e) {
                interpolatorA = "The Path cannot loop back on itself.".equals(e.getMessage()) ? ck1.a(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
            }
            interpolator = interpolatorA;
            if (!p01.d()) {
                try {
                    h(i, new WeakReference(interpolator));
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
        }
        return interpolator;
    }

    public static h01 c(zy0 zy0Var, w41 w41Var, float f, mk2 mk2Var, boolean z, boolean z2) {
        return (z && z2) ? e(w41Var, zy0Var, f, mk2Var) : z ? d(w41Var, zy0Var, f, mk2Var) : f(zy0Var, f, mk2Var);
    }

    public static h01 d(w41 w41Var, zy0 zy0Var, float f, mk2 mk2Var) {
        Interpolator interpolatorB;
        Object obj;
        zy0Var.d();
        PointF pointFE = null;
        Object objA = null;
        Object objA2 = null;
        PointF pointFE2 = null;
        PointF pointFE3 = null;
        float fK = 0.0f;
        boolean z = false;
        PointF pointFE4 = null;
        while (zy0Var.h()) {
            switch (zy0Var.r(c)) {
                case 0:
                    fK = (float) zy0Var.k();
                    break;
                case 1:
                    objA2 = mk2Var.a(zy0Var, f);
                    break;
                case 2:
                    objA = mk2Var.a(zy0Var, f);
                    break;
                case 3:
                    pointFE = cz0.e(zy0Var, 1.0f);
                    break;
                case 4:
                    pointFE4 = cz0.e(zy0Var, 1.0f);
                    break;
                case 5:
                    if (zy0Var.l() != 1) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                case 6:
                    pointFE2 = cz0.e(zy0Var, f);
                    break;
                case 7:
                    pointFE3 = cz0.e(zy0Var, f);
                    break;
                default:
                    zy0Var.t();
                    break;
            }
        }
        zy0Var.f();
        if (z) {
            interpolatorB = a;
            obj = objA2;
        } else {
            interpolatorB = (pointFE == null || pointFE4 == null) ? a : b(pointFE, pointFE4);
            obj = objA;
        }
        h01 h01Var = new h01(w41Var, objA2, obj, interpolatorB, fK, null);
        h01Var.o = pointFE2;
        h01Var.p = pointFE3;
        return h01Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x01ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.h01 e(defpackage.w41 r21, defpackage.zy0 r22, float r23, defpackage.mk2 r24) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j01.e(w41, zy0, float, mk2):h01");
    }

    public static h01 f(zy0 zy0Var, float f, mk2 mk2Var) {
        return new h01(mk2Var.a(zy0Var, f));
    }

    public static w52 g() {
        if (b == null) {
            b = new w52();
        }
        return b;
    }

    public static void h(int i, WeakReference weakReference) {
        synchronized (j01.class) {
            b.k(i, weakReference);
        }
    }
}
