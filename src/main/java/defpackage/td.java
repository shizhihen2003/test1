package defpackage;

import android.content.res.Resources;

/* loaded from: classes.dex */
public class td implements vx1 {
    public final vx1 a;
    public final Resources b;

    public td(Resources resources, vx1 vx1Var) {
        this.b = (Resources) qn1.d(resources);
        this.a = (vx1) qn1.d(vx1Var);
    }

    @Override // defpackage.vx1
    public boolean a(Object obj, ji1 ji1Var) {
        return this.a.a(obj, ji1Var);
    }

    @Override // defpackage.vx1
    public px1 b(Object obj, int i, int i2, ji1 ji1Var) {
        return b11.c(this.b, this.a.b(obj, i, i2, ji1Var));
    }
}
