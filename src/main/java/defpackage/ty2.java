package defpackage;

import android.os.SystemClock;
import com.facebook.common.time.Clock;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class ty2 {
    public vz2 a;
    public vz2 b;
    public b03 c;
    public a d = new a();
    public final List e = new ArrayList(3);

    public static class a {
        public byte a;
        public String b;
        public vz2 c;
        public vz2 d;
        public vz2 e;
        public List f = new ArrayList();
        public List g = new ArrayList();

        public static boolean c(vz2 vz2Var, vz2 vz2Var2) {
            if (vz2Var == null || vz2Var2 == null) {
                return (vz2Var == null) == (vz2Var2 == null);
            }
            if ((vz2Var instanceof xz2) && (vz2Var2 instanceof xz2)) {
                xz2 xz2Var = (xz2) vz2Var;
                xz2 xz2Var2 = (xz2) vz2Var2;
                return xz2Var.m == xz2Var2.m && xz2Var.n == xz2Var2.n;
            }
            if ((vz2Var instanceof wz2) && (vz2Var2 instanceof wz2)) {
                wz2 wz2Var = (wz2) vz2Var;
                wz2 wz2Var2 = (wz2) vz2Var2;
                return wz2Var.p == wz2Var2.p && wz2Var.n == wz2Var2.n && wz2Var.m == wz2Var2.m;
            }
            if ((vz2Var instanceof yz2) && (vz2Var2 instanceof yz2)) {
                yz2 yz2Var = (yz2) vz2Var;
                yz2 yz2Var2 = (yz2) vz2Var2;
                return yz2Var.m == yz2Var2.m && yz2Var.n == yz2Var2.n;
            }
            if ((vz2Var instanceof zz2) && (vz2Var2 instanceof zz2)) {
                zz2 zz2Var = (zz2) vz2Var;
                zz2 zz2Var2 = (zz2) vz2Var2;
                if (zz2Var.m == zz2Var2.m && zz2Var.n == zz2Var2.n) {
                    return true;
                }
            }
            return false;
        }

        public final void a() {
            this.a = (byte) 0;
            this.b = "";
            this.c = null;
            this.d = null;
            this.e = null;
            this.f.clear();
            this.g.clear();
        }

        public final void b(byte b, String str, List list) {
            a();
            this.a = b;
            this.b = str;
            if (list != null) {
                this.f.addAll(list);
                for (vz2 vz2Var : this.f) {
                    boolean z = vz2Var.j;
                    if (!z && vz2Var.i) {
                        this.d = vz2Var;
                    } else if (z && vz2Var.i) {
                        this.e = vz2Var;
                    }
                }
            }
            vz2 vz2Var2 = this.d;
            if (vz2Var2 == null) {
                vz2Var2 = this.e;
            }
            this.c = vz2Var2;
        }

        public final String toString() {
            return "CellInfo{radio=" + ((int) this.a) + ", operator='" + this.b + "', mainCell=" + this.c + ", mainOldInterCell=" + this.d + ", mainNewInterCell=" + this.e + ", cells=" + this.f + ", historyMainCellList=" + this.g + '}';
        }
    }

    public final a a(b03 b03Var, boolean z, byte b, String str, List list) {
        if (z) {
            this.d.a();
            return null;
        }
        this.d.b(b, str, list);
        if (this.d.c == null) {
            return null;
        }
        if (this.c != null && !d(b03Var) && a.c(this.d.d, this.a) && a.c(this.d.e, this.b)) {
            return null;
        }
        a aVar = this.d;
        this.a = aVar.d;
        this.b = aVar.e;
        this.c = b03Var;
        rz2.c(aVar.f);
        b(this.d);
        return this.d;
    }

    public final void b(a aVar) {
        synchronized (this.e) {
            try {
                for (vz2 vz2Var : aVar.f) {
                    if (vz2Var != null && vz2Var.i) {
                        vz2 vz2VarClone = vz2Var.clone();
                        vz2VarClone.e = SystemClock.elapsedRealtime();
                        c(vz2VarClone);
                    }
                }
                this.d.g.clear();
                this.d.g.addAll(this.e);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(vz2 vz2Var) {
        if (vz2Var == null) {
            return;
        }
        int size = this.e.size();
        if (size == 0) {
            this.e.add(vz2Var);
            return;
        }
        int i = -1;
        long jMin = Clock.MAX_TIME;
        int i2 = 0;
        int i3 = -1;
        while (true) {
            if (i2 >= size) {
                i = i3;
                break;
            }
            vz2 vz2Var2 = (vz2) this.e.get(i2);
            if (vz2Var.equals(vz2Var2)) {
                int i4 = vz2Var.c;
                if (i4 != vz2Var2.c) {
                    vz2Var2.e = i4;
                    vz2Var2.c = i4;
                }
            } else {
                jMin = Math.min(jMin, vz2Var2.e);
                if (jMin == vz2Var2.e) {
                    i3 = i2;
                }
                i2++;
            }
        }
        if (i >= 0) {
            if (size < 3) {
                this.e.add(vz2Var);
            } else {
                if (vz2Var.e <= jMin || i >= size) {
                    return;
                }
                this.e.remove(i);
                this.e.add(vz2Var);
            }
        }
    }

    public final boolean d(b03 b03Var) {
        float f = b03Var.g;
        return b03Var.a(this.c) > ((double) ((f > 10.0f ? 1 : (f == 10.0f ? 0 : -1)) > 0 ? 2000.0f : (f > 2.0f ? 1 : (f == 2.0f ? 0 : -1)) > 0 ? 500.0f : 100.0f));
    }
}
