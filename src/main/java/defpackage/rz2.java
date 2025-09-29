package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class rz2 {

    public static class a implements pz2 {
        public int a;
        public int b;
        public int c;

        public a(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        @Override // defpackage.pz2
        public final long a() {
            return rz2.a(this.a, this.b);
        }

        @Override // defpackage.pz2
        public final int b() {
            return this.c;
        }
    }

    public static class b implements pz2 {
        public long a;
        public int b;

        public b(long j, int i) {
            this.a = j;
            this.b = i;
        }

        @Override // defpackage.pz2
        public final long a() {
            return this.a;
        }

        @Override // defpackage.pz2
        public final int b() {
            return this.b;
        }
    }

    public static long a(int i, int i2) {
        return (i2 & 4294967295L) | ((i & 4294967295L) << 32);
    }

    public static synchronized short b(long j) {
        return qz2.a().b(j);
    }

    public static synchronized void c(List list) {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    ArrayList arrayList = new ArrayList(list.size());
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        vz2 vz2Var = (vz2) it.next();
                        if (vz2Var instanceof xz2) {
                            xz2 xz2Var = (xz2) vz2Var;
                            arrayList.add(new a(xz2Var.m, xz2Var.n, xz2Var.c));
                        } else if (vz2Var instanceof yz2) {
                            yz2 yz2Var = (yz2) vz2Var;
                            arrayList.add(new a(yz2Var.m, yz2Var.n, yz2Var.c));
                        } else if (vz2Var instanceof zz2) {
                            zz2 zz2Var = (zz2) vz2Var;
                            arrayList.add(new a(zz2Var.m, zz2Var.n, zz2Var.c));
                        } else if (vz2Var instanceof wz2) {
                            wz2 wz2Var = (wz2) vz2Var;
                            arrayList.add(new a(wz2Var.n, wz2Var.p, wz2Var.c));
                        }
                    }
                    qz2.a().d(arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized short d(long j) {
        return qz2.a().g(j);
    }

    public static synchronized void e(List list) {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    ArrayList arrayList = new ArrayList(list.size());
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        c03 c03Var = (c03) it.next();
                        arrayList.add(new b(c03Var.a, c03Var.c));
                    }
                    qz2.a().h(arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
