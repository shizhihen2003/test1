package defpackage;

/* loaded from: classes2.dex */
public abstract class xq1 extends kh implements nz0 {
    public final boolean i;

    public xq1(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.i = (i & 2) == 2;
    }

    @Override // defpackage.kh
    public ez0 d() {
        return this.i ? this : super.d();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xq1) {
            xq1 xq1Var = (xq1) obj;
            return h().equals(xq1Var.h()) && g().equals(xq1Var.g()) && j().equals(xq1Var.j()) && rt0.a(f(), xq1Var.f());
        }
        if (obj instanceof nz0) {
            return obj.equals(d());
        }
        return false;
    }

    public int hashCode() {
        return (((h().hashCode() * 31) + g().hashCode()) * 31) + j().hashCode();
    }

    @Override // defpackage.kh
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public nz0 i() {
        if (this.i) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties");
        }
        return (nz0) super.i();
    }

    public String toString() {
        ez0 ez0VarD = d();
        if (ez0VarD != this) {
            return ez0VarD.toString();
        }
        return "property " + g() + " (Kotlin reflection is not available)";
    }
}
