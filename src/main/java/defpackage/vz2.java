package defpackage;

import java.io.Serializable;

/* loaded from: classes.dex */
public abstract class vz2 implements Serializable {
    public String a = "";
    public String b = "";
    public int c = 99;
    public int d = Integer.MAX_VALUE;
    public long e = 0;
    public long f = 0;
    public int g = 0;
    public boolean i;
    public boolean j;

    public vz2(boolean z, boolean z2) {
        this.i = z;
        this.j = z2;
    }

    public static int a(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception e) {
            f03.a(e);
            return 0;
        }
    }

    public abstract vz2 b();

    public final void c(vz2 vz2Var) {
        this.a = vz2Var.a;
        this.b = vz2Var.b;
        this.c = vz2Var.c;
        this.d = vz2Var.d;
        this.e = vz2Var.e;
        this.f = vz2Var.f;
        this.g = vz2Var.g;
        this.i = vz2Var.i;
        this.j = vz2Var.j;
    }

    public final int d() {
        return a(this.a);
    }

    public final int e() {
        return a(this.b);
    }
}
