package defpackage;

import android.graphics.Color;
import android.graphics.PointF;
import com.facebook.imageutils.JfifUtil;
import defpackage.zy0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class cz0 {
    public static final zy0.a a = zy0.a.a("x", "y");

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[zy0.b.values().length];
            a = iArr;
            try {
                iArr[zy0.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[zy0.b.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[zy0.b.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static PointF a(zy0 zy0Var, float f) {
        zy0Var.b();
        float fK = (float) zy0Var.k();
        float fK2 = (float) zy0Var.k();
        while (zy0Var.p() != zy0.b.END_ARRAY) {
            zy0Var.t();
        }
        zy0Var.e();
        return new PointF(fK * f, fK2 * f);
    }

    public static PointF b(zy0 zy0Var, float f) {
        float fK = (float) zy0Var.k();
        float fK2 = (float) zy0Var.k();
        while (zy0Var.h()) {
            zy0Var.t();
        }
        return new PointF(fK * f, fK2 * f);
    }

    public static PointF c(zy0 zy0Var, float f) {
        zy0Var.d();
        float fG = 0.0f;
        float fG2 = 0.0f;
        while (zy0Var.h()) {
            int iR = zy0Var.r(a);
            if (iR == 0) {
                fG = g(zy0Var);
            } else if (iR != 1) {
                zy0Var.s();
                zy0Var.t();
            } else {
                fG2 = g(zy0Var);
            }
        }
        zy0Var.f();
        return new PointF(fG * f, fG2 * f);
    }

    public static int d(zy0 zy0Var) {
        zy0Var.b();
        int iK = (int) (zy0Var.k() * 255.0d);
        int iK2 = (int) (zy0Var.k() * 255.0d);
        int iK3 = (int) (zy0Var.k() * 255.0d);
        while (zy0Var.h()) {
            zy0Var.t();
        }
        zy0Var.e();
        return Color.argb(JfifUtil.MARKER_FIRST_BYTE, iK, iK2, iK3);
    }

    public static PointF e(zy0 zy0Var, float f) {
        int i = a.a[zy0Var.p().ordinal()];
        if (i == 1) {
            return b(zy0Var, f);
        }
        if (i == 2) {
            return a(zy0Var, f);
        }
        if (i == 3) {
            return c(zy0Var, f);
        }
        throw new IllegalArgumentException("Unknown point starts with " + zy0Var.p());
    }

    public static List f(zy0 zy0Var, float f) {
        ArrayList arrayList = new ArrayList();
        zy0Var.b();
        while (zy0Var.p() == zy0.b.BEGIN_ARRAY) {
            zy0Var.b();
            arrayList.add(e(zy0Var, f));
            zy0Var.e();
        }
        zy0Var.e();
        return arrayList;
    }

    public static float g(zy0 zy0Var) {
        zy0.b bVarP = zy0Var.p();
        int i = a.a[bVarP.ordinal()];
        if (i == 1) {
            return (float) zy0Var.k();
        }
        if (i != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + bVarP);
        }
        zy0Var.b();
        float fK = (float) zy0Var.k();
        while (zy0Var.h()) {
            zy0Var.t();
        }
        zy0Var.e();
        return fK;
    }
}
