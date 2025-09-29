package defpackage;

/* loaded from: classes2.dex */
public final class hj1 implements is {
    public final Class a;
    public final String b;

    public hj1(Class cls, String str) {
        rt0.f(cls, "jClass");
        rt0.f(str, "moduleName");
        this.a = cls;
        this.b = str;
    }

    @Override // defpackage.is
    public Class d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof hj1) && rt0.a(d(), ((hj1) obj).d());
    }

    public int hashCode() {
        return d().hashCode();
    }

    public String toString() {
        return d().toString() + " (Kotlin reflection is not available)";
    }
}
