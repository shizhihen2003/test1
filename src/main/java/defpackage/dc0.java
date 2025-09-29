package defpackage;

/* loaded from: classes.dex */
public final class dc0 {
    public final String a;
    public final String b;

    public dc0(String str, String str2) {
        rt0.f(str, n72.a("CoIjODL5XkY=\n", "bOdGXGaALiM=\n"));
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dc0)) {
            return false;
        }
        dc0 dc0Var = (dc0) obj;
        return rt0.a(this.a, dc0Var.a) && rt0.a(this.b, dc0Var.b);
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return n72.a("KwQ62nRkmwcMBjr3V2eHXAsEOtpteJgRUA==\n", "bWFfvjkB6HQ=\n") + this.a + n72.a("J+rtz3GInDtu9w==\n", "C8qAqgL7/Vw=\n") + this.b + ')';
    }
}
