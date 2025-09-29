package defpackage;

import androidx.camera.core.j;

/* loaded from: classes.dex */
public final class lr2 extends u8 {
    public lr2(int i, ry1 ry1Var) {
        super(i, ry1Var);
    }

    public void d(j jVar) {
        if (e(jVar.getImageInfo())) {
            super.b(jVar);
        } else {
            this.d.a(jVar);
        }
    }

    public final boolean e(bq0 bq0Var) {
        vk vkVarA = xk.a(bq0Var);
        return (vkVarA.g() == sk.LOCKED_FOCUSED || vkVarA.g() == sk.PASSIVE_FOCUSED) && vkVarA.e() == qk.CONVERGED && vkVarA.c() == tk.CONVERGED;
    }
}
