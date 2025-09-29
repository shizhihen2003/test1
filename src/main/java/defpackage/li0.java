package defpackage;

import kotlin.jvm.internal.FunctionBase;

/* loaded from: classes2.dex */
public abstract class li0 extends kh implements FunctionBase, iz0 {
    public final int i;
    public final int j;

    public li0(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.i = i;
        this.j = i2 >> 1;
    }

    @Override // defpackage.kh
    public ez0 e() {
        return vv1.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof li0) {
            li0 li0Var = (li0) obj;
            return g().equals(li0Var.g()) && j().equals(li0Var.j()) && this.j == li0Var.j && this.i == li0Var.i && rt0.a(f(), li0Var.f()) && rt0.a(h(), li0Var.h());
        }
        if (obj instanceof iz0) {
            return obj.equals(d());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return this.i;
    }

    public int hashCode() {
        return (((h() == null ? 0 : h().hashCode() * 31) + g().hashCode()) * 31) + j().hashCode();
    }

    @Override // defpackage.kh
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public iz0 i() {
        return (iz0) super.i();
    }

    public String toString() {
        ez0 ez0VarD = d();
        if (ez0VarD != this) {
            return ez0VarD.toString();
        }
        if ("<init>".equals(g())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + g() + " (Kotlin reflection is not available)";
    }
}
