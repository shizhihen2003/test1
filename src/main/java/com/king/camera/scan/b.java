package com.king.camera.scan;

import android.view.View;
import defpackage.a4;
import defpackage.um0;
import defpackage.vm0;
import defpackage.z3;

/* loaded from: classes2.dex */
public abstract class b implements um0, vm0 {
    public boolean a = true;

    public interface a {
        default void h() {
        }

        void l(z3 z3Var);
    }

    public abstract b d(View view);

    public boolean e() {
        return this.a;
    }

    public abstract b f(a4 a4Var);

    public abstract b g(a aVar);
}
