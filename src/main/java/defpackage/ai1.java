package defpackage;

/* loaded from: classes2.dex */
public abstract class ai1 {
    public abstract z9 a();

    public final boolean b(ai1 ai1Var) {
        z9 z9VarA;
        z9 z9VarA2 = a();
        return (z9VarA2 == null || (z9VarA = ai1Var.a()) == null || z9VarA2.f() >= z9VarA.f()) ? false : true;
    }

    public abstract Object c(Object obj);

    public String toString() {
        return yz.a(this) + '@' + yz.b(this);
    }
}
