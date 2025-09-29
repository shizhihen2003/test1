package defpackage;

import android.os.SystemClock;
import defpackage.ty2;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class qy2 extends py2 {
    public qy2() {
        super(2048);
    }

    public static void e(List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vz2 vz2Var = (vz2) it.next();
            if (vz2Var instanceof xz2) {
                xz2 xz2Var = (xz2) vz2Var;
                vz2Var.g = rz2.b(rz2.a(xz2Var.m, xz2Var.n));
            } else if (vz2Var instanceof yz2) {
                yz2 yz2Var = (yz2) vz2Var;
                vz2Var.g = rz2.b(rz2.a(yz2Var.m, yz2Var.n));
            } else if (vz2Var instanceof zz2) {
                zz2 zz2Var = (zz2) vz2Var;
                vz2Var.g = rz2.b(rz2.a(zz2Var.m, zz2Var.n));
            } else if (vz2Var instanceof wz2) {
                wz2 wz2Var = (wz2) vz2Var;
                vz2Var.g = rz2.b(rz2.a(wz2Var.n, wz2Var.p));
            }
        }
    }

    public static void g(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c03 c03Var = (c03) it.next();
            c03Var.g = rz2.d(c03Var.a);
        }
    }

    public final int b(long j, List list) {
        g(list);
        int size = list.size();
        if (size <= 0) {
            return -1;
        }
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            c03 c03Var = (c03) list.get(i);
            int iB = this.a.b(c03Var.b);
            long j2 = c03Var.a;
            iArr[i] = oz2.b(this.a, j2 == j && j2 != -1, j2, (short) c03Var.c, iB, c03Var.g, (short) c03Var.d);
        }
        return nz2.b(this.a, nz2.c(this.a, iArr));
    }

    public final int c(ty2.a aVar) {
        int iA;
        int i;
        int i2;
        byte b;
        int iB;
        int iB2;
        byte b2;
        e(aVar.f);
        int size = aVar.f.size();
        int[] iArr = new int[size];
        for (int i3 = 0; i3 < size; i3++) {
            vz2 vz2Var = (vz2) aVar.f.get(i3);
            if (vz2Var instanceof xz2) {
                xz2 xz2Var = (xz2) vz2Var;
                iB = !xz2Var.j ? gz2.b(this.a, xz2Var.m, xz2Var.n, xz2Var.c, xz2Var.p) : gz2.c(this.a, xz2Var.d(), xz2Var.e(), xz2Var.m, xz2Var.n, xz2Var.c, xz2Var.q, xz2Var.r, xz2Var.d, xz2Var.p);
                i2 = -1;
                b = 1;
            } else {
                if (vz2Var instanceof yz2) {
                    yz2 yz2Var = (yz2) vz2Var;
                    iB2 = hz2.b(this.a, yz2Var.d(), yz2Var.e(), yz2Var.m, yz2Var.n, yz2Var.p, yz2Var.c, yz2Var.q, yz2Var.d);
                    b2 = 3;
                } else if (vz2Var instanceof wz2) {
                    wz2 wz2Var = (wz2) vz2Var;
                    iB = !wz2Var.j ? az2.b(this.a, wz2Var.m, wz2Var.n, wz2Var.p, wz2Var.q, wz2Var.r, wz2Var.c) : az2.c(this.a, wz2Var.m, wz2Var.n, wz2Var.p, wz2Var.q, wz2Var.r, wz2Var.c, wz2Var.d);
                    b = 2;
                    i2 = -1;
                } else if (vz2Var instanceof zz2) {
                    zz2 zz2Var = (zz2) vz2Var;
                    iB2 = kz2.b(this.a, zz2Var.d(), zz2Var.e(), zz2Var.m, zz2Var.n, zz2Var.p, zz2Var.c, zz2Var.q, zz2Var.d);
                    b2 = 4;
                } else {
                    i2 = -1;
                    b = 0;
                    iB = -1;
                }
                b = b2;
                iB = iB2;
                i2 = -1;
            }
            if (iB == i2) {
                return i2;
            }
            iArr[i3] = dz2.b(this.a, vz2Var.i ? (byte) 1 : (byte) 0, vz2Var.j ? (byte) 1 : (byte) 0, (short) vz2Var.g, b, iB);
        }
        int iB3 = this.a.b(aVar.b);
        int iC = bz2.c(this.a, iArr);
        int size2 = aVar.g.size();
        int[] iArr2 = new int[size2];
        for (int i4 = 0; i4 < size2; i4++) {
            vz2 vz2Var2 = (vz2) aVar.g.get(i4);
            long jElapsedRealtime = (SystemClock.elapsedRealtime() - vz2Var2.e) / 1000;
            if (jElapsedRealtime > 32767 || jElapsedRealtime < 0) {
                jElapsedRealtime = 32767;
            }
            if (vz2Var2 instanceof xz2) {
                xz2 xz2Var2 = (xz2) vz2Var2;
                iA = jz2.a(this.a, xz2Var2.m, xz2Var2.n, (short) jElapsedRealtime);
            } else if (vz2Var2 instanceof yz2) {
                yz2 yz2Var2 = (yz2) vz2Var2;
                iA = jz2.a(this.a, yz2Var2.m, yz2Var2.n, (short) jElapsedRealtime);
            } else {
                if (vz2Var2 instanceof wz2) {
                    wz2 wz2Var2 = (wz2) vz2Var2;
                    iA = iz2.a(this.a, wz2Var2.m, wz2Var2.n, wz2Var2.p, (short) jElapsedRealtime);
                    i = 2;
                } else if (vz2Var2 instanceof zz2) {
                    zz2 zz2Var2 = (zz2) vz2Var2;
                    iA = jz2.a(this.a, zz2Var2.m, zz2Var2.n, (short) jElapsedRealtime);
                } else {
                    iA = 0;
                    i = 0;
                }
                iArr2[i4] = cz2.b(this.a, (byte) i, iA);
            }
            i = 1;
            iArr2[i4] = cz2.b(this.a, (byte) i, iA);
        }
        return bz2.b(this.a, iB3, aVar.a, iC, bz2.f(this.a, iArr2));
    }

    public final int d(b03 b03Var) {
        return fz2.b(this.a, b03Var.c, b03Var.k, (int) (b03Var.e * 1000000.0d), (int) (b03Var.d * 1000000.0d), (int) b03Var.f, (int) b03Var.i, (int) b03Var.g, (short) b03Var.h, b03Var.l);
    }

    public final byte[] f(b03 b03Var, ty2.a aVar, long j, List list) {
        List list2;
        super.a();
        try {
            int iD = d(b03Var);
            int iB = -1;
            int iC = (aVar == null || (list2 = aVar.f) == null || list2.size() <= 0) ? -1 : c(aVar);
            if (list != null && list.size() > 0) {
                iB = b(j, list);
            }
            yy2.a(this.a);
            yy2.b(this.a, iD);
            if (iC > 0) {
                yy2.e(this.a, iC);
            }
            if (iB > 0) {
                yy2.d(this.a, iB);
            }
            this.a.w(yy2.c(this.a));
            return this.a.z();
        } catch (Throwable th) {
            f03.a(th);
            return null;
        }
    }
}
