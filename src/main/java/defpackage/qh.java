package defpackage;

/* loaded from: classes.dex */
public class qh {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;

    public qh(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
        this.h = f8;
        this.i = f9;
    }

    public static qh b(float f, float f2, float f3) {
        float f4 = 100.0f;
        float f5 = 1000.0f;
        float f6 = 0.0f;
        qh qhVar = null;
        float f7 = 1000.0f;
        while (Math.abs(f6 - f4) > 0.01f) {
            float f8 = ((f4 - f6) / 2.0f) + f6;
            int iP = e(f8, f2, f).p();
            float fB = rh.b(iP);
            float fAbs = Math.abs(f3 - fB);
            if (fAbs < 0.2f) {
                qh qhVarC = c(iP);
                float fA = qhVarC.a(e(qhVarC.k(), qhVarC.i(), f));
                if (fA <= 1.0f) {
                    qhVar = qhVarC;
                    f5 = fAbs;
                    f7 = fA;
                }
            }
            if (f5 == 0.0f && f7 == 0.0f) {
                break;
            }
            if (fB < f3) {
                f6 = f8;
            } else {
                f4 = f8;
            }
        }
        return qhVar;
    }

    public static qh c(int i) {
        return d(i, sn2.k);
    }

    public static qh d(int i, sn2 sn2Var) {
        float[] fArrF = rh.f(i);
        float[][] fArr = rh.a;
        float f = fArrF[0];
        float[] fArr2 = fArr[0];
        float f2 = fArr2[0] * f;
        float f3 = fArrF[1];
        float f4 = f2 + (fArr2[1] * f3);
        float f5 = fArrF[2];
        float f6 = f4 + (fArr2[2] * f5);
        float[] fArr3 = fArr[1];
        float f7 = (fArr3[0] * f) + (fArr3[1] * f3) + (fArr3[2] * f5);
        float[] fArr4 = fArr[2];
        float f8 = (f * fArr4[0]) + (f3 * fArr4[1]) + (f5 * fArr4[2]);
        float f9 = sn2Var.i()[0] * f6;
        float f10 = sn2Var.i()[1] * f7;
        float f11 = sn2Var.i()[2] * f8;
        float fPow = (float) Math.pow((sn2Var.c() * Math.abs(f9)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow((sn2Var.c() * Math.abs(f10)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow((sn2Var.c() * Math.abs(f11)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f9) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f10) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f11) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d = fSignum3;
        float f12 = ((float) (((fSignum * 11.0d) + (fSignum2 * (-12.0d))) + d)) / 11.0f;
        float f13 = ((float) ((fSignum + fSignum2) - (d * 2.0d))) / 9.0f;
        float f14 = fSignum2 * 20.0f;
        float f15 = (((fSignum * 20.0f) + f14) + (21.0f * fSignum3)) / 20.0f;
        float f16 = (((fSignum * 40.0f) + f14) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f13, f12)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f17 = fAtan2;
        float f18 = (3.1415927f * f17) / 180.0f;
        float fPow4 = ((float) Math.pow((f16 * sn2Var.f()) / sn2Var.a(), sn2Var.b() * sn2Var.j())) * 100.0f;
        float fD = sn2Var.d() * (4.0f / sn2Var.b()) * ((float) Math.sqrt(fPow4 / 100.0f)) * (sn2Var.a() + 4.0f);
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, sn2Var.e()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos((((((double) f17) < 20.14d ? 360.0f + f17 : f17) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * sn2Var.g()) * sn2Var.h()) * ((float) Math.sqrt((f12 * f12) + (f13 * f13)))) / (f15 + 0.305f), 0.9d)) * ((float) Math.sqrt(fPow4 / 100.0d));
        float fD2 = fPow5 * sn2Var.d();
        float fSqrt = ((float) Math.sqrt((r3 * sn2Var.b()) / (sn2Var.a() + 4.0f))) * 50.0f;
        float f19 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * fD2) + 1.0f)) * 43.85965f;
        double d2 = f18;
        return new qh(f17, fPow5, fPow4, fD, fD2, fSqrt, f19, fLog * ((float) Math.cos(d2)), fLog * ((float) Math.sin(d2)));
    }

    public static qh e(float f, float f2, float f3) {
        return f(f, f2, f3, sn2.k);
    }

    public static qh f(float f, float f2, float f3, sn2 sn2Var) {
        float fB = (4.0f / sn2Var.b()) * ((float) Math.sqrt(f / 100.0d)) * (sn2Var.a() + 4.0f) * sn2Var.d();
        float fD = f2 * sn2Var.d();
        float fSqrt = ((float) Math.sqrt(((f2 / ((float) Math.sqrt(r4))) * sn2Var.b()) / (sn2Var.a() + 4.0f))) * 50.0f;
        float f4 = (1.7f * f) / ((0.007f * f) + 1.0f);
        float fLog = ((float) Math.log((fD * 0.0228d) + 1.0d)) * 43.85965f;
        double d = (3.1415927f * f3) / 180.0f;
        return new qh(f3, f2, f, fB, fD, fSqrt, f4, fLog * ((float) Math.cos(d)), fLog * ((float) Math.sin(d)));
    }

    public static int m(float f, float f2, float f3) {
        return n(f, f2, f3, sn2.k);
    }

    public static int n(float f, float f2, float f3, sn2 sn2Var) {
        if (f2 < 1.0d || Math.round(f3) <= 0.0d || Math.round(f3) >= 100.0d) {
            return rh.a(f3);
        }
        float fMin = f < 0.0f ? 0.0f : Math.min(360.0f, f);
        qh qhVar = null;
        boolean z = true;
        float f4 = 0.0f;
        float f5 = f2;
        while (Math.abs(f4 - f2) >= 0.4f) {
            qh qhVarB = b(fMin, f5, f3);
            if (!z) {
                if (qhVarB == null) {
                    f2 = f5;
                } else {
                    f4 = f5;
                    qhVar = qhVarB;
                }
                f5 = ((f2 - f4) / 2.0f) + f4;
            } else {
                if (qhVarB != null) {
                    return qhVarB.o(sn2Var);
                }
                f5 = ((f2 - f4) / 2.0f) + f4;
                z = false;
            }
        }
        return qhVar == null ? rh.a(f3) : qhVar.o(sn2Var);
    }

    public float a(qh qhVar) {
        float fL = l() - qhVar.l();
        float fG = g() - qhVar.g();
        float fH = h() - qhVar.h();
        return (float) (Math.pow(Math.sqrt((fL * fL) + (fG * fG) + (fH * fH)), 0.63d) * 1.41d);
    }

    public float g() {
        return this.h;
    }

    public float h() {
        return this.i;
    }

    public float i() {
        return this.b;
    }

    public float j() {
        return this.a;
    }

    public float k() {
        return this.c;
    }

    public float l() {
        return this.g;
    }

    public int o(sn2 sn2Var) {
        float fPow = (float) Math.pow(((((double) i()) == 0.0d || ((double) k()) == 0.0d) ? 0.0f : i() / ((float) Math.sqrt(k() / 100.0d))) / Math.pow(1.64d - Math.pow(0.29d, sn2Var.e()), 0.73d), 1.1111111111111112d);
        double dJ = (j() * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + dJ) + 3.8d)) * 0.25f;
        float fA = sn2Var.a() * ((float) Math.pow(k() / 100.0d, (1.0d / sn2Var.b()) / sn2Var.j()));
        float fG = fCos * 3846.1538f * sn2Var.g() * sn2Var.h();
        float f = fA / sn2Var.f();
        float fSin = (float) Math.sin(dJ);
        float fCos2 = (float) Math.cos(dJ);
        float f2 = (((0.305f + f) * 23.0f) * fPow) / (((fG * 23.0f) + ((11.0f * fPow) * fCos2)) + ((fPow * 108.0f) * fSin));
        float f3 = fCos2 * f2;
        float f4 = f2 * fSin;
        float f5 = f * 460.0f;
        float f6 = (((451.0f * f3) + f5) + (288.0f * f4)) / 1403.0f;
        float f7 = ((f5 - (891.0f * f3)) - (261.0f * f4)) / 1403.0f;
        float fSignum = Math.signum(f6) * (100.0f / sn2Var.c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f6) * 27.13d) / (400.0d - Math.abs(f6))), 2.380952380952381d));
        float fSignum2 = Math.signum(f7) * (100.0f / sn2Var.c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f7) * 27.13d) / (400.0d - Math.abs(f7))), 2.380952380952381d));
        float fSignum3 = Math.signum(((f5 - (f3 * 220.0f)) - (f4 * 6300.0f)) / 1403.0f) * (100.0f / sn2Var.c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(r8) * 27.13d) / (400.0d - Math.abs(r8))), 2.380952380952381d));
        float f8 = fSignum / sn2Var.i()[0];
        float f9 = fSignum2 / sn2Var.i()[1];
        float f10 = fSignum3 / sn2Var.i()[2];
        float[][] fArr = rh.b;
        float[] fArr2 = fArr[0];
        float f11 = (fArr2[0] * f8) + (fArr2[1] * f9) + (fArr2[2] * f10);
        float[] fArr3 = fArr[1];
        float f12 = (fArr3[0] * f8) + (fArr3[1] * f9) + (fArr3[2] * f10);
        float[] fArr4 = fArr[2];
        return fu.b(f11, f12, (f8 * fArr4[0]) + (f9 * fArr4[1]) + (f10 * fArr4[2]));
    }

    public int p() {
        return o(sn2.k);
    }
}
