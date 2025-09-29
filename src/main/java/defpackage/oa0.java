package defpackage;

/* loaded from: classes2.dex */
public class oa0 {
    public int a;
    public int b;
    public int c;

    public oa0(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        oa0 oa0Var = (oa0) obj;
        return this.a == oa0Var.a && this.b == oa0Var.b && this.c == oa0Var.c;
    }

    public int hashCode() {
        return (((this.a * 31) + this.b) * 31) + this.c;
    }
}
