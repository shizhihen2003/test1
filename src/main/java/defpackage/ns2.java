package defpackage;

import android.graphics.Point;
import android.graphics.PointF;
import defpackage.rs2;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ns2 {
    public rs2.c r;
    public int a = 256;
    public int b = 256;
    public float c = 1.0f;
    public double d = 116.39716d;
    public double e = 39.91669d;
    public double f = 156543.0339d;
    public int g = 0;
    public double h = -2.003750834E7d;
    public double i = 2.003750834E7d;
    public int j = z33.d;
    public int k = z33.c;
    public float l = 10.0f;
    public double m = 0.0d;
    public sr2 n = null;
    public sr2 o = null;
    public Point p = null;
    public a q = null;
    public double s = 0.01745329251994329d;

    public static class a {
        public float a;
        public float b;
        public float c;
        public float d;
    }

    public ns2(rs2.c cVar) {
        this.r = cVar;
    }

    public static sr2 b(sr2 sr2Var) {
        if (sr2Var == null) {
            return null;
        }
        return new sr2(((Math.log(Math.tan((((sr2Var.c() / 1000000.0d) + 90.0d) * 3.141592653589793d) / 360.0d)) / 0.017453292519943295d) * 2.003750834E7d) / 180.0d, ((sr2Var.a() / 1000000.0d) * 2.003750834E7d) / 180.0d, false);
    }

    public static sr2 l(sr2 sr2Var) {
        if (sr2Var == null) {
            return null;
        }
        return new sr2((int) (((float) (((Math.atan(Math.exp((((float) ((sr2Var.h() * 180.0d) / 2.003750834E7d)) * 3.141592653589793d) / 180.0d)) * 2.0d) - 1.5707963267948966d) * 57.29577951308232d)) * 1000000.0d), (int) (((float) ((sr2Var.g() * 180.0d) / 2.003750834E7d)) * 1000000.0d));
    }

    public static PointF o(sr2 sr2Var, sr2 sr2Var2, Point point, double d) {
        PointF pointF = null;
        if (sr2Var == null || sr2Var2 == null) {
            return null;
        }
        try {
            PointF pointF2 = new PointF();
            try {
                pointF2.x = (float) (((sr2Var.g() - sr2Var2.g()) / d) + point.x);
                pointF2.y = (float) (point.y - ((sr2Var.h() - sr2Var2.h()) / d));
                return pointF2;
            } catch (Throwable th) {
                th = th;
                pointF = pointF2;
                ut2.j(th, "MapProjection", "convertProjectionToScreen");
                return pointF;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final float a(sr2 sr2Var, sr2 sr2Var2) {
        if (sr2Var == null || sr2Var2 == null) {
            return 0.0f;
        }
        double dA = a43.a(sr2Var.e());
        double dA2 = a43.a(sr2Var.f());
        double dA3 = a43.a(sr2Var2.e());
        double dA4 = a43.a(sr2Var2.f());
        double d = this.s;
        double d2 = dA * d;
        double d3 = dA2 * d;
        double d4 = dA3 * d;
        double d5 = dA4 * d;
        double dSin = Math.sin(d2);
        double dSin2 = Math.sin(d3);
        double dCos = Math.cos(d2);
        double dCos2 = Math.cos(d3);
        double dSin3 = Math.sin(d4);
        double dSin4 = Math.sin(d5);
        double dCos3 = Math.cos(d4);
        double dCos4 = Math.cos(d5);
        double[] dArr = {dCos * dCos2, dCos2 * dSin, dSin2};
        double d6 = dCos3 * dCos4;
        double d7 = dCos4 * dSin3;
        double d8 = dArr[0];
        double d9 = (d8 - d6) * (d8 - d6);
        double d10 = dArr[1];
        double d11 = dArr[2];
        return (float) (Math.asin(Math.sqrt((d9 + ((d10 - d7) * (d10 - d7))) + ((d11 - dSin4) * (d11 - dSin4))) / 2.0d) * 1.27420015798544E7d);
    }

    public final sr2 c(PointF pointF, sr2 sr2Var, Point point, double d, a aVar) {
        return l(m(pointF, sr2Var, point, d, aVar));
    }

    public final PointF d(int i, int i2) {
        double d;
        int i3 = this.a;
        double d2 = this.m;
        double d3 = (i * i3 * d2) + this.h;
        int i4 = this.g;
        if (i4 == 0) {
            d = this.i - ((i2 * i3) * d2);
        } else {
            d = i4 == 1 ? (i2 + 1) * i3 * d2 : 0.0d;
        }
        return o(new sr2(d, d3, false), this.n, this.p, this.m);
    }

    public final PointF e(int i, int i2, int i3, int i4, PointF pointF, int i5, int i6) {
        PointF pointF2 = new PointF();
        int i7 = i - i3;
        int i8 = this.a;
        float f = (i7 * i8) + pointF.x;
        pointF2.x = f;
        int i9 = this.g;
        if (i9 == 0) {
            pointF2.y = ((i2 - i4) * i8) + pointF.y;
        } else if (i9 == 1) {
            pointF2.y = pointF.y - ((i2 - i4) * i8);
        }
        if (i8 + f <= 0.0f || f >= i5) {
            return null;
        }
        float f2 = pointF2.y;
        if (i8 + f2 <= 0.0f || f2 >= i6) {
            return null;
        }
        return pointF2;
    }

    public final PointF f(sr2 sr2Var, sr2 sr2Var2, Point point, double d) {
        if (this.r == null || sr2Var == null || sr2Var2 == null || point == null) {
            return null;
        }
        return this.r.q().Q(o(b(sr2Var), sr2Var2, point, d));
    }

    public final ArrayList g(sr2 sr2Var, int i, int i2) {
        double d;
        int iH;
        int i3;
        double d2 = this.m;
        double dG = sr2Var.g();
        double d3 = this.h;
        int i4 = (int) ((dG - d3) / (this.a * d2));
        double d4 = (r6 * i4 * d2) + d3;
        int i5 = this.g;
        boolean z = true;
        if (i5 == 0) {
            iH = (int) ((this.i - sr2Var.h()) / (this.a * d2));
            d = this.i - ((r4 * r2) * d2);
        } else if (i5 == 1) {
            iH = (int) ((sr2Var.h() - this.i) / (this.a * d2));
            d = (r2 + 1) * r4 * d2;
        } else {
            d = 0.0d;
            iH = 0;
        }
        PointF pointFO = o(new sr2(d, d4, false), sr2Var, this.p, d2);
        it2 it2Var = new it2(i4, iH, k(), -1);
        it2Var.g = pointFO;
        ArrayList arrayList = new ArrayList();
        arrayList.add(it2Var);
        int i6 = 1;
        while (true) {
            int i7 = i4 - i6;
            int i8 = i7;
            boolean z2 = false;
            while (true) {
                i3 = i4 + i6;
                if (i8 > i3) {
                    break;
                }
                int i9 = iH + i6;
                int i10 = iH;
                boolean z3 = z;
                try {
                    PointF pointFE = e(i8, i9, i4, iH, pointFO, i, i2);
                    if (pointFE != null) {
                        boolean z4 = !z2 ? z3 : z2;
                        it2 it2Var2 = new it2(i8, i9, k(), -1);
                        it2Var2.g = pointFE;
                        arrayList.add(it2Var2);
                        z2 = z4;
                    }
                    int i11 = i10 - i6;
                    PointF pointFE2 = e(i8, i11, i4, i10, pointFO, i, i2);
                    if (pointFE2 != null) {
                        boolean z5 = !z2 ? z3 : z2;
                        it2 it2Var3 = new it2(i8, i11, k(), -1);
                        it2Var3.g = pointFE2;
                        arrayList.add(it2Var3);
                        z2 = z5;
                    }
                    i8++;
                    iH = i10;
                    z = z3;
                } catch (Error e) {
                    ut2.j(e, "MapProjection", "getTilesInDomain");
                }
            }
            int i12 = iH;
            boolean z6 = z;
            int i13 = (i12 + i6) - 1;
            while (i13 > i12 - i6) {
                int i14 = i3;
                PointF pointFE3 = e(i3, i13, i4, i12, pointFO, i, i2);
                if (pointFE3 != null) {
                    boolean z7 = !z2 ? z6 : z2;
                    it2 it2Var4 = new it2(i14, i13, k(), -1);
                    it2Var4.g = pointFE3;
                    arrayList.add(it2Var4);
                    z2 = z7;
                }
                PointF pointFE4 = e(i7, i13, i4, i12, pointFO, i, i2);
                if (pointFE4 != null) {
                    boolean z8 = !z2 ? z6 : z2;
                    it2 it2Var5 = new it2(i7, i13, k(), -1);
                    it2Var5.g = pointFE4;
                    arrayList.add(it2Var5);
                    z2 = z8;
                }
                i13--;
                i3 = i14;
            }
            if (!z2) {
                break;
            }
            i6++;
            iH = i12;
            z = z6;
        }
        return arrayList;
    }

    public final void h() {
        double d = (this.i * 2.0d) / this.a;
        this.f = d;
        int i = (int) this.l;
        this.m = (d / (1 << i)) / ((r2 + 1.0f) - i);
        sr2 sr2VarB = b(new sr2(this.e, this.d, true));
        this.n = sr2VarB;
        this.o = sr2VarB.i();
        this.p = new Point(rs2.c.m() / 2, rs2.c.n() / 2);
        a aVar = new a();
        this.q = aVar;
        aVar.a = -2.0037508E7f;
        aVar.b = 2.0037508E7f;
        aVar.c = 2.0037508E7f;
        aVar.d = -2.0037508E7f;
    }

    public final void i(Point point) {
        this.p = point;
    }

    public final void j(PointF pointF, PointF pointF2) {
        if (this.n == null) {
            return;
        }
        double[] dArrP = p(pointF, pointF2);
        this.n.d(dArrP[1]);
        this.n.b(dArrP[0]);
    }

    public final int k() {
        float f = this.l;
        int i = (int) f;
        return ((double) (f - ((float) i))) < rs2.h ? i : i + 1;
    }

    public final sr2 m(PointF pointF, sr2 sr2Var, Point point, double d, a aVar) {
        rs2.c cVar = this.r;
        if (cVar == null || pointF == null || sr2Var == null || point == null || aVar == null) {
            return null;
        }
        PointF pointFD0 = cVar.q().d0(pointF);
        float f = pointFD0.x - point.x;
        float f2 = pointFD0.y - point.y;
        double dG = sr2Var.g() + (f * d);
        double dH = sr2Var.h() - (f2 * d);
        while (true) {
            if (dG >= aVar.a) {
                break;
            }
            dG += aVar.b - r10;
        }
        double d2 = dG;
        while (true) {
            if (d2 <= aVar.b) {
                break;
            }
            d2 -= r10 - aVar.a;
        }
        while (true) {
            if (dH >= aVar.d) {
                break;
            }
            dH += aVar.c - r10;
        }
        double d3 = dH;
        while (true) {
            if (d3 <= aVar.c) {
                return new sr2(d3, d2, false);
            }
            d3 -= r10 - aVar.d;
        }
    }

    public final sr2 n(PointF pointF, PointF pointF2) {
        double[] dArrP = p(pointF, pointF2);
        sr2 sr2Var = new sr2(this.n.c(), this.n.a());
        sr2Var.d(dArrP[1]);
        sr2Var.b(dArrP[0]);
        return sr2Var;
    }

    public final double[] p(PointF pointF, PointF pointF2) {
        double d = this.m;
        sr2 sr2VarM = m(pointF, this.n, this.p, d, this.q);
        sr2 sr2VarM2 = m(pointF2, this.n, this.p, d, this.q);
        double dG = sr2VarM2.g() - sr2VarM.g();
        double dH = sr2VarM2.h() - sr2VarM.h();
        double dG2 = this.n.g() + dG;
        double dH2 = this.n.h() + dH;
        while (true) {
            if (dG2 >= this.q.a) {
                break;
            }
            dG2 += r2.b - r3;
        }
        while (true) {
            if (dG2 <= this.q.b) {
                break;
            }
            dG2 -= r3 - r2.a;
        }
        while (true) {
            if (dH2 >= this.q.d) {
                break;
            }
            dH2 += r2.c - r3;
        }
        while (true) {
            if (dH2 <= this.q.c) {
                return new double[]{dG2, dH2};
            }
            dH2 -= r3 - r2.d;
        }
    }
}
