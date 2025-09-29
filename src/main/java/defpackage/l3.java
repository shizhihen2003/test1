package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes.dex */
public final class l3 {
    public final Boolean a;
    public String b;
    public final String c;
    public boolean d;
    public int e;
    public boolean f;

    public l3(Boolean bool, String str, String str2, boolean z, int i, boolean z2) {
        rt0.f(str2, n72.a("kzZ6exuU\n", "8l8zGHT6hX8=\n"));
        this.a = bool;
        this.b = str;
        this.c = str2;
        this.d = z;
        this.e = i;
        this.f = z2;
    }

    public final Boolean a() {
        return this.a;
    }

    public final int b() {
        return this.e;
    }

    public final boolean c() {
        return this.f;
    }

    public final String d() {
        return this.b;
    }

    public final boolean e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l3)) {
            return false;
        }
        l3 l3Var = (l3) obj;
        return rt0.a(this.a, l3Var.a) && rt0.a(this.b, l3Var.b) && rt0.a(this.c, l3Var.c) && this.d == l3Var.d && this.e == l3Var.e && this.f == l3Var.f;
    }

    public final void f(int i) {
        this.e = i;
    }

    public final void g(String str) {
        this.b = str;
    }

    public final void h(boolean z) {
        this.d = z;
    }

    public int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.b;
        return ((((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.c.hashCode()) * 31) + Boolean.hashCode(this.d)) * 31) + Integer.hashCode(this.e)) * 31) + Boolean.hashCode(this.f);
    }

    public String toString() {
        return n72.a("K4G3SxXpqvgZm5VEEbWG9Fc=\n", "auj0I3Sd550=\n") + this.a + n72.a("r/Ycl4WCB7rm6w==\n", "g9Zx8vbxZt0=\n") + this.b + n72.a("tKeH3WET8cOl\n", "mIfmtChwnq0=\n") + this.c + n72.a("Y1cvxN7z98Zy\n", "T3daqricm6I=\n") + this.d + n72.a("S9GKnE0yGRkSn53J\n", "Z/Hp9CxAWnY=\n") + this.e + n72.a("gMCI8caSpI7L3Q==\n", "rODknqf2zeA=\n") + this.f + ')';
    }

    public /* synthetic */ l3(Boolean bool, String str, String str2, boolean z, int i, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bool, str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? false : z2);
    }
}
