package defpackage;

/* loaded from: classes.dex */
public class qk2 {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;

    public void a(float f, float f2, int i, int i2, float[] fArr) {
        float f3 = fArr[0];
        float f4 = fArr[1];
        float f5 = (f2 - 0.5f) * 2.0f;
        float f6 = f3 + this.c;
        float f7 = f4 + this.d;
        float f8 = f6 + (this.a * (f - 0.5f) * 2.0f);
        float f9 = f7 + (this.b * f5);
        float radians = (float) Math.toRadians(this.f);
        float radians2 = (float) Math.toRadians(this.e);
        double d = radians;
        double d2 = i2 * f5;
        float fSin = f8 + (((float) ((((-i) * r7) * Math.sin(d)) - (Math.cos(d) * d2))) * radians2);
        float fCos = f9 + (radians2 * ((float) (((i * r7) * Math.cos(d)) - (d2 * Math.sin(d)))));
        fArr[0] = fSin;
        fArr[1] = fCos;
    }

    public void b() {
        this.e = 0.0f;
        this.d = 0.0f;
        this.c = 0.0f;
        this.b = 0.0f;
        this.a = 0.0f;
    }

    public void c(tz0 tz0Var, float f) {
        if (tz0Var != null) {
            this.e = tz0Var.b(f);
        }
    }

    public void d(a62 a62Var, float f) {
        if (a62Var != null) {
            this.e = a62Var.b(f);
            this.f = a62Var.a(f);
        }
    }

    public void e(tz0 tz0Var, tz0 tz0Var2, float f) {
        if (tz0Var != null) {
            this.a = tz0Var.b(f);
        }
        if (tz0Var2 != null) {
            this.b = tz0Var2.b(f);
        }
    }

    public void f(a62 a62Var, a62 a62Var2, float f) {
        if (a62Var != null) {
            this.a = a62Var.b(f);
        }
        if (a62Var2 != null) {
            this.b = a62Var2.b(f);
        }
    }

    public void g(tz0 tz0Var, tz0 tz0Var2, float f) {
        if (tz0Var != null) {
            this.c = tz0Var.b(f);
        }
        if (tz0Var2 != null) {
            this.d = tz0Var2.b(f);
        }
    }

    public void h(a62 a62Var, a62 a62Var2, float f) {
        if (a62Var != null) {
            this.c = a62Var.b(f);
        }
        if (a62Var2 != null) {
            this.d = a62Var2.b(f);
        }
    }
}
