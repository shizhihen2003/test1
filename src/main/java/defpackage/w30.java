package defpackage;

import defpackage.l20;

/* loaded from: classes.dex */
public class w30 extends l20 {
    public int m;

    public w30(qo2 qo2Var) {
        super(qo2Var);
        if (qo2Var instanceof gm0) {
            this.e = l20.a.HORIZONTAL_DIMENSION;
        } else {
            this.e = l20.a.VERTICAL_DIMENSION;
        }
    }

    @Override // defpackage.l20
    public void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        for (j20 j20Var : this.k) {
            j20Var.a(j20Var);
        }
    }
}
