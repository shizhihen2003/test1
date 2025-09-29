package defpackage;

import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class km2 extends tz0 {

    public static class a extends km2 {
        @Override // defpackage.km2
        public void g(View view, float f) {
            view.setAlpha(a(f));
        }
    }

    public static class b extends km2 {
        public float[] h = new float[1];
        public androidx.constraintlayout.widget.a i;

        @Override // defpackage.km2
        public void g(View view, float f) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            this.h[0] = a(f);
            az.b(this.i, view, this.h);
        }
    }

    public static class c extends km2 {
        @Override // defpackage.km2
        public void g(View view, float f) {
            view.setElevation(a(f));
        }
    }

    public static class d extends km2 {
        @Override // defpackage.km2
        public void g(View view, float f) {
        }

        public void h(View view, float f, double d, double d2) {
            view.setRotation(a(f) + ((float) Math.toDegrees(Math.atan2(d2, d))));
        }
    }

    public static class e extends km2 {
        public boolean h = false;

        @Override // defpackage.km2
        public void g(View view, float f) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(a(f));
                return;
            }
            if (this.h) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.h = true;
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

    public static class f extends km2 {
        @Override // defpackage.km2
        public void g(View view, float f) {
            view.setRotation(a(f));
        }
    }

    public static class g extends km2 {
        @Override // defpackage.km2
        public void g(View view, float f) {
            view.setRotationX(a(f));
        }
    }

    public static class h extends km2 {
        @Override // defpackage.km2
        public void g(View view, float f) {
            view.setRotationY(a(f));
        }
    }

    public static class i extends km2 {
        @Override // defpackage.km2
        public void g(View view, float f) {
            view.setScaleX(a(f));
        }
    }

    public static class j extends km2 {
        @Override // defpackage.km2
        public void g(View view, float f) {
            view.setScaleY(a(f));
        }
    }

    public static class k extends km2 {
        @Override // defpackage.km2
        public void g(View view, float f) {
            view.setTranslationX(a(f));
        }
    }

    public static class l extends km2 {
        @Override // defpackage.km2
        public void g(View view, float f) {
            view.setTranslationY(a(f));
        }
    }

    public static class m extends km2 {
        @Override // defpackage.km2
        public void g(View view, float f) {
            view.setTranslationZ(a(f));
        }
    }

    public static km2 f(String str) {
        if (str.startsWith("CUSTOM")) {
            return new b();
        }
        switch (str) {
            case "rotationX":
                return new g();
            case "rotationY":
                return new h();
            case "translationX":
                return new k();
            case "translationY":
                return new l();
            case "translationZ":
                return new m();
            case "progress":
                return new e();
            case "scaleX":
                return new i();
            case "scaleY":
                return new j();
            case "waveVariesBy":
                return new a();
            case "rotation":
                return new f();
            case "elevation":
                return new c();
            case "transitionPathRotate":
                return new d();
            case "alpha":
                return new a();
            case "waveOffset":
                return new a();
            default:
                return null;
        }
    }

    public abstract void g(View view, float f2);
}
