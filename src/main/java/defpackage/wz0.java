package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class wz0 {
    public static final wz0 c = new wz0("COMPOSITION");
    public final List a;
    public xz0 b;

    public wz0(String... strArr) {
        this.a = Arrays.asList(strArr);
    }

    public wz0 a(String str) {
        wz0 wz0Var = new wz0(this);
        wz0Var.a.add(str);
        return wz0Var;
    }

    public final boolean b() {
        return ((String) this.a.get(r0.size() - 1)).equals("**");
    }

    public boolean c(String str, int i) {
        if (i >= this.a.size()) {
            return false;
        }
        boolean z = i == this.a.size() - 1;
        String str2 = (String) this.a.get(i);
        if (!str2.equals("**")) {
            return (z || (i == this.a.size() + (-2) && b())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z && ((String) this.a.get(i + 1)).equals(str)) {
            return i == this.a.size() + (-2) || (i == this.a.size() + (-3) && b());
        }
        if (z) {
            return true;
        }
        int i2 = i + 1;
        if (i2 < this.a.size() - 1) {
            return false;
        }
        return ((String) this.a.get(i2)).equals(str);
    }

    public xz0 d() {
        return this.b;
    }

    public int e(String str, int i) {
        if (f(str)) {
            return 0;
        }
        if (((String) this.a.get(i)).equals("**")) {
            return (i != this.a.size() - 1 && ((String) this.a.get(i + 1)).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        wz0 wz0Var = (wz0) obj;
        if (!this.a.equals(wz0Var.a)) {
            return false;
        }
        xz0 xz0Var = this.b;
        xz0 xz0Var2 = wz0Var.b;
        return xz0Var != null ? xz0Var.equals(xz0Var2) : xz0Var2 == null;
    }

    public final boolean f(String str) {
        return "__container".equals(str);
    }

    public boolean g(String str, int i) {
        if (f(str)) {
            return true;
        }
        if (i >= this.a.size()) {
            return false;
        }
        return ((String) this.a.get(i)).equals(str) || ((String) this.a.get(i)).equals("**") || ((String) this.a.get(i)).equals("*");
    }

    public boolean h(String str, int i) {
        return "__container".equals(str) || i < this.a.size() - 1 || ((String) this.a.get(i)).equals("**");
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        xz0 xz0Var = this.b;
        return iHashCode + (xz0Var != null ? xz0Var.hashCode() : 0);
    }

    public wz0 i(xz0 xz0Var) {
        wz0 wz0Var = new wz0(this);
        wz0Var.b = xz0Var;
        return wz0Var;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("KeyPath{keys=");
        sb.append(this.a);
        sb.append(",resolved=");
        sb.append(this.b != null);
        sb.append('}');
        return sb.toString();
    }

    public wz0(wz0 wz0Var) {
        this.a = new ArrayList(wz0Var.a);
        this.b = wz0Var.b;
    }
}
