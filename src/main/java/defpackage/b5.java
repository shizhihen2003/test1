package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public class b5 implements h5 {
    public final t4 a;
    public final t4 b;

    public b5(t4 t4Var, t4 t4Var2) {
        this.a = t4Var;
        this.b = t4Var2;
    }

    @Override // defpackage.h5
    public mc a() {
        return new b62(this.a.a(), this.b.a());
    }

    @Override // defpackage.h5
    public List b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // defpackage.h5
    public boolean c() {
        return this.a.c() && this.b.c();
    }
}
