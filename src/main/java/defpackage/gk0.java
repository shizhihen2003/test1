package defpackage;

import defpackage.m32;
import java.util.List;

/* loaded from: classes.dex */
public class gk0 implements uw {
    public final String a;
    public final jk0 b;
    public final u4 c;
    public final v4 d;
    public final y4 e;
    public final y4 f;
    public final t4 g;
    public final m32.b h;
    public final m32.c i;
    public final float j;
    public final List k;
    public final t4 l;
    public final boolean m;

    public gk0(String str, jk0 jk0Var, u4 u4Var, v4 v4Var, y4 y4Var, y4 y4Var2, t4 t4Var, m32.b bVar, m32.c cVar, float f, List list, t4 t4Var2, boolean z) {
        this.a = str;
        this.b = jk0Var;
        this.c = u4Var;
        this.d = v4Var;
        this.e = y4Var;
        this.f = y4Var2;
        this.g = t4Var;
        this.h = bVar;
        this.i = cVar;
        this.j = f;
        this.k = list;
        this.l = t4Var2;
        this.m = z;
    }

    @Override // defpackage.uw
    public fw a(x51 x51Var, w41 w41Var, oc ocVar) {
        return new hk0(x51Var, ocVar, this);
    }

    public m32.b b() {
        return this.h;
    }

    public t4 c() {
        return this.l;
    }

    public y4 d() {
        return this.f;
    }

    public u4 e() {
        return this.c;
    }

    public jk0 f() {
        return this.b;
    }

    public m32.c g() {
        return this.i;
    }

    public List h() {
        return this.k;
    }

    public float i() {
        return this.j;
    }

    public String j() {
        return this.a;
    }

    public v4 k() {
        return this.d;
    }

    public y4 l() {
        return this.e;
    }

    public t4 m() {
        return this.g;
    }

    public boolean n() {
        return this.m;
    }
}
