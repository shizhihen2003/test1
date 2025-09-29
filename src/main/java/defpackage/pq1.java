package defpackage;

/* loaded from: classes2.dex */
public class pq1 {
    public final String a;

    public pq1(String str) {
        this.a = str;
    }

    public static pq1 b(String str) {
        return new pq1(str);
    }

    public Object a(nw1 nw1Var) {
        return nw1Var.a(this);
    }

    public Object c(nw1 nw1Var) {
        Object objA = a(nw1Var);
        if (objA != null) {
            return objA;
        }
        throw new NullPointerException(this.a);
    }

    public void d(nw1 nw1Var, Object obj) {
        nw1Var.b(this, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((pq1) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "Prop{name='" + this.a + "'}";
    }
}
