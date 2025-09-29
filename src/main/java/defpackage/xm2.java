package defpackage;

import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class xm2 extends a62 {

    public static class a extends xm2 {
        @Override // defpackage.xm2
        public void h(View view, float f) {
            view.setAlpha(a(f));
        }
    }

    public static class b extends xm2 {
        public String f;
        public SparseArray g;
        public float[] h;

        public b(String str, SparseArray sparseArray) {
            this.f = str.split(",")[1];
            this.g = sparseArray;
        }

        @Override // defpackage.a62
        public void c(int i, float f) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // defpackage.a62
        public void e(int i) {
            int size = this.g.size();
            int iG = ((androidx.constraintlayout.widget.a) this.g.valueAt(0)).g();
            double[] dArr = new double[size];
            this.h = new float[iG];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iG);
            for (int i2 = 0; i2 < size; i2++) {
                int iKeyAt = this.g.keyAt(i2);
                androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) this.g.valueAt(i2);
                dArr[i2] = iKeyAt * 0.01d;
                aVar.e(this.h);
                int i3 = 0;
                while (true) {
                    if (i3 < this.h.length) {
                        dArr2[i2][i3] = r6[i3];
                        i3++;
                    }
                }
            }
            this.a = vy.a(i, dArr, dArr2);
        }

        @Override // defpackage.xm2
        public void h(View view, float f) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            this.a.e(f, this.h);
            az.b((androidx.constraintlayout.widget.a) this.g.valueAt(0), view, this.h);
        }

        public void i(int i, androidx.constraintlayout.widget.a aVar) {
            this.g.append(i, aVar);
        }
    }

    public static class c extends xm2 {
        @Override // defpackage.xm2
        public void h(View view, float f) {
            view.setElevation(a(f));
        }
    }

    public static class d extends xm2 {
        @Override // defpackage.xm2
        public void h(View view, float f) {
        }

        public void i(View view, float f, double d, double d2) {
            view.setRotation(a(f) + ((float) Math.toDegrees(Math.atan2(d2, d))));
        }
    }

    public static class e extends xm2 {
        @Override // defpackage.xm2
        public void h(View view, float f) {
            view.setPivotX(a(f));
        }
    }

    public static class f extends xm2 {
        @Override // defpackage.xm2
        public void h(View view, float f) {
            view.setPivotY(a(f));
        }
    }

    public static class g extends xm2 {
        public boolean f = false;

        @Override // defpackage.xm2
        public void h(View view, float f) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(a(f));
                return;
            }
            if (this.f) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(a(f)));
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            }
        }
    }

    public static class h extends xm2 {
        @Override // defpackage.xm2
        public void h(View view, float f) {
            view.setRotation(a(f));
        }
    }

    public static class i extends xm2 {
        @Override // defpackage.xm2
        public void h(View view, float f) {
            view.setRotationX(a(f));
        }
    }

    public static class j extends xm2 {
        @Override // defpackage.xm2
        public void h(View view, float f) {
            view.setRotationY(a(f));
        }
    }

    public static class k extends xm2 {
        @Override // defpackage.xm2
        public void h(View view, float f) {
            view.setScaleX(a(f));
        }
    }

    public static class l extends xm2 {
        @Override // defpackage.xm2
        public void h(View view, float f) {
            view.setScaleY(a(f));
        }
    }

    public static class m extends xm2 {
        @Override // defpackage.xm2
        public void h(View view, float f) {
            view.setTranslationX(a(f));
        }
    }

    public static class n extends xm2 {
        @Override // defpackage.xm2
        public void h(View view, float f) {
            view.setTranslationY(a(f));
        }
    }

    public static class o extends xm2 {
        @Override // defpackage.xm2
        public void h(View view, float f) {
            view.setTranslationZ(a(f));
        }
    }

    public static xm2 f(String str, SparseArray sparseArray) {
        return new b(str, sparseArray);
    }

    public static xm2 g(String str) {
        str.hashCode();
        switch (str) {
        }
        return new a();
    }

    public abstract void h(View view, float f2);
}
