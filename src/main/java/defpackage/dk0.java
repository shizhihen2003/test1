package defpackage;

import android.graphics.Path;

/* loaded from: classes.dex */
public class dk0 implements uw {
    public final jk0 a;
    public final Path.FillType b;
    public final u4 c;
    public final v4 d;
    public final y4 e;
    public final y4 f;
    public final String g;
    public final t4 h;
    public final t4 i;
    public final boolean j;

    public dk0(String str, jk0 jk0Var, Path.FillType fillType, u4 u4Var, v4 v4Var, y4 y4Var, y4 y4Var2, t4 t4Var, t4 t4Var2, boolean z) {
        this.a = jk0Var;
        this.b = fillType;
        this.c = u4Var;
        this.d = v4Var;
        this.e = y4Var;
        this.f = y4Var2;
        this.g = str;
        this.h = t4Var;
        this.i = t4Var2;
        this.j = z;
    }

    @Override // defpackage.uw
    public fw a(x51 x51Var, w41 w41Var, oc ocVar) {
        return new ek0(x51Var, w41Var, ocVar, this);
    }

    public y4 b() {
        return this.f;
    }

    public Path.FillType c() {
        return this.b;
    }

    public u4 d() {
        return this.c;
    }

    public jk0 e() {
        return this.a;
    }

    public String f() {
        return this.g;
    }

    public v4 g() {
        return this.d;
    }

    public y4 h() {
        return this.e;
    }

    public boolean i() {
        return this.j;
    }
}
