package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class g61 {
    public final Object a;
    public final Throwable b;

    public g61(Object obj) {
        this.a = obj;
        this.b = null;
    }

    public Throwable a() {
        return this.b;
    }

    public Object b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g61)) {
            return false;
        }
        g61 g61Var = (g61) obj;
        if (b() != null && b().equals(g61Var.b())) {
            return true;
        }
        if (a() == null || g61Var.a() == null) {
            return false;
        }
        return a().toString().equals(a().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{b(), a()});
    }

    public g61(Throwable th) {
        this.b = th;
        this.a = null;
    }
}
