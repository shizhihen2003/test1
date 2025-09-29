package defpackage;

import defpackage.ba1;

/* loaded from: classes.dex */
public class u61 extends r61 implements ba1 {
    public ba1.a e;

    public u61(long j) {
        super(j);
    }

    @Override // defpackage.ba1
    public void a(int i) {
        if (i >= 40) {
            b();
        } else if (i >= 20 || i == 15) {
            m(h() / 2);
        }
    }

    @Override // defpackage.ba1
    public /* bridge */ /* synthetic */ px1 c(oz0 oz0Var) {
        return (px1) super.l(oz0Var);
    }

    @Override // defpackage.ba1
    public void d(ba1.a aVar) {
        this.e = aVar;
    }

    @Override // defpackage.ba1
    public /* bridge */ /* synthetic */ px1 e(oz0 oz0Var, px1 px1Var) {
        return (px1) super.k(oz0Var, px1Var);
    }

    @Override // defpackage.r61
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public int i(px1 px1Var) {
        return px1Var == null ? super.i(null) : px1Var.getSize();
    }

    @Override // defpackage.r61
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public void j(oz0 oz0Var, px1 px1Var) {
        ba1.a aVar = this.e;
        if (aVar == null || px1Var == null) {
            return;
        }
        aVar.d(px1Var);
    }
}
