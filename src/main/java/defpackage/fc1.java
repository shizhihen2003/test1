package defpackage;

/* loaded from: classes.dex */
public class fc1 {
    public Class a;
    public Class b;
    public Class c;

    public fc1() {
    }

    public void a(Class cls, Class cls2, Class cls3) {
        this.a = cls;
        this.b = cls2;
        this.c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        fc1 fc1Var = (fc1) obj;
        return this.a.equals(fc1Var.a) && this.b.equals(fc1Var.b) && ck2.d(this.c, fc1Var.c);
    }

    public int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        Class cls = this.c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.a + ", second=" + this.b + '}';
    }

    public fc1(Class cls, Class cls2, Class cls3) {
        a(cls, cls2, cls3);
    }
}
