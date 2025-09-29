package defpackage;

import android.graphics.PointF;

/* loaded from: classes.dex */
public final class it2 implements Cloneable {
    public int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;
    public PointF g;
    public int i;
    public boolean j;
    public String m;

    public it2(int i, int i2, int i3, int i4) {
        this.a = 0;
        this.i = -1;
        this.j = false;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = !tt2.b(i, i2, i3);
        a();
    }

    public final void a() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b);
        sb.append("-");
        sb.append(this.c);
        sb.append("-");
        sb.append(this.d);
        if (this.f && z33.i == 1) {
            sb.append("-1");
        }
        this.m = sb.toString();
    }

    public final String b() {
        return this.m;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final it2 clone() {
        return new it2(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof it2)) {
            return false;
        }
        it2 it2Var = (it2) obj;
        return this.b == it2Var.b && this.c == it2Var.c && this.d == it2Var.d && this.e == it2Var.e;
    }

    public final int hashCode() {
        return (this.b * 7) + (this.c * 11) + (this.d * 13) + this.e;
    }

    public final String toString() {
        return this.b + "-" + this.c + "-" + this.d + "-" + this.e;
    }

    public it2(it2 it2Var) {
        this.a = 0;
        this.i = -1;
        this.j = false;
        this.b = it2Var.b;
        this.c = it2Var.c;
        this.d = it2Var.d;
        this.e = it2Var.e;
        this.g = it2Var.g;
        this.a = it2Var.a;
        this.f = !tt2.b(r0, r1, r2);
        a();
    }
}
