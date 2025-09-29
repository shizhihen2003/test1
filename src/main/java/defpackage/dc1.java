package defpackage;

import android.view.View;
import androidx.constraintlayout.widget.a;
import androidx.constraintlayout.widget.b;
import com.facebook.react.uimanager.ViewProps;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class dc1 implements Comparable {
    public static String[] x = {ViewProps.POSITION, "x", "y", "width", "height", "pathRotate"};
    public h70 a;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float i;
    public int n;
    public int p;
    public float q;
    public ac1 r;
    public LinkedHashMap s;
    public int t;
    public int u;
    public double[] v;
    public double[] w;
    public int b = 0;
    public float j = Float.NaN;
    public float m = Float.NaN;

    public dc1() {
        int i = pz0.f;
        this.n = i;
        this.p = i;
        this.q = Float.NaN;
        this.r = null;
        this.s = new LinkedHashMap();
        this.t = 0;
        this.v = new double[18];
        this.w = new double[18];
    }

    public void a(b.a aVar) {
        this.a = h70.c(aVar.d.d);
        b.c cVar = aVar.d;
        this.n = cVar.e;
        this.p = cVar.b;
        this.j = cVar.i;
        this.b = cVar.f;
        this.u = cVar.c;
        this.m = aVar.c.e;
        this.q = aVar.e.D;
        for (String str : aVar.g.keySet()) {
            a aVar2 = (a) aVar.g.get(str);
            if (aVar2 != null && aVar2.f()) {
                this.s.put(str, aVar2);
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(dc1 dc1Var) {
        return Float.compare(this.d, dc1Var.d);
    }

    public final boolean c(float f, float f2) {
        return (Float.isNaN(f) || Float.isNaN(f2)) ? Float.isNaN(f) != Float.isNaN(f2) : Math.abs(f - f2) > 1.0E-6f;
    }

    public void d(dc1 dc1Var, boolean[] zArr, String[] strArr, boolean z) {
        boolean zC = c(this.e, dc1Var.e);
        boolean zC2 = c(this.f, dc1Var.f);
        zArr[0] = zArr[0] | c(this.d, dc1Var.d);
        boolean z2 = zC | zC2 | z;
        zArr[1] = zArr[1] | z2;
        zArr[2] = z2 | zArr[2];
        zArr[3] = zArr[3] | c(this.g, dc1Var.g);
        zArr[4] = c(this.i, dc1Var.i) | zArr[4];
    }

    public void e(double[] dArr, int[] iArr) {
        float[] fArr = {this.d, this.e, this.f, this.g, this.i, this.j};
        int i = 0;
        for (int i2 : iArr) {
            if (i2 < 6) {
                dArr[i] = fArr[r4];
                i++;
            }
        }
    }

    public void f(double d, int[] iArr, double[] dArr, float[] fArr, int i) {
        float fSin = this.e;
        float fCos = this.f;
        float f = this.g;
        float f2 = this.i;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f3 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                fSin = f3;
            } else if (i3 == 2) {
                fCos = f3;
            } else if (i3 == 3) {
                f = f3;
            } else if (i3 == 4) {
                f2 = f3;
            }
        }
        ac1 ac1Var = this.r;
        if (ac1Var != null) {
            float[] fArr2 = new float[2];
            ac1Var.i(d, fArr2, new float[2]);
            float f4 = fArr2[0];
            float f5 = fArr2[1];
            double d2 = f4;
            double d3 = fSin;
            double d4 = fCos;
            fSin = (float) ((d2 + (Math.sin(d4) * d3)) - (f / 2.0f));
            fCos = (float) ((f5 - (d3 * Math.cos(d4))) - (f2 / 2.0f));
        }
        fArr[i] = fSin + (f / 2.0f) + 0.0f;
        fArr[i + 1] = fCos + (f2 / 2.0f) + 0.0f;
    }

    public void g(double d, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f;
        float f2 = this.e;
        float f3 = this.f;
        float f4 = this.g;
        float f5 = this.i;
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        float f9 = 0.0f;
        for (int i = 0; i < iArr.length; i++) {
            float f10 = (float) dArr[i];
            float f11 = (float) dArr2[i];
            int i2 = iArr[i];
            if (i2 == 1) {
                f2 = f10;
                f6 = f11;
            } else if (i2 == 2) {
                f3 = f10;
                f8 = f11;
            } else if (i2 == 3) {
                f4 = f10;
                f7 = f11;
            } else if (i2 == 4) {
                f5 = f10;
                f9 = f11;
            }
        }
        float f12 = 2.0f;
        float f13 = (f7 / 2.0f) + f6;
        float fCos = (f9 / 2.0f) + f8;
        ac1 ac1Var = this.r;
        if (ac1Var != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            ac1Var.i(d, fArr3, fArr4);
            float f14 = fArr3[0];
            float f15 = fArr3[1];
            float f16 = fArr4[0];
            float f17 = fArr4[1];
            double d2 = f2;
            double d3 = f3;
            f = f4;
            float fSin = (float) ((f14 + (Math.sin(d3) * d2)) - (f4 / 2.0f));
            float fCos2 = (float) ((f15 - (d2 * Math.cos(d3))) - (f5 / 2.0f));
            double d4 = f6;
            double d5 = f8;
            float fSin2 = (float) (f16 + (Math.sin(d3) * d4) + (Math.cos(d3) * d5));
            fCos = (float) ((f17 - (d4 * Math.cos(d3))) + (Math.sin(d3) * d5));
            f13 = fSin2;
            f2 = fSin;
            f3 = fCos2;
            f12 = 2.0f;
        } else {
            f = f4;
        }
        fArr[0] = f2 + (f / f12) + 0.0f;
        fArr[1] = f3 + (f5 / f12) + 0.0f;
        fArr2[0] = f13;
        fArr2[1] = fCos;
    }

    public int h(String str, double[] dArr, int i) {
        a aVar = (a) this.s.get(str);
        int i2 = 0;
        if (aVar == null) {
            return 0;
        }
        if (aVar.g() == 1) {
            dArr[i] = aVar.d();
            return 1;
        }
        int iG = aVar.g();
        aVar.e(new float[iG]);
        while (i2 < iG) {
            dArr[i] = r2[i2];
            i2++;
            i++;
        }
        return iG;
    }

    public int i(String str) {
        a aVar = (a) this.s.get(str);
        if (aVar == null) {
            return 0;
        }
        return aVar.g();
    }

    public void j(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.e;
        float fCos = this.f;
        float f2 = this.g;
        float f3 = this.i;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f4 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                f = f4;
            } else if (i3 == 2) {
                fCos = f4;
            } else if (i3 == 3) {
                f2 = f4;
            } else if (i3 == 4) {
                f3 = f4;
            }
        }
        ac1 ac1Var = this.r;
        if (ac1Var != null) {
            float fJ = ac1Var.j();
            float fK = this.r.k();
            double d = f;
            double d2 = fCos;
            float fSin = (float) ((fJ + (Math.sin(d2) * d)) - (f2 / 2.0f));
            fCos = (float) ((fK - (d * Math.cos(d2))) - (f3 / 2.0f));
            f = fSin;
        }
        float f5 = f2 + f;
        float f6 = f3 + fCos;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        fArr[i] = f + 0.0f;
        fArr[i + 1] = fCos + 0.0f;
        fArr[i + 2] = f5 + 0.0f;
        fArr[i + 3] = fCos + 0.0f;
        fArr[i + 4] = f5 + 0.0f;
        fArr[i + 5] = f6 + 0.0f;
        fArr[i + 6] = f + 0.0f;
        fArr[i + 7] = f6 + 0.0f;
    }

    public boolean k(String str) {
        return this.s.containsKey(str);
    }

    public void l(zz0 zz0Var, dc1 dc1Var, dc1 dc1Var2) {
        float f = zz0Var.a / 100.0f;
        this.c = f;
        this.b = zz0Var.j;
        float f2 = Float.isNaN(zz0Var.k) ? f : zz0Var.k;
        float f3 = Float.isNaN(zz0Var.l) ? f : zz0Var.l;
        float f4 = dc1Var2.g;
        float f5 = dc1Var.g;
        float f6 = dc1Var2.i;
        float f7 = dc1Var.i;
        this.d = this.c;
        float f8 = dc1Var.e;
        float f9 = dc1Var.f;
        float f10 = (dc1Var2.e + (f4 / 2.0f)) - ((f5 / 2.0f) + f8);
        float f11 = (dc1Var2.f + (f6 / 2.0f)) - (f9 + (f7 / 2.0f));
        float f12 = ((f4 - f5) * f2) / 2.0f;
        this.e = (int) ((f8 + (f10 * f)) - f12);
        float f13 = ((f6 - f7) * f3) / 2.0f;
        this.f = (int) ((f9 + (f11 * f)) - f13);
        this.g = (int) (f5 + r9);
        this.i = (int) (f7 + r12);
        float f14 = Float.isNaN(zz0Var.m) ? f : zz0Var.m;
        float f15 = Float.isNaN(zz0Var.p) ? 0.0f : zz0Var.p;
        if (!Float.isNaN(zz0Var.n)) {
            f = zz0Var.n;
        }
        float f16 = Float.isNaN(zz0Var.o) ? 0.0f : zz0Var.o;
        this.t = 0;
        this.e = (int) (((dc1Var.e + (f14 * f10)) + (f16 * f11)) - f12);
        this.f = (int) (((dc1Var.f + (f10 * f15)) + (f11 * f)) - f13);
        this.a = h70.c(zz0Var.h);
        this.n = zz0Var.i;
    }

    public void m(zz0 zz0Var, dc1 dc1Var, dc1 dc1Var2) {
        float f = zz0Var.a / 100.0f;
        this.c = f;
        this.b = zz0Var.j;
        float f2 = Float.isNaN(zz0Var.k) ? f : zz0Var.k;
        float f3 = Float.isNaN(zz0Var.l) ? f : zz0Var.l;
        float f4 = dc1Var2.g - dc1Var.g;
        float f5 = dc1Var2.i - dc1Var.i;
        this.d = this.c;
        if (!Float.isNaN(zz0Var.m)) {
            f = zz0Var.m;
        }
        float f6 = dc1Var.e;
        float f7 = dc1Var.g;
        float f8 = dc1Var.f;
        float f9 = dc1Var.i;
        float f10 = (dc1Var2.e + (dc1Var2.g / 2.0f)) - ((f7 / 2.0f) + f6);
        float f11 = (dc1Var2.f + (dc1Var2.i / 2.0f)) - ((f9 / 2.0f) + f8);
        float f12 = f10 * f;
        float f13 = (f4 * f2) / 2.0f;
        this.e = (int) ((f6 + f12) - f13);
        float f14 = f * f11;
        float f15 = (f5 * f3) / 2.0f;
        this.f = (int) ((f8 + f14) - f15);
        this.g = (int) (f7 + r7);
        this.i = (int) (f9 + r8);
        float f16 = Float.isNaN(zz0Var.n) ? 0.0f : zz0Var.n;
        this.t = 1;
        float f17 = (int) ((dc1Var.e + f12) - f13);
        float f18 = (int) ((dc1Var.f + f14) - f15);
        this.e = f17 + ((-f11) * f16);
        this.f = f18 + (f10 * f16);
        this.p = this.p;
        this.a = h70.c(zz0Var.h);
        this.n = zz0Var.i;
    }

    public void n(int i, int i2, zz0 zz0Var, dc1 dc1Var, dc1 dc1Var2) {
        float fMin;
        float f;
        float f2 = zz0Var.a / 100.0f;
        this.c = f2;
        this.b = zz0Var.j;
        this.t = zz0Var.q;
        float f3 = Float.isNaN(zz0Var.k) ? f2 : zz0Var.k;
        float f4 = Float.isNaN(zz0Var.l) ? f2 : zz0Var.l;
        float f5 = dc1Var2.g;
        float f6 = dc1Var.g;
        float f7 = dc1Var2.i;
        float f8 = dc1Var.i;
        this.d = this.c;
        this.g = (int) (f6 + ((f5 - f6) * f3));
        this.i = (int) (f8 + ((f7 - f8) * f4));
        int i3 = zz0Var.q;
        if (i3 == 1) {
            float f9 = Float.isNaN(zz0Var.m) ? f2 : zz0Var.m;
            float f10 = dc1Var2.e;
            float f11 = dc1Var.e;
            this.e = (f9 * (f10 - f11)) + f11;
            if (!Float.isNaN(zz0Var.n)) {
                f2 = zz0Var.n;
            }
            float f12 = dc1Var2.f;
            float f13 = dc1Var.f;
            this.f = (f2 * (f12 - f13)) + f13;
        } else if (i3 != 2) {
            float f14 = Float.isNaN(zz0Var.m) ? f2 : zz0Var.m;
            float f15 = dc1Var2.e;
            float f16 = dc1Var.e;
            this.e = (f14 * (f15 - f16)) + f16;
            if (!Float.isNaN(zz0Var.n)) {
                f2 = zz0Var.n;
            }
            float f17 = dc1Var2.f;
            float f18 = dc1Var.f;
            this.f = (f2 * (f17 - f18)) + f18;
        } else {
            if (Float.isNaN(zz0Var.m)) {
                float f19 = dc1Var2.e;
                float f20 = dc1Var.e;
                fMin = ((f19 - f20) * f2) + f20;
            } else {
                fMin = Math.min(f4, f3) * zz0Var.m;
            }
            this.e = fMin;
            if (Float.isNaN(zz0Var.n)) {
                float f21 = dc1Var2.f;
                float f22 = dc1Var.f;
                f = (f2 * (f21 - f22)) + f22;
            } else {
                f = zz0Var.n;
            }
            this.f = f;
        }
        this.p = dc1Var.p;
        this.a = h70.c(zz0Var.h);
        this.n = zz0Var.i;
    }

    public void o(int i, int i2, zz0 zz0Var, dc1 dc1Var, dc1 dc1Var2) {
        float f = zz0Var.a / 100.0f;
        this.c = f;
        this.b = zz0Var.j;
        float f2 = Float.isNaN(zz0Var.k) ? f : zz0Var.k;
        float f3 = Float.isNaN(zz0Var.l) ? f : zz0Var.l;
        float f4 = dc1Var2.g;
        float f5 = dc1Var.g;
        float f6 = dc1Var2.i;
        float f7 = dc1Var.i;
        this.d = this.c;
        float f8 = dc1Var.e;
        float f9 = dc1Var.f;
        float f10 = dc1Var2.e + (f4 / 2.0f);
        float f11 = dc1Var2.f + (f6 / 2.0f);
        float f12 = (f4 - f5) * f2;
        this.e = (int) ((f8 + ((f10 - ((f5 / 2.0f) + f8)) * f)) - (f12 / 2.0f));
        float f13 = (f6 - f7) * f3;
        this.f = (int) ((f9 + ((f11 - (f9 + (f7 / 2.0f))) * f)) - (f13 / 2.0f));
        this.g = (int) (f5 + f12);
        this.i = (int) (f7 + f13);
        this.t = 2;
        if (!Float.isNaN(zz0Var.m)) {
            this.e = (int) (zz0Var.m * ((int) (i - this.g)));
        }
        if (!Float.isNaN(zz0Var.n)) {
            this.f = (int) (zz0Var.n * ((int) (i2 - this.i)));
        }
        this.p = this.p;
        this.a = h70.c(zz0Var.h);
        this.n = zz0Var.i;
    }

    public void p(float f, float f2, float f3, float f4) {
        this.e = f;
        this.f = f2;
        this.g = f3;
        this.i = f4;
    }

    public void q(float f, float f2, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i = 0; i < iArr.length; i++) {
            float f7 = (float) dArr[i];
            double d = dArr2[i];
            int i2 = iArr[i];
            if (i2 == 1) {
                f3 = f7;
            } else if (i2 == 2) {
                f5 = f7;
            } else if (i2 == 3) {
                f4 = f7;
            } else if (i2 == 4) {
                f6 = f7;
            }
        }
        float f8 = f3 - ((0.0f * f4) / 2.0f);
        float f9 = f5 - ((0.0f * f6) / 2.0f);
        fArr[0] = (f8 * (1.0f - f)) + (((f4 * 1.0f) + f8) * f) + 0.0f;
        fArr[1] = (f9 * (1.0f - f2)) + (((f6 * 1.0f) + f9) * f2) + 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void r(float f, View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3, boolean z) {
        float f2;
        float f3;
        float f4 = this.e;
        float f5 = this.f;
        float f6 = this.g;
        float f7 = this.i;
        if (iArr.length != 0 && this.v.length <= iArr[iArr.length - 1]) {
            int i = iArr[iArr.length - 1] + 1;
            this.v = new double[i];
            this.w = new double[i];
        }
        Arrays.fill(this.v, Double.NaN);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            double[] dArr4 = this.v;
            int i3 = iArr[i2];
            dArr4[i3] = dArr[i2];
            this.w[i3] = dArr2[i2];
        }
        float f8 = Float.NaN;
        int i4 = 0;
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        while (true) {
            double[] dArr5 = this.v;
            if (i4 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i4]) && (dArr3 == null || dArr3[i4] == 0.0d)) {
                f3 = f8;
            } else {
                double d = dArr3 != null ? dArr3[i4] : 0.0d;
                if (!Double.isNaN(this.v[i4])) {
                    d = this.v[i4] + d;
                }
                f3 = f8;
                float f13 = (float) d;
                float f14 = (float) this.w[i4];
                if (i4 == 1) {
                    f8 = f3;
                    f9 = f14;
                    f4 = f13;
                } else if (i4 == 2) {
                    f8 = f3;
                    f10 = f14;
                    f5 = f13;
                } else if (i4 == 3) {
                    f8 = f3;
                    f11 = f14;
                    f6 = f13;
                } else if (i4 == 4) {
                    f8 = f3;
                    f12 = f14;
                    f7 = f13;
                } else if (i4 == 5) {
                    f8 = f13;
                }
                i4++;
            }
            f8 = f3;
            i4++;
        }
        float f15 = f8;
        ac1 ac1Var = this.r;
        if (ac1Var != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            ac1Var.i(f, fArr, fArr2);
            float f16 = fArr[0];
            float f17 = fArr[1];
            float f18 = fArr2[0];
            float f19 = fArr2[1];
            double d2 = f4;
            double d3 = f5;
            float fSin = (float) ((f16 + (Math.sin(d3) * d2)) - (f6 / 2.0f));
            f2 = f7;
            float fCos = (float) ((f17 - (Math.cos(d3) * d2)) - (f7 / 2.0f));
            double d4 = f9;
            double d5 = f10;
            float fSin2 = (float) (f18 + (Math.sin(d3) * d4) + (Math.cos(d3) * d2 * d5));
            float fCos2 = (float) ((f19 - (d4 * Math.cos(d3))) + (d2 * Math.sin(d3) * d5));
            if (dArr2.length >= 2) {
                dArr2[0] = fSin2;
                dArr2[1] = fCos2;
            }
            if (!Float.isNaN(f15)) {
                view.setRotation((float) (f15 + Math.toDegrees(Math.atan2(fCos2, fSin2))));
            }
            f4 = fSin;
            f5 = fCos;
        } else {
            f2 = f7;
            if (!Float.isNaN(f15)) {
                view.setRotation((float) (0.0f + f15 + Math.toDegrees(Math.atan2(f10 + (f12 / 2.0f), f9 + (f11 / 2.0f)))));
            }
        }
        if (view instanceof ve0) {
            ((ve0) view).a(f4, f5, f6 + f4, f5 + f2);
            return;
        }
        float f20 = f4 + 0.5f;
        int i5 = (int) f20;
        float f21 = f5 + 0.5f;
        int i6 = (int) f21;
        int i7 = (int) (f20 + f6);
        int i8 = (int) (f21 + f2);
        int i9 = i7 - i5;
        int i10 = i8 - i6;
        if (i9 != view.getMeasuredWidth() || i10 != view.getMeasuredHeight() || z) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
        }
        view.layout(i5, i6, i7, i8);
    }

    public void s(ac1 ac1Var, dc1 dc1Var) {
        double d = ((this.e + (this.g / 2.0f)) - dc1Var.e) - (dc1Var.g / 2.0f);
        double d2 = ((this.f + (this.i / 2.0f)) - dc1Var.f) - (dc1Var.i / 2.0f);
        this.r = ac1Var;
        this.e = (float) Math.hypot(d2, d);
        if (Float.isNaN(this.q)) {
            this.f = (float) (Math.atan2(d2, d) + 1.5707963267948966d);
        } else {
            this.f = (float) Math.toRadians(this.q);
        }
    }

    public dc1(int i, int i2, zz0 zz0Var, dc1 dc1Var, dc1 dc1Var2) {
        int i3 = pz0.f;
        this.n = i3;
        this.p = i3;
        this.q = Float.NaN;
        this.r = null;
        this.s = new LinkedHashMap();
        this.t = 0;
        this.v = new double[18];
        this.w = new double[18];
        if (dc1Var.p != pz0.f) {
            n(i, i2, zz0Var, dc1Var, dc1Var2);
            return;
        }
        int i4 = zz0Var.q;
        if (i4 == 1) {
            m(zz0Var, dc1Var, dc1Var2);
        } else if (i4 != 2) {
            l(zz0Var, dc1Var, dc1Var2);
        } else {
            o(i, i2, zz0Var, dc1Var, dc1Var2);
        }
    }
}
