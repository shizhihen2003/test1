package defpackage;

/* loaded from: classes.dex */
public abstract class vy {

    public static class a extends vy {
        public double a;
        public double[] b;

        public a(double d, double[] dArr) {
            this.a = d;
            this.b = dArr;
        }

        @Override // defpackage.vy
        public double c(double d, int i) {
            return this.b[i];
        }

        @Override // defpackage.vy
        public void d(double d, double[] dArr) {
            double[] dArr2 = this.b;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // defpackage.vy
        public void e(double d, float[] fArr) {
            int i = 0;
            while (true) {
                double[] dArr = this.b;
                if (i >= dArr.length) {
                    return;
                }
                fArr[i] = (float) dArr[i];
                i++;
            }
        }

        @Override // defpackage.vy
        public double f(double d, int i) {
            return 0.0d;
        }

        @Override // defpackage.vy
        public void g(double d, double[] dArr) {
            for (int i = 0; i < this.b.length; i++) {
                dArr[i] = 0.0d;
            }
        }

        @Override // defpackage.vy
        public double[] h() {
            return new double[]{this.a};
        }
    }

    public static vy a(int i, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i = 2;
        }
        return i != 0 ? i != 2 ? new x11(dArr, dArr2) : new a(dArr[0], dArr2[0]) : new yb1(dArr, dArr2);
    }

    public static vy b(int[] iArr, double[] dArr, double[][] dArr2) {
        return new e8(iArr, dArr, dArr2);
    }

    public abstract double c(double d, int i);

    public abstract void d(double d, double[] dArr);

    public abstract void e(double d, float[] fArr);

    public abstract double f(double d, int i);

    public abstract void g(double d, double[] dArr);

    public abstract double[] h();
}
