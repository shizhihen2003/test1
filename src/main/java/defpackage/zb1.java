package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.constraintlayout.widget.a;
import androidx.constraintlayout.widget.b;
import com.facebook.react.uimanager.ViewProps;
import defpackage.xm2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class zb1 implements Comparable {
    public static String[] H = {ViewProps.POSITION, "x", "y", "width", "height", "pathRotate"};
    public int c;
    public h70 t;
    public float v;
    public float w;
    public float x;
    public float y;
    public float z;
    public float a = 1.0f;
    public int b = 0;
    public boolean d = false;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public float i = 0.0f;
    public float j = 1.0f;
    public float m = 1.0f;
    public float n = Float.NaN;
    public float p = Float.NaN;
    public float q = 0.0f;
    public float r = 0.0f;
    public float s = 0.0f;
    public int u = 0;
    public float A = Float.NaN;
    public float B = Float.NaN;
    public int C = -1;
    public LinkedHashMap D = new LinkedHashMap();
    public int E = 0;
    public double[] F = new double[18];
    public double[] G = new double[18];

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void a(HashMap map, int i) {
        for (String str : map.keySet()) {
            xm2 xm2Var = (xm2) map.get(str);
            str.hashCode();
            char c = 65535;
            switch (str.hashCode()) {
                case -1249320806:
                    if (str.equals("rotationX")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1249320805:
                    if (str.equals("rotationY")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1225497657:
                    if (str.equals("translationX")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1225497656:
                    if (str.equals("translationY")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1225497655:
                    if (str.equals("translationZ")) {
                        c = 4;
                        break;
                    }
                    break;
                case -1001078227:
                    if (str.equals("progress")) {
                        c = 5;
                        break;
                    }
                    break;
                case -908189618:
                    if (str.equals(ViewProps.SCALE_X)) {
                        c = 6;
                        break;
                    }
                    break;
                case -908189617:
                    if (str.equals(ViewProps.SCALE_Y)) {
                        c = 7;
                        break;
                    }
                    break;
                case -760884510:
                    if (str.equals("transformPivotX")) {
                        c = '\b';
                        break;
                    }
                    break;
                case -760884509:
                    if (str.equals("transformPivotY")) {
                        c = '\t';
                        break;
                    }
                    break;
                case -40300674:
                    if (str.equals(ViewProps.ROTATION)) {
                        c = '\n';
                        break;
                    }
                    break;
                case -4379043:
                    if (str.equals(ViewProps.ELEVATION)) {
                        c = 11;
                        break;
                    }
                    break;
                case 37232917:
                    if (str.equals("transitionPathRotate")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        c = '\r';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    xm2Var.c(i, Float.isNaN(this.g) ? 0.0f : this.g);
                    break;
                case 1:
                    xm2Var.c(i, Float.isNaN(this.i) ? 0.0f : this.i);
                    break;
                case 2:
                    xm2Var.c(i, Float.isNaN(this.q) ? 0.0f : this.q);
                    break;
                case 3:
                    xm2Var.c(i, Float.isNaN(this.r) ? 0.0f : this.r);
                    break;
                case 4:
                    xm2Var.c(i, Float.isNaN(this.s) ? 0.0f : this.s);
                    break;
                case 5:
                    xm2Var.c(i, Float.isNaN(this.B) ? 0.0f : this.B);
                    break;
                case 6:
                    xm2Var.c(i, Float.isNaN(this.j) ? 1.0f : this.j);
                    break;
                case 7:
                    xm2Var.c(i, Float.isNaN(this.m) ? 1.0f : this.m);
                    break;
                case '\b':
                    xm2Var.c(i, Float.isNaN(this.n) ? 0.0f : this.n);
                    break;
                case '\t':
                    xm2Var.c(i, Float.isNaN(this.p) ? 0.0f : this.p);
                    break;
                case '\n':
                    xm2Var.c(i, Float.isNaN(this.f) ? 0.0f : this.f);
                    break;
                case 11:
                    xm2Var.c(i, Float.isNaN(this.e) ? 0.0f : this.e);
                    break;
                case '\f':
                    xm2Var.c(i, Float.isNaN(this.A) ? 0.0f : this.A);
                    break;
                case '\r':
                    xm2Var.c(i, Float.isNaN(this.a) ? 1.0f : this.a);
                    break;
                default:
                    if (str.startsWith("CUSTOM")) {
                        String str2 = str.split(",")[1];
                        if (this.D.containsKey(str2)) {
                            a aVar = (a) this.D.get(str2);
                            if (xm2Var instanceof xm2.b) {
                                ((xm2.b) xm2Var).i(i, aVar);
                                break;
                            } else {
                                StringBuilder sb = new StringBuilder();
                                sb.append(str);
                                sb.append(" ViewSpline not a CustomSet frame = ");
                                sb.append(i);
                                sb.append(", value");
                                sb.append(aVar.d());
                                sb.append(xm2Var);
                                break;
                            }
                        } else {
                            break;
                        }
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("UNKNOWN spline ");
                        sb2.append(str);
                        break;
                    }
            }
        }
    }

    public void b(View view) {
        this.c = view.getVisibility();
        this.a = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.d = false;
        this.e = view.getElevation();
        this.f = view.getRotation();
        this.g = view.getRotationX();
        this.i = view.getRotationY();
        this.j = view.getScaleX();
        this.m = view.getScaleY();
        this.n = view.getPivotX();
        this.p = view.getPivotY();
        this.q = view.getTranslationX();
        this.r = view.getTranslationY();
        this.s = view.getTranslationZ();
    }

    public void c(b.a aVar) {
        b.d dVar = aVar.c;
        int i = dVar.c;
        this.b = i;
        int i2 = dVar.b;
        this.c = i2;
        this.a = (i2 == 0 || i != 0) ? dVar.d : 0.0f;
        b.e eVar = aVar.f;
        this.d = eVar.m;
        this.e = eVar.n;
        this.f = eVar.b;
        this.g = eVar.c;
        this.i = eVar.d;
        this.j = eVar.e;
        this.m = eVar.f;
        this.n = eVar.g;
        this.p = eVar.h;
        this.q = eVar.j;
        this.r = eVar.k;
        this.s = eVar.l;
        this.t = h70.c(aVar.d.d);
        b.c cVar = aVar.d;
        this.A = cVar.i;
        this.u = cVar.f;
        this.C = cVar.b;
        this.B = aVar.c.e;
        for (String str : aVar.g.keySet()) {
            a aVar2 = (a) aVar.g.get(str);
            if (aVar2.f()) {
                this.D.put(str, aVar2);
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(zb1 zb1Var) {
        return Float.compare(this.v, zb1Var.v);
    }

    public final boolean e(float f, float f2) {
        return (Float.isNaN(f) || Float.isNaN(f2)) ? Float.isNaN(f) != Float.isNaN(f2) : Math.abs(f - f2) > 1.0E-6f;
    }

    public void f(zb1 zb1Var, HashSet hashSet) {
        if (e(this.a, zb1Var.a)) {
            hashSet.add("alpha");
        }
        if (e(this.e, zb1Var.e)) {
            hashSet.add(ViewProps.ELEVATION);
        }
        int i = this.c;
        int i2 = zb1Var.c;
        if (i != i2 && this.b == 0 && (i == 0 || i2 == 0)) {
            hashSet.add("alpha");
        }
        if (e(this.f, zb1Var.f)) {
            hashSet.add(ViewProps.ROTATION);
        }
        if (!Float.isNaN(this.A) || !Float.isNaN(zb1Var.A)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.B) || !Float.isNaN(zb1Var.B)) {
            hashSet.add("progress");
        }
        if (e(this.g, zb1Var.g)) {
            hashSet.add("rotationX");
        }
        if (e(this.i, zb1Var.i)) {
            hashSet.add("rotationY");
        }
        if (e(this.n, zb1Var.n)) {
            hashSet.add("transformPivotX");
        }
        if (e(this.p, zb1Var.p)) {
            hashSet.add("transformPivotY");
        }
        if (e(this.j, zb1Var.j)) {
            hashSet.add(ViewProps.SCALE_X);
        }
        if (e(this.m, zb1Var.m)) {
            hashSet.add(ViewProps.SCALE_Y);
        }
        if (e(this.q, zb1Var.q)) {
            hashSet.add("translationX");
        }
        if (e(this.r, zb1Var.r)) {
            hashSet.add("translationY");
        }
        if (e(this.s, zb1Var.s)) {
            hashSet.add("translationZ");
        }
    }

    public void g(float f, float f2, float f3, float f4) {
        this.w = f;
        this.x = f2;
        this.y = f3;
        this.z = f4;
    }

    public void h(Rect rect, b bVar, int i, int i2) {
        g(rect.left, rect.top, rect.width(), rect.height());
        c(bVar.z(i2));
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return;
                    }
                }
            }
            float f = this.f + 90.0f;
            this.f = f;
            if (f > 180.0f) {
                this.f = f - 360.0f;
                return;
            }
            return;
        }
        this.f -= 90.0f;
    }

    public void i(View view) {
        g(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        b(view);
    }
}
