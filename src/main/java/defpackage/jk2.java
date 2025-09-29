package defpackage;

import java.util.Collections;

/* loaded from: classes.dex */
public class jk2 extends mc {
    public final Object i;

    public jk2(m61 m61Var) {
        this(m61Var, null);
    }

    @Override // defpackage.mc
    public float c() {
        return 1.0f;
    }

    @Override // defpackage.mc
    public Object h() {
        m61 m61Var = this.e;
        Object obj = this.i;
        return m61Var.b(0.0f, 0.0f, obj, obj, f(), f(), f());
    }

    @Override // defpackage.mc
    public Object i(h01 h01Var, float f) {
        return h();
    }

    @Override // defpackage.mc
    public void k() {
        if (this.e != null) {
            super.k();
        }
    }

    @Override // defpackage.mc
    public void m(float f) {
        this.d = f;
    }

    public jk2(m61 m61Var, Object obj) {
        super(Collections.emptyList());
        n(m61Var);
        this.i = obj;
    }
}
