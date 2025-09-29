package defpackage;

/* loaded from: classes2.dex */
public abstract class pe extends oe1 {
    @Override // defpackage.oe1
    public void j(oe1 oe1Var) {
        if (!(oe1Var instanceof pe)) {
            throw new IllegalArgumentException("Parent of block must also be block (can not be inline)");
        }
        super.j(oe1Var);
    }

    @Override // defpackage.oe1
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public pe f() {
        return (pe) super.f();
    }
}
