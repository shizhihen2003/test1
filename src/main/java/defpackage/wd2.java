package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public abstract class wd2 {
    private volatile /* synthetic */ int _size = 0;
    public xd2[] a;

    public final void a(xd2 xd2Var) {
        xd2Var.e(this);
        xd2[] xd2VarArrF = f();
        int iC = c();
        j(iC + 1);
        xd2VarArrF[iC] = xd2Var;
        xd2Var.d(iC);
        l(iC);
    }

    public final xd2 b() {
        xd2[] xd2VarArr = this.a;
        if (xd2VarArr != null) {
            return xd2VarArr[0];
        }
        return null;
    }

    public final int c() {
        return this._size;
    }

    public final boolean d() {
        return c() == 0;
    }

    public final xd2 e() {
        xd2 xd2VarB;
        synchronized (this) {
            xd2VarB = b();
        }
        return xd2VarB;
    }

    public final xd2[] f() {
        xd2[] xd2VarArr = this.a;
        if (xd2VarArr == null) {
            xd2[] xd2VarArr2 = new xd2[4];
            this.a = xd2VarArr2;
            return xd2VarArr2;
        }
        if (c() < xd2VarArr.length) {
            return xd2VarArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(xd2VarArr, c() * 2);
        rt0.e(objArrCopyOf, "copyOf(this, newSize)");
        xd2[] xd2VarArr3 = (xd2[]) objArrCopyOf;
        this.a = xd2VarArr3;
        return xd2VarArr3;
    }

    public final boolean g(xd2 xd2Var) {
        boolean z;
        synchronized (this) {
            if (xd2Var.b() == null) {
                z = false;
            } else {
                h(xd2Var.a());
                z = true;
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.xd2 h(int r6) {
        /*
            r5 = this;
            xd2[] r0 = r5.a
            defpackage.rt0.c(r0)
            int r1 = r5.c()
            r2 = -1
            int r1 = r1 + r2
            r5.j(r1)
            int r1 = r5.c()
            if (r6 >= r1) goto L3d
            int r1 = r5.c()
            r5.m(r6, r1)
            int r1 = r6 + (-1)
            int r1 = r1 / 2
            if (r6 <= 0) goto L3a
            r3 = r0[r6]
            defpackage.rt0.c(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            r4 = r0[r1]
            defpackage.rt0.c(r4)
            int r3 = r3.compareTo(r4)
            if (r3 >= 0) goto L3a
            r5.m(r6, r1)
            r5.l(r1)
            goto L3d
        L3a:
            r5.k(r6)
        L3d:
            int r6 = r5.c()
            r6 = r0[r6]
            defpackage.rt0.c(r6)
            r1 = 0
            r6.e(r1)
            r6.d(r2)
            int r2 = r5.c()
            r0[r2] = r1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wd2.h(int):xd2");
    }

    public final xd2 i() {
        xd2 xd2VarH;
        synchronized (this) {
            xd2VarH = c() > 0 ? h(0) : null;
        }
        return xd2VarH;
    }

    public final void j(int i) {
        this._size = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(int r6) {
        /*
            r5 = this;
        L0:
            int r0 = r6 * 2
            int r1 = r0 + 1
            int r2 = r5.c()
            if (r1 < r2) goto Lb
            return
        Lb:
            xd2[] r2 = r5.a
            defpackage.rt0.c(r2)
            int r0 = r0 + 2
            int r3 = r5.c()
            if (r0 >= r3) goto L2b
            r3 = r2[r0]
            defpackage.rt0.c(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            r4 = r2[r1]
            defpackage.rt0.c(r4)
            int r3 = r3.compareTo(r4)
            if (r3 >= 0) goto L2b
            goto L2c
        L2b:
            r0 = r1
        L2c:
            r1 = r2[r6]
            defpackage.rt0.c(r1)
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            r2 = r2[r0]
            defpackage.rt0.c(r2)
            int r1 = r1.compareTo(r2)
            if (r1 > 0) goto L3f
            return
        L3f:
            r5.m(r6, r0)
            r6 = r0
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wd2.k(int):void");
    }

    public final void l(int i) {
        while (i > 0) {
            xd2[] xd2VarArr = this.a;
            rt0.c(xd2VarArr);
            int i2 = (i - 1) / 2;
            xd2 xd2Var = xd2VarArr[i2];
            rt0.c(xd2Var);
            xd2 xd2Var2 = xd2VarArr[i];
            rt0.c(xd2Var2);
            if (((Comparable) xd2Var).compareTo(xd2Var2) <= 0) {
                return;
            }
            m(i, i2);
            i = i2;
        }
    }

    public final void m(int i, int i2) {
        xd2[] xd2VarArr = this.a;
        rt0.c(xd2VarArr);
        xd2 xd2Var = xd2VarArr[i2];
        rt0.c(xd2Var);
        xd2 xd2Var2 = xd2VarArr[i];
        rt0.c(xd2Var2);
        xd2VarArr[i] = xd2Var;
        xd2VarArr[i2] = xd2Var2;
        xd2Var.d(i);
        xd2Var2.d(i2);
    }
}
