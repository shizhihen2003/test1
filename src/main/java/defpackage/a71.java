package defpackage;

/* loaded from: classes2.dex */
public abstract class a71 extends yx {
    public abstract a71 g();

    public final String i() {
        a71 a71VarG;
        a71 a71VarC = q40.c();
        if (this == a71VarC) {
            return "Dispatchers.Main";
        }
        try {
            a71VarG = a71VarC.g();
        } catch (UnsupportedOperationException unused) {
            a71VarG = null;
        }
        if (this == a71VarG) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // defpackage.yx
    public yx limitedParallelism(int i) {
        v11.a(i);
        return this;
    }
}
