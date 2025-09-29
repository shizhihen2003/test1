package defpackage;

import defpackage.rb1;

/* loaded from: classes.dex */
public class om0 implements rb1 {
    public static final hi1 b = hi1.f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);
    public final qb1 a;

    public static class a implements sb1 {
        public final qb1 a = new qb1(500);

        @Override // defpackage.sb1
        public rb1 b(hc1 hc1Var) {
            return new om0(this.a);
        }
    }

    public om0(qb1 qb1Var) {
        this.a = qb1Var;
    }

    @Override // defpackage.rb1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rb1.a b(wj0 wj0Var, int i, int i2, ji1 ji1Var) {
        qb1 qb1Var = this.a;
        if (qb1Var != null) {
            wj0 wj0Var2 = (wj0) qb1Var.a(wj0Var, 0, 0);
            if (wj0Var2 == null) {
                this.a.b(wj0Var, 0, 0, wj0Var);
            } else {
                wj0Var = wj0Var2;
            }
        }
        return new rb1.a(wj0Var, new pm0(wj0Var, ((Integer) ji1Var.c(b)).intValue()));
    }

    @Override // defpackage.rb1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(wj0 wj0Var) {
        return true;
    }
}
