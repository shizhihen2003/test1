package defpackage;

import com.hyphenate.util.HanziToPinyin;

/* loaded from: classes.dex */
public class nj1 {
    public final Object a;
    public final Object b;

    public nj1(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    public static nj1 a(Object obj, Object obj2) {
        return new nj1(obj, obj2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof nj1)) {
            return false;
        }
        nj1 nj1Var = (nj1) obj;
        return ag1.a(nj1Var.a, this.a) && ag1.a(nj1Var.b, this.b);
    }

    public int hashCode() {
        Object obj = this.a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.a + HanziToPinyin.Token.SEPARATOR + this.b + "}";
    }
}
